package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_BE001 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private XmlRpcClient AdminBaton;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that tester should be able to register a HTTP content location with HTTP protocal with only mendatory field. And scheduling of MPEGDASH /HLS/TS file is working fine"
						+ "Verify that tester should be able to register a HTTP content location  with HTTP protocal, with  all the available field. And scheduling of MPEGDASH /HLS/TS file is working fine"
						+ "Verify that tester should be able to register a HTTP content location  with HTTP protocal, with  all the available field. And rescheduling/deleting is working fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BE001,POS_GUI_BE002,POS_GUI_BE006");
	}

	public POS_GUI_BE001(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BE001 ..... ", 1);
		int count = 0;
		
		// Go to Content Location Page
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		// Click on register button
		WebUtility.accessWebUtility().selectFormButton(null, "Register");
		// click on HTTP location
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("HTTP Server");
		// Validate cancel, Back, Test Connection and Register button are showing
		WebElement registerContentLocation = SuiteUtility.accessSuiteUtility()
				.getSpanElementText("Register Content Location");
		WebElement cancel = SuiteUtility.accessSuiteUtility().getSpanWithtitle("Cancel");
		WebElement back = SuiteUtility.accessSuiteUtility().getbuttonwithtext("Back");
		WebElement testConnection = SuiteUtility.accessSuiteUtility().getbuttonwithtext("Test Connection");
		WebElement register = SuiteUtility.accessSuiteUtility().getbuttonwithtext("Register");
		int flag = 0;
		if (registerContentLocation.isDisplayed() && cancel.isDisplayed() && back.isDisplayed()
				&& testConnection.isDisplayed() && register.isDisplayed()) {
			flag = 1;
		}
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_BE001 ] : A popup window appear with all required details.", 1,
				"EQ", flag, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();

		// HTTP all Details
		HashMap<String, String> httpDetails = new HashMap<String, String>();
		httpDetails.put("Host/IP *", SuiteUtility.accessSuiteUtility().getHTTPAddress());
		httpDetails.put("Port *", SuiteUtility.accessSuiteUtility().getHTTPPort());
		httpDetails.put("http", "Http");
		httpDetails.put("Username", "admin");
		httpDetails.put("Password", "admin");
		httpDetails.put("Task Limit", "5");
		// HTTP only mandatory details
		HashMap<String, String> httpDetailswithMnadatoryField = new HashMap<String, String>();
		httpDetailswithMnadatoryField.put("Host/IP *", SuiteUtility.accessSuiteUtility().getHTTPAddress());
		httpDetailswithMnadatoryField.put("Port *", SuiteUtility.accessSuiteUtility().getHTTPPort());
		httpDetailswithMnadatoryField.put("http", "Http");
		ArrayList<HashMap<String, String>> list = new ArrayList<>();
		list.add(httpDetails);
		list.add(httpDetailswithMnadatoryField);
		// pass all the required details
		for (HashMap<String, String> mp : list) {
			ContentLoc.accessContentLoc().gotoContentLocationPage();
			// Click on register button
			WebUtility.accessWebUtility().selectFormButton(null, "Register");
			// click on HTTP location
			SuiteUtility.accessSuiteUtility().clickOnDivWithText("HTTP Server");
			for (Map.Entry<String, String> m : mp.entrySet()) {
				if (m.getKey().contains("http")) {
					SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Https");
					WebElement el = SuiteUtility.accessSuiteUtility().getTdText("Http");
					WebUtility.accessWebUtility().clickElement(el);
				} else {
					WebElement field = SuiteUtility.accessSuiteUtility().getInputButtonUsingtext(m.getKey());
					WebUtility.accessWebUtility().clickElement(field);
					field.sendKeys(m.getValue());
					Browser.getBrowserInstance().delay(2);
				}
			}
			// Click on test connection
			WebElement testConnection1 = SuiteUtility.accessSuiteUtility().getbuttonwithtext("Test Connection");
			WebUtility.accessWebUtility().clickElement(testConnection1);
			SuiteUtility.accessSuiteUtility().verifyToastContent("Connected");
			// click on register button
			WebElement register1 = SuiteUtility.accessSuiteUtility().getbuttonwithtext("Register");
			WebUtility.accessWebUtility().clickElement(register1);
			SuiteUtility.accessSuiteUtility().verifyToastContent("Success");
			if (count == 0) {
				String[] contentLocArr1 = { "http://" + SuiteUtility.accessSuiteUtility().getHTTPAddress() + ":"
						+ SuiteUtility.accessSuiteUtility().getHTTPPort() };
				ContentLoc.accessContentLoc().deleteConLocation(contentLocArr1, 1);
				count++;
			}
		}
		String Path1 = "http://" + SuiteUtility.accessSuiteUtility().getHTTPAddress() + ":"
				+ SuiteUtility.accessSuiteUtility().getHTTPPort()
				+ "/package/HLS/playlist/Salt_Apple1/Salt_Apple1.m3u8";
		String Path2 = "http://" + SuiteUtility.accessSuiteUtility().getHTTPAddress() + ":"
				+ SuiteUtility.accessSuiteUtility().getHTTPPort()
				+ "/package/mpd/SPE_The_International_Trailer/Trailer_.mpd";
		String Path3 = "http://" + SuiteUtility.accessSuiteUtility().getHTTPAddress() + ":"
				+ SuiteUtility.accessSuiteUtility().getHTTPPort() + "/Giulia2_H264.ts";
		ArrayList<String> list1 = new ArrayList<>();
		list1.add(Path1);
		list1.add(Path2);
		list1.add(Path3);
		for (String filepath : list1) {

			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Vector verifyFileParams = new Vector();
			verifyFileParams.addElement("AllFormatTestPlan");
			verifyFileParams.addElement("");
			verifyFileParams.addElement("High");
			verifyFileParams.addElement(filepath);
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ",
						0, 1);
				return;
			}

			MonitorTask.accessMonitorTask().waitForTaskFinished();
			// open reports
			String[] fileName = filepath.split("/");
			Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
					.openVRInNewWindow(fileName[fileName.length - 1]);
			VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

		}
		/* POS_GUI_BE014 */

		String path = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);

		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "PDF Report");
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "Excel Report");
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "XML Report");
		Browser.getBrowserInstance().delay(5);

		flag = 0;
		File f = new File(path + File.separator + "Salt_Apple1_m3u8" + ".xls");
		if (f.exists())
			flag++;

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for excel report", 1, "EQ", 1, flag);
		flag = 0;

		f = new File(path + File.separator + "Salt_Apple1_m3u8" + ".xml");
		if (f.exists())
			flag++;

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for xml report", 1, "EQ", 1, flag);
		flag = 0;

		f = new File(path + File.separator + "Salt_Apple1_m3u8" + ".pdf");
		if (f.exists())
			flag++;

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The verification passed for pdf report", 1, "EQ", 1, flag);
		/** POS_GUI_BE006 */
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		String firstFile = "Salt_Apple1.m3u8";
		WebElement chkBox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Salt_Apple1.m3u8");
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Checkbox selected", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(chkBox), 1);
		Browser.getBrowserInstance().delay(2);
		if (chkBox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is Selected. ", 1);
		} else {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Clicking Checkbox ONCE AGAIN !!!", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(chkBox), 1);
			Browser.getBrowserInstance().delay(2);
		}
		Browser.getBrowserInstance().delay(2);
		String[] str1 = { firstFile };
		MonitorTask.accessMonitorTask().performRescheduleActionOnAllTask(str1, "Reschedule With", "AllFormatTestPlan",
				1, "Low");
		List<String> listofTask = MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (listofTask.size() == 4) {
			TLM.accessTLM().addReport("[Report |executeTestcase] : File is Reschedule. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[Report |executeTestcase] : File is Reschedule. ", 1, "EQ", 0, 1);
		}
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(2);
		WebElement chkBox1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Salt_Apple1.m3u8");
		Browser.getBrowserInstance().delay(2);
		if (chkBox1 == null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Task is deleted. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Task is deleted. ", 0);
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A001 ..... ", 1);
		String path = "http://" + SuiteUtility.accessSuiteUtility().getHTTPAddress() + ":"
				+ SuiteUtility.accessSuiteUtility().getHTTPPort();
		RestApiCaller.accessRestApiCaller().deleteSpecificContentLocation(path, token);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		path = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);

	}
}
