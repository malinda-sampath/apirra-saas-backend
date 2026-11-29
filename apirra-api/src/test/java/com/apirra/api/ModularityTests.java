package com.apirra.api;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

public class ModularityTests {

    @Test
    void verifiesModularStructure() {
        ApplicationModules.of(ApirraApiApplication.class).verify();
    }
}
