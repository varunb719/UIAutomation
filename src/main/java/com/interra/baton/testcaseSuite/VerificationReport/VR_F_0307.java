package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_F_0307 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that user is not able to ignore \"Info\" severity using \"Ignore Selected Errors\"");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0307, VR_F_0308");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_F_0307(Browser browser) {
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

		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()
				+ "/batonDump/TestPlan/POS_GUI_I242 Info Severity.xml";
		try {
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
		} catch (Exception e) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan not get import. Reason : " + e.getMessage(), 1,
					"EQ", 0, 1);
			return;
		}
		Browser.getBrowserInstance().delay(30);
		/** Schedule file */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String filepath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/GXFStreams/Profile.gxf";

		/** Schedule a file. **/
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("POS_GUI_I242 Info Severity");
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
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Profile.gxf");
			VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		 /** Ignore All error. **/
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		 /** Click on Action Review **/
		 String xpath = "//td[@title='Info']//following::img[@src='/resource/image/new_image/vreport/erroractions/dots-three-vertical.png'][1]";
		 WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
		 
		 List<WebElement> list = new ArrayList<>();
		 list = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//table[@widgetid='3_errorActionsMenu']"));
		 int flag = 0;
		 for(WebElement el:list) {
			 if(el.isDisplayed()) {
				 System.out.println(el.getText());
				 if(el.getText().toString().contains("Ignore this error")) {
					 flag = 1;
				 }
				 }
			 }
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Info severity cannot be ignored",1,"EQ",flag, 0);
		 /** VR_F_308 **/ 
		 String Xpath = "//div[@class='trackErrorActionIcon light']";
		 /** Click on stream error action **/
		 WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath)));
		 /** Click on ignore error **/
		 WebElement el = SuiteUtility.accessSuiteUtility().getSpanWithclass("ignoreErrorIcon");
		 WebUtility.accessWebUtility().clickElement(el);
		 Browser.getBrowserInstance().delay(2);
		 String xp = "//td[contains(text(),\"Video Description\")]";
		 
		 List<WebElement> videoElement = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xp));
		 flag = 0;
		 for(WebElement e : videoElement) {
			 if(e.isDisplayed()) {
				 flag = 1;
			 }
		 }
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Errors are ignored",1,"EQ",flag, 0);
		 /** Click on stream error action **/
		 WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath)));
		 /** Click on restore error **/
		 WebElement restoreError = SuiteUtility.accessSuiteUtility().getSpanWithclass("restoreErrorIcon");
		 WebUtility.accessWebUtility().clickElement(restoreError);
		 Browser.getBrowserInstance().delay(2);
		 String xp1 = "//td[contains(text(),\"Video Description\")]";
		 List<WebElement> videoElementafterRestore = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xp));
		 flag = 0;
		 for(WebElement e : videoElementafterRestore) {
			 if(e.isDisplayed()) {
				 flag = 1;
			 }
		 }
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Errors are restored",1,"EQ",flag, 1);
		 /** VR_F_317**/ 
		 String xp2 = "//td[text()='MPEG2 Video']/following::img[@src='/resource/image/new_image/vreport/erroractions/dots-three-vertical.png'][1]";
		 WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xp2)));
		 Browser.getBrowserInstance().delay(2);
		 WebElement el2 = SuiteUtility.accessSuiteUtility().getSpanElementText("Ignore this error");
		 WebUtility.accessWebUtility().clickElement(el2);
		 Browser.getBrowserInstance().delay(2);
		 String xp3 = "//td[contains(text(),\"MPEG2 Video\")]";
		 WebElement MpegVideo = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xp3));
		 flag = 0;
			 if(MpegVideo.isDisplayed()) {
				 flag = 1;
			 }
		 
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Error is ignored",1,"EQ",flag, 0);
		 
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
