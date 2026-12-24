package tesis.three_t.tree_testing.users.domain;

import java.util.UUID;

import tesis.three_t.tree_testing.core.AggregateRoot;
import tesis.three_t.tree_testing.core.DomainException;

public class User extends AggregateRoot<UserId> {
  private final UserEmail email;
  private UserGoogleSubject subject;
  private UserName name;
  private boolean active;
  private UserRole role;

  private User(
      UserId id,
      UserEmail email,
      UserName name,
      boolean active,
      UserRole role,
      UserGoogleSubject subject) {
    super(id);
    this.email = email;
    this.name = name;
    this.active = active;
    this.role = role;
    this.subject = subject;
  }

  public UserEmail getEmail() {
    return email;
  }

  public UserName getName() {
    return name;
  }

  public boolean isActive() {
    return active;
  }

  public UserRole getRole() {
    return role;
  }

  public UserGoogleSubject getGoogleSubject() {
    return subject;
  }

  public void updateFirstName(String firstName) {
    this.name = UserName.from(firstName, this.name.lastName());
  }

  public void updateLastName(String lastName) {
    this.name = UserName.from(this.name.firstName(), lastName);
  }

  public void updateName(String firstName, String lastName) {
    this.name = UserName.from(firstName, lastName);
  }

  public void updateRole(String role) {
    this.role = UserRole.from(role);
  }

  public void activate() {
    active = true;
  }

  public void deactivate() {
    active = false;
  }

  public static User create(
      String id,
      String email,
      String firstName,
      String lastName,
      boolean active,
      String roleName,
      String subject) {
    UserId userId = id == null ? UserId.generate() : UserId.from(id);
    UserRole userRole = roleName == null ? UserRole.DESIGNER : UserRole.from(roleName);

    return new User(
        userId,
        UserEmail.from(email),
        UserName.from(firstName, lastName),
        active,
        userRole,
        UserGoogleSubject.from(subject));
  }

  public static User rehydrate(
      UUID id,
      String email,
      String firstName,
      String lastName,
      boolean active,
      String roleName,
      String subject) {
    return new User(
        new UserId(id),
        new UserEmail(email),
        new UserName(firstName, lastName),
        active,
        UserRole.rehydrate(roleName),
        new UserGoogleSubject(subject));
  }

  public void linkToGoogleSubject(String googleSubject) {
    if (this.subject != null || this.subject.value().equals(googleSubject)) {
      throw DomainException.businessRuleViolation(
          "El usuario ya está enlazado a otro 'sub' de Google");
    }
    this.subject = UserGoogleSubject.from(googleSubject);
  }
}
