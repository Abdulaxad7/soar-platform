package com.example.enums;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Getter
@RequiredArgsConstructor
public enum Role {

    ADMIN(Set.of(Permissions.CREATE.name(), Permissions.UPDATE.name(), Permissions.DELETE.name(), Permissions.GET.name())),
    READ_ONLY(Set.of(Permissions.GET.name())),
    WRITE_ONLY(Set.of(Permissions.CREATE.name())),
    CUSTOMER(Set.of(Permissions.CREATE.name(), Permissions.GET.name(), Permissions.UPDATE.name()));

    private final Set<String> permissions;

    public List<SimpleGrantedAuthority> getAuthorities() {
        var authorities = getPermissions().stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
        authorities.add(new SimpleGrantedAuthority("ROLE_" + name()));
        return authorities;
    }
}
