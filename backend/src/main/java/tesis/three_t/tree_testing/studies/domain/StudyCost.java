package tesis.three_t.tree_testing.studies.domain;

import java.math.BigDecimal;

import tesis.three_t.tree_testing.core.DomainException;
import tesis.three_t.tree_testing.core.ValueObject;

public record StudyCost(StudyCostCurrency currency, BigDecimal amount) implements ValueObject {
  private static final BigDecimal MIN_AMOUNT = BigDecimal.ZERO;
  private static final BigDecimal MAX_AMOUNT = new BigDecimal("50000.00");

  public static StudyCost from(StudyCostCurrency currency, BigDecimal amount) {
    if (amount == null) {
      throw DomainException.invalidValue(
        "El monto del costo del estudio no puede ser nulo");
    }
    if (amount.scale() > 2) {
      throw DomainException.invalidValue(
          "El monto del costo del estudio tiene demasiadas cifras decimales");
    }
    if (amount.compareTo(MIN_AMOUNT) < 0) {
      throw DomainException.invalidValue(
        "El monto del costo del estudio es demasiado pequeño");
    }
    if (amount.compareTo(MAX_AMOUNT) > 0) {
      throw DomainException.invalidValue(
        "El monto del costo del estudio es demasiado grande");
    }
    return new StudyCost(currency, amount);
  }
}
