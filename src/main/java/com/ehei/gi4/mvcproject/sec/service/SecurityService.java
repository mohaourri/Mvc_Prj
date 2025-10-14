package com.ehei.gi4.mvcproject.sec.service;

import com.ehei.gi4.mvcproject.sec.entities.AppRole;
import com.ehei.gi4.mvcproject.sec.entities.AppUser;

public interface SecurityService {
    public AppUser saveNewUser(String username, String password,String repassword);
    public AppRole saveNewRole(String rolename, String roledescription);
    void addRoleToUser(String username, String rolename);
    void removeRoleFromUser(String username, String rolename);
    AppUser loadUserByUserName(String username);
}
