package com.java.gindevp.security;

import com.java.gindevp.domain.Authority;
import com.java.gindevp.domain.User;
import com.java.gindevp.repository.AuthorityRepository;
import com.java.gindevp.repository.UserRepository;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import tech.jhipster.security.RandomUtil;

/**
 * OAuth2 user service: tạo/cập nhật user từ Google/Facebook.
 */
@Service
public class OAuth2UserService extends DefaultOAuth2UserService {

    private static final Logger LOG = LoggerFactory.getLogger(OAuth2UserService.class);

    private final UserRepository userRepository;
    private final AuthorityRepository authorityRepository;
    private final PasswordEncoder passwordEncoder;

    public OAuth2UserService(UserRepository userRepository, AuthorityRepository authorityRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.authorityRepository = authorityRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oauth2User = super.loadUser(userRequest);
        String provider = userRequest.getClientRegistration().getRegistrationId();
        User user = findOrCreateUser(oauth2User, provider);
        Set<String> authorities = user.getAuthorities().stream().map(Authority::getName).collect(Collectors.toSet());
        return new OAuth2UserPrincipal(oauth2User, user.getLogin(), authorities);
    }

    private User findOrCreateUser(OAuth2User oauth2User, String provider) {
        String email = extractEmail(oauth2User, provider);
        String login = deriveLogin(oauth2User, provider, email);
        String firstName = extractFirstName(oauth2User, provider);
        String lastName = extractLastName(oauth2User, provider);
        String imageUrl = extractImageUrl(oauth2User, provider);

        Optional<User> existingByEmail = email != null ? userRepository.findOneWithAuthoritiesByEmailIgnoreCase(email) : Optional.empty();
        Optional<User> existingByLogin = userRepository.findOneWithAuthoritiesByLogin(login);

        if (existingByEmail.isPresent()) {
            User u = existingByEmail.get();
            if (shouldUpdateImageUrl(u, imageUrl)) {
                u.setImageUrl(imageUrl);
                userRepository.save(u);
            }
            return u;
        }
        if (existingByLogin.isPresent()) {
            User u = existingByLogin.get();
            if (shouldUpdateImageUrl(u, imageUrl)) {
                u.setImageUrl(imageUrl);
                userRepository.save(u);
            }
            return u;
        }

        User newUser = new User();
        newUser.setLogin(login.toLowerCase());
        newUser.setPassword(passwordEncoder.encode(RandomUtil.generatePassword()));
        newUser.setFirstName(firstName);
        newUser.setLastName(lastName);
        if (email != null) {
            newUser.setEmail(email.toLowerCase());
        }
        newUser.setImageUrl(imageUrl);
        newUser.setLangKey("vi");
        newUser.setActivated(true);

        Set<Authority> authorities = new HashSet<>();
        authorityRepository.findById(AuthoritiesConstants.CUSTOMER).ifPresent(authorities::add);
        newUser.setAuthorities(authorities);

        userRepository.save(newUser);
        LOG.debug("Created OAuth2 user: {} from {}", login, provider);
        return newUser;
    }

    /**
     * Cập nhật ảnh khi: OAuth có ảnh VÀ (user chưa có ảnh HOẶC user là OAuth - URL có thể hết hạn).
     */
    private boolean shouldUpdateImageUrl(User user, String imageUrlFromOAuth) {
        if (imageUrlFromOAuth == null || imageUrlFromOAuth.isBlank()) return false;
        if (user.getImageUrl() == null || user.getImageUrl().isBlank()) return true;
        return user.getLogin() != null && user.getLogin().startsWith("oauth_");
    }

    private String deriveLogin(OAuth2User oauth2User, String provider, String email) {
        if (email != null && !email.isBlank()) {
            String local = email.split("@")[0].trim().toLowerCase().replaceAll("[^a-z0-9._-]", "");
            if (!local.isEmpty()) {
                return local;
            }
        }
        String sub = oauth2User.getAttribute("sub");
        if (sub == null) {
            sub = oauth2User.getAttribute("id");
        }
        return "oauth_" + provider + "_" + (sub != null ? sub : RandomUtil.generateActivationKey());
    }

    private String extractEmail(OAuth2User oauth2User, String provider) {
        String email = oauth2User.getAttribute("email");
        if (email != null && !email.isBlank()) return email;
        if ("google".equals(provider)) {
            return null;
        }
        if ("facebook".equals(provider)) {
            return null;
        }
        return null;
    }

    private String extractFirstName(OAuth2User oauth2User, String provider) {
        if ("google".equals(provider)) {
            String givenName = oauth2User.getAttribute("given_name");
            if (givenName != null) return givenName;
        }
        if ("facebook".equals(provider)) {
            String name = oauth2User.getAttribute("name");
            if (name != null) {
                String[] parts = name.trim().split("\\s+", 2);
                return parts.length > 1 ? parts[0] : name;
            }
        }
        return oauth2User.getAttribute("given_name");
    }

    private String extractLastName(OAuth2User oauth2User, String provider) {
        if ("google".equals(provider)) {
            String familyName = oauth2User.getAttribute("family_name");
            if (familyName != null) return familyName;
        }
        if ("facebook".equals(provider)) {
            String name = oauth2User.getAttribute("name");
            if (name != null) {
                String[] parts = name.trim().split("\\s+", 2);
                return parts.length > 1 ? parts[1] : "";
            }
        }
        return oauth2User.getAttribute("family_name");
    }

    private String extractImageUrl(OAuth2User oauth2User, String provider) {
        if ("google".equals(provider)) {
            Object pic = oauth2User.getAttribute("picture");
            return pic != null ? pic.toString() : null;
        }
        if ("facebook".equals(provider)) {
            Object picture = oauth2User.getAttribute("picture");
            if (picture instanceof String) return (String) picture;
            if (picture instanceof Map) {
                @SuppressWarnings("unchecked")
                Map<String, Object> picMap = (Map<String, Object>) picture;
                Object data = picMap.get("data");
                if (data instanceof Map) {
                    Object url = ((Map<?, ?>) data).get("url");
                    if (url != null) return url.toString();
                }
                Object url = picMap.get("url");
                if (url != null) return url.toString();
            }
        }
        return null;
    }
}
