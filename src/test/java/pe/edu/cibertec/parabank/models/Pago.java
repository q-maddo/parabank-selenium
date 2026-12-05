package pe.edu.cibertec.parabank.models;

public record Pago(String beneficiario, String direccion, String ciudad, String estado,
                   String codigoPostal, String telefono, String cuenta,
                   String verificacion, String monto) {
}