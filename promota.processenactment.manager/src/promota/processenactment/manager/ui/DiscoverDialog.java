/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.manager.ui;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.eclipse.core.commands.ExecutionEvent;
import org.eclipse.jface.dialogs.IDialogConstants;
import org.eclipse.jface.dialogs.IMessageProvider;
import org.eclipse.jface.dialogs.TitleAreaDialog;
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
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;

import ca.magic.processenactment.discoverer.DiscovererFactory;
import ca.magic.processenactment.manager.ManagedMegaModel;

/**
 * Dialog to ask the user for the parameters of the discovery, namely:
 *  - the megamodel in which to register the discovered resource(s)
 *  - the discoverer that will be used to do so
 */
public class DiscoverDialog extends TitleAreaDialog {
	/**
	 * Dialog title.
	 */
	private final static String DIALOG_TITLE = "Register";

	/**
	 * Messages.
	 */
	private static final String UNEXISTING_MEGAMODEL_MESSAGE = "Megamodel does not exist.";
	private static final String NO_MEGAMODEL_MESSAGE = "You must specify a valid megamodel name.";
	private static final String NO_DISCOVERER_MESSAGE = "You must select a discoverer.";
	
	/**
	 * Last megamodel selected by the user. The same megamodel will be proposed to hem again
	 * (as she will be using the same megamodel, statistically).
	 */
	private static String lastmegamodel = "";
	
	/**
	 * The megamodel name.
	 */
	private String mgm;
	
	/**
	 * The discoverer ID.
	 */
	private String disco;
	
	/**
	 * List of the IDs of the discoverers.
	 */
	private List<String> discovererIdList = new ArrayList<>();
	
	/**
	 * Object being discovered (inside an ExecutionEvent).
	 */
	private ExecutionEvent target;
	
	/**
	 * Text area for specifying the megamodel.
	 */
	private Text megamodel;
	
	/**
	 * Combo box for selecting the discoverer.
	 */
	private Combo discoverer;
	
	/**
	 * Cstr.
	 * @param parent parent UI (the dialog is modal).
	 * @param target resource being discovered.
	 */
	public DiscoverDialog(Shell parent, ExecutionEvent target) {
		super(parent);
		this.target = target;
	}
	
	@Override
    public void create() {
        super.create();
        setTitle(DIALOG_TITLE);
    }
	
	@Override
	protected void okPressed() {
		mgm = megamodel.getText();
		disco = discovererIdList.get(discoverer.getSelectionIndex());
		lastmegamodel = mgm;
		super.okPressed();
	}
	
	/**
	 * Get the selected megamodel.
	 * @return the mnemonic of the selected megamodel
	 */
	public String getMegaModel() {
		return mgm;
	}
	
	/**
	 * Get the selected discoverer.
	 * @return the ID of the selected discoverer
	 */
	public String getDiscoverer() {
		return disco;
	}
	
	@Override
	public boolean isResizable() {
		return true;
	}
	
	@Override
	protected Control createDialogArea(Composite parent) {
		Composite area = (Composite)super.createDialogArea(parent);
		Composite container = new Composite(area, SWT.NONE);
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
		
		Label mgmLabel = new Label(container, SWT.NONE);
		mgmLabel.setText("Megamodel :");
		
		megamodel = new Text(container, SWT.BORDER_SOLID);
		megamodel.setLayoutData(fillData);
		megamodel.addModifyListener(new ModifyListener() {
			@Override
			public void modifyText(ModifyEvent arg0) {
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
		
		Label discoLabel = new Label(container, SWT.NONE);
		discoLabel.setText("Discoverer :");
		
		discoverer = new Combo(container, SWT.DROP_DOWN | SWT.READ_ONLY);
		discoverer.setLayoutData(spanData);
		discoverer.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) {
				validate();
			}

			@Override
			public void widgetSelected(SelectionEvent arg0) {
				validate();
			}
		});
		makeDiscovererList();
		
		if (ManagedMegaModel.isManaged(lastmegamodel))
			megamodel.setText(lastmegamodel);
		else
			lastmegamodel = "";
		
		validate();
		
		return area;
	}
	
	/**
	 * Determine if the dialog has been correctly filled up and disable the OK button
	 * if it not the case.
	 */
	private void validate() {
		String name = megamodel.getText();
		int selection = discoverer.getSelectionIndex();
		Button okButton = getButton(IDialogConstants.OK_ID);
		
		if (name.isEmpty()) {
			setMessage(NO_MEGAMODEL_MESSAGE, IMessageProvider.ERROR);
			if (okButton != null) okButton.setEnabled(false);
		} else if (!ManagedMegaModel.isManaged(name)) {
			setMessage(UNEXISTING_MEGAMODEL_MESSAGE, IMessageProvider.ERROR);
			if (okButton != null) okButton.setEnabled(false);
		} else if (selection < 0) {
			setMessage(NO_DISCOVERER_MESSAGE, IMessageProvider.ERROR);
			if (okButton != null) okButton.setEnabled(false);
		} else {
			setMessage("", IMessageProvider.NONE);
			if (okButton != null) okButton.setEnabled(true);
		}
	}
	
	/**
	 * Called when the browse button ("...") has been clicked. Allow the user to
	 * select a megamodel among the list of managed megamodel thanks to a dialog.
	 */
	private void setMegaModel() {
		ManagedMegaModelDialog mmmd = new ManagedMegaModelDialog(getShell());
		int result = mmmd.open();
		
		if (result == Window.OK) {
			megamodel.setText(mmmd.getSelectedMegaModel());
			validate();
		}
	}
	
	/**
	 * Refresh the list of discoverers.
	 */
	private void makeDiscovererList() {
		discoverer.removeAll();
		discovererIdList.clear();
		
		Map<String,String> extensionDisco = DiscovererFactory.getAvailableDiscoverers(target);
		for (String id : extensionDisco.keySet()) {
			String label = extensionDisco.get(id);
			discovererIdList.add(id);
			
			String entryLabel = "";
			
			if (label == null || label.isEmpty())
				entryLabel = id;
			else
				entryLabel = label + " (" + id + ")";
			
			discoverer.add(entryLabel);
		}
		
		if (discoverer.getItemCount() == 1)
			discoverer.select(0);
	}
}
