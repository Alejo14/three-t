package tesis.three_t.tree_testing.users.integration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import tesis.three_t.tree_testing.users.application.commands.authenticate.AuthenticateCommandHandler;

@Configuration
public class SecurityConfig {
  private final AuthenticateCommandHandler authenticateCommandHandler;

  public SecurityConfig(AuthenticateCommandHandler authenticateCommandHandler) {
    this.authenticateCommandHandler = authenticateCommandHandler;
  }

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http.authorizeHttpRequests(
        requests -> requests
            .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
            .anyRequest().authenticated())
        .oauth2Login(oauth2 -> oauth2.successHandler(authenticateCommandHandler));
    return http.build();
  }
}
