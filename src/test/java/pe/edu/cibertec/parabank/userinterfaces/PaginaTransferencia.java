package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaTransferencia {

    public static final Target ENLACE_TRANSFERIR = Target.the("enlace Transfer Funds")
            .locatedBy("//a[normalize-space()='Transfer Funds']");
    public static final Target MONTO = Target.the("campo monto")
            .locatedBy("//input[@id='amount']");
    public static final Target ORIGEN = Target.the("lista cuenta de origen")
            .locatedBy("//select[@id='fromAccountId']");
    public static final Target DESTINO = Target.the("lista cuenta de destino")
            .locatedBy("//select[@id='toAccountId']");
    public static final Target OPCION_DESTINO = Target.the("opción de cuenta destino {0}")
            .locatedBy("//select[@id='toAccountId']/option[normalize-space()='{0}']");
    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer")
            .locatedBy("//input[@value='Transfer']");
    public static final Target DETALLE = Target.the("detalle de la transferencia")
            .locatedBy("//div[@id='showResult']/p[1]");

    public static final Target ENLACE_RESUMEN = Target.the("enlace Accounts Overview")
            .locatedBy("//a[normalize-space()='Accounts Overview']");
    public static final Target SALDO_DE_CUENTA = Target.the("saldo de la cuenta {0}")
            .locatedBy("//table[@id='accountTable']//a[normalize-space()='{0}']/parent::td/following-sibling::td[1]");

    private PaginaTransferencia() {
    }
}