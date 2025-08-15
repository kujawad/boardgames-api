package org.kiedygramy.backend.config;

import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityConfig {

    /*@Bean
    public SecurityFilterChain filterChain(final HttpSecurity http) throws Exception {
        http.cors(c -> {
            CorsConfigurationSource source = s -> {
                CorsConfiguration cc = new CorsConfiguration();
                cc.setAllowCredentials(true);
                cc.setAllowedOrigins(List.of("http://127.0.0.1:4200"));
                cc.setAllowedHeaders(List.of("*"));
                cc.setAllowedMethods(List.of("*"));
                return cc;
            };

            c.configurationSource(source);
        });
        return http.oauth2ResourceServer(j -> j.jwt()
                                               .jwkSetUri("http://localhost:8080/oauth2/jwks"))
                   .authorizeRequests()
                   .antMatchers("/actuator/health")
                   .permitAll()
                   .anyRequest()
                   .authenticated()
                   .and()
                   .build();
    }*/

}