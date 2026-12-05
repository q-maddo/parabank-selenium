package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Pago;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static pe.edu.cibertec.parabank.interactions.EscribirSiHayValor.en;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.*;

public class PagarServicio implements Task {

    private final Pago pago;

    public PagarServicio(Pago pago) {
        this.pago = pago;
    }

    public static PagarServicio conLosDatos(Pago pago) {
        return instrumented(PagarServicio.class, pago);
    }

    @Override
    @Step("{0} paga un servicio: #pago")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ENLACE_PAGOS),
                WaitUntil.the(OPCIONES_ORIGEN, isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                en(BENEFICIARIO, pago.beneficiario()),
                en(DIRECCION, pago.direccion()),
                en(CIUDAD, pago.ciudad()),
                en(ESTADO, pago.estado()),
                en(CODIGO_POSTAL, pago.codigoPostal()),
                en(TELEFONO, pago.telefono()),
                en(CUENTA, pago.cuenta()),
                en(VERIFICACION, pago.verificacion()),
                en(MONTO, pago.monto())
        );

        actor.remember(ClavesMemoria.CUENTA_PRINCIPAL,
                ORIGEN.resolveFor(actor).getSelectedVisibleTextValue().trim());

        actor.attemptsTo(Click.on(BOTON_PAGAR));
    }
}