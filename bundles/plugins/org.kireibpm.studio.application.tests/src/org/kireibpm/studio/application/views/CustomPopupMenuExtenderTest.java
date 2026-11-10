/**
 * Copyright (C) 2026 Bonitasoft S.A.
 * Bonitasoft, 32 rue Gustave Eiffel - 38000 Grenoble
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 2.0 of the License, or
 * (at your option) any later version.
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <http://www.gnu.org/licenses/>.
 */
package org.kireibpm.studio.application.views;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CustomPopupMenuExtenderTest {

    @Test
    void allows_bonita_and_kireibpm_studio_contributions_only() {
        assertThat(CustomPopupMenuExtender.isStudioContributionId("org.bonitasoft.studio.legacy"))
                .isTrue();
        assertThat(CustomPopupMenuExtender.isStudioContributionId("org.kireibpm.studio.businessobject.openH2Console"))
                .isTrue();
        assertThat(CustomPopupMenuExtender.isStudioContributionId("org.kireibpm.studio.businessobject.explore.command"))
                .isTrue();
        assertThat(CustomPopupMenuExtender.isStudioContributionId("org.eclipse.ui.command"))
                .isFalse();
    }
}