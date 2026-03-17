package com.java.gindevp.config;

import static org.springframework.security.config.Customizer.withDefaults;

import com.java.gindevp.security.*;
import com.java.gindevp.web.filter.SpaWebFilter;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer.FrameOptionsConfig;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.oauth2.server.resource.web.BearerTokenAuthenticationEntryPoint;
import org.springframework.security.oauth2.server.resource.web.access.BearerTokenAccessDeniedHandler;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter;
import org.springframework.security.web.servlet.util.matcher.MvcRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.servlet.handler.HandlerMappingIntrospector;
import tech.jhipster.config.JHipsterProperties;

@Configuration
public class SecurityConfiguration {

    private final JHipsterProperties jHipsterProperties;
    private final ObjectProvider<ClientRegistrationRepository> clientRegistrationRepositoryProvider;
    private final ObjectProvider<OAuth2UserService> oauth2UserServiceProvider;
    private final ObjectProvider<OAuth2AuthenticationSuccessHandler> oauth2SuccessHandlerProvider;

    public SecurityConfiguration(
        JHipsterProperties jHipsterProperties,
        ObjectProvider<ClientRegistrationRepository> clientRegistrationRepositoryProvider,
        ObjectProvider<OAuth2UserService> oauth2UserServiceProvider,
        ObjectProvider<OAuth2AuthenticationSuccessHandler> oauth2SuccessHandlerProvider
    ) {
        this.jHipsterProperties = jHipsterProperties;
        this.clientRegistrationRepositoryProvider = clientRegistrationRepositoryProvider;
        this.oauth2UserServiceProvider = oauth2UserServiceProvider;
        this.oauth2SuccessHandlerProvider = oauth2SuccessHandlerProvider;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, MvcRequestMatcher.Builder mvc) throws Exception {
        http
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .csrf(csrf -> csrf.disable())
            .addFilterAfter(new SpaWebFilter(), BasicAuthenticationFilter.class)
            .headers(headers ->
                headers
                    .contentSecurityPolicy(csp -> csp.policyDirectives(jHipsterProperties.getSecurity().getContentSecurityPolicy()))
                    .frameOptions(FrameOptionsConfig::sameOrigin)
                    .referrerPolicy(referrer -> referrer.policy(ReferrerPolicyHeaderWriter.ReferrerPolicy.STRICT_ORIGIN_WHEN_CROSS_ORIGIN))
                    .permissionsPolicyHeader(permissions ->
                        permissions.policy(
                            "camera=(), fullscreen=(self), geolocation=(), gyroscope=(), magnetometer=(), microphone=(), midi=(), payment=(), sync-xhr=()"
                        )
                    )
            )
            .authorizeHttpRequests(authz ->
                // prettier-ignore
                authz
                    .requestMatchers(mvc.pattern(HttpMethod.OPTIONS, "/**")).permitAll()
                    .requestMatchers(mvc.pattern("/index.html"), mvc.pattern("/*.js"), mvc.pattern("/*.txt"), mvc.pattern("/*.json"), mvc.pattern("/*.map"), mvc.pattern("/*.css")).permitAll()
                    .requestMatchers(mvc.pattern("/*.ico"), mvc.pattern("/*.png"), mvc.pattern("/*.svg"), mvc.pattern("/*.webapp")).permitAll()
                    .requestMatchers(mvc.pattern("/app/**")).permitAll()
                    .requestMatchers(mvc.pattern("/i18n/**")).permitAll()
                    .requestMatchers(mvc.pattern("/content/**")).permitAll()
                    .requestMatchers(mvc.pattern("/swagger-ui/**")).permitAll()
                    .requestMatchers(mvc.pattern(HttpMethod.POST, "/api/authenticate")).permitAll()
                    .requestMatchers(mvc.pattern(HttpMethod.GET, "/api/authenticate")).permitAll()
                    .requestMatchers(mvc.pattern("/api/register")).permitAll()
                    .requestMatchers(mvc.pattern("/api/activate")).permitAll()
                    .requestMatchers(mvc.pattern("/api/account/reset-password/init")).permitAll()
                    .requestMatchers(mvc.pattern("/api/account/reset-password/finish")).permitAll()
                    .requestMatchers(mvc.pattern(HttpMethod.GET, "/api/tours/**")).permitAll()
                    .requestMatchers(mvc.pattern(HttpMethod.GET, "/api/tour-departures/**")).permitAll()
                    .requestMatchers(mvc.pattern(HttpMethod.GET, "/api/tour-images/**")).permitAll()
                    .requestMatchers(mvc.pattern(HttpMethod.GET, "/api/tour-itinerary-days/**")).permitAll()
                    .requestMatchers(mvc.pattern(HttpMethod.GET, "/api/tour-reviews/**")).permitAll()
                    .requestMatchers(mvc.pattern(HttpMethod.GET, "/api/articles/**")).permitAll()
                    .requestMatchers(mvc.pattern("/api/**")).permitAll()
                    .requestMatchers(mvc.pattern("/v3/api-docs/**")).permitAll()
                    .requestMatchers(mvc.pattern("/management/health")).permitAll()
                    .requestMatchers(mvc.pattern("/management/health/**")).permitAll()
                    .requestMatchers(mvc.pattern("/management/info")).permitAll()
                    .requestMatchers(mvc.pattern("/management/prometheus")).permitAll()
                    .requestMatchers(mvc.pattern("/management/**")).hasAuthority(AuthoritiesConstants.ADMIN)
                    .requestMatchers(mvc.pattern("/oauth2/**")).permitAll()
                    .requestMatchers(mvc.pattern("/login/oauth2/**")).permitAll()
            )
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
            .exceptionHandling(exceptions ->
                exceptions
                    .authenticationEntryPoint(new BearerTokenAuthenticationEntryPoint())
                    .accessDeniedHandler(new BearerTokenAccessDeniedHandler())
            )
            .oauth2ResourceServer(oauth2 -> oauth2.jwt(withDefaults()));

        // Only enable OAuth2 login when client registrations are configured.
        if (clientRegistrationRepositoryProvider.getIfAvailable() != null) {
            OAuth2UserService oauth2UserService = oauth2UserServiceProvider.getIfAvailable();
            OAuth2AuthenticationSuccessHandler successHandler = oauth2SuccessHandlerProvider.getIfAvailable();
            if (oauth2UserService != null && successHandler != null) {
                http.oauth2Login(oauth2 -> oauth2.userInfoEndpoint(u -> u.userService(oauth2UserService)).successHandler(successHandler));
            } else {
                http.oauth2Login(withDefaults());
            }
        }
        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = jHipsterProperties.getCors();
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    MvcRequestMatcher.Builder mvc(HandlerMappingIntrospector introspector) {
        return new MvcRequestMatcher.Builder(introspector);
    }
}
