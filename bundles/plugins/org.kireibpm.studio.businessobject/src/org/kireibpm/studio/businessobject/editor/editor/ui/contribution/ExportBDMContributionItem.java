/*******************************************************************************
 * Copyright (C) 2020 BonitaSoft S.A.
 * BonitaSoft is a trademark of BonitaSoft SA.
 * This software file is BONITASOFT CONFIDENTIAL. Not For Distribution.
 * For commercial licensing information, contact:
 * BonitaSoft, 32 rue Gustave Eiffel – 38000 Grenoble
 * or BonitaSoft US, 51 Federal Street, Suite 305, San Francisco, CA 94107
 *******************************************************************************/
package org.kireibpm.studio.businessobject.editor.editor.ui.contribution;

import org.kireibpm.studio.businessobject.editor.editor.ui.formpage.AbstractBdmFormPage;
import org.kireibpm.studio.common.CommandExecutor;
import org.kireibpm.studio.ui.editors.contribution.AbstractExportContributionItem;
import org.eclipse.swt.widgets.Shell;

public class ExportBDMContributionItem extends AbstractExportContributionItem<AbstractBdmFormPage> {

    private static final String ID = "org.kireibpm.studio.businessobject.ui.editor.export";
    private static final String EXPORT_COMMAND = "org.kireibpm.studio.businessobject.exportCommand";
    private CommandExecutor commandExecutor;

    public ExportBDMContributionItem(AbstractBdmFormPage formPage) {
        super(ID, formPage);
        commandExecutor = new CommandExecutor();
    }

    @Override
    protected void exportAction(Shell shell) {
        if (commandExecutor.canExecute(EXPORT_COMMAND, null)) {
            commandExecutor.executeCommand(EXPORT_COMMAND, null);
        }
    }

}
