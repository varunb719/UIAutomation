package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0625 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that in VR �Start Timecode� column should be there instead of the �Timecode� column.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0625");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0625(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0625 ...",
				1);

//		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
//				+ "\\MXFStreams\\10 minutes.mxf","Global Test Plan" ,"Normal");
		/**  Schedule file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Vector verifyFileParams1 = new Vector();
			verifyFileParams1.addElement("Global Test Plan");
			verifyFileParams1.addElement("");
			verifyFileParams1.addElement("High");
			verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "\\MXFStreams\\10 minutes.mxf");
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			}
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		
		WebElement form = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE").getElementObj();
		
		List<String> list = new ArrayList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			if (null != elm.getAttribute("role")) {
				if (!elm.getText().equals("")) {
					list.add(elm.getText());
				}
			}
		}
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		Browser.getBrowserInstance().delay(5);
		
		int flag = 0;
		for(String str : list){
			if(str.trim().equals("Start")){
				flag = 1;
				break;
			}
		}
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : TimeCode has been successfully replaced by start in Errors of VR... ", 1,
				"EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0625", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}