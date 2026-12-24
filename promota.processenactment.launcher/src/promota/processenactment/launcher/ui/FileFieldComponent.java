/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.launcher.ui;

import org.eclipse.core.resources.IFile;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Status;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.ModifyListener;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.events.SelectionListener;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Text;
import org.eclipse.ui.dialogs.ElementTreeSelectionDialog;
import org.eclipse.ui.dialogs.ISelectionStatusValidator;
import org.eclipse.ui.model.BaseWorkbenchContentProvider;
import org.eclipse.ui.model.WorkbenchLabelProvider;

import ca.magic.processenactment.launcher.activator.Activator;
import ca.magic.processenactment.schedule.Parameter;

/**
 * Group of components of the form [label][Text field][browse button] used in the
 * ParameterDialog and that edits a Parameter.
 */
public class FileFieldComponent {
	/**
	 * Width of the brozse button.
	 */
	private static final int BUTTON_WIDTH = 25;
	
	/**
	 * Useful layout data.
	 */
	private static final GridData fillData;
	private static final GridData buttonData;
	
	static {
		fillData = new GridData();
		fillData.horizontalAlignment = SWT.FILL;
		fillData.grabExcessHorizontalSpace = true;
		fillData.heightHint = 20;
		
		buttonData = new GridData();
		buttonData.widthHint = BUTTON_WIDTH;
	}
	
	/**
	 * Associated parameter.
	 */
	private Parameter param;
	
	/**
	 * Parent.
	 */
	private Composite parent;
	
	/**
	 * Label.
	 */
	private Label label;
	
	/**
	 * Text field.
	 */
	private Text text;
	
	/**
	 * Cstr.
	 * @param parent parent on which to but the components
	 * @param param associated parameter
	 */
	public FileFieldComponent(Composite parent, Parameter param) {
		this.parent = parent;
		this.param = param;
		createComponent();
	}
	
	/**
	 * Get the associated parameter
	 * @return the parameter
	 */
	public Parameter getParameter() {
		return param;
	}
	
	/**
	 * Append a listener to the text area.
	 * @param listener new listener
	 */
	public void addModifyListener(ModifyListener listener) {
		text.addModifyListener(listener);
	}
	
	/**
	 * Remove a listener from the text area
	 * @param listener listener to remove
	 */
	public void removeModifyListener(ModifyListener listener) {
		text.removeModifyListener(listener);
	}
	
	/**
	 * Set the content of the text area
	 * @param file new content
	 */
	public void setFile(String file) {
		this.text.setText(file);
	}
	
	/**
	 * Get the content of the text area
	 * @return content
	 */
	public String getFile() {
		return text.getText();
	}
	
	/**
	 * Create the components.
	 */
	private void createComponent() {
		label = new Label(parent, SWT.NONE);
		label.setText(param.getKey() + ":");
		
		text = new Text(parent, SWT.BORDER);
		text.setLayoutData(fillData);
		
		if (param.getValue() != null) {
			text.setText(param.getValue().value().toString());
		}
		
		Button browse = new Button(parent, SWT.NONE);
		browse.setText("...");
		browse.setLayoutData(buttonData);
		browse.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) {
				browse();
			}

			@Override
			public void widgetSelected(SelectionEvent arg0) {
				browse();
			}
		});
	}
	
	/**
	 * Open a dialog that allows the user to chose among the resources of the workspace to
	 * fill in the text field with an existing file.
	 * This is called when the user click on the browse button.
	 */
	private void browse() {
		ElementTreeSelectionDialog dialog = new ElementTreeSelectionDialog(
		    parent.getShell(), 
		    new WorkbenchLabelProvider(), 
		    new BaseWorkbenchContentProvider()
		);
		
		dialog.setTitle("Select Resource");
		dialog.setMessage("Select the file for configuration " + param.getKey() + ":");
		dialog.setInput(ResourcesPlugin.getWorkspace().getRoot());
		dialog.setAllowMultiple(false);
		dialog.setValidator(new ISelectionStatusValidator() {
			@Override
			public IStatus validate(Object[] selection) {
				IStatus result = new Status(IStatus.ERROR, Activator.PLUGIN_ID, "You must select a file.");
				if (selection.length == 1) {
					Object obj = selection[0];
					if (obj instanceof IFile) {
						result = new Status(IStatus.OK, Activator.PLUGIN_ID, "");
					}
				}
				return result;
			}
		});
		
		dialog.open();
		Object result = dialog.getFirstResult();
		if (result != null) {
			IFile file = (IFile)result;
			this.text.setText(file.getFullPath().toString());
		}
	}

}
