package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F225 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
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
		attributeMap.put("SCENARIO", "<Verify that user is able to enter unicode "
				+ "characters in Email id in From and Reply To field..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F225,POS_GUI_F226,POS_GUI_F203 ");
		attributeMap.put("SVN_REVISION", "66094");
	}

	public POS_GUI_F225 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F225.", 1);
		/**  Create new Email alert template. */
		Alerts.accessAlerts().addEmailAlertTemplate("Template225뮻호뮻호123");
		List<String> Subject = new ArrayList<String>();
		Subject.add("뮻호뮻호뮻호뮻호");
		List<String> Description = new ArrayList<String>();
		Description.add("Description 뮻호뮻호뮻호뮻호.");
		List<String> Template = new ArrayList<String>();
		Template.add("Baton Default Report");
		List<String> Attachments = new ArrayList<String>();
		Attachments.add("PDF");
		Attachments.add("XLS");
		Attachments.add("BVR");
		HashMap <String,List<String>> data1 = new HashMap<String,List<String>>();
		data1.put("Subject", Subject);
		data1.put("Description", Description);
		data1.put("Report Template", Template);
		data1.put("Attachments", Attachments);
        Alerts.accessAlerts().editEmailAlertTemplate("Template225뮻호뮻호123",data1);
        /** Delete Email Alert Template. */
		List<String> array = new ArrayList<String>();
		array.add("Template225뮻호뮻호123");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F225.", 1);
		
	}

}
