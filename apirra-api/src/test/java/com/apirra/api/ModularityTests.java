package com.apirra.api;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class ModularityTests {

    private static final ApplicationModules modules =
            ApplicationModules.of(ApirraApiApplication.class);

    @Test
    void verifiesModularStructure() {
        modules.verify();
    }

    @Test
    void detectsIdentityModule() {
        assertThat(modules.getModuleByName("identity")).isPresent();
    }

    @Test
    void writesDocumentation() {
        new Documenter(modules).writeDocumentation();
    }
}
