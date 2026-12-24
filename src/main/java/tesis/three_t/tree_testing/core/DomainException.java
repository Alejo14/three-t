package tesis.three_t.tree_testing.core;

public class DomainException extends RuntimeException {
  private final DomainExceptionCode code;

  public DomainException(DomainExceptionCode code, String message) {
    super(message);
    this.code = code;
  }

  public DomainExceptionCode getCode() {
    return code;
  }

  public static DomainException invalidValue(String message) {
    return new DomainException(DomainExceptionCode.INVALID_VALUE, message);
  }

  public static DomainException businessRuleViolation(String message) {
    return new DomainException(DomainExceptionCode.BUSINESS_RULE_VIOLATION, message);
  }
}
