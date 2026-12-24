package tesis.three_t.tree_testing.studies.domain;

import java.util.Arrays;

import tesis.three_t.tree_testing.core.DomainException;

public enum StudyCostCurrency {
  PEN("S/."),
  USD("$"),
  UNKNOWN("");

  private final String symbol;

  private StudyCostCurrency(String symbol) {
    this.symbol = symbol;
  }

  public String getSymbol() {
    return symbol;
  }

  public static StudyCostCurrency from(String code) {
    if (code == null || code.isBlank()) {
      throw DomainException.invalidValue(
          "La divisa del costo del estudio no puede ser nula o vacía");
    }
    String normalizedCode = code.trim().toUpperCase();
    StudyCostCurrency costCurrency = Arrays.stream(StudyCostCurrency.values())
        .filter(currency -> currency.name().equals(normalizedCode))
        .findFirst()
        .orElseThrow(() -> DomainException.invalidValue(
            "La divisa del costo del estudio no es válida"));
    if (costCurrency == UNKNOWN) {
      throw DomainException.invalidValue(
          "La divisa del costo del estudio no puede ser 'UNKNOWN'");
    }
    return costCurrency;
  }

  public static StudyCostCurrency rehydrate(String code) {
    if (code == null || code.isBlank()) {
      throw DomainException.invalidValue(
          "La divisa del costo del estudio no puede ser nula o vacía");
    }
    String normalizedCode = code.trim().toUpperCase();
    return Arrays.stream(StudyCostCurrency.values())
        .filter(currency -> currency.name().equals(normalizedCode))
        .findFirst()
        .orElse(StudyCostCurrency.UNKNOWN);
  }
}
