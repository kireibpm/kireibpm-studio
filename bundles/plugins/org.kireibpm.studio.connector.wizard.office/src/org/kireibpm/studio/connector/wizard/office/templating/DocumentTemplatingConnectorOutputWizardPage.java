/**
 * Copyright (C) 2020 BonitaSoft S.A.
 * BonitaSoft, 32 rue Gustave Eiffel - 38000 Grenoble
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 2.0 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package org.kireibpm.studio.connector.wizard.office.templating;

import org.kireibpm.studio.common.repository.provider.ExtendedConnectorDefinition;
import org.kireibpm.studio.connector.model.definition.wizard.PageComponentSwitch;
import org.kireibpm.studio.connector.wizard.office.AbstractOfficeConnectorOutputWizardPage;
import org.kireibpm.studio.connector.wizard.office.i18n.Messages;

public class DocumentTemplatingConnectorOutputWizardPage extends AbstractOfficeConnectorOutputWizardPage {

    private static final String OUTPUT_FILE_NAME_INPUT = "outputFileName";

    public DocumentTemplatingConnectorOutputWizardPage() {
        setTitle(Messages.outputConfigurationTitle);
        setDescription(Messages.outputConfigurationDesc);
    }

    /*
     * (non-Javadoc)
    * @see org.kireibpm.studio.connector.wizard.office.AbstractOfficeConnectorOutputWizardPage#doSwitch(org.bonitasoft.bpm.connector.model.definition.
     * ConnectorDefinition, org.kireibpm.studio.connector.model.definition.wizard.PageComponentSwitch)
     */
    @Override
    protected void doSwitch(ExtendedConnectorDefinition connectorDefinition, PageComponentSwitch componentSwitch) {
        componentSwitch.doSwitch(findWidgetWithInput(connectorDefinition.getConnectorDefinition(), OUTPUT_FILE_NAME_INPUT));
    }

    /*
     * (non-Javadoc)
    * @see org.kireibpm.studio.connector.wizard.office.AbstractOfficeConnectorOutputWizardPage#getExampleOutputFilenameText()
     */
    @Override
    protected String getExampleOutputFilenameText() {
        return Messages.docOutputFileNameExample;
    }

}
