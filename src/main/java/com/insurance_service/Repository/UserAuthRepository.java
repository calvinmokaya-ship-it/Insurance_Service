/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.insurance_service.Repository;

import com.insurance_service.Entity.UserAuth;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


/**
 *
 * @author SLITMGR
 */
@Repository
public interface UserAuthRepository extends JpaRepository<UserAuth,Long> {
    Optional<UserAuth>findByUserEmail(String userEmail);
    Optional<UserAuth>findByPhone(String phone);
    Optional<UserAuth>findByResetToken(String resetToken);    
}
