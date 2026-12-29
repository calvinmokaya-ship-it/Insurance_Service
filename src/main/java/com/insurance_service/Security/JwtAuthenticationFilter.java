/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.insurance_service.Security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.flywaydb.core.internal.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 *
 * @author SLITMGR
 */
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    
    @Autowired
    private KillingTokenService killingToken;
    
    private final JwtTokenUtil jwtUtil; 
    private final CustomUserDetailsService customUserDetails; 
    
    public JwtAuthenticationFilter(JwtTokenUtil jwtUtil,CustomUserDetailsService customUserDetails){
          this.jwtUtil=jwtUtil;
          this.customUserDetails=customUserDetails;
          }
          
          
          public void doFilterInternal(HttpServletRequest request,HttpServletResponse response,FilterChain filterChain) throws IOException, ServletException{
              String header =request.getHeader("Authourization"); 
              String token = null;
              
              if(StringUtils.hasText(token)&& header.startsWith("Bearer")){
                  token=header.substring(7); 
              }
              if(token!=null && jwtUtil.validateToken(token)){
                  String userEmail=jwtUtil.setUserEmail(token);
                  
                  UserDetails userDetails=customUserDetails.loadByUserEmail(userEmail);
                  
                  UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
                  
                  auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));  
                  
                  SecurityContextHolder.getContext().setAuthentication(auth);                   
              } 
              
              String killToken=jwtUtil.extractToken(header); 
              
              if(killingToken.isBlockTocken(killToken)){
                  response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                  response.getWriter().write("Account logged out!");                  
                  return;
              }
              filterChain.doFilter(request, response);
              
          }
    }
    

  