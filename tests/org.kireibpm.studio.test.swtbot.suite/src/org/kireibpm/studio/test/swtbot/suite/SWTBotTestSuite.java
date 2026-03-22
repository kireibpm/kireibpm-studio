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

package org.kireibpm.studio.test.swtbot.suite;

import org.kireibpm.studio.tests.applicationDescriptor.ApplicationDescriptorIT;
import org.kireibpm.studio.tests.applicationDescriptor.ApplicationDescriptorOverviewIT;
import org.kireibpm.studio.tests.applicationDescriptor.OpenExistingApplicationIT;
import org.kireibpm.studio.tests.bar.BarExporterTest;
import org.kireibpm.studio.tests.bar.TestMenus;
import org.kireibpm.studio.tests.businessobject.CreateDeployExportBusinessObjectIT;
import org.kireibpm.studio.tests.businessobject.SmartImportBdmIT;
import org.kireibpm.studio.tests.conditions.SWTBOTTestConditions;
import org.kireibpm.studio.tests.configuration.ConfigurationDialogIT;
import org.kireibpm.studio.tests.configuration.JavaDependenciesConfigurationIT;
import org.kireibpm.studio.tests.connectors.AdvancedDBConnectorsTest;
import org.kireibpm.studio.tests.connectors.ConnectorEditedInAsingleCommandIT;
import org.kireibpm.studio.tests.connectors.RichTextEditorIT;
import org.kireibpm.studio.tests.connectors.TestDatabaseConnectorOutputMode;
import org.kireibpm.studio.tests.connectors.sforce.TestSForceConnection;
import org.kireibpm.studio.tests.connectors.sforce.TestSForceCreateObject;
import org.kireibpm.studio.tests.connectors.sforce.TestSForceDeleteObject;
import org.kireibpm.studio.tests.connectors.sforce.TestSForceQueryObject;
import org.kireibpm.studio.tests.connectors.sforce.TestSForceRetrieveObject;
import org.kireibpm.studio.tests.connectors.sforce.TestSForceUpdateObject;
import org.kireibpm.studio.tests.contract.ContractIT;
import org.kireibpm.studio.tests.data.DataWizardIT;
import org.kireibpm.studio.tests.deploy.DeployWizardIT;
import org.kireibpm.studio.tests.diagram.ConvertActivityTypeWithBoundariesIT;
import org.kireibpm.studio.tests.diagram.CopyPasteTests;
import org.kireibpm.studio.tests.diagram.DeleteCommandTest;
import org.kireibpm.studio.tests.diagram.DiagramTests;
import org.kireibpm.studio.tests.diagram.DuplicateCommandTest;
import org.kireibpm.studio.tests.diagram.ExtractAsSubprocessTest;
import org.kireibpm.studio.tests.diagram.NewRunTest;
import org.kireibpm.studio.tests.diagram.TestBoundariesCreation;
import org.kireibpm.studio.tests.diagram.TestMoveBetweenLane;
import org.kireibpm.studio.tests.diagram.TestRenameDiagram;
import org.kireibpm.studio.tests.diagram.TestUndoRedoStackLimit;
import org.kireibpm.studio.tests.diagram.TestWebPurchase;
import org.kireibpm.studio.tests.dialog.OpenNameAndVersionDiagramForDiagramTest;
import org.kireibpm.studio.tests.dialog.OpenNameAndVersionForDiagramDialogTest;
import org.kireibpm.studio.tests.document.TestDocument;
import org.kireibpm.studio.tests.document.TestRunWithDocument;
import org.kireibpm.studio.tests.draw2d.TestLifeCycleWidget;
import org.kireibpm.studio.tests.duplicate.TestDuplicate;
import org.kireibpm.studio.tests.environment.EnvironmentDialogIT;
import org.kireibpm.studio.tests.exporter.ExportBosArchiveIT;
import org.kireibpm.studio.tests.exporter.bpmn.BPMNConnectorExportImportTest;
import org.kireibpm.studio.tests.exporter.bpmn.BPMNEventSubProcessExportImportTest;
import org.kireibpm.studio.tests.exporter.bpmn.BPMNExportTests;
import org.kireibpm.studio.tests.exporter.bpmn.BPMNGatewayExportImportTest;
import org.kireibpm.studio.tests.exporter.bpmn.BPMNSequenceFlowDefaultFlowExportImportTest;
import org.kireibpm.studio.tests.expressionEditor.ExpressionEditorIT;
import org.kireibpm.studio.tests.expressionEditor.TestPatternExpressionViewer;
import org.kireibpm.studio.tests.git.GitCloneIT;
import org.kireibpm.studio.tests.git.ShareWithGitIT;
import org.kireibpm.studio.tests.importer.bos.ImportBOSArchiveWizardIT;
import org.kireibpm.studio.tests.importer.bpmn2.ImportBPMMNFileIT;
import org.kireibpm.studio.tests.iteration.MultiInstantiationIT;
import org.kireibpm.studio.tests.organization.OrganizationIT;
import org.kireibpm.studio.tests.organization.TestOrganizationPassword;
import org.kireibpm.studio.tests.preferences.MavenConfigurationIT;
import org.kireibpm.studio.tests.project.ProjectCompositionIT;
import org.kireibpm.studio.tests.project.ProjectOverviewIT;
import org.kireibpm.studio.tests.projectExplorer.ProjectExplorerBdmIT;
import org.kireibpm.studio.tests.projectExplorer.ProjectExplorerDiagramIT;
import org.kireibpm.studio.tests.projectExplorer.ProjectExplorerLivingApplicationIT;
import org.kireibpm.studio.tests.projectExplorer.ProjectExplorerOrganizationIT;
import org.kireibpm.studio.tests.projectExplorer.ProjectExplorerRestApiIT;
import org.kireibpm.studio.tests.properties.CallActivityMappingIT;
import org.kireibpm.studio.tests.properties.TestDecisionTable;
import org.kireibpm.studio.tests.properties.TestThrowCatchMessage;
import org.kireibpm.studio.tests.repository.TestSeveralLocalRepositories;
import org.kireibpm.studio.tests.searchindex.SearchIndexesTest;
import org.kireibpm.studio.tests.timer.TestTimer;
import org.kireibpm.studio.tests.util.BonitaSuite;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(BonitaSuite.class)
@Suite.SuiteClasses({
        EnvironmentDialogIT.class,
        ProjectCompositionIT.class,
        ProjectOverviewIT.class,
        RichTextEditorIT.class,
        DiagramTests.class,
        DeleteCommandTest.class,
        ProjectExplorerDiagramIT.class,
        ProjectExplorerOrganizationIT.class,
        ProjectExplorerBdmIT.class,
        ProjectExplorerLivingApplicationIT.class,
        ProjectExplorerRestApiIT.class,
        DeployWizardIT.class,
        ImportBPMMNFileIT.class,
        OpenExistingApplicationIT.class,
        TestMenus.class,
        OpenNameAndVersionForDiagramDialogTest.class,
        TestRenameDiagram.class,
        TestDatabaseConnectorOutputMode.class,
        TestPatternExpressionViewer.class,
        ConfigurationDialogIT.class,
        TestDecisionTable.class,
        TestThrowCatchMessage.class,
        TestWebPurchase.class,
        TestUndoRedoStackLimit.class,
        OpenNameAndVersionDiagramForDiagramTest.class,
        CopyPasteTests.class,
        NewRunTest.class,
        DataWizardIT.class,
        SWTBOTTestConditions.class,
        ExtractAsSubprocessTest.class,
        TestBoundariesCreation.class,
        OpenNameAndVersionForDiagramDialogTest.class,
        TestDuplicate.class,
        TestLifeCycleWidget.class,
        ExpressionEditorIT.class,
        MultiInstantiationIT.class,
        BarExporterTest.class,
        ExportBosArchiveIT.class,
        TestRunWithDocument.class,
        TestDocument.class,
        DuplicateCommandTest.class,
        TestMoveBetweenLane.class,
        TestTimer.class,
        ConnectorEditedInAsingleCommandIT.class,
        JavaDependenciesConfigurationIT.class,
        ContractIT.class,
        TestOrganizationPassword.class,
        CallActivityMappingIT.class,
        CreateDeployExportBusinessObjectIT.class,
        ConvertActivityTypeWithBoundariesIT.class,
        BPMNExportTests.class,
        BPMNSequenceFlowDefaultFlowExportImportTest.class,
        BPMNConnectorExportImportTest.class,
        BPMNGatewayExportImportTest.class,
        BPMNEventSubProcessExportImportTest.class,
        OrganizationIT.class,
        SmartImportBdmIT.class,
        TestSForceConnection.class,
        TestSForceCreateObject.class,
        TestSForceDeleteObject.class,
        TestSForceQueryObject.class,
        TestSForceRetrieveObject.class,
        TestSForceUpdateObject.class,
        AdvancedDBConnectorsTest.class,
        SearchIndexesTest.class,
        ImportBOSArchiveWizardIT.class,
        TestSeveralLocalRepositories.class,
        ApplicationDescriptorOverviewIT.class,
        ApplicationDescriptorIT.class,
        MavenConfigurationIT.class,
        ShareWithGitIT.class,
        GitCloneIT.class
})
public class SWTBotTestSuite {

}
