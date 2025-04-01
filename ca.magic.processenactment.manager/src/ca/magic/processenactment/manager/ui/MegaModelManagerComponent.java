/*******************************************************************************
 * Part of the megamodel-driven process enactment project.
 * A <a href="http://users.encs.concordia.ca/~magic/">MAGIC</a> project.
 * 
 * @author Guillaume Dupont
 ******************************************************************************/
package ca.magic.processenactment.manager.ui;

import java.io.IOException;
import java.util.Collection;

import org.eclipse.jface.dialogs.ErrorDialog;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.dialogs.ProgressMonitorDialog;
import org.eclipse.jface.window.Window;
import org.eclipse.swt.SWT;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.events.SelectionListener;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.List;

import ca.magic.processenactment.loaders.ModelLoaderException;
import ca.magic.processenactment.loaders.ModelLoaderFactory;
import ca.magic.processenactment.manager.ManagedMegaModel;
import ca.magic.processenactment.manager.activator.Activator;
import ca.magic.processenactment.manager.utils.UIUtils;

/**
 * Convenient component made of a list widget holding every megamodel managed by
 * the plug-in as well as a + and - buttons for creating a new (resp. deleting) a
 * megamodel.
 */
public class MegaModelManagerComponent extends Composite {
	/**
	 * Size of the buttons.
	 */
	private static final int BUTTON_SIZE = 40;
	
	/**
	 * List component.
	 */
	private List list;
	
	/**
	 * Buttons.
	 */
	private Button add, rem;

	/**
	 * Cstr.
	 * @param parent parent composite
	 * @param style style for the widget
	 */
	MegaModelManagerComponent(Composite parent, int style) {
		super(parent, style);
		createComponent(parent);
	}
	
	/**
	 * Get the selected megamodel (or null if none).
	 * @return the selected megamodel
	 */
	public String getSelectedMegamodel() {
		if (list.getSelectionCount() == 0)
			return null;
		else
			return list.getItem(list.getSelectionIndex());
	}
	
	/**
	 * Append a SelectionListener, triggered whenever a megamodel is selected
	 * in the list.
	 * @param listener new listener
	 */
	public void addSelectionListener(SelectionListener listener) {
		list.addSelectionListener(listener);
	}
	
	/**
	 * Remove a previously registered listener.
	 * @param listener listener to remove
	 */
	public void removeSelectionListener(SelectionListener listener) {
		list.removeSelectionListener(listener);
	}
	
	/**
	 * Create the actual component.
	 * @param parent parent composite
	 */
	private void createComponent(Composite parent) {
		GridLayout mainLayout = new GridLayout(2, false);
		mainLayout.marginHeight = 0;
		mainLayout.marginWidth = 0;
		this.setLayout(mainLayout);
		
		createListWidget(this);
		createAddRemoveArea(this);
		
		refreshList(null);
	}
	
	/**
	 * Create the list widget.
	 * @param parent parent composite
	 */
	private void createListWidget(Composite parent) {
		list = new List(parent, SWT.SINGLE | SWT.BORDER_SOLID);
		GridData gd = new GridData();
		gd.horizontalAlignment = SWT.FILL;
		gd.verticalAlignment = SWT.FILL;
		gd.grabExcessHorizontalSpace = true;
		gd.grabExcessVerticalSpace = true;
		list.setLayoutData(gd);
		list.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) {}
			@Override
			public void widgetSelected(SelectionEvent arg0) {
				refresh();
			}
		});
	}
	
	/**
	 * Create the add and remove buttons.
	 * @param parent parent composite
	 */
	private void createAddRemoveArea(Composite parent) {
		Composite area = new Composite(parent, 0);
		GridData gld = new GridData();
		gld.widthHint = BUTTON_SIZE;
		area.setLayoutData(gld);
		
		GridLayout layout = new GridLayout(1, false);
		layout.marginHeight = 0;
		layout.marginWidth = 0;
		area.setLayout(layout);
		
		GridData addLd = new GridData();
		addLd.horizontalAlignment = SWT.CENTER;
		addLd.verticalAlignment = SWT.CENTER;
		addLd.heightHint = BUTTON_SIZE;
		addLd.widthHint = BUTTON_SIZE;
		
		add = new Button(area, 0);
		add.setText("+");
		add.setLayoutData(addLd);
		add.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) {
				addNewMegaModel();
			}
			@Override
			public void widgetSelected(SelectionEvent arg0) {
				addNewMegaModel();
			}
		});
		
		rem = new Button(area, 0);
		rem.setText("-");
		rem.setLayoutData(addLd);
		rem.addSelectionListener(new SelectionListener() {
			@Override
			public void widgetDefaultSelected(SelectionEvent arg0) {
				remMegaModel();
			}
			@Override
			public void widgetSelected(SelectionEvent arg0) {
				remMegaModel();
			}
		});
	}
	
	/**
	 * Append a new megamodel to the list of managed megamodels.
	 */
	private void addNewMegaModel() {
		NewMegaModelDialog dialog = new NewMegaModelDialog(this.getShell());
		dialog.create();
		int result = dialog.open();
		if (result == Window.OK) {
			ProgressMonitorDialog pmd = new ProgressMonitorDialog(getShell());
			pmd.setCancelable(false);
			pmd.open();
			try {
				ManagedMegaModel.create(dialog.getName(), Activator.PluginBasePath, ModelLoaderFactory.defaultFactory(), true, pmd.getProgressMonitor());
				refreshList(dialog.getName());
				refresh();
			} catch (IOException e) {
				ErrorDialog.openError(getShell(), "New MegaModel Error", "Cannot create new megamodel.", UIUtils.createMultiStatus(Activator.PLUGIN_ID, e.getMessage(), e));
			} catch (ModelLoaderException e) {
				ErrorDialog.openError(getShell(), "New MegaModel Error", "Cannot create new megamodel.", UIUtils.createMultiStatus(Activator.PLUGIN_ID, e.getMessage(), e));
			} finally {
				pmd.getProgressMonitor().done();
				pmd.close();
			}
		}
	}
	
	/**
	 * Remove the selected megamodel.
	 */
	private void remMegaModel() {
		String mgmName = list.getItem(list.getSelectionIndex());
		boolean confirm = MessageDialog.openConfirm(getShell(), "Delete MegaModel", "Do you really want to delete megamodel '" + mgmName + "'?");
		if (confirm) {
			ProgressMonitorDialog pmd = new ProgressMonitorDialog(getShell());
			pmd.setCancelable(false);
			pmd.open();
			try {
				ManagedMegaModel.getFromMnemonic(mgmName).delete(pmd.getProgressMonitor());
				refreshList(null);
			} catch (IOException e) {
				ErrorDialog.openError(getShell(), "Delete MegaModel Error", "Cannot delete megamodel.", UIUtils.createMultiStatus(Activator.PLUGIN_ID, e.getMessage(), e));
			} finally {
				pmd.getProgressMonitor().done();
				pmd.close();
			}
		}
		
		list.deselectAll();
		
		// Broadcast the event manually (at this point no element is selected)
		Event e = new Event();
		e.item = null;
		e.index = -1;
		e.detail = 0;
		e.x = -1;
		e.y = -1;
		list.notifyListeners(SWT.Selection, e);
	}
	
	/**
	 * Refresh the UI, enabling the remove button or disabling it whenever
	 * an item becomes selected or not.
	 */
	private void refresh() {
		if (list.getSelectionCount() == 0) {
			rem.setEnabled(false);
		} else {
			rem.setEnabled(true);
		}
	}
	
	/**
	 * Refresh the list.
	 * @param select if not null, select the specified megamodel
	 */
	private void refreshList(String select) {
		Collection<String> mgms = ManagedMegaModel.managedMegaModels();
		list.removeAll();
		int index = 0, selected = 0;
		for (String s : mgms) {
			list.add(s);
			if (s.equals(select))
				selected = index;
			index++;
		}
		
		if (!mgms.isEmpty()) {
			list.setSelection(selected);
			
			// Broadcast the event manually
			Event e = new Event();
			e.item = list;
			e.index = selected;
			e.detail = 0;
			e.x = -1;
			e.y = -1;
			list.notifyListeners(SWT.Selection, e);
		}
	}

}
