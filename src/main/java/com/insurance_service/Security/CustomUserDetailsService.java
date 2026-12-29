/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.insurance_service.Security;

import com.insurance_service.ENUM.Permissions;
import com.insurance_service.Entity.UserAuth;
import com.insurance_service.UserAuthRepository;
import java.util.Set;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 *
 * @author SLITMGR
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {
    
    private final UserAuthRepository userRepo;
    
    public CustomUserDetailsService(UserAuthRepository userRepo){
        this.userRepo=userRepo;
    }
     
    public UserDetails loadByUserEmail(String userEmail){
        
        UserAuth user =userRepo.findByUserEmail(userEmail).orElseThrow(()->new RuntimeException("User not found"));
        
        Set <Permissions>perms =RoleBasedPermissions.getRoleBasedPermission().get(user.getRole());
                
        return new org.springframework.security.core.userdetails.User(user.getUserEmail(),user.getPassword(),null);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
 