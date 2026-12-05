@pagos
Feature: Pago de servicios
  Como cliente de ParaBank
  Quiero pagar servicios en línea
  Para cumplir con mis pagos sin ir al banco

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @smoke @regresion
  Scenario Outline: Pago exitoso a <beneficiario>
    When paga un servicio con los siguientes datos
      | beneficiario | <beneficiario>   |
      | direccion    | Av. Arequipa 123 |
      | ciudad       | Lima             |
      | estado       | Lima             |
      | codigoPostal | 15001            |
      | telefono     | 987654321        |
      | cuenta       | 12345            |
      | verificacion | 12345            |
      | monto        | <monto>          |
    Then ve el título del pago "Bill Payment Complete"
    And ve la confirmación del pago a "<beneficiario>" por "<monto>"

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones @regresion
  Scenario: No permite pagar cuando las cuentas no coinciden
    When paga un servicio con los siguientes datos
      | beneficiario | Sedapal          |
      | direccion    | Av. Arequipa 123 |
      | ciudad       | Lima             |
      | estado       | Lima             |
      | codigoPostal | 15001            |
      | telefono     | 987654321        |
      | cuenta       | 12345            |
      | verificacion | 54321            |
      | monto        | 45               |
    Then ve el error del pago "The account numbers do not match."