package com.ehei.gi4.mvcproject.sec.repository;

import com.ehei.gi4.mvcproject.sec.entities.AppRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AppRoleRepository extends JpaRepository<AppRole, Long> {
    List<AppRole> findAppRolesByRoleName(String roleName);

    AppRole findByRoleName(String rolename);
}
