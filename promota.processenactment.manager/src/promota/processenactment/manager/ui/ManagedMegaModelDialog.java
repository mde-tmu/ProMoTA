/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.manager.ui;

import org.eclipse.jface.dialogs.IDialogConstants;
import org.eclipse.jface.dialogs.IMessageProvider;
import org.eclipse.jface.dialogs.TitleAreaDialog;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.events.SelectionListener;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.Shell;

/**
 * Utility dialog for selecting a megamodel among the list of megamodels managed
 * by the plugin.
 */
public class ManagedMegaModelDialog extends TitleAreaDialog {
	/**
	 * Title of the dialog.
	 */
	private static final String DIALOG_TITLE = "Select MegaModel";
	
	/**
	 * Error message when no megamodel has been selected.
	 */
	private static final String NO_MEGAMODEL_SELECTED_MESSAGE = "You must select a megamodel.";
	
	/**
	 * Component holding the list of megamodels.
	 */
	private MegaModelManagerComponent mgmlist;
	
	/**
	 * Selected megamode.
	 */
	private String selectedMegaModel;

	/**
	 * Cstr.
	 * @param parent parent UI (dialog is modal)
	 */
	public ManagedMegaModelDialog(Shell parent) {
		super(parent);
	}
	
	@Override
    public void create() {
        super.create();
        setTitle(DIALOG_TITLE);
        refresh();
    }
	
	@Override
	protected void okPressed() {
		selectedMegaModel = mgmlist.getSelectedMegamodel();
		super.okPressed();
	}
	
	/**
	 * Get the selected megamodel.
	 * @return the mnemonic of the selected megamodel
	 */
	public String getSelectedMegaModel() {
		return selectedMegaModel;
	}
	
	@Override
	public boolean isResizable() {
		return true;
	}
	
	@Override
	protected Control createDialogArea(Composite parent) {
		//Composite area = (Composite)super.createDialogArea(parent);
		//Composite container = new Composite(area, SWT.NONE);
		Composite container = (Composite)super.createDialogArea(parent);
		
		GridLayout mainLayout = new GridLayout(1, false);
		mainLayout.marginHeight = 10;
		mainLayout.marginWidth = 10;
		container.setLayout(mainLayout);
		
		GridData fillData = new GridData();
		fillData.horizontalAlignment = SWT.FILL;
		fillData.verticalAlignment = SWT.FILL;
		fillData.grabExcessHorizontalSpace = true;
		fillData.grabExcessVerticalSpace = true;
		
		mgmlist = new MegaModelManagerComponent(container, SWT.NONE);
		mgmlist.setLayoutData(fillData);
		mgmlist.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) {
				refresh();
			}

			@Override
			public void widgetSelected(SelectionEvent arg0) {
				refresh();
			}
		});
		return container;
		//return area;
	}
	
	/**
	 * Refresh the dialog, setting the message and enabling/disabling the OK button
	 * based on the validity of the selection.
	 * This is typically called when the user interacts with the megamodel list component.
	 */
	private void refresh() {
		Button ok = getButton(IDialogConstants.OK_ID);
		if (mgmlist.getSelectedMegamodel() == null) {
			setMessage(NO_MEGAMODEL_SELECTED_MESSAGE, IMessageProvider.ERROR);
			if (ok != null)
				ok.setEnabled(false);
		} else {
			setMessage("", IMessageProvider.NONE);
			if (ok != null)
				ok.setEnabled(true);
		}
	}

}
