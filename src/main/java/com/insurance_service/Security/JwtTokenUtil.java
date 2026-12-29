/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.insurance_service.Security;

import com.insurance_service.ENUM.Permissions;
import com.insurance_service.Entity.UserAuth;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.springframework.stereotype.Component;

/**
 *
 * @author SLITMGR
 */
@Component
public class JwtTokenUtil {
    private final Key key;
    private final long validtoken =12*60*60*1000L; 
    
    public JwtTokenUtil(){
         String secret = System.getenv("JWT_SECRET");
         
         if(secret==null ||secret.isEmpty()){
             secret= "Replace this with secret key";
          }
         key=Keys.hmacShaKeyFor(secret.getBytes());         
    }
    public String generateToken(UserAuth user){
        Map <String, Object>claim = new HashMap<>();
        claim.put("Role",user.getRole().name());
        
         Set<Permissions> perm =RoleBasedPermissions.getRoleBasedPermission().get(user.getRole());
         
         Date now = new Date(); 
         Date expire =new Date(now.getTime()+validtoken);
         
         return  Jwts.builder()
                 .setClaims(claim)
                 .setSubject(user.getUserEmail())
                 .setIssuedAt(now)
                 .setExpiration(expire)
                 .signWith(key, SignatureAlgorithm.HS256)
                  .compact();
    }   
     
    public boolean validateToken(String token ){
        try{
            
            Jwts.parser()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(token);
            return true;
        }catch(Exception e){
            return  false;            
        }
    }
    public Claims getClaim(String token){
        return Jwts
                .parser()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();                  
        
    }
    public String setUserEmail(String token){
        return getClaim(token).getSubject() ;
    }
    
    public String extractToken(String header){
        if(header!=null && header.startsWith("Bearer")){
            return header.substring(7);
        }
        return null;
    }
}
 