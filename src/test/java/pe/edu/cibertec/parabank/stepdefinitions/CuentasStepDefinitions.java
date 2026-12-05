package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElMensajeDeRegistro;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pe.edu.cibertec.parabank.questions.ElMensajeDeOperacion;
import pe.edu.cibertec.parabank.tasks.AbrirCuenta;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

import net.serenitybdd.screenplay.actions.Click;
import pe.edu.cibertec.parabank.questions.ElDetalleDeTransferencia;
import pe.edu.cibertec.parabank.questions.ElSaldo;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import java.math.BigDecimal;

public class CuentasStepDefinitions {

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void esUnClienteRegistrado(Actor actor) {
        String usuario = DatosDePrueba.usuarioAleatorio();
        System.out.println("Usuario generado: " + usuario);

        Cliente cliente = new Cliente(
                actor.getName(), "Torres", "Av. Arequipa 123", "Lima", "Lima",
                "15001", "987654321", "123456789",
                usuario, "Cibertec123", "Cibertec123");

        actor.wasAbleTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conLosDatos(cliente)
        );

        actor.attemptsTo(
                Ensure.that(ElMensajeDeRegistro.mostrado())
                        .isEqualTo("Your account was created successfully. You are now logged in.")
        );
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuenta(String tipo) {
        theActorInTheSpotlight().attemptsTo(AbrirCuenta.deTipo(tipo));
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensajeDeOperacion.mostrado()).isEqualTo(mensaje)
        );
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiereFondos(String monto) {
        theActorInTheSpotlight().attemptsTo(TransferirFondos.porElMonto(monto));
    }

    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerLaTransferencia(String monto) {
        Actor actor = theActorInTheSpotlight();
        String origen = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String destino = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(
                Ensure.that(ElDetalleDeTransferencia.mostrado()).isEqualTo(
                        monto + " has been transferred from account #" + origen + " to account #" + destino + ".")
        );
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeberiaAumentar(String aumento) {
        Actor actor = theActorInTheSpotlight();
        String destino = actor.recall(ClavesMemoria.NUEVA_CUENTA);
        BigDecimal saldoInicial = actor.recall(ClavesMemoria.SALDO_INICIAL);

        actor.attemptsTo(Click.on(PaginaTransferencia.ENLACE_RESUMEN));
        actor.attemptsTo(
                Ensure.that(ElSaldo.deLaCuenta(destino))
                        .isEqualTo(saldoInicial.add(ElSaldo.aNumero(aumento)))
        );
    }



}