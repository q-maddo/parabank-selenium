package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import java.math.BigDecimal;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencia.SALDO_DE_CUENTA;

public class ElSaldo {

    public static Question<BigDecimal> deLaCuenta(String cuenta) {
        return Question.about("el saldo de la cuenta " + cuenta)
                .answeredBy(actor -> aNumero(
                        SALDO_DE_CUENTA.of(cuenta).resolveFor(actor).waitUntilVisible().getText()));
    }

    public static BigDecimal aNumero(String texto) {
        return new BigDecimal(texto.replace("$", "").replace(",", "").trim());
    }

    private ElSaldo() {
    }
}