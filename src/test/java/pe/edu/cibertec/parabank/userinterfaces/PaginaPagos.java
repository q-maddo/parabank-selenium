package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaPagos {

    public static final Target ENLACE_PAGOS = Target.the("enlace Bill Pay")
            .locatedBy("//a[normalize-space()='Bill Pay']");
    public static final Target BENEFICIARIO = Target.the("campo beneficiario")
            .locatedBy("//input[@name='payee.name']");
    public static final Target DIRECCION = Target.the("campo dirección")
            .locatedBy("//input[@name='payee.address.street']");
    public static final Target CIUDAD = Target.the("campo ciudad")
            .locatedBy("//input[@name='payee.address.city']");
    public static final Target ESTADO = Target.the("campo estado")
            .locatedBy("//input[@name='payee.address.state']");
    public static final Target CODIGO_POSTAL = Target.the("campo código postal")
            .locatedBy("//input[@name='payee.address.zipCode']");
    public static final Target TELEFONO = Target.the("campo teléfono")
            .locatedBy("//input[@name='payee.phoneNumber']");
    public static final Target CUENTA = Target.the("campo número de cuenta")
            .locatedBy("//input[@name='payee.accountNumber']");
    public static final Target VERIFICACION = Target.the("campo verificar cuenta")
            .locatedBy("//input[@name='verifyAccount']");
    public static final Target MONTO = Target.the("campo monto")
            .locatedBy("//input[@name='amount']");
    public static final Target ORIGEN = Target.the("lista cuenta de origen")
            .locatedBy("//select[@name='fromAccountId']");
    public static final Target OPCIONES_ORIGEN = Target.the("opciones de cuenta de origen")
            .locatedBy("//select[@name='fromAccountId']/option");
    public static final Target BOTON_PAGAR = Target.the("botón Send Payment")
            .locatedBy("//input[@value='Send Payment']");

    public static final Target TITULO_PAGO = Target.the("título del pago")
            .locatedBy("//div[@id='billpayResult']/h1");
    public static final Target CONFIRMACION_PAGO = Target.the("confirmación del pago")
            .locatedBy("//div[@id='billpayResult']/p[1]");
    public static final Target ERROR_CUENTAS = Target.the("error de cuentas distintas")
            .locatedBy("//span[@id='validationModel-verifyAccount-mismatch']");

    private PaginaPagos() {
    }
}