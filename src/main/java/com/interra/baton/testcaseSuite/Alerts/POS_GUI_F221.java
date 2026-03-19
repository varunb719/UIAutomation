package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F221 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user can give long name while creating an email template.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F221 , POS_GUI_F220");
		attributeMap.put("SVN_REVISION", "66094");
	}

	public POS_GUI_F221 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F221.", 1);
		String Name = "Template221_abcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcde";
		String Long_Description = "Template221_abcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcde" 
				+ "Template221_abcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcde";
		/**  Create new Email alert template. */
		Alerts.accessAlerts().addEmailAlertTemplate(Name);
		List<String> Description = new ArrayList<String>();
		Description.add(Long_Description);
		HashMap <String,List<String>> data1 = new HashMap<String,List<String>>();
		data1.put("Description", Description);
        Alerts.accessAlerts().editEmailAlertTemplate(Name,data1);
		/** Delete Email Alert Template. */
		List<String> array = new ArrayList<String>();
		array.add(Name);
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F221.", 1);
		
	}

}
