package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.DRM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I334 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that csv file should not be imported in DRM option if we import Common Encryption csv file in Sample AES option");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I334");
		attributeMap.put("SVN_REVISION", "82770");
	}

	public POS_GUI_I334 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I334.", 1);
		/** Goto DRM Page. **/
		DRM.accessDRM().goto_DRM_Page();
		/** Import .csv file for Sample AES. **/
		DRM.accessDRM().upload_CSV_File(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() 
		+ File.separator + "Baton" + File.separator + "Baton Customer" + File.separator + "JIRA" + File.separator 
		+ "Interra-DMG" + File.separator + "BTN-30117" + File.separator + "cnc.csv", "Sample AES");
	    int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("This is not a valid key file");
	    TLM.accessTLM().addReport(" REPORT | Toaster Msg ] : csv file should not be imported in DRM option if we import Common Encryption csv file in Sample AES option", 1, "EQ",flag,1);
	    SuiteUtility.accessSuiteUtility().closeBatonPopup();
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I334.", 1);
		}
}