/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.launcher.ui;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.core.resources.IFile;
import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.IPath;
import org.eclipse.core.runtime.Path;
import org.eclipse.emf.common.util.URI;
import org.eclipse.jface.dialogs.IDialogConstants;
import org.eclipse.jface.dialogs.TitleAreaDialog;
import org.eclipse.jface.window.Window;
import org.eclipse.swt.SWT;
import org.eclipse.swt.custom.ScrolledComposite;
import org.eclipse.swt.events.ModifyEvent;
import org.eclipse.swt.events.ModifyListener;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.Shell;

import ca.magic.processenactment.launcher.activator.Activator;
import ca.magic.processenactment.schedule.Parameter;
import ca.magic.processenactment.schedule.Schedule;
import ca.magic.processenactment.schedule.ScheduleFactory;
import ca.magic.processenactment.schedule.URIParameterValue;

/**
 * A dialog that is shown when enacting the process model if the schedule still
 * has models that are not set (typically, overall inputs and outputs models of 
 * the schedule).
 * This asks the user to specify every model using a special component (the 
 * FileFieldComponent).
 */
public class ParameterDialog extends TitleAreaDialog {
	/**
	 * Title of the dialog.
	 */
	private static final String DIALOG_TITLE = "Enactment Configuration";
	
	/**
	 * List of fields in the dialog.
	 */
	private List<FileFieldComponent> fields = new ArrayList<>();
	
	/**
	 * Schedule in which to specify the models.
	 */
	private Schedule schedule;
	
	/**
	 * Path where to save preferences for future runs.
	 */
	private IPath preferencesPath;

	/**
	 * Cstr.
	 * @param parentShell parent of the dialog (because it is modal)
	 * @param schedule associated schedule
	 * @param preferencesPath path where to save the current configuration
	 */
	public ParameterDialog(Shell parentShell, Schedule schedule, IPath preferencesPath) {
		super(parentShell);
		this.schedule = schedule;
		this.preferencesPath = preferencesPath;
	}
	
	/**
	 * Create the dialog.
	 */
	@Override
    public void create() {
		super.create();
		setTitle(DIALOG_TITLE);
		retrieveFromPreferences();
		validate();
	}
	
	/**
	 * Triggered when OK button is pressed.
	 * This cause the filled in fields to be saved.
	 */
	@Override
	protected void okPressed() {
		for (FileFieldComponent f : fields) {
			Parameter p = f.getParameter();
			IFile member = ResourcesPlugin.getWorkspace().getRoot().getFile(new Path(f.getFile()));
			
			URIParameterValue value = ScheduleFactory.eINSTANCE.createURIParameterValue();
			value.setValue(URI.createFileURI(member.getRawLocation().makeAbsolute().toString()));
			p.setValue(value);
		}
		
		saveToPreferences();
		super.okPressed();
	}
	
	/**
	 * Triggered when Cancel button is pressed.
	 * This cause the filled in fields to be saved.
	 */
	@Override
	protected void cancelPressed() {
		saveToPreferences();
		super.cancelPressed();
	}
	
	/**
	 * Is the window resizeable?
	 */
	@Override
	public boolean isResizable() {
		return true;
	}
	
	/**
	 * Create the dialog area.
	 */
	@Override
	protected Control createDialogArea(Composite parent) {
		Composite area = (Composite)super.createDialogArea(parent);
		
		ScrolledComposite scrollarea = new ScrolledComposite(area, SWT.V_SCROLL | SWT.BORDER | SWT.BORDER_SOLID);
		scrollarea.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
		scrollarea.setExpandVertical(true);
		scrollarea.setExpandHorizontal(true);
		
		Composite container = new Composite(scrollarea, SWT.NONE);
		container.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
		scrollarea.setContent(container);
		
		GridLayout mainLayout = new GridLayout(3, false);
		mainLayout.marginHeight = 10;
		mainLayout.marginWidth = 10;
		container.setLayout(mainLayout);
		

		

		
		for (Parameter p : schedule.getParameters()) {
			FileFieldComponent field = new FileFieldComponent(container, p);
			fields.add(field);
			field.addModifyListener(new ModifyListener() {
				@Override
				public void modifyText(ModifyEvent arg0) {
					validate();
				}
			});
		}
		
		scrollarea.addListener(SWT.Resize, event -> {
			int width = scrollarea.getClientArea().width;
			scrollarea.setMinSize(container.computeSize(width, SWT.DEFAULT));
		});
		
		validate();
		
		return area;
	}
	
	/**
	 * Validate the UI to notify the user when something is wrong.
	 */
	private void validate() {
		Button okButton = getButton(IDialogConstants.OK_ID);
        if (okButton != null) okButton.setEnabled(false);
        
		for (FileFieldComponent c : fields) {
			if (c.getFile().isEmpty()) {
				setErrorMessage("You must fill in every field!");
				return;
			}
		}
		
		this.setErrorMessage("");
		setMessage("");
		if (okButton != null) okButton.setEnabled(true);
	}
	
	/**
	 * Save the filled in fields in a special file so that they can be reused
	 * in a future run.
	 */
	private void saveToPreferences() {
		if (preferencesPath == null)
			return;
		
		Map<String,String> config = new HashMap<>();
		for (FileFieldComponent f : fields) {
			if (f.getFile().isEmpty())
				continue;
			
			IFile member = ResourcesPlugin.getWorkspace().getRoot().getFile(new Path(f.getFile()));
			config.put(f.getParameter().getKey(), member.getRawLocation().makeAbsolute().toString());
		}
		
		try {
			File file = preferencesPath.toFile();
			file.getParentFile().mkdirs();
			FileOutputStream fos = new FileOutputStream(file);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(config);
			oos.close();
			fos.close();
		} catch (IOException e) {
			Activator.logger().logWarning("Cannot save configuration", e);
		}
	}
	
	/**
	 * Try tro retrieve the values of the fields in a previous run from a preference file.
	 */
	@SuppressWarnings("unchecked")
	private void retrieveFromPreferences() {
		if (preferencesPath == null || !preferencesPath.toFile().exists())
			return;
		
		Map<String,String> config = null;
		try {
			FileInputStream fis = new FileInputStream(preferencesPath.toFile());
			ObjectInputStream oos = new ObjectInputStream(fis);
			
			Object obj = oos.readObject();
			oos.close();
			fis.close();
			if (!(obj instanceof Map<?,?>))
				return;
			config = (Map<String,String>)obj;
		} catch (IOException e) {
			Activator.logger().logWarning("Cannot retrieve configuration", e);
		} catch (ClassNotFoundException e) {
			Activator.logger().logWarning("Cannot retrieve configuration", e);
		}
		
		for (FileFieldComponent f : fields) {
			String paramKey = f.getParameter().getKey();
			if (config.get(paramKey) != null) {
				String path = config.get(paramKey);
				IFile file = ResourcesPlugin.getWorkspace().getRoot().getFileForLocation(new Path(path));
				if (file != null)
					f.setFile(file.getFullPath().toString());
			}
		}
	}
	
	/**
	 * Static standalone version of the dialog.
	 * @param parent parent of the dialog
	 * @param schedule schedule
	 * @param preferencesPath path to the preferences
	 * @return true if the dialog has been okay-ed and validated
	 */
	public static boolean dialog(Shell parent, Schedule schedule, IPath preferencesPath) {
		if (!schedule.getParameters().isEmpty()) {
			ParameterDialog dialog = new ParameterDialog(parent, schedule, preferencesPath);
			int code = dialog.open();
			return code == Window.OK;
		}
		
		return true;
	}

}
