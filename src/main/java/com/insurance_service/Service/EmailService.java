/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.insurance_service.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/**
 *
 * @author SLITMGR
 */
@Service
public class EmailService {
    @Autowired
    private JavaMailSender javaMailSender;
    
    public void sendResetpasswordEmail(String registerEmail,String token){
        String resetLink="http://localhost:6565/auth/reset_password?token="+token;
        
        SimpleMailMessage message = new SimpleMailMessage();
        
        message.setTo(registerEmail);
        message.setSubject("Reset your password");
        message.setText("Click the link to reset your password: \n"+resetLink);
        
        javaMailSender.send(message);
    }   
    
}
