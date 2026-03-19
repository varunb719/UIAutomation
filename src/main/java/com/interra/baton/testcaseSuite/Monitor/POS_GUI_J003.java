package com.interra.baton.testcaseSuite.Monitor;

import java.io.IOException;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J003 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on clicking  �Delete� button, all the selected tasks delete successfully.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J003");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_J003 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J003.",1);
		
		//To schedule a file.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/GXFStreams/trailer.gxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		//To delete the scheduled file.
//		SuiteUtility.accessSuiteUtility().selectMenuTab(SuiteUtility.accessSuiteUtility().getValue("TASKS"), 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(10);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(4);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "trailer.gxf", "CheckBox", "ON", "Backward");

		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();

//		WebUtility.accessWebUtility().selectPopupFormButton(wb, "deletebtn");
		
		WebUtility.accessWebUtility().selectPopupFormButton(wb, SuiteUtility.accessSuiteUtility().getValue("Delete"));

		WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		
		TLM.accessTLM().addReport(" Click on OK Button successfully... ", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton") == 1 ? 1 : 0, 1);
			
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J003.",1);

	}
}