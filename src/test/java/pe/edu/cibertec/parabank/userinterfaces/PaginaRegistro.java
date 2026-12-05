package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaRegistro {

    public static final Target NOMBRE = Target.the("campo nombre")
            .locatedBy("//input[@id='customer.firstName']");
    public static final Target APELLIDO = Target.the("campo apellido")
            .locatedBy("//input[@id='customer.lastName']");
    public static final Target DIRECCION = Target.the("campo dirección")
            .locatedBy("//input[@id='customer.address.street']");
    public static final Target CIUDAD = Target.the("campo ciudad")
            .locatedBy("//input[@id='customer.address.city']");
    public static final Target ESTADO = Target.the("campo estado")
            .locatedBy("//input[@id='customer.address.state']");
    public static final Target CODIGO_POSTAL = Target.the("campo código postal")
            .locatedBy("//input[@id='customer.address.zipCode']");
    public static final Target TELEFONO = Target.the("campo teléfono")
            .locatedBy("//input[@id='customer.phoneNumber']");
    public static final Target SSN = Target.the("campo número de seguro social")
            .locatedBy("//input[@id='customer.ssn']");
    public static final Target USUARIO = Target.the("campo usuario")
            .locatedBy("//input[@id='customer.username']");
    public static final Target CLAVE = Target.the("campo contraseña")
            .locatedBy("//input[@id='customer.password']");
    public static final Target CONFIRMACION = Target.the("campo confirmación de contraseña")
            .locatedBy("//input[@id='repeatedPassword']");
    public static final Target BOTON_REGISTRAR = Target.the("botón Register")
            .locatedBy("//input[@value='Register']");

    public static final Target MENSAJE_BIENVENIDA = Target.the("mensaje de bienvenida")
            .locatedBy("//div[@id='rightPanel']/p");
    public static final Target ERRORES = Target.the("mensajes de error del formulario")
            .locatedBy("//span[@class='error']");

    private PaginaRegistro() {
    }
}