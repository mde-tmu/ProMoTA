/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.manager.ui;

import java.io.IOException;

import org.eclipse.jface.dialogs.IDialogConstants;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.dialogs.TitleAreaDialog;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.events.SelectionListener;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.layout.RowLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.FileDialog;
import org.eclipse.swt.widgets.Shell;

import ca.magic.processenactment.manager.ManagedMegaModel;
import ca.magic.processenactment.visualizers.MgM2Dot;

/**
 * Window popping up when clicking the "Manage..." menu entry and allowing the user to
 * interact with the megamodels managed by the plug-in.
 */
public class ManagerShell extends TitleAreaDialog {
	/**
	 * Height of the button line.
	 */
	private static final int LINE_HEIGHT = 35;
	
	/**
	 * Megamodel manager component (list the megamodel and allow for adding and removing from it).
	 */
	private MegaModelManagerComponent manager;
	
	/**
	 * Cstr.
	 * @param parent parent UI
	 */
	public ManagerShell(Shell parent) {
		super(parent);
	}
	
	@Override
	public void create() {
		super.create();
		setTitle("Manage Metamodels");
	}
	
	@Override
	protected boolean isResizable() {
		return true;
	}
	
	@Override
	protected Control createDialogArea(Composite parent) {
		Composite area = (Composite)super.createDialogArea(parent);
		Composite container = new Composite(area, SWT.NONE);
		container.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
		
		GridLayout mainLayout = new GridLayout(1, false);
		mainLayout.marginHeight = 10;
		mainLayout.marginWidth = 10;
		container.setLayout(mainLayout);
		
		GridData fillAllData = new GridData();
		fillAllData.horizontalAlignment = SWT.FILL;
		fillAllData.verticalAlignment = SWT.FILL;
		fillAllData.grabExcessHorizontalSpace = true;
		fillAllData.grabExcessVerticalSpace = true;
		
		GridData fillData = new GridData();
		fillData.horizontalAlignment = SWT.FILL;
		fillData.grabExcessHorizontalSpace = true;
		
		GridData lineData = new GridData();
		lineData.horizontalAlignment = SWT.FILL;
		lineData.grabExcessHorizontalSpace = true;
		lineData.heightHint = LINE_HEIGHT;
		
		manager = new MegaModelManagerComponent(container, SWT.NONE);
		manager.setLayoutData(fillAllData);
		
		// First line
		Composite firstLine = new Composite(container, SWT.NONE);
		firstLine.setLayoutData(lineData);
		
		RowLayout firstLineLayout = new RowLayout(SWT.HORIZONTAL);
		firstLineLayout.wrap = false;
		firstLineLayout.center = true;
		firstLineLayout.fill = true;
		firstLine.setLayout(firstLineLayout);
		
		createButtons(firstLine);
		
		return area;
	}
	
	@Override
	protected void createButtonsForButtonBar(Composite parent) {
		createButton(parent, IDialogConstants.CANCEL_ID, "Close", false);
	}
	
	/**
	 * Create the button on the line, providing the user with various functionnality.
	 * @param parent parent composite
	 */
	protected void createButtons(Composite parent) {
		Button exportToDot = new Button(parent, SWT.PUSH);
		exportToDot.setText("Export to DOT");
		exportToDot.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) {
				widgetSelected(arg0);
			}

			@Override
			public void widgetSelected(SelectionEvent arg0) {
				// Export the selected megamodel to dot
				FileDialog dialog = new FileDialog(parent.getShell(), SWT.SAVE);
				dialog.setFilterExtensions(new String[] { ".dot" });
				
				String selected = manager.getSelectedMegamodel();
				if (selected == null)
					return;
				dialog.setFileName(selected + ".dot");
				String fileName = dialog.open();
				
				if (fileName != null) {
					try {
						MgM2Dot.buildDot(ManagedMegaModel.getFromMnemonic(selected).getManager().getMegaModel(), fileName);
					} catch (IOException e) {
						MessageDialog.openError(parent.getShell(), "Export to DOT", "An error occurred when exporting megamodel " + selected + " to " + fileName + ": " + e.getMessage());
					}
					MessageDialog.openConfirm(parent.getShell(), "Export to DOT", "Export to DOT complete!");
				}
			}
		});
		manager.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) {
				widgetSelected(arg0);
			}

			@Override
			public void widgetSelected(SelectionEvent arg0) {
				String selected = manager.getSelectedMegamodel();
				exportToDot.setEnabled(selected != null);
			}
		});
	}
}
