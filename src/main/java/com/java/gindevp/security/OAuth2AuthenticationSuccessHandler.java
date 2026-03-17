package com.java.gindevp.security;

import com.java.gindevp.web.rest.AuthenticateController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * Sau khi OAuth2 (Google/Facebook) đăng nhập thành công: tạo JWT và redirect về frontend với token.
 */
@Component
public class OAuth2AuthenticationSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private static final Logger LOG = LoggerFactory.getLogger(OAuth2AuthenticationSuccessHandler.class);

    private final AuthenticateController authenticateController;

    @Value("${jhipster.mail.base-url:http://localhost:5173}")
    private String frontendBaseUrl;

    public OAuth2AuthenticationSuccessHandler(AuthenticateController authenticateController) {
        this.authenticateController = authenticateController;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
        throws IOException {
        String targetUrl = determineTargetUrl(request, response, authentication);
        if (response.isCommitted()) {
            LOG.debug("Response has already been committed. Unable to redirect to {}", targetUrl);
            return;
        }
        getRedirectStrategy().sendRedirect(request, response, targetUrl);
    }

    @Override
    protected String determineTargetUrl(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
        String login = authentication.getName();
        String authorities = authentication.getAuthorities().stream().map(a -> a.getAuthority()).collect(Collectors.joining(" "));

        String jwt = authenticateController.createTokenForOAuth(login, authorities);

        return UriComponentsBuilder.fromUriString(frontendBaseUrl).path("/login").queryParam("token", jwt).build().toUriString();
    }
}
