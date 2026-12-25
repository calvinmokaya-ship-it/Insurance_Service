  /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.insurance_service.Security;

import com.insurance_service.ENUM.Permissions;
import com.insurance_service.ENUM.Role;
import java.security.Permission;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author SLITMGR
 */
public class RoleBasedPermissions {
    public static Map<Role,Set<Permissions>>getRoleBasedPermission=new HashMap(){
        Map <Role,Set<Permissions>>  permission=new HashMap<>();
        
        permission.put(Role.ADMIN, new HashSet<>(Arrays.asList(Permissions.USER_CREATE, 
                                                               Permissions.USER_UPDATE,
                                                               Permissions.USER_VIEW,
                                                               Permissions.USER_DELETE,
                
                                                               Permissions.POLICY_CREATE,
                                                               Permissions.POLICY_UPDATE,
                                                               Permissions.POLICY_VIEW,
                                                               Permissions.POLICY_DELETE
                
                                                               Permissions.CLAIM_REGISTER,
                                                               Permissions.CLAIM_UPDATE,
                                                               Permissions.CLAIM_VIEW,
                                                               Permissions.CLAIM_DELETE,
                
                                                               Permissions.ASSIGNMENT_CREATE,
                                                               Permissions.ASSIGNMENT_UPDATE,
                                                               Permissions.ASSIGNMENT_VIEW,
                                                               Permissions.ASSIGNMENT_APPROVE,
                
                                                               Permissions.SUPPLYMENTARY_APPROVE,
                
                                                               Permissions.PAYMENT_VIEW,
                                                               Permissions.PAYMENT_PROCESS,
                
                                                               Permissions.SALVAGE_MANAGE,
                                                               Permissions.SALVAGE_VIEW
                
                                                               Permissions.AUDIT_VIEW.
                                                               Permissions.REPORT_VIEW 
                                                           )));
        permission.put(Role.MANAGER, new HashSet<>(Arrays.asList(Permissions.USER_VIEW, 
                                                                  Permissions.POLICY_VIEW,
                                                                  Permissions.CLAIM_VIEW,
                                                                  Permissions.CLAIM_CANCEL,
                                                                  Permissions.SUPERVYSOR_ASSIGN,
                                                                  Permissions.ASSIGNMENT_VIEW,
                                                                  Permissions.ASSIGNMENT_APPROVE,
                                                                  Permissions.SUPPLEMENTARY_APPROVE,
                                                                  Permissions.SALVAGE_VIEW,
                                                                  Permissions.SALVAGE_MANAGE,
                                                                  Permissions.AUDIT_VIEW,
                                                                  Permissions.REPORT_VIEW
                                                           )));
        permission.put(Role.CLAIM_OFFICER, new HashSet<>(Arrays.asList(
                                                                  Permissions.POLICY_VIEW,
                                                                  Permissions.CLAIM_REGISTER,
                                                                  Permissions.CLAIM_VIEW,
                                                                  Permissions.CLAIM_CANCEL,
                                                                  Permissions.SUPERVYSOR_ASSSIGN,
                                                                  Permissions.ASSIGNMENT_VIEW,
                                                                  Permissions.SALVAGE_VIEW,
                                                                  Permissions.AUDIT_VIEW,
                                                                  Permissions.REPORT_VIEW
                                                           )));
        permission.put(Role.SUPERVYSOR, new HashSet<>(Arrays.asList(
                                                                  Permissions.POLICY_VIEW,
                                                                  Permissions.CLAIM_VIEW,
                                                                  Permissions.ASSIGNMENT_CREATE,
                                                                  Permissions.ASSIGNMENT_VIEW,
                                                                  Permissions.SALVAGE_MANAGE
                                                           )));        
        permission.put(Role.FINANCE_MANAGER, new HashSet<>(Arrays.asList(
                                                                  Permissions.POLICY_VIEW,
                                                                  Permissions.CLAIM_VIEW,
                                                                  Permissions.PAYMENT_VIEW,
                                                                  Permissions.PAYMENT_PROCESS,
                                                                  Permissions.SALVAGE_VIEW,
                                                                  Permissions.AUDIT_VIEW,
                                                                  Permissions.REPORT_VIEW
                                                           )));
        permission.put(Role.DESK_OFFICER, new HashSet<>(Arrays.asList(
                                                                  Permissions.PAYMENT_VIEW,
                                                                  Permissions.CLAIM_REGISTER,
                                                                  Permissions.CLAIM_VIEW
                                                           )));   
        return permission;
    }
}
