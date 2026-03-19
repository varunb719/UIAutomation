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

public class POS_GUI_AA12 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Working of �Delete All Tasks� button.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AA12, POS_GUI_AA13");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_AA12(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AA12.", 1);

		// To schedule a file.
		Vector verifyFileParams = new Vector();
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

		this.adminActions("Delete All Tasks");

		HashMap<String, HashMap<String, String>> map = MonitorTask.accessMonitorTask().getSummarizeResult();

		// Try to delete All Tasks.
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("All Tasks");
		WebUtility.accessWebUtility().refreshBrowser();

		MonitorTask.accessMonitorTask().adminAction("Delete All Tasks");

		int flag = 0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
			if (elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Summarize Result")) && elem.getAttribute("class").contains("testplanBtnDisabled")) {
				flag = 1;
				break;
			}
		}

		System.out.println("MAP IS :: " + map);

		int flag1 = 0;
		if (!map.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Finished")).equals("0")) {
			flag1 = 1;
		}

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] :  Working of �Delete All Tasks� button found to be correct successfully", 1,
				"EQ", (flag == 1 && flag1 == 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_AA12.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	private void adminActions(String action) {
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
			System.out.println(e);
			System.out.println(e.getText());
			if (e.getText().equals(action)) {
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