package com.ehei.gi4.mvcproject.sec.repository;

import com.ehei.gi4.mvcproject.sec.entities.AppUser;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface AppUserRepository extends CrudRepository<AppUser, Long> {
    List<AppUser> findAppUserByUsername(String username);

    AppUser findByUsername(String username);
}
