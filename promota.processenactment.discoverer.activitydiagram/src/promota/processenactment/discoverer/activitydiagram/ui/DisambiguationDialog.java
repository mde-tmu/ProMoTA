/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.discoverer.activitydiagram.ui;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.eclipse.jface.dialogs.IDialogConstants;
import org.eclipse.jface.dialogs.IMessageProvider;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.dialogs.TitleAreaDialog;
import org.eclipse.jface.window.Window;
import org.eclipse.swt.SWT;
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
import org.eclipse.ui.PlatformUI;
import org.eclipse.uml2.uml.ActivityEdge;
import org.eclipse.uml2.uml.ActivityNode;
import org.eclipse.uml2.uml.Element;
import org.eclipse.uml2.uml.NamedElement;
import org.eclipse.uml2.uml.ObjectFlow;
import org.eclipse.uml2.uml.ObjectNode;
import org.eclipse.uml2.uml.Pin;

import ca.magic.processenactment.MgM.TransformationInOut;

/**
 * Small UI shell that asks the user to lift the ambiguity of a mapping.
 * Typically, if an action node has at least two pins of the same meta-model (and so that the
 * corresponding transformation has at least two in/out of the same meta-model) the actual
 * mapping cannot be decided; so it is asked by the user through this dialog.
 */
public class DisambiguationDialog extends TitleAreaDialog {
	private static final String DIALOG_TITLE = "Discovery - Disambiguation";
	private static final String NO_CONF_SELECTED = "No configuration selected.";
	
	private Pin pin;
	private List<TransformationInOut> inouts = new ArrayList<>();
	private TransformationInOut mapping = null;
	private Combo configuration;
	
	/**
	 * Build the dialog.
	 * @param parent parent of the dialog
	 * @param pin pin that can be mapped to several in/outs
	 * @param inouts in/outs the pin can be mapped to
	 */
	public DisambiguationDialog(Shell parent, Pin pin, Collection<TransformationInOut> inouts) {
		super(parent);
		this.pin = pin;
		this.inouts.addAll(inouts);
	}
	
	/**
	 * Get the one in/out the user thinks it corresponds to the pin
	 * @return
	 */
	public TransformationInOut getMapping() {
		return mapping;
	}
	
	@Override
    public void create() {
        super.create();
        setTitle(DIALOG_TITLE);
        setMessage(NO_CONF_SELECTED, IMessageProvider.ERROR);
        Button okButton = getButton(IDialogConstants.OK_ID);
        if (okButton != null) okButton.setEnabled(false);
    }
	
	@Override
	protected void okPressed() {
		mapping = inouts.get(configuration.getSelectionIndex());
		super.okPressed();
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
		
		GridLayout mainLayout = new GridLayout(1, false);
		mainLayout.marginHeight = 10;
		mainLayout.marginWidth = 10;
		container.setLayout(mainLayout);
		
		GridData fillData = new GridData();
		fillData.horizontalAlignment = SWT.FILL;
		fillData.grabExcessHorizontalSpace = true;
		fillData.heightHint = 20;
		
		// Info
		Label info = new Label(container, SWT.NONE);
		info.setText("Please select the corresponding transformation configuration for pin " + pin.getQualifiedName() + ":");
		info.setLayoutData(fillData);
		
		// Create every component
		SelectionListener globalListener = new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) { validate(); }
			@Override
			public void widgetSelected(SelectionEvent arg0) { validate(); }
		};
		
		ArrayList<String> itemList = new ArrayList<>();
		for (TransformationInOut tio : inouts) {
			StringBuilder builder = new StringBuilder();
			builder.append(tio.getReference());
			builder.append(" : ");
			builder.append(tio.getMetamodel().getName());
			itemList.add(builder.toString());
		}
		String items[] = itemList.toArray(new String[itemList.size()]);
		
		configuration = new Combo(container, SWT.READ_ONLY | SWT.DROP_DOWN);
		configuration.setLayoutData(fillData);
		configuration.setItems(items);
		configuration.addSelectionListener(globalListener);
		
		return area;
	}
	
	private void validate() {
		Button okButton = getButton(IDialogConstants.OK_ID);
        
		if (configuration.getSelectionIndex() == -1) {
			setMessage(NO_CONF_SELECTED, IMessageProvider.ERROR);
			if (okButton != null) okButton.setEnabled(false);
		} else {
			setMessage("", IMessageProvider.NONE);
			if (okButton != null) okButton.setEnabled(true);
		}
	}
	
	private static String getName(ObjectNode node) {
		StringBuilder sb = new StringBuilder();
		if (node instanceof Pin) {
			Element c = node.getOwner();
			if (c instanceof NamedElement) {
				sb.append('\'');
				sb.append(((NamedElement)c).getName());
				sb.append('\'');
				sb.append("::");
			}
		}
		sb.append('\'');
		sb.append(node.getName());
		sb.append('\'');
		return sb.toString();
	}
	
	/**
	 * Standalone static function for opening the dialog with relevant parameters.
	 * @param parent parent shell (if null, active shell is taken)
	 * @param pin pin for which there is an ambiguity
	 * @param inouts possible mappings
	 * @return actual correct mapping
	 */
	public static TransformationInOut dialog(Shell parent, Pin pin, Collection<TransformationInOut> inouts) {
		Shell shell = parent;
		
		if (shell == null)
			shell = PlatformUI.getWorkbench().getActiveWorkbenchWindow().getShell();
		
		String connection = "nothing";
		List<ActivityNode> connectedNodes = new ArrayList<>();
		List<String> connectedNodesName = new ArrayList<>();
		
		for (ActivityEdge ae : pin.getOutgoings())
			if (ae instanceof ObjectFlow)
				connectedNodes.add(ae.getTarget());
		for (ActivityEdge ae : pin.getIncomings())
			if (ae instanceof ObjectFlow)
				connectedNodes.add(ae.getSource());
		
		for (ActivityNode an : connectedNodes) {
			if (an instanceof ObjectNode)
				connectedNodesName.add(getName((ObjectNode)an));
		}
		
		if (!connectedNodesName.isEmpty())
			connection = String.join(",", connectedNodesName);
		
		MessageDialog confirm = new MessageDialog(
			shell, "Discovery - Disambiguation", null,
			"Pin " + getName(pin) + " (connected to " + connection + ") can be mapped to several transformation configuration.\n" +
			"If you want to pursue the discovery, you must map this pin manually to the correct configuration.\n" +
			"Proceed with manual mapping?",
			MessageDialog.WARNING,
			new String[] {
				"Proceed",
				"Abort"
			}, 0
		);
		
		TransformationInOut tio = null;
		if (confirm.open() == 0) {
			DisambiguationDialog dialog = new DisambiguationDialog(shell, pin, inouts);
			int result = dialog.open();
			if (result == Window.OK)
				tio =  dialog.getMapping();
		}
		return tio;
	}
}
