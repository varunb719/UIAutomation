package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0318 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify \"Comment on Selected Errors\" , \"Ignore Selected Errors\" , \"Restore Selected Errors\" works for multiple errors for eyeball qc");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0307, VR_F_0308");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_F_0318(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0197.", 1);

//		Navigator.navigateTo("PLANNER");
//		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "Test Global Test Plan");
//		Browser.getBrowserInstance().delay(10);
//		TestplanNew.accessTestplanNew().openTestplan("Test Global Test Plan");
//		/**
//		 * Click on any of Eyeball QC check.
//		 */
//		Testplan.accessTestplan().selectTestplanSection("Audio");
//		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
//		ArrayList<String> value = new ArrayList<String>();			
//			value.add("Check");
//			map1.put("AV Sync", value);
//			Testplan.accessTestplan().selectCheckForEyeBallQC(map1);
//		/**
//		 * Click on Save Changes.
//		 */
//		 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
		Navigator.navigateTo("TASKS");
		/** Schedule file */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String filepath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/bodyguard.mp4";

		/** Schedule a file. **/
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Test Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(filepath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		/** Wait for task finished. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("bodyguard.mp4");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		 /** Ignore All error. **/
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
//		 VerificationReport.accessVerificationReport().ignoreActions("All Errors");
		 /** Add Eye ball QC Error. **/
		 Map<String, Map<String, String>> Data = new HashMap<String, Map<String, String>>();
		 Map<String, String> map7 = new HashMap<String, String>();
		 map7.put("Start Time:", "00:00:00:04");
		 map7.put("End Time:", "00:00:00:08");
		 map7.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		 map7.put("Description:", "Error for Mpeg");
		 map7.put("Comment:", "Comment for Mpeg");
		 Data.put("AV Sync", map7);
		 VerificationReport.accessVerificationReport().addEyeBallQCReview(Data);
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		 String Xpath = "//para[text()='AAC Audio (ID=2)']/following::div[@class='trackErrorActionIcon']";
		 /** Click on stream error action **/
		 WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath)));
		 /** Click on ignore error **/
		 WebElement el = SuiteUtility.accessSuiteUtility().getSpanWithclass("ignoreErrorIcon");
		 WebUtility.accessWebUtility().clickElement(el);
		 Browser.getBrowserInstance().delay(2);
		 WebElement videoElement = SuiteUtility.accessSuiteUtility().getTDWithtext("Audio Quality");
		 int flag = 0;
		 if(videoElement.isDisplayed()) {
			 flag = 1;
		 }
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : eyeball qc Errora are ignored",1,"EQ",flag, 0);
		
		 String Xpath2 = "//para[text()='AAC Audio (ID=2)']/following::div[@class='trackErrorActionIcon']";
		 /** Click on stream error action **/
		 WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath2)));
		 WebElement restoreEl = SuiteUtility.accessSuiteUtility().getSpanWithclass("restoreErrorIcon");
		 WebUtility.accessWebUtility().clickElement(restoreEl);
		 Browser.getBrowserInstance().delay(2);
		 WebElement videoElement1 = SuiteUtility.accessSuiteUtility().getTDWithtext("Audio Quality");
		  flag = 0;
		 if(videoElement1.isDisplayed()) {
			 flag = 1;
		 }
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : eyeball qc Errora are ignored",1,"EQ",flag, 1);
		 String Xpath1 = "//para[text()='AAC Audio (ID=2)']/following::div[@class='trackErrorActionIcon']";
		 /** Click on stream error action **/
		 WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath1)));
		 WebElement commentel = SuiteUtility.accessSuiteUtility().getSpanWithclass("addCommentIcon");
		 WebUtility.accessWebUtility().clickElement(commentel);
		 Browser.getBrowserInstance().delay(2);
		 Browser.getBrowserInstance().getDriverInstance().switchTo().frame("dijit_Editor_0_iframe");
		 WebElement e = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@id='dijitEditorBody']"));
		 e.click();
		 e.sendKeys("Eyeball qc errors are ignored.");
		 Browser.getBrowserInstance().delay(2);
		 WebElement submit = SuiteUtility.accessSuiteUtility().getAnchorTagwithText("Submit");
		 WebUtility.accessWebUtility().clickElement(submit);
		 VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		 /** Validate through audit trail. **/
			HashMap<String , HashMap<String , String >> validate1 = 
					VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		 System.out.println("error is added");
		 
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0197.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
