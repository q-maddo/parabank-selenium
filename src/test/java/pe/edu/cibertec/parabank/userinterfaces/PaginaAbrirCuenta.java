package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaAbrirCuenta {

    public static final Target ENLACE_ABRIR_CUENTA = Target.the("enlace Open New Account")
            .locatedBy("//a[normalize-space()='Open New Account']");
    public static final Target TIPO_CUENTA = Target.the("lista tipo de cuenta")
            .locatedBy("//select[@id='type']");
    public static final Target CUENTA_ORIGEN = Target.the("lista cuenta de origen")
            .locatedBy("//select[@id='fromAccountId']");
    public static final Target OPCIONES_CUENTA_ORIGEN = Target.the("opciones de cuenta de origen")
            .locatedBy("//select[@id='fromAccountId']/option");
    public static final Target BOTON_ABRIR_CUENTA = Target.the("botón Open New Account")
            .locatedBy("//input[@value='Open New Account']");
    public static final Target NUMERO_NUEVA_CUENTA = Target.the("número de la nueva cuenta")
            .locatedBy("//a[@id='newAccountId']");
    public static final Target MENSAJE_OPERACION = Target.the("título del resultado")
            .locatedBy("//div[@id='openAccountResult' or @id='showResult']/h1[@class='title']");

    private PaginaAbrirCuenta() {
    }
}