package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0193 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that a user with admin rights can abort the review started by some other user while the report is closed.");
		attributeMap.put("JIRA_ID", "BTN-28449");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0193");
		attributeMap.put("SVN_REVISION", "63609");
		attributeMap.put("Edition", "NotStandard");
	}

	public VR_F_0193(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0193.", 1);

		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Err_Omkara.mp3");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		Home.accessHome().batonLogout(1);

		Home.accessHome().batonLogin("planner", "planner", 1);

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("Err_Omkara.mp3");

		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");

		VerificationReport.accessVerificationReport().ignoreActions("All Errors");

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

		Home.accessHome().batonLogout(1);

		Home.accessHome().batonLogin("admin", "admin", 1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");

		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB");
		WebElement wb = Elemantparse.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			try {
				if (elem.getAttribute("title").equals("Abort Review")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}
		for(WebElement elm : ElementParser.accessParser().getListOfElements("input",SuiteUtility.accessSuiteUtility().getBatonPopup())){
			if(null != elm.getAttribute("value") && elm.getAttribute("value").equals("Yes")){
				elm.click();
				break;
			}
		}
		/** To again login with viewer **/
		Home.accessHome().batonLogout(1);

		Home.accessHome().batonLogin("planner", "planner", 1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");

		int flag = 0;
		WebElement form = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();

		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", form)){
			if(elem.getText().contains("Start Review")){
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Admin was successfully able to abort the review started by the viewer..... ",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/ 
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for VR_F_0193.", 1);
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** To logout and login with admin. **/
    	Home.accessHome().batonLogout(1);
        Home.accessHome().batonLogin("admin","admin", 1);
	}
}