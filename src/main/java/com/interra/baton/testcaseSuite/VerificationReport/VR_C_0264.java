package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_C_0264 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<VR_C_264 : Verify that 'Scene Change' thumbnails are getting displayed if video node has sub track for 'Closed Caption'.>" +
									"<VR_C_265 : Verify information shown for large thumbnail of 'Scene Change'.>");
		attributeMap.put("JIRA_ID", "BTN-34636");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0264,VR_C_0265");
		attributeMap.put("SVN_REVISION","95580");	
	}
	public VR_C_0264 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0264", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Import a test plan**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Testplan.accessTestplan().importTestplan("VR_C_0261_Shot_Transition.xml");
		}catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception while removing and importing test plan.", 1);
		}
		/***Schedule a file**/
		String Path1 = SuiteUtility.accessSuiteUtility().get88Location() + File.separator + "JiraStreamArchive" + File.separator + "BTN" + File.separator +"2018" + File.separator + "Echostar technology" + File.separator + "BTN-32717" + File.separator + "KFTEST_110408nulls.mpg";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_C_0261_Shot_Transition");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		String parentwindow = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		/**Open Verification Report**/
		VerificationReport.accessVerificationReport().openVRInNewWindow("KFTEST_110408nulls.mpg");
		Browser.getBrowserInstance().delay(5);
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		Browser.getBrowserInstance().delay(5);
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(5);
		/**Click on H264 Video on side container**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("H264 Video")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on H264 Video in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/***Navigate to Scene Change Tab.**/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Scene Change");
		Browser.getBrowserInstance().delay(5);
		int flag =0;
		String src = "";
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("SCENECHANGECONTAINER").getElementObj())) {
			if(null != elem.getAttribute("alt") && elem.getAttribute("alt").contains("Timecode 11:18:00;10") && elem.getAttribute("src").contains("jpg")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on one small thumbnail. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				src = elem.getAttribute("src").toString().trim();
				break;
			}
		}
		int displayed =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("SCENECHANGECONTAINER").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("largethumbnail") && elem.getAttribute("src").contains(src)) {
				displayed++;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Large Thumbnail is getting displayed on clicking small thumbnail.", 1, "EQ", displayed, 1);
		/**Verify that small thumbnail is present as largethumbnail**/
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("para", 
				ElementParser.accessParser().processElementAsForm("SCENECHANGECONTAINER").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("numbertext") && elem.getText().contains("Scene 1/138")) {
				flag++;
			}
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("timecode-caption") && elem.getText().contains("Timecode 11:18:00;10")) {
				flag++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Information shown for large thumbnail of 'Scene Change' ", 1, "EQ", flag, 2);
		if(Browser.getBrowserInstance().getDriverInstance().getWindowHandle() != parentwindow) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0264.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/**Delete the imported test plan**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_C_0261_Shot_Transition", null);
	}
}