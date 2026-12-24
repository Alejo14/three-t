package tesis.three_t.tree_testing.users.application.commands.authenticate;

import java.io.IOException;

import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import tesis.three_t.tree_testing.users.application.interfaces.IUserRepository;
import tesis.three_t.tree_testing.users.domain.User;
import tesis.three_t.tree_testing.users.domain.UserId;

@Component
public class AuthenticateCommandHandler implements AuthenticationSuccessHandler {
  private final IUserRepository userRepository;

  public AuthenticateCommandHandler(IUserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public void onAuthenticationSuccess(
      HttpServletRequest request,
      HttpServletResponse response,
      Authentication authentication)
      throws IOException, ServletException {
    OAuth2User oauth2User = (OAuth2User) authentication.getPrincipal();

    User user = User.create(
        null,
        oauth2User.getAttribute("email"),
        oauth2User.getAttribute("given_name"),
        oauth2User.getAttribute("family_name"),
        true,
        null,
        oauth2User.getAttribute("sub"));

    UserId userId = userRepository.logInOrRegister(user);

    request.getSession().setAttribute("SESSION_USER_ID", userId.value());
    response.sendRedirect("/api/swagger-ui/index.html");
  }
}
