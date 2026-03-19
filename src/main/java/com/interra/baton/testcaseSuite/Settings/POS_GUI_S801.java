package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.controller.RootState;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S801 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "verify that users with admin should also have rights to reset mail server through API.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S801");
	}

	public POS_GUI_S801(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	TreeMap<String, String> SMTP_ServerMAP = new TreeMap<String, String>();

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_S801.", 1);
		RootState.accessRootState().changeSMTPServerSettings();
		String returnMsg = RestApiCaller.accessRestApiCaller().EnableOrDisableSMTPServer("reset", null);
		System.out.println(returnMsg);
		TLM.accessTLM().addReport(" [ SETTINGS | POS_GUI_S597 ] : XLS is not showing  [Comments and Ratings ].....", 1, "EQ",
				returnMsg.equals("reset SMTP server.") ? 1 : 0, 1);
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S801.", 1);
		RootState.accessRootState().changeSMTPServerSettings();
	}
}
