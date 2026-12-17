@login
Feature: Inicio de sesión

  Scenario: Ingreso exitoso
    Given que Ana abre CiberEnvíos
    When inicia sesión con el usuario "ana" y la contraseña "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  Scenario Outline: Validaciones del login
    Given que Ana abre CiberEnvíos
    When inicia sesión con el usuario "<usuario>" y la contraseña "<clave>"
    Then debería ver el mensaje "<mensaje>"
    And debería ver el título "Ingresa a tu cuenta"

    Examples:
      | usuario | clave       | mensaje                      |
      |         | Cibertec123 | El usuario es obligatorio    |
      | ana     |             | La contraseña es obligatoria |
      | ana     | incorrecta  | Credenciales inválidas       |