package br.com.esc.backend;

import br.com.esc.backend.config.LegacyTlsCompatibility;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootEscBackAplicacaoApplication {

    public static void main(String[] args) {
        LegacyTlsCompatibility.configureForActiveProfiles(args);
        SpringApplication.run(SpringbootEscBackAplicacaoApplication.class, args);
    }

}
