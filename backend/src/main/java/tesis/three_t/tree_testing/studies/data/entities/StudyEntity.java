package tesis.three_t.tree_testing.studies.data.entities;

import java.math.BigDecimal;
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
@Table(name = "studies")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudyEntity {
  @Id
  @JdbcTypeCode(SqlTypes.CHAR)
  @Column(length = 36)
  private UUID id;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "justification")
  private String justification;

  @Column(name = "scope")
  private String scope;

  // @Column(name = "user_profile_description")
  // private String userProfile;

  // @Column(name = "issue_management")
  // private String issueManagement;

  // @Column(name = "status", nullable = false)
  // private String status;

  // @Column(name = "limitations")
  // private String limitations;

  @Column(name = "estimated_duration_days")
  private int duration;

  @Column(name = "estimated_cost_currency", nullable = false)
  private String costCurrency;

  @Column(name = "estimated_cost_amount", nullable = false, precision = 7, scale = 2)
  private BigDecimal estimatedCost;

  // @Column(name = "created_by")
  // private UUID createdBy;

  // @Column(name = "created_on", updatable = false, nullable = false)
  // private LocalDateTime createdOn = LocalDateTime.now();

  // @Column(name = "modified_by")
  // private UUID modifiedBy;

  // @Column(name = "modified_on")
  // private LocalDateTime modifiedOn = LocalDateTime.now();
}
