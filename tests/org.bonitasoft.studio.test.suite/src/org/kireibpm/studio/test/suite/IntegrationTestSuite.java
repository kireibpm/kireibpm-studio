/**
 * Copyright (C) 2009 BonitaSoft S.A.
 * BonitaSoft, 31 rue Gustave Eiffel - 38000 Grenoble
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
package org.kireibpm.studio.test.suite;

import org.kireibpm.studio.tests.BonitaProjectIT;
import org.kireibpm.studio.tests.ProductVersionIT;
import org.kireibpm.studio.tests.TestFullScenario;
import org.kireibpm.studio.tests.TestPatchedBundles;
import org.kireibpm.studio.tests.TestPathSize;
import org.kireibpm.studio.tests.TestSpecificWizardIds;
import org.kireibpm.studio.tests.bar.ExportBarIT;
import org.kireibpm.studio.tests.bar.TestExportProcessBar;
import org.kireibpm.studio.tests.bug.TestBugs;
import org.kireibpm.studio.tests.businessobject.DeployBDMOperationIT;
import org.kireibpm.studio.tests.businessobject.ImportLegacyBDMIT;
import org.kireibpm.studio.tests.conditions.TestConditions;
import org.kireibpm.studio.tests.configuration.TestConfigurationSynhronizer;
import org.kireibpm.studio.tests.connectors.DatabaseDriverConfigurationIT;
import org.kireibpm.studio.tests.connectors.GroovyConnectorIT;
import org.kireibpm.studio.tests.connectors.TestConnectorOperationIT;
import org.kireibpm.studio.tests.connectors.TestWebserviceVersionForBPMNImport;
import org.kireibpm.studio.tests.data.DataRefactorIT;
import org.kireibpm.studio.tests.deploy.TestDeployCommand;
import org.kireibpm.studio.tests.designer.UIDArtifactCreationIT;
import org.kireibpm.studio.tests.document.RefactorDocumentOperationTest;
import org.kireibpm.studio.tests.document.TestDocumentRefactoring;
import org.kireibpm.studio.tests.engine.RuntimeIntegrationIT;
import org.kireibpm.studio.tests.engine.TestSubprocessEventExport;
import org.kireibpm.studio.tests.exporter.bpmn.BPMNDataExportImportTest;
import org.kireibpm.studio.tests.exporter.bpmn.BPMNImportExportTest;
import org.kireibpm.studio.tests.exporter.bpmn.BPMNSequenceFlowConditionExportImportTest;
import org.kireibpm.studio.tests.importer.api.ProcBuilderTests;
import org.kireibpm.studio.tests.importer.bos.ImportBOSArchiveIT;
import org.kireibpm.studio.tests.importer.bpmn2.TestImportBPMN2;
import org.kireibpm.studio.tests.migration.DocumentMigrationIT;
import org.kireibpm.studio.tests.organization.ImportOrganizationIT;
import org.kireibpm.studio.tests.organization.TestExportOrganization;
import org.kireibpm.studio.tests.parameter.TestParametersRefactoring;
import org.kireibpm.studio.tests.parameter.TestProcessParameters;
import org.kireibpm.studio.tests.properties.TestMessageRefactoring;
import org.kireibpm.studio.tests.repository.TestImportExportAndDeleteRepository;
import org.kireibpm.studio.tests.repository.TestImportRepository;
import org.kireibpm.studio.tests.repository.UIDesignerWorkspaceIntegrationIT;
import org.kireibpm.studio.tests.restApiExtension.BuildAndDeployRestAPIExtensionIT;
import org.kireibpm.studio.tests.restApiExtension.CreateRestAPIExtensionProjectIT;
import org.kireibpm.studio.tests.restApiExtension.ExportRestAPIExtensionProjectIT;
import org.kireibpm.studio.tests.restApiExtension.RestAPIExtensionMarkerResolutionIT;
import org.kireibpm.studio.tests.searchindex.TestRunSearchIndex;
import org.kireibpm.studio.tests.searchindex.TestSearchIndexRefactoring;
import org.kireibpm.studio.tests.subprocess.TestSubprocess;
import org.kireibpm.studio.tests.timer.TestNonInterruptingBoundaryTimerEvent;
import org.kireibpm.studio.tests.util.BonitaSuite;
import org.kireibpm.studio.tests.validation.TestTokenDispatcher;
import org.kireibpm.studio.tests.validation.TestValidationConstraints;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(BonitaSuite.class)
@Suite.SuiteClasses({
        BonitaProjectIT.class,
        TestPatchedBundles.class,
        TestSpecificWizardIds.class,
        TestBugs.class,
        ProductVersionIT.class,
        TestFullScenario.class,
        TestSubprocess.class,
        TestRunSearchIndex.class,
        TestSearchIndexRefactoring.class,
        TestConditions.class,
        TestPathSize.class,
        ImportOrganizationIT.class,
        TestExportOrganization.class,
        TestDocumentRefactoring.class,
        RefactorDocumentOperationTest.class,
        TestConfigurationSynhronizer.class,
        TestImportExportAndDeleteRepository.class,
        ProcBuilderTests.class,
        TestImportRepository.class,
        TestImportBPMN2.class,
        TestSubprocessEventExport.class,
        DatabaseDriverConfigurationIT.class,
        ImportBOSArchiveIT.class,
        TestExportProcessBar.class,
        BPMNImportExportTest.class,
        BPMNDataExportImportTest.class,
        BPMNSequenceFlowConditionExportImportTest.class,
        DataRefactorIT.class,
        TestNonInterruptingBoundaryTimerEvent.class,
        TestDeployCommand.class,
        TestValidationConstraints.class,
        TestConnectorOperationIT.class,
        TestWebserviceVersionForBPMNImport.class,
        TestTokenDispatcher.class,
        DocumentMigrationIT.class,
        GroovyConnectorIT.class,
        DeployBDMOperationIT.class,
        ImportLegacyBDMIT.class,
        TestProcessParameters.class,
        TestParametersRefactoring.class,
        ExportBarIT.class,
        UIDesignerWorkspaceIntegrationIT.class,
        TestMessageRefactoring.class,
        UIDArtifactCreationIT.class,
        CreateRestAPIExtensionProjectIT.class,
        RestAPIExtensionMarkerResolutionIT.class,
        BuildAndDeployRestAPIExtensionIT.class,
        ExportRestAPIExtensionProjectIT.class,
        RuntimeIntegrationIT.class
})
public class IntegrationTestSuite {

}
