package org.kireibpm.studio.application.maven;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class BonitaMavenConfigurationManagerTest {

    @Test
    void shouldUsePublicBonitaEngineArtifactToTestMavenCentral() {
        assertThat(BonitaMavenConfigurationManager.MAVEN_CENTRAL_TEST_GAV.toString())
                .isEqualTo("org.bonitasoft.engine:bonita-engine:pom:7.12.1");
    }
}