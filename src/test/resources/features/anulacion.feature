@anulacion
Feature: Anulación de envíos

  Background:
    Given que Ana ingresó a CiberEnvíos

  Scenario: Anulación exitosa
    When registra un envío de prueba
    Then debería recibir una constancia por "S/ 33.30"
    When rastrea el envío con el código recibido
    Then el envío debería estar "Registrado"
    When anula el envío aceptando el diálogo
    Then el envío debería estar "Anulado"

  Scenario Outline: Envíos que no se pueden anular
    When rastrea el envío "<codigo>" desde el inicio
    Then el envío debería estar "<estado>"
    When intenta anular el envío
    Then debería ver el mensaje de anulación "<mensaje>"
    And el envío debería estar "<estado>"

    Examples:
      | codigo     | estado     | mensaje                                  |
      | ENV-204518 | En camino  | Solo se puede anular un envío registrado |
      | ENV-198342 | Entregado  | Solo se puede anular un envío registrado |
      | ENV-201877 | Anulado    | El envío ya está anulado                 |