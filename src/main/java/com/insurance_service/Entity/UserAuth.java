   /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.insurance_service.Entity;

import com.insurance_service.ENUM.Role;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 *
 * @author SLITMGR
 */
@Entity
@Table(name="user-auth")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserAuth {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable=false)
    private String userName;
    @Column(nullable=false, unique=true)
    private String userEmail;
    
    @Column(nullable=false, unique=true)
    private String phone;    
    
    @Column(nullable=false)
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;
    
    private String resetToken;
    private Date resetTokenExpire;
    
       
    public UserAuth(
            Long id,
            String userName,
            String userEmail,
            String phone,
            String password,
            Role role
    ){
        this.id=id;
        this.userName=userName;
        this.userEmail=userEmail;
        this.password=password;
        this.phone=phone;
        this.role=role;
    }
   
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }
    public String getUserName(){
        return userName;
    }
    public void setUserName(String userName){
        this.userName=userName;
    }
    public String getUserEmail(){
        return userEmail;
    }
    public void setUserEmail(String userEmail){
        this.userEmail=userEmail;
    }
    public String Phone(){
        return phone;
    }
    public void setUserPhone(String phone){
        this.phone=phone;
    }
    public String getPassword(){
        return password;
    }
    public void setPassword(String Password){
        this.password=Password;
    }
    public Role role(){
        return role;
    }
    public void setRole(Role role){
        this.role=role;
    }     
    public String getResetToken() {
        return resetToken;
    }
    public void setResetToken(String resetToken) {
        this.resetToken = resetToken;
    }
    public Date getResetTokenExpire() {
        return resetTokenExpire;
    }
    public void setResetTokenExpire(Date resetTokenExpire) {
        this.resetTokenExpire = resetTokenExpire;
    }
}
