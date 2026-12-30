/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.insurance_service.Service;

import com.insurance_service.DTO.AuthResponseDTO;
import com.insurance_service.DTO.LoginRequestDTO;
import com.insurance_service.DTO.RegisterRequestDTO;
import com.insurance_service.Entity.UserAuth;
import com.insurance_service.Repository.UserAuthRepository;
import com.insurance_service.Security.JwtTokenUtil;
import com.insurance_service.Security.KillingTokenService;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Date;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 *
 * @author SLITMGR
 */
@Service
public class UserAuthService {
    @Autowired
    private UserAuthRepository userAuthRepo;
    
    @Autowired
    private JwtTokenUtil jwtUtil;
    
    @Autowired
    private PasswordEncoder passwordEncode;
    
    @Autowired
    private EmailService emailService;
    
    @Autowired
    private KillingTokenService killTokenService;
    
    public void register(RegisterRequestDTO register){
        if(userAuthRepo.findByUserEmail(register.userEmail).isPresent()){
            throw new RuntimeException("User already exist");
        }
        
        UserAuth user= new UserAuth();
        user.setUserName(register.userName);
        user.setUserEmail(register.userEmail);
        user.setPhone(register.phone);
        user.setRole(register.role);
        user.setPassword(passwordEncode.encode(register.password));
        
        userAuthRepo.save(user);
    }
    
    public AuthResponseDTO login(LoginRequestDTO login){
        UserAuth user =userAuthRepo.findByUserEmail(login
                .userEmail).orElseThrow(()->new RuntimeException("User not found"));
        
        if(!passwordEncode.matches(login.password,user.getPassword())){
            throw new RuntimeException("Invalid credentials");
        }
        String token=jwtUtil.generateToken(user);
        return new AuthResponseDTO(token,"Login successfully");
    }
    
    public void forgotPassword(String email){
        UserAuth user=userAuthRepo.findByUserEmail(email).orElseThrow(()->new RuntimeException("User not found"));
        
        String token=UUID.randomUUID().toString();
        
        user.setResetToken(token); 
        user.setResetTokenExpire(new Date(System.currentTimeMillis()+10*60*1000));
        
        userAuthRepo.save(user);
        
        emailService.sendResetpasswordEmail(email, token);
        
    }
    
    public void resetPassword(String token, String newPassword){
        UserAuth user=userAuthRepo.findByResetToken(token).orElseThrow(()->new RuntimeException("Invalid password"));       
        
        if(user.getResetTokenExpire().before(new Date())){
            throw new RuntimeException("TokenExpired");
        }
        
        user.setPassword(passwordEncode.encode(newPassword));
        user.setResetToken(null);
        user.setResetTokenExpire(null);
        
        userAuthRepo.save(user);
    }
    
    public String logout(HttpServletRequest request){
        String header = request.getHeader("Authorization");
        String token = jwtUtil.extractToken(header);
        
        if(token != null){
            killTokenService.blockTocken(token);
        }
        return "Logged out successfully";
    }
}
 