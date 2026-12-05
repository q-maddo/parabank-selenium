package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaAbrirCuenta.*;

public class AbrirCuenta implements Task {

    private final String tipo;

    public AbrirCuenta(String tipo) {
        this.tipo = tipo;
    }

    public static AbrirCuenta deTipo(String tipo) {
        return instrumented(AbrirCuenta.class, tipo);
    }

    @Override
    @Step("{0} abre una cuenta de tipo #tipo")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ENLACE_ABRIR_CUENTA),
                WaitUntil.the(OPCIONES_CUENTA_ORIGEN, isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byVisibleText(tipo).from(TIPO_CUENTA)
        );

        actor.remember(ClavesMemoria.CUENTA_PRINCIPAL,
                CUENTA_ORIGEN.resolveFor(actor).getSelectedVisibleTextValue().trim());

        actor.attemptsTo(
                Click.on(BOTON_ABRIR_CUENTA),
                WaitUntil.the(NUMERO_NUEVA_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );

        actor.remember(ClavesMemoria.NUEVA_CUENTA,
                NUMERO_NUEVA_CUENTA.resolveFor(actor).getText().trim());
    }
}