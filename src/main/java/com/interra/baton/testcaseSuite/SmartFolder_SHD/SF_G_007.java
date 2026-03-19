package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class SF_G_007 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that correct message is shown when user try to import some other xml or zip(testplan.xml).>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_G_007");
		attributeMap.put("SVN_REVISION","94922");
	}

	public SF_G_007(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_G_007 . ", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Delete all previous smart folders **/
		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in executing delete smart Folder API", 1);
		}
		/**Import the test Plan.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		Navigator.navigateTo("Smart Folders");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		/**Click on Import Button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("importSmartFolderButton") && elem.getText().contains("Import")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Import Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		WebElement import_popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(import_popup != null) {
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", import_popup)) {
				if(null != elem.getAttribute("type") && elem.getAttribute("type").contains("file") && elem.getAttribute("accept").contains("xml")) {
					elem.sendKeys(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/WarningTestPlan.xml");
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			import_popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", import_popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("importButton") && elem.getAttribute("value").contains("Import")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Import Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
			int validate = 0;
			validate = SuiteUtility.accessSuiteUtility().verifyToastContent("Error in importing Smart Folder");
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart Folder cannot be imported from test plan xml. ", 1, "EQ", validate, 1);
		} else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : EXCEPTION : Import Popup does not appear.", 1, "EQ", 1, 0);
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		/**Now validating the zip file.***/
		Browser.getBrowserInstance().delay(4);
		/**Click on Import Button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("button", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("importSmartFolderButton") && elem.getText().contains("Import")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Import Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		import_popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(import_popup != null) {
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", import_popup)) {
				if(null != elem.getAttribute("type") && elem.getAttribute("type").contains("file") && elem.getAttribute("accept").contains("xml")) {
					elem.sendKeys(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/TP_D_0100.zip");
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			import_popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", import_popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("importButton") && elem.getAttribute("value").contains("Import")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Import Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
			int validate = 0;
			validate = SuiteUtility.accessSuiteUtility().verifyToastContent("Error in importing Smart Folder");
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart Folder cannot be imported from zip file containing smart folder xmls. ", 1, "EQ", validate, 1);
		} else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : EXCEPTION : Import Popup does not appear.", 1, "EQ", 1, 0);
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Execution initiated for SF_G_007 .",1);
	}

}
