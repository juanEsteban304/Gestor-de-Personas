package co.com.ceiba.adnceiba.infrastructure.adapter.out.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import co.com.ceiba.adnceiba.domain.port.out.LogginRepositoryPuerto;

public class ConsoleLoggingAdapter implements LogginRepositoryPuerto {

    private static final Logger LOGGER = LoggerFactory.getLogger(ConsoleLoggingAdapter.class);

    @Override
    public void info(String mensaje){
        //System.out.println(mensaje);
        LOGGER.info(mensaje);
    }

    @Override
    public void info(String mensaje, String object){
        //System.out.println(mensaje + object);
        LOGGER.info("{}: {}", mensaje, object);
    }

     @Override
    public void info(String mensaje, Long object){
        LOGGER.info("{}: {}", mensaje, object);
    }

    @Override
    public void warn(String mensaje){
        LOGGER.warn(mensaje);
    }

    @Override
    public void error(String mensaje){
        LOGGER.error(mensaje);
    }

    @Override
    public void error(String mensaje, Throwable throwable){
        LOGGER.error(mensaje, throwable);
    }
}
