package com.java.gindevp.web.rest;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.java.gindevp.domain.Authority;
import com.java.gindevp.domain.RolePermission;
import com.java.gindevp.repository.AuthorityRepository;
import com.java.gindevp.repository.RolePermissionRepository;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/role-permissions")
@Transactional
public class RolePermissionResource {

    private final RolePermissionRepository rolePermissionRepository;
    private final AuthorityRepository authorityRepository;
    private final ObjectMapper objectMapper;

    public RolePermissionResource(
        RolePermissionRepository rolePermissionRepository,
        AuthorityRepository authorityRepository,
        ObjectMapper objectMapper
    ) {
        this.rolePermissionRepository = rolePermissionRepository;
        this.authorityRepository = authorityRepository;
        this.objectMapper = objectMapper;
    }

    @GetMapping
    public List<RolePermissionVM> getAllRolePermissions() {
        return rolePermissionRepository.findAll().stream().map(this::toVm).toList();
    }

    @GetMapping("/{roleName}")
    public ResponseEntity<RolePermissionVM> getRolePermission(@PathVariable("roleName") String roleName) {
        return rolePermissionRepository
            .findOneByRoleName(normalizeRoleName(roleName))
            .map(this::toVm)
            .map(ResponseEntity::ok)
            .orElseGet(ResponseEntity.notFound()::build);
    }

    @PutMapping("/{roleName}")
    public ResponseEntity<RolePermissionVM> upsertRolePermission(
        @PathVariable("roleName") String roleName,
        @RequestBody UpsertRolePermissionVM body
    ) {
        String normalizedRoleName = normalizeRoleName(roleName);
        ensureAuthorityExists(normalizedRoleName);

        RolePermission entity = rolePermissionRepository.findOneByRoleName(normalizedRoleName).orElseGet(RolePermission::new);
        entity.setRoleName(normalizedRoleName);
        entity.setDescription(body.description() == null ? "" : body.description().trim());
        entity.setPermissionsJson(serializePermissions(body.permissions()));

        RolePermission saved = rolePermissionRepository.save(entity);
        return ResponseEntity.ok(toVm(saved));
    }

    @DeleteMapping("/{roleName}")
    public ResponseEntity<Void> deleteRolePermission(@PathVariable("roleName") String roleName) {
        rolePermissionRepository.deleteByRoleName(normalizeRoleName(roleName));
        return ResponseEntity.noContent().build();
    }

    private String normalizeRoleName(String roleName) {
        String normalized = roleName == null ? "" : roleName.trim().toUpperCase(Locale.ROOT);
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("roleName is required");
        }
        return normalized.startsWith("ROLE_") ? normalized : "ROLE_" + normalized;
    }

    private void ensureAuthorityExists(String roleName) {
        if (authorityRepository.existsById(roleName)) return;
        Authority authority = new Authority();
        authority.setName(roleName);
        authorityRepository.save(authority);
    }

    private String serializePermissions(List<String> permissions) {
        List<String> sanitized = permissions == null
            ? List.of()
            : permissions.stream().map(String::trim).filter(s -> !s.isEmpty()).distinct().toList();
        try {
            return objectMapper.writeValueAsString(sanitized);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Cannot serialize permissions", e);
        }
    }

    private List<String> deserializePermissions(String raw) {
        if (raw == null || raw.isBlank()) return new ArrayList<>();
        try {
            return objectMapper.readValue(raw, new TypeReference<List<String>>() {});
        } catch (JsonProcessingException e) {
            return new ArrayList<>();
        }
    }

    private RolePermissionVM toVm(RolePermission entity) {
        return new RolePermissionVM(entity.getRoleName(), entity.getDescription(), deserializePermissions(entity.getPermissionsJson()));
    }

    public record RolePermissionVM(String roleName, String description, List<String> permissions) {}

    public record UpsertRolePermissionVM(@NotBlank @Size(max = 255) String description, List<String> permissions) {}
}
