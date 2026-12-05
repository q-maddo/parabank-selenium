package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.DETALLE;

public class ElDetalleDeTransferencia {

    public static Question<String> mostrado() {
        return Question.about("el detalle de la transferencia")
                .answeredBy(actor -> DETALLE.resolveFor(actor).waitUntilVisible().getText());
    }

    private ElDetalleDeTransferencia() {
    }
}