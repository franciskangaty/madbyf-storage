package com.madbyf.storage;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

class AxonModulesTests {

    @Test
    void modulesVerify() {
        ApplicationModules.of(StorageApplication.class).verify();
    }
}
