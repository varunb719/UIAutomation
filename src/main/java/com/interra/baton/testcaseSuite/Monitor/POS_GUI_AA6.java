package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AA6 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Working of �Abort All running  Tasks� button.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AA6, POS_GUI_AA7");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_AA6(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AA6.", 1);
		// Disable always reattempt Aborted task
		SuiteUtility.accessSuiteUtility().EnabledisableAlwaysReattemptAbortedTask(0);
		Vector verifyFileParams = new Vector();
		// To Schedule file.
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/Mpeg2TPTStreams/Turner/Nielsen/TBS_20111201-1200_Home Improvement.mpg";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Video Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Mpeg2");
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("All Tasks");
		
		MonitorTask.accessMonitorTask().adminAction("Abort All Running Tasks");
		Browser.getBrowserInstance().delay(5);
		HashMap<String, HashMap<String, String>> map = MonitorTask.accessMonitorTask().getSummarizeResult();
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Video Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Mpeg2");
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		Browser.getBrowserInstance().delay(5);

		
		WebUtility.accessWebUtility().refreshBrowser();
		this.adminActions("Abort All Running Tasks");
		
		HashMap<String, HashMap<String, String>> map1 = MonitorTask.accessMonitorTask().getSummarizeResult();

		System.out.println("MAP IS :: "+ map);
		
		System.out.println("MAP1 IS :: "+ map1);
		
		int flag = 0;
		if(map.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Aborted")).equals(map1.get("Task Status Summary").
				get(SuiteUtility.accessSuiteUtility().getValue("Aborted"))) && !map.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Finished"))
				.equals(map1.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Finished"))) ){
			flag = 1;
		}

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] :  Working of �Abort All running  Tasks� button found to be correct successfully",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_AA2.", 1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void adminActions(String action){
		SuiteUtility.accessSuiteUtility().EnabledisableAlwaysReattemptAbortedTask(1);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		for (WebElement element : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("adminactions")) {
				element.click();
				break;
			}
		}

		for (WebElement e : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj())) {
			if (e.getText().equals(SuiteUtility.accessSuiteUtility().getValue(action))) {
				Browser.getBrowserInstance().delay(2);
				e.click();
				WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
				TLM.accessTLM().addReport("Clicking done on the cancel " + " ....", 1, "EQ",
						WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "cancelButton") == 1 ? 1 : 0,
						1);
				return;

			}
		}
	}
}