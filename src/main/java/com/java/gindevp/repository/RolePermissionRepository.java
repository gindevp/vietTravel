package com.java.gindevp.repository;

import com.java.gindevp.domain.RolePermission;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RolePermissionRepository extends JpaRepository<RolePermission, Long> {
    Optional<RolePermission> findOneByRoleName(String roleName);

    void deleteByRoleName(String roleName);
}
