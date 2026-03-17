package com.java.gindevp.security;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.core.user.OAuth2User;

/**
 * OAuth2User wrapper chứa login và authorities của user trong hệ thống (để tạo JWT).
 */
public class OAuth2UserPrincipal implements OAuth2User {

    private final OAuth2User oauth2User;
    private final String login;
    private final Set<String> authorities;

    public OAuth2UserPrincipal(OAuth2User oauth2User, String login, Set<String> authorities) {
        this.oauth2User = oauth2User;
        this.login = login;
        this.authorities = authorities != null ? authorities : Set.of();
    }

    @Override
    public String getName() {
        return login;
    }

    @Override
    public Map<String, Object> getAttributes() {
        return oauth2User.getAttributes();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList());
    }

    public String getLogin() {
        return login;
    }
}
