package com.ehei.gi4.mvcproject.sec.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;


@Entity

@AllArgsConstructor
@NoArgsConstructor
public class AppRole {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long roleId;

    public String getRoleName() {
        return roleName;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public void setRoleDescription(String roleDescription) {
        this.roleDescription = roleDescription;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public void setUsers(List<AppUser> users) {
        this.users = users;
    }

    public String getRoleDescription() {
        return roleDescription;
    }

    public List<AppUser> getUsers() {
        return users;
    }

    @Column(unique=true)
     private String roleName;

     private String roleDescription;

     @ManyToMany(fetch=FetchType.EAGER,mappedBy = "roles")
     List<AppUser> users=new ArrayList<>();




}

