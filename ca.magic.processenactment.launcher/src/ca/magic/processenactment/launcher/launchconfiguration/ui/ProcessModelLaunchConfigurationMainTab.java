/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.launcher.launchconfiguration.ui;

import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import org.eclipse.core.runtime.CoreException;
import org.eclipse.debug.core.ILaunchConfiguration;
import org.eclipse.debug.core.ILaunchConfigurationWorkingCopy;
import org.eclipse.debug.ui.AbstractLaunchConfigurationTab;
import org.eclipse.jface.window.Window;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.ModifyEvent;
import org.eclipse.swt.events.ModifyListener;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.events.SelectionListener;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Group;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Text;

import ca.magic.processenactment.MgM.MegaModel;
import ca.magic.processenactment.MgM.ProcessModel;
import ca.magic.processenactment.launcher.TranslaterFactory;
import ca.magic.processenactment.launcher.launchconfiguration.ProcessModelLaunchConfigurationAttributes;
import ca.magic.processenactment.manager.ManagedMegaModel;
import ca.magic.processenactment.manager.ui.ManagedMegaModelDialog;

/**
 * Launch configuration main tab.
 * This tab is made of a field for the megamodel, one for the process model and one for the
 * translater that should be used for obtaining the schedule.
 */
public class ProcessModelLaunchConfigurationMainTab extends AbstractLaunchConfigurationTab {
	/**
	 * Text field for the megamodel.
	 */
	private Text megamodel;
	
	/**
	 * Combo box for the process model.
	 */
	private Combo processmodel;
	
	/**
	 * Combo box for the translater.
	 */
	private Combo translater;
	
	/**
	 * Available PM in the megamodel (as string).
	 */
	private List<String> pmnames = new ArrayList<>();
	
	/**
	 * Available PM in the megamodel (as resources). 
	 */
	private List<ProcessModel> pmresources = new ArrayList<>();
	
	/**
	 * Available translaters (for the selected PM).
	 */
	private List<String> translaterids = new ArrayList<>();

	@Override
	public void createControl(Composite parent) {
		Composite container = new Group(parent, SWT.BORDER);
        setControl(container);
		container.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
		
		GridLayout mainLayout = new GridLayout(3, false);
		mainLayout.marginHeight = 10;
		mainLayout.marginWidth = 10;
		container.setLayout(mainLayout);
		
		GridData fillData = new GridData();
		fillData.horizontalAlignment = SWT.FILL;
		fillData.grabExcessHorizontalSpace = true;
		fillData.heightHint = 20;
		
		GridData buttonData = new GridData();
		buttonData.widthHint = 25;
		
		GridData spanData = new GridData();
		spanData.horizontalAlignment = SWT.FILL;
		spanData.grabExcessHorizontalSpace = true;
		spanData.heightHint = 20;
		spanData.horizontalSpan = 2;
		
		// Megamodel
		Label mgmLabel = new Label(container, SWT.NONE);
		mgmLabel.setText("Megamodel :");
		
		megamodel = new Text(container, SWT.BORDER_SOLID);
		megamodel.setLayoutData(fillData);
		megamodel.addModifyListener(new ModifyListener() {
			@Override
			public void modifyText(ModifyEvent arg0) {
				refreshProcessModels();
				validate();
			}
		});
		
		Button browse = new Button(container, SWT.NONE);
		browse.setText("...");
		browse.setLayoutData(buttonData);
		browse.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) {
				setMegaModel();
			}

			@Override
			public void widgetSelected(SelectionEvent arg0) {
				setMegaModel();
			}
		});
		
		// Process model
		Label processmodelLabel = new Label(container, SWT.NONE);
		processmodelLabel.setText("Process Model:");
		
		processmodel = new Combo(container, SWT.READ_ONLY | SWT.DROP_DOWN);
		processmodel.setLayoutData(spanData);
		processmodel.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) {
				refreshTranslaters();
				validate();
			}

			@Override
			public void widgetSelected(SelectionEvent arg0) {
				refreshTranslaters();
				validate();
			}
		});
		
		// Translater
		Label translaterLabel = new Label(container, SWT.NONE);
		translaterLabel.setText("Generator:");
		
		translater = new Combo(container, SWT.READ_ONLY | SWT.DROP_DOWN);
		translater.setLayoutData(spanData);
		translater.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) {
				validate();
			}

			@Override
			public void widgetSelected(SelectionEvent arg0) {
				validate();
			}
		});
	}
	
	/**
	 * Open a dialog to set the megamodel
	 */
	private void setMegaModel() {
		ManagedMegaModelDialog mmmd = new ManagedMegaModelDialog(getShell());
		int result = mmmd.open();
		
		if (result == Window.OK) {
			megamodel.setText(mmmd.getSelectedMegaModel());
			refreshProcessModels();
			validate();
		}
	}
	
	/**
	 * Refresh available process models so that they correspond to what is available
	 * in the megamodel.
	 */
	private void refreshProcessModels() {
		pmnames.clear();
		pmresources.clear();
		processmodel.removeAll();
		
		if (!ManagedMegaModel.isManaged(megamodel.getText()))
			return;
		
		MegaModel mgm = ManagedMegaModel.getFromMnemonic(megamodel.getText()).getManager().getMegaModel();
		Set<String> visited = new HashSet<>();
		
		for (ca.magic.processenactment.MgM.Resource r : mgm.getResources()) {
			if (r instanceof ProcessModel && !visited.contains(r.getName())) {
				pmnames.add(r.getName());
				pmresources.add((ProcessModel)r);
				visited.add(r.getName());
				processmodel.add(r.getName() + " <" + r.getUri().toString() + ">");
			}
		}
		
		if (pmnames.size() == 1)
			processmodel.select(0);
		
		refreshTranslaters();
	}
	
	/**
	 * Refresh the available translaters for the selected PM.
	 */
	private void refreshTranslaters() {
		translaterids.clear();
		translater.removeAll();
		
		if (processmodel.getSelectionIndex() < 0)
			return;
		
		ProcessModel pm = pmresources.get(processmodel.getSelectionIndex());
		Map<String,String> availableTranslaters = TranslaterFactory.instance().getAvailableTranslaters(pm);
		for (String id : availableTranslaters.keySet()) {
			String label = availableTranslaters.get(id);
			String entry = "";
			if (label != null && !label.isEmpty())
				entry = label + " (" + id + ")";
			else
				entry = id;
			translater.add(entry);
			translaterids.add(id);
		}
		
		if (translaterids.size() == 1)
			translater.select(0);
	}
	
	/**
	 * Validate the UI to notify the user when something is erroneous.
	 */
	private void validate() {
		String mgm = megamodel.getText();
		int pmsel = processmodel.getSelectionIndex();
		int trsel = translater.getSelectionIndex();
		
		if (mgm.length() == 0)
			setErrorMessage("You must specify a megamodel.");
		else if (!ManagedMegaModel.isManaged(mgm))
			setErrorMessage("Specified megamodel does not exist.");
		else if (pmsel < 0 || pmsel >= pmnames.size())
			setErrorMessage("You must select a process model.");
		else if (trsel < 0 || trsel >= translaterids.size())
			setErrorMessage("You must select a translator.");
		else {
			setErrorMessage(null);
		}
		
		updateLaunchConfigurationDialog();
	}
	
	/**
	 * Determine if the launch configuration is valid.
	 */
	@Override
	public boolean isValid(ILaunchConfiguration launchConfig) {
		String mgm = megamodel.getText();
		int pmsel = processmodel.getSelectionIndex();
		int trsel = translater.getSelectionIndex();
		return mgm.length() > 0
			&& ManagedMegaModel.isManaged(mgm)
			&& pmsel >= 0 && pmsel < pmnames.size()
			&& trsel >= 0 && trsel < translaterids.size();
	}

	/**
	 * Name of the tab.
	 */
	@Override
	public String getName() {
		return "Enactment";
	}

	/**
	 * Initialize the UI with the given launch configuration.
	 */
	@Override
	public void initializeFrom(ILaunchConfiguration conf) {
		try {
			String mgm = conf.getAttribute(ProcessModelLaunchConfigurationAttributes.MEGAMODEL, "");
			String pm = conf.getAttribute(ProcessModelLaunchConfigurationAttributes.PROCESS_MODEL, "");
			String transid = conf.getAttribute(ProcessModelLaunchConfigurationAttributes.TRANSLATER_ID, "");
			
			megamodel.setText(mgm);
			
			refreshProcessModels();
			
			int id = pmnames.indexOf(pm);
			if (id >= 0 && id < processmodel.getItemCount()) processmodel.select(id);
			
			refreshTranslaters();
			id = translaterids.indexOf(transid);
			if (id >= 0 && id < translater.getItemCount()) translater.select(id);
		} catch (CoreException e) {
		}
	}

	/**
	 * Set the attributes of the launch configuration with the UI.
	 */
	@Override
	public void performApply(ILaunchConfigurationWorkingCopy conf) {
		if (conf == null || !isValid(conf))
			return;
		
		conf.setAttribute(ProcessModelLaunchConfigurationAttributes.MEGAMODEL, megamodel.getText());
		conf.setAttribute(ProcessModelLaunchConfigurationAttributes.PROCESS_MODEL, pmnames.get(processmodel.getSelectionIndex()));
		conf.setAttribute(ProcessModelLaunchConfigurationAttributes.TRANSLATER_ID, translaterids.get(translater.getSelectionIndex()));
	}

	/**
	 * Set default values for the UI.
	 */
	@Override
	public void setDefaults(ILaunchConfigurationWorkingCopy conf) {
	}

}
