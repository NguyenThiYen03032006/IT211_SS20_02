package com.it211_ss20_02.repository;

import com.it211_ss20_02.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}