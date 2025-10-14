package com.ehei.gi4.mvcproject.sec.service;

import com.ehei.gi4.mvcproject.sec.entities.AppRole;
import com.ehei.gi4.mvcproject.sec.entities.AppUser;
import com.ehei.gi4.mvcproject.sec.repository.AppRoleRepository;
import com.ehei.gi4.mvcproject.sec.repository.AppUserRepository;
import groovy.util.logging.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Transactional
@Service
@Slf4j
public class SecurityServiceImpl implements SecurityService {

    @Autowired
    private AppUserRepository appUserRepository;

    @Autowired
    private AppRoleRepository appRoleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Default constructor for Spring
    public SecurityServiceImpl() {
    }

    @Override
    public AppUser saveNewUser(String username, String password, String repassword) {
        // Fix the password comparison logic
        if (!password.equals(repassword)) {
            throw new RuntimeException("Passwords do not match");
        }

        String encodedPassword = passwordEncoder.encode(password);

        AppUser appUser = new AppUser();
        appUser.setUserId(UUID.randomUUID().toString());
        appUser.setUsername(username);
        appUser.setPassword(encodedPassword);
        appUser.setActive(true);
        AppUser savedAppUser = appUserRepository.save(appUser);

        return savedAppUser;
    }

    @Override
    public AppRole saveNewRole(String rolename, String roledescription) {
        AppRole appRole = appRoleRepository.findByRoleName(rolename);
        if (appRole != null) throw new RuntimeException("Role " + rolename + " already exists");

        appRole = new AppRole();
        appRole.setRoleName(rolename);
        appRole.setRoleDescription(roledescription);
        AppRole savedAppRole = appRoleRepository.save(appRole);

        return savedAppRole;
    }

    @Override
    public void addRoleToUser(String username, String rolename) {
        AppRole appRole = appRoleRepository.findByRoleName(rolename);
        if (appRole == null) throw new RuntimeException("Role " + rolename + " not found");

        AppUser appUser = appUserRepository.findByUsername(username);
        if (appUser == null) throw new RuntimeException("User not found");

        appUser.getRoles().add(appRole);
    }

    @Override
    public void removeRoleFromUser(String username, String rolename) {
        AppRole appRole = appRoleRepository.findByRoleName(rolename);
        if (appRole == null) throw new RuntimeException("Role " + rolename + " not found");

        AppUser appUser = appUserRepository.findByUsername(username);
        if (appUser == null) throw new RuntimeException("User not found");

        appUser.getRoles().remove(appRole);
    }

    @Override
    public AppUser loadUserByUserName(String username) {
        AppUser appUser = appUserRepository.findByUsername(username);
        return appUser;
    }
}