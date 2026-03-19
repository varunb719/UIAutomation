package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J033 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Baton does not generate PDF  when there is no task in the Recent Task page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J033");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_J033(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J033", 1);
		/**
		 *Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Delete all previous files in TP_Exports Folder in Downloads.
		 */
		String path = "C:" + File.separator + "Users" + File.separator + System.getProperty("user.name")+File.separator + "Downloads" + File.separator + "TP_Exports";
		File file = new File(path);
		if(file.exists()){
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
			File[] initialfiles = file.listFiles();
			if(initialfiles != null && initialfiles.length == 0) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : File has been Deleted. ", 1);
			} else {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Files at location has not been Deleted, hence halting the test case execution. ", 1);
				return;
			}
		}
		/** Click on PDF Icon on TASKS Page. **/
		Navigator.navigateTo("TASKS");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("pdf") && null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("exportAsPDF")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF Icon on TASKS Home Page. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 *Navigate to the TP_Exports Folder to check if any file is downloaded.
		 */
		int flag =1;
		File verifyFile = new File(path);
		if(verifyFile.exists()) {
			File[] files = verifyFile.listFiles();
			if(files != null && files.length == 0) {
				flag =1;
			} else {
				flag =0;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton does not generate PDF  when there is no task in the Recent Task page.", 1, "EQ", flag,1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J033", 1);
	}
}