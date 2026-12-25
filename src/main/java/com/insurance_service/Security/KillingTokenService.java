/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.insurance_service.Security;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

/**
 *
 * @author SLITMGR
 */
@Component
public class KillingTokenService {
    private final Set<String> killingToken=ConcurrentHashMap.newKeySet();
    
    public void blockTocken(String token){
        killingToken.add(token);
    }
    
    public boolean isBlockTocken(String Token){
        return killingToken.contains(Token);
    }
    
    
}
