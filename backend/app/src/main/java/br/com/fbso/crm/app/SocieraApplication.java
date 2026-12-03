package br.com.fbso.crm.app;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;

/**
 * Entrypoint da Sociera — monólito modular (Quarkus).
 */
@QuarkusMain
public class SocieraApplication {

    public static void main(String[] args) {
        Quarkus.run(args);
    }
}
