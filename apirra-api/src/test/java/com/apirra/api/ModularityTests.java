package com.apirra.api.identity;

import com.apirra.api.ApirraApiApplication;
import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

public class ModularityTests {

    @Test
    void verifiesModularStructure() {
        ApplicationModules.of(ApirraApiApplication.class).verify();
    }
}
