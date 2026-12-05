package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.*;

public class ElResultadoDelPago {

    public static Question<String> titulo() {
        return textoDe("el título del pago", TITULO_PAGO);
    }

    public static Question<String> confirmacion() {
        return textoDe("la confirmación del pago", CONFIRMACION_PAGO);
    }

    public static Question<String> error() {
        return textoDe("el error del pago", ERROR_CUENTAS);
    }

    private static Question<String> textoDe(String descripcion, Target elemento) {
        return Question.about(descripcion)
                .answeredBy(actor -> elemento.resolveFor(actor).waitUntilVisible().getText());
    }

    private ElResultadoDelPago() {
    }
}