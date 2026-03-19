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

public class POS_GUI_AA3 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"To ensure the correctness of the information displayed on the Summarize result ->result summary table");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AA3, POS_GUI_AA15");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_AA3(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AA3.", 1);

		// // To schedule a file.
		Vector verifyFileParams = new Vector();
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/TestStreams/interrad.lic";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
//		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Mpeg1/layer1");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/GXF/Foxtel/296163103.gxf");
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/** Abort Some Running Tasks to have Abort count.**/
		Browser.getBrowserInstance().delay(20);
		MonitorTask.accessMonitorTask().adminAction("Abort All Running Tasks");
		WebUtility.accessWebUtility().refreshBrowser();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Mpeg1/layer1");
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**Wait for other tasks to finish **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().refreshBrowser();
		HashMap<String, HashMap<String, String>> map = MonitorTask.accessMonitorTask().getSummarizeResult();
		Browser.getBrowserInstance().getDriverInstance().navigate().refresh();

		TLM.accessTLM().addReport("MAP GOT IS ::: " + map, 1);

		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("All Tasks");

		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getAttribute("class").trim().equals("content link")
					&& elem.getAttribute("name").trim().equals("Failure")) {
				Browser.getBrowserInstance().delay(5);
				if (elem.getText().contains(map.get("Auto QC Result Summary").get(SuiteUtility.accessSuiteUtility().getValue("Failure")))) {
					flag++;
					System.out.println("Flag1");
				}
			}
			if (elem.getAttribute("class").trim().equals("content link")
					&& elem.getAttribute("name").trim().equals("Finished")) {
				Browser.getBrowserInstance().delay(5);
				if (elem.getText().contains(map.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Finished")))) {
					flag++;

					System.out.println("Flag2");
				}
			}
			System.out.println("Aborted = " + SuiteUtility.accessSuiteUtility().getValue("Aborted"));
			System.out.println("Aborted 1 "+ elem.getText());
			if (elem.getAttribute("class").trim().equals("content link")
					&& elem.getAttribute("name").trim().equals("Aborted")) {
				Browser.getBrowserInstance().delay(5);
				if (elem.getText().contains(map.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Aborted")))) {
					flag++;

					System.out.println("Flag3");
				}
			}
		}

		TLM.accessTLM().addReport("FLAG GOT IS ::: " + flag, 1);

		TLM.accessTLM().addReport(
				" [ REPORT | TestCase ] : To ensure the correctness of the information displayed on the Summarize result ->result summary table",
				1, "EQ", flag, 3);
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
}