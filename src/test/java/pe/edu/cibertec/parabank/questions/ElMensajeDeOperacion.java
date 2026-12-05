package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaAbrirCuenta.MENSAJE_OPERACION;

public class ElMensajeDeOperacion {

    public static Question<String> mostrado() {
        return Question.about("el mensaje de la operación")
                .answeredBy(actor -> MENSAJE_OPERACION.resolveFor(actor).waitUntilVisible().getText());
    }

    private ElMensajeDeOperacion() {
    }
}