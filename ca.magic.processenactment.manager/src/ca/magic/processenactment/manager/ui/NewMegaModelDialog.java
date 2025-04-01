/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.manager.ui;

import java.util.Random;
import java.util.regex.Pattern;

import org.eclipse.jface.dialogs.IDialogConstants;
import org.eclipse.jface.dialogs.IMessageProvider;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.dialogs.TitleAreaDialog;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.ModifyEvent;
import org.eclipse.swt.events.ModifyListener;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.events.SelectionListener;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;

import ca.magic.processenactment.manager.ManagedMegaModel;

/**
 * Dialog that pops up whenever a new megamodel is created.
 * This ask the user to give a valid name to the new megamodel (and propose a
 * randomly generated default one).
 */
public class NewMegaModelDialog extends TitleAreaDialog {
	/**
	 * Dialog title.
	 */
	private final static String DIALOG_TITLE = "New MegaModel";
	
	/**
	 * Error message when text field is empty.
	 */
	private final static String EMPTY_NAME_MESSAGE = "The megamodel name must not be empty!";
	
	/**
	 * Error message when a megamodel with the same name already exists (and the "overwrite" checkbox is not checked).
	 */
	private final static String NAME_EXISTS_MESSAGE = "A megamodel with the same name already exists!";
	
	/**
	 * Error message when the name proposed by the user is invalid.
	 */
	private final static String INVALID_NAME_MESSAGE = "The megamodel name is invalid. Authorized characters are: a-z, A-Z, 0-9, ., _, -";
	
	/**
	 * Regexp pattern for validating a megamodel name.
	 */
	private final static Pattern validator = Pattern.compile("^[a-zA-Z0-9_\\-.]*$");
	
	/**
	 * Text field.
	 */
	private Text text;
	
	/**
	 * Checkbox to indicate the megamodel should be overwritten.
	 */
	private Button overwrite;
	
	/**
	 * Megamodel name.
	 */
	String name;

	/**
	 * Cstr.
	 * @param parent parent UI (dialog is modal)
	 */
	public NewMegaModelDialog(Shell parent) {
		super(parent);
	}
	
	@Override
    public void create() {
        super.create();
        setTitle(DIALOG_TITLE);
        //setMessage(EMPTY, IMessageProvider.ERROR);
    }
	
	@Override
	protected void okPressed() {
		if (ManagedMegaModel.isManaged(text.getText())) {
			boolean confirm = MessageDialog.openConfirm(this.getShell(), "New MegaModel", "This action will overwrite the previous megamodel and clear all of its content.\nDo you want to continue?");
			if (!confirm)
				return;
		}
		name = text.getText();
		super.okPressed();
	}
	
	@Override
	public boolean isResizable() {
		return true;
	}
	
	/**
	 * Get the name given by the user.
	 * The name should be valid.
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	
	/**
	 * Refresh the UI, showing to the user any relevant error message when needed
	 * and prevent hem from clicking "Ok" if the name given is not valid.
	 */
	private void refresh() {
		boolean overw = overwrite.getSelection();
		String name = text.getText();
		Button okButton = getButton(IDialogConstants.OK_ID);
		
		if (name.isEmpty()) {
			setMessage(EMPTY_NAME_MESSAGE, IMessageProvider.ERROR);
			if (okButton != null) okButton.setEnabled(false);
		} else {
			if (!validator.matcher(name).matches()) {
				setMessage(INVALID_NAME_MESSAGE, IMessageProvider.ERROR);
				if (okButton != null) okButton.setEnabled(false);
			} else if (ManagedMegaModel.isManaged(name)) {
				setMessage(NAME_EXISTS_MESSAGE, (overw ? IMessageProvider.WARNING : IMessageProvider.ERROR));
				if (okButton != null) okButton.setEnabled(overw);
			} else {
				setMessage("", IMessageProvider.NONE);
				if (okButton != null) okButton.setEnabled(true);
			}
		}
	}
	
	@Override
	protected Control createDialogArea(Composite parent) {
		Composite area = (Composite)super.createDialogArea(parent);
		Composite container = new Composite(area, SWT.NONE);
		container.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
		
		GridLayout mainLayout = new GridLayout(2, false);
		mainLayout.marginHeight = 10;
		mainLayout.marginWidth = 10;
		container.setLayout(mainLayout);
		
		GridData fillData = new GridData();
		fillData.horizontalAlignment = SWT.FILL;
		fillData.grabExcessHorizontalSpace = true;
		fillData.heightHint = 20;
		
		Label lbl = new Label(container, SWT.NONE);
		lbl.setText("Name :");
		
		text = new Text(container, SWT.SINGLE);
		text.setLayoutData(fillData);
		text.setText("MyMegaModel" + determineMegaModelNumber());
		text.addModifyListener(new ModifyListener() {
			@Override
			public void modifyText(ModifyEvent arg0) {
				refresh();
			}
		});
		
		new Label(container, SWT.NONE);
		
		overwrite = new Button(container, SWT.CHECK);
		overwrite.setText("Overwrite existing megamodel");
		overwrite.setLayoutData(fillData);
		overwrite.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) {
			}

			@Override
			public void widgetSelected(SelectionEvent arg0) {
				refresh();
			}
		});
		
		return area;
	}
	
	/**
	 * Helper function for creating a sequence of 4 random numbers (in order to propose
	 * a default megamodel name to the user).
	 * @return the four 0-9 numbers as a string
	 */
	private static String determineMegaModelNumber() {
		final int SIZE = 4;
		StringBuilder builder = new StringBuilder();
		Random rand = new Random();
		for (int i = 0; i < SIZE; i++)
			builder.append(rand.nextInt(10));
		return builder.toString();
	}
}
