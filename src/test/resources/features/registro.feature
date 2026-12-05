@registro
Feature: Registro de clientes en ParaBank
  Como visitante de ParaBank
  Quiero registrarme como cliente
  Para acceder a la banca en línea

  Background:
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse

  @smoke @regresion
  Scenario: Registro exitoso con un usuario generado
    When completa el formulario de registro con los siguientes datos
      | nombre       | Ana              |
      | apellido     | Torres           |
      | direccion    | Av. Arequipa 123 |
      | ciudad       | Lima             |
      | estado       | Lima             |
      | codigoPostal | 15001            |
      | telefono     | 987654321        |
      | ssn          | 123456789        |
      | usuario      | aleatorio        |
      | clave        | Cibertec123      |
      | confirmacion | Cibertec123      |
    Then ve el titulo de bienvenida con su usuario
    And ve el mensaje de registro "Your account was created successfully. You are now logged in."

  @validaciones @regresion
  Scenario Outline: No permite registrarse cuando <caso>
    When completa el formulario de registro con los siguientes datos
      | nombre       | <nombre>         |
      | apellido     | Torres           |
      | direccion    | Av. Arequipa 123 |
      | ciudad       | Lima             |
      | estado       | Lima             |
      | codigoPostal | 15001            |
      | telefono     | 987654321        |
      | ssn          | <ssn>            |
      | usuario      | aleatorio        |
      | clave        | Cibertec123      |
      | confirmacion | <confirmacion>   |
    Then ve el error de registro "<error>"

    Examples:
      | caso                                  | nombre | ssn       | confirmacion | error                               |
      | el nombre está vacío                  |        | 123456789 | Cibertec123  | First name is required.             |
      | el número de seguro social está vacío | Ana    |           | Cibertec123  | Social Security Number is required. |
      | la confirmación de clave es distinta  | Ana    | 123456789 | Distinta123  | Passwords did not match.            |