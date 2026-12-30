/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.insurance_service.Contoller;

import com.insurance_service.DTO.AuthResponseDTO;
import com.insurance_service.DTO.LoginRequestDTO;
import com.insurance_service.DTO.RegisterRequestDTO;
import com.insurance_service.Service.UserAuthService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author SLITMGR
 */
@RestController
@RequestMapping("api/user_auth")
@RequiredArgsConstructor
public class UserAuthController {
    @Autowired
    private UserAuthService userAuthService;
    
    @PostMapping("/register")
    public ResponseEntity<String>register(@RequestBody RegisterRequestDTO register){
        userAuthService.register(register);
        return ResponseEntity.ok("Register successfully");
    }
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO>login(@RequestBody LoginRequestDTO login){
        return ResponseEntity.ok(userAuthService.login(login));
    }
    
    @PostMapping("/forgot_password")
    public ResponseEntity<String>forgotPassword(@PathVariable String email){
        userAuthService.forgotPassword(email);
        return ResponseEntity.ok("Reset password link sent to email");
    }
    @PostMapping("/reset_password")
    public ResponseEntity<String>resetPassword(@PathVariable String token,@PathVariable String newPassword){
        userAuthService.resetPassword(token, newPassword);
        return ResponseEntity.ok("Password reset successfully");
    }
    @PostMapping("/logout")
    public ResponseEntity<String>loggedOut(HttpServletRequest request){
        return ResponseEntity.ok(userAuthService.logout(request));
    }
    
    
    
}
