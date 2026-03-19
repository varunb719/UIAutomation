package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0758 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<VR_A_0758 : Verify user can download JSON reprot from HTML report.>");
		attributeMap.put("JIRA_ID", "BTN-32834");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0758");
		attributeMap.put("SVN_REVISION", "95539");
	}

	public VR_A_0758(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0758", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String dlocation = Browser.getBrowserInstance().getDownloadFolderPath();
		File directory = new File(dlocation);
		if (!directory.exists()) {
			System.out.println("Folder didnt exist but has been created.");
			directory.mkdir();
		} else
			System.out.println("Folder exists.");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		String Path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"
				+ File.separator + "10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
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
		/** Open Verification Report. **/
		VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(5);
		for (String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		/** Now navigate to download reports option **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("exportReportBtn")
					&& elem.getAttribute("class") != null && elem.getAttribute("class").contains("exportReporticon")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Download Report Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/** Click on PDF in the dropdown. **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (elem.getText().trim().equals("JSON Report")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on JSON REPORT option in dropdown. ", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/** Check for the downloaded report in TP_Exports Folder in Downloads. **/
		Browser.getBrowserInstance().delay(10);
		String downloadname = null;
		File dir = new File(dlocation);
		int flag = 0;
		for (File f : dir.listFiles()) {
			downloadname = f.getName();
			TLM.accessTLM().addReport("Name of file obtained is : " + downloadname.toString(), 1);
			if (downloadname != null && downloadname.contains("10 minutes_mxf.json")) {
				flag++;
			}
		}
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : User can download JSON reprots of all the selected tasks from HTML Report. ",
				1, "EQ", flag, 1);
		/** Delete the file created above in TP_Exports. **/
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(dlocation);
		if (Browser.getBrowserInstance().getDriverInstance().getWindowHandle() != parentwindow) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0758.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String path = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}
}