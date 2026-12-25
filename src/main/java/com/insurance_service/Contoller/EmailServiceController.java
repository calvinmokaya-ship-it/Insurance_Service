/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.insurance_service.Contoller;

import com.insurance_service.Service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author SLITMGR
 */
@RestController
@RequestMapping("/api/email")
public class EmailServiceController {
    @Autowired
    private EmailService mailService;
    
    @PostMapping("/send")
    public ResponseEntity<String>sendResetPasswordLink(@PathVariable String registerEmail,@PathVariable String token){
        mailService.sendResetpasswordEmail(registerEmail,token);
        return ResponseEntity.ok("Reset password link sent to your registered email");
    }
    
    
}
