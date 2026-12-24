package tesis.three_t.tree_testing.users.data.entities;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {
  @Id
  @JdbcTypeCode(SqlTypes.CHAR)
  @Column(length = 36)
  private UUID id;

  @Column(name = "first_name", nullable = false)
  private String firstName;

  @Column(name = "last_name")
  private String lastName;

  @Column(name = "email", nullable = false)
  private String email;

  @Column(name = "active", nullable = false)
  private boolean active;

  @Column(name = "role", nullable = false)
  private String role;

  @Column(name = "google_subject")
  private String googleSubject;

  @Column(name = "last_login")
  private LocalDateTime lastLogin;

  @JdbcTypeCode(SqlTypes.CHAR)
  @Column(name = "created_by", updatable = false, nullable = false, length = 36)
  private UUID createdBy;

  @Column(name = "created_on", updatable = false, nullable = false)
  private LocalDateTime createdOn;

  @JdbcTypeCode(SqlTypes.CHAR)
  @Column(name = "updated_by", nullable = false, length = 36)
  private UUID updatedBy;

  @Column(name = "updated_on", nullable = false)
  private LocalDateTime updatedOn;
}
