package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_B_0001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that a Proper Verification Report is "
				+ "generated for All Scheduled Files Whose Verification has Been "
				+ "Completed Validation of Summary Tab");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "VR_B_0001");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public VR_B_0001 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_B_0001.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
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
		Browser.getBrowserInstance().delay(20);
		// To abort the files.
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
		String[] TaskName = { "TBS_20111201-1200_Home Improvement.mpg" };
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (String Task : TaskName) {
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicking done on the  < Abort > Button....", 1, "EQ", WebUtility.accessWebUtility().selectPopupFormButton(wb, "abortbtn") == 1 ? 1 : 0, 1);
		
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement objSpan : popup.findElements(By.tagName("span"))) {
			if (objSpan.getAttribute("class").contains("dijitButtonText")
					&& (objSpan.getText() != null && objSpan.getText().equals(SuiteUtility.accessSuiteUtility().getValue("OK")))) {
				
				WebUtility.accessWebUtility().clickElement(objSpan);
				break;
			}
		}
		
		//Schedule Large Tasks
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/FranceTV");
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(30);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/NRK");
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}


//		Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/example.mxf";
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		Vector verifyFileParams1 = new Vector();
//		verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
//		verifyFileParams1.addElement("");
//		verifyFileParams1.addElement("High");
//		verifyFileParams1.addElement(Path);
//		/*******************************************************************/
//		try {
//			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
//		} catch (Exception e2) {
//			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
//					1);
//			return;
//		}
		
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Queue");

		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "File", "CheckBox", "ON", "Backward");
		
		//To click on the cancel button
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Cancel"))) {
				this.objBrowser.objTLM.addReport(" Clicked on Cancel button.hmm", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		WebElement options = SuiteUtility.accessSuiteUtility().getBatonPopup();

		WebUtility.accessWebUtility().selectPopupFormButton(options, "okButton");

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		HashMap<String, HashMap<String, String>> map = MonitorTask.accessMonitorTask().getSummarizeResult();

		TLM.accessTLM().addReport("MAP GOT IS ::: " + map, 1);
		
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("All Tasks");

		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elem.getAttribute("class").trim().equals("content link") && elem.getAttribute("name").trim().equals("Cancelled")) {
				if(elem.getText().contains(map.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Cancelled")))) {
					this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Current Cancelled Tasks are :  " + elem.getText(), 1);
					
					flag++;
				}
			}
			if(elem.getAttribute("class").trim().equals("content link") && elem.getAttribute("name").trim().equals("Finished")) {
				if(elem.getText().contains(map.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Finished")))) {
					this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Current Finished Tasks are :  " + elem.getText(), 1);
				
					
					flag++;
					
				}
			}
			if(elem.getAttribute("class").trim().equals("content link") && elem.getAttribute("name").trim().equals("Aborted")) {
				if(elem.getText().contains(map.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Aborted")))) {
					this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Current Aborted Tasks are :  " + elem.getText(), 1);
					flag++;
				}
			}
		}
		
		TLM.accessTLM().addReport("FLAG GOT IS ::: " + flag, 1);
		
		
		TLM.accessTLM().addReport(
				" [ REPORT | TestCase ] :  All counts for Task in progress,Task in Queue,Aborted,Can celled,Total Tasks,Task Finished should match from All tasks tab count.",
				1, "EQ", flag, 3);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_B_0001.", 1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}