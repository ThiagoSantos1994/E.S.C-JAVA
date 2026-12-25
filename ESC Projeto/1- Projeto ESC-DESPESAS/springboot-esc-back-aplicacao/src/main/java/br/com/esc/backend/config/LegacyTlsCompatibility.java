package br.com.esc.backend.config;

import java.security.Security;
import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Compatibilidade temporaria com servidores SQL legados que negociam TLS 1.0.
 * Deve ser chamada antes da inicializacao do Spring e nao habilita TLS legado em prod.
 */
public final class LegacyTlsCompatibility {

    private LegacyTlsCompatibility() {
    }

    public static void configureForActiveProfiles(String[] args) {
        if (isLocalOrDevProfile(args)) {
            enableLegacyTlsFallback();
        }
    }

    private static boolean isLocalOrDevProfile(String[] args) {
        String profiles = System.getenv("SPRING_PROFILES_ACTIVE");
        if (profiles == null || profiles.isBlank()) {
            profiles = System.getProperty("spring.profiles.active", "");
        }
        for (int i = 0; i < args.length; i++) {
            if (args[i].startsWith("--spring.profiles.active=")) {
                profiles = args[i].substring("--spring.profiles.active=".length());
            } else if ("--spring.profiles.active".equals(args[i]) && i + 1 < args.length) {
                profiles = args[i + 1];
            }
        }

        boolean productionProfile = Arrays.stream(profiles.split(","))
                .map(String::trim)
                .anyMatch("prod"::equalsIgnoreCase);
        boolean developmentProfile = Arrays.stream(profiles.split(","))
                .map(String::trim)
                .anyMatch("dev"::equalsIgnoreCase);
        return !productionProfile && (profiles.isBlank() || developmentProfile);
    }

    private static void enableLegacyTlsFallback() {
        String disabledAlgorithms = Security.getProperty("jdk.tls.disabledAlgorithms");
        if (disabledAlgorithms != null) {
            String compatibleAlgorithms = Arrays.stream(disabledAlgorithms.split(","))
                    .map(String::trim)
                    .filter(algorithm -> !"TLSv1".equalsIgnoreCase(algorithm))
                    .collect(Collectors.joining(", "));
            Security.setProperty("jdk.tls.disabledAlgorithms", compatibleAlgorithms);
        }
        System.setProperty("jdk.tls.client.protocols", "TLSv1.2,TLSv1");
        System.err.println("AVISO: Fallback TLS 1.0 habilitado para profiles locais/dev; "
                + "profile prod permanece sem essa excecao.");
    }
}
