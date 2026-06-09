package co.com.ceiba.adnceiba.domain.exception;

public class ApplicationException extends RuntimeException {

    public ApplicationException(String mensaje) {
        super(mensaje);
    }
}