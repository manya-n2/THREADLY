package online.threadly.user_authentication.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean //makes the object of the class automatically
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        return httpSecurity.build();
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(
                        auth ->
                                auth.requestMatchers("/health")
                                        .permitAll()
                                        .requestMatchers("/api/v1/users/**")
                                        .authenticated()
                                        .anyRequest()
                                        .denyAll()
                );
        return http.build();
    }

}//we overrode the default security given by sb, we can add or remove any level of security
