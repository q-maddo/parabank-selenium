package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.Transpose;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Pago;
import pe.edu.cibertec.parabank.questions.ElResultadoDelPago;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PagosStepDefinitions {

    @When("paga un servicio con los siguientes datos")
    public void pagaUnServicio(@Transpose Pago pago) {
        theActorInTheSpotlight().attemptsTo(PagarServicio.conLosDatos(pago));
    }

    @Then("ve el título del pago {string}")
    public void veElTituloDelPago(String titulo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElResultadoDelPago.titulo()).isEqualTo(titulo));
    }

    @Then("ve la confirmación del pago a {string} por {string}")
    public void veLaConfirmacion(String beneficiario, String monto) {
        Actor actor = theActorInTheSpotlight();
        String cuenta = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String montoConDecimales = new BigDecimal(monto).setScale(2).toPlainString();

        actor.attemptsTo(
                Ensure.that(ElResultadoDelPago.confirmacion()).isEqualTo(
                        "Bill Payment to " + beneficiario + " in the amount of $" + montoConDecimales
                                + " from account " + cuenta + " was successful."));
    }

    @Then("ve el error del pago {string}")
    public void veElErrorDelPago(String error) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElResultadoDelPago.error()).isEqualTo(error));
    }
}