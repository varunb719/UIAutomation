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

public class VR_C_0280 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<VR_C_0280 : Verify 'Scene Change' thumbnails is displayed properly  for 4K Stream.>");
		attributeMap.put("JIRA_ID", "BTN-34636");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0280");
		attributeMap.put("SVN_REVISION","95667");	
	}
	public VR_C_0280 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0280", 1);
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
			Testplan.accessTestplan().importTestplan("VR_C_0271_Shot_Transition.xml");
		}catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Exception while removing and importing test plan.", 1);
		}
		/***Schedule a file**/
		String Path1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression" + File.separator + "Baton_Regression_AEArea" + File.separator + "BatonArea" + File.separator + "Test_Streams" + File.separator+ "AE_Area" + File.separator +"4KStreams" + File.separator + "4K_Out.265";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_C_0271_Shot_Transition");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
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
		VerificationReport.accessVerificationReport().openVRInNewWindow("4K_Out.265");
		Browser.getBrowserInstance().delay(5);
		for(String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		Browser.getBrowserInstance().delay(5);
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(5);
		/**Click on HEVC Video on side container**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("VR_PROFILE_TREE").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dijitTreeLabel") && elem.getText().trim().contains("HEVC Video")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on HEVC Video in side container", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/***Navigate to Scene Change Tab.**/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Scene Change");
		Browser.getBrowserInstance().delay(10);
		int flag =0;
		/***Check for smaller thumbnails**/
		flag =0;
		String src = "";
		int tooltip = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("SCENECHANGECONTAINER").getElementObj())) {
			if(null != elem.getAttribute("alt") && elem.getAttribute("alt").contains("Timecode 00:00:02:24") && elem.isDisplayed()) {
				flag=1;
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Smaller Thumbnail.", 1,"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				src = elem.getAttribute("src").trim().toString();
				Browser.getBrowserInstance().delay(2);
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				Browser.getBrowserInstance().delay(2);
				tooltip = SuiteUtility.accessSuiteUtility().verifyToolTipText("Timecode 00:00:02:24");
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smaller thumbnails are getting displayed.", 1, "EQ", flag, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Tooltip on Smaller thumbnail is getting displayed.", 1, "EQ", tooltip, 1);
		int displayed =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("SCENECHANGECONTAINER").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("largethumbnail") && elem.getAttribute("src").contains(src)) {
				displayed++;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Large Thumbnail is getting displayed on clicking small thumbnail.", 1, "EQ", displayed, 1);
		if(Browser.getBrowserInstance().getDriverInstance().getWindowHandle() != parentwindow) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0280.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/**Delete the imported test plan**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_C_0271_Shot_Transition", null);
	}
}