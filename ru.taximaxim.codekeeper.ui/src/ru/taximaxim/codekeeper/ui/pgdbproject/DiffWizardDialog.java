/*******************************************************************************
 * Copyright 2017-2026 TAXTELECOM, LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *******************************************************************************/
package ru.taximaxim.codekeeper.ui.pgdbproject;

import org.eclipse.jface.dialogs.IDialogConstants;
import org.eclipse.jface.wizard.IWizard;
import org.eclipse.jface.wizard.WizardDialog;
import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Shell;

import ru.taximaxim.codekeeper.ui.localizations.Messages;

public class DiffWizardDialog extends WizardDialog {

    public DiffWizardDialog(Shell parentShell, IWizard newWizard) {
        super(parentShell, newWizard);
    }

    @Override
    protected void createButtonsForButtonBar(Composite parent) {
        super.createButtonsForButtonBar(parent);

        Button finishButton = getButton(IDialogConstants.FINISH_ID);
        if (finishButton != null) {
            finishButton.setText(Messages.DiffWizard_generate_script);
            GridData gd = (GridData) finishButton.getLayoutData();
            if (gd != null) {
                gd.widthHint = SWT.DEFAULT;
            }
        }

        Button cancelButton = getButton(IDialogConstants.CANCEL_ID);
        if (cancelButton != null) {
            cancelButton.setText(Messages.DiffWizard_generate_close);
            GridData gd = (GridData) cancelButton.getLayoutData();
            if (gd != null) {
                gd.widthHint = SWT.DEFAULT;
            }
        }

        parent.layout(true);
    }
}