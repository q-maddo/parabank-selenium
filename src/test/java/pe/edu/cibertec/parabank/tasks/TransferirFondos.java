package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.questions.ElSaldo;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.*;

public class TransferirFondos implements Task {

    private final String monto;

    public TransferirFondos(String monto) {
        this.monto = monto;
    }

    public static TransferirFondos porElMonto(String monto) {
        return instrumented(TransferirFondos.class, monto);
    }

    @Override
    @Step("{0} transfiere #monto dólares a la nueva cuenta")
    public <T extends Actor> void performAs(T actor) {
        String origen = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String destino = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(Click.on(ENLACE_RESUMEN));
        actor.remember(ClavesMemoria.SALDO_INICIAL, ElSaldo.deLaCuenta(destino).answeredBy(actor));

        actor.attemptsTo(
                Click.on(ENLACE_TRANSFERIR),
                WaitUntil.the(OPCION_DESTINO.of(destino), isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                Enter.theValue(monto).into(MONTO),
                SelectFromOptions.byVisibleText(origen).from(ORIGEN),
                SelectFromOptions.byVisibleText(destino).from(DESTINO),
                Click.on(BOTON_TRANSFERIR)
        );
    }
}