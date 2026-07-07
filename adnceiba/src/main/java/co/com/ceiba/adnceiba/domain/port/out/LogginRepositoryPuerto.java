package co.com.ceiba.adnceiba.domain.port.out;

public interface LogginRepositoryPuerto {

    void info(String mensaje);
    void info(String mensaje, Object object);
    void warn(String mensaje);
    void error(String mensaje);
    void error(String mensaje, Throwable throwable);
}
