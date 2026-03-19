package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S744 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that setting will not work fine from Baton system settings if user provide wrong path.");
		attributeMap.put("JIRA_ID", "None");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S744, POS_GUI_S745");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S744(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S744 ...",
				1);

		// To go to the baton system settings.
		Navigator.navigateTo("Baton System Settings");
		Browser.getBrowserInstance().delay(3);
		// To click on the Edit button.
//		TLM.accessTLM().addReport("Clicking on Edit button ",1, "EQ",SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit"),1);
		TLM.accessTLM().addReport("Clicking on Edit button ",1, "EQ",WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit"),1);
		Browser.getBrowserInstance().delay(3);
		// To click on the Add button.
//		if (Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@name = 'addDCPSetting']"))
		if (Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//button[@name = 'addDCPSetting']"))
				.isDisplayed()) {
			JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
			exc.executeScript("arguments[0].scrollIntoView();", Browser.getBrowserInstance().getDriverInstance()
					.findElement(By.xpath("//button[@name = 'addDCPSetting']")));
			Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//button[@name = 'addDCPSetting']"))
					.click();
			Browser.getBrowserInstance().delay(6);
			Browser.getBrowserInstance().getDriverInstance()
					.findElement(By.xpath("//div[@role = 'dialog']//input[@data-dojo-attach-point = 'dcpInput']"))
					.sendKeys(".");
			SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
			Browser.getBrowserInstance().delay(6);
		}

		TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Clicking done on the Save button of system settings .. ",1, "EQ",WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save"), 1);
		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();

		System.out.println("TOASTER " + toaster);

		// To schedule the stream
//		String Path = SuiteUtility.accessSuiteUtility().getSharedCustomerStreamPath()
//				+ "/Baton/Baton Customer/JIRA/20th Century Fox LA/BTN-30865/Recursive_Scan/IMF_VF_Demo_Generic/IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1/CPL_IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1.xml";
		String Path = SuiteUtility.accessSuiteUtility().get88Location() + "/JiraStreamArchive/BTN/Upto_2018/20th Century Fox LA/BTN-30865/Recursive_Scan/IMF_VF_Demo_Generic/IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1/CPL_IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1.xml";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan");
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
		// To open the vr : BTN-33286
		Navigator.navigateTo("TASKS");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		this.objBrowser.objTLM.addReport(
				"[ Testcase | POS_GUI_S0744 ] :  â€œ../../â€� working fine relative path having one folder previous.... ",
				1, "EQ", 1, 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1");
		this.objBrowser.objTLM.addReport("[ Testcase | POS_GUI_S0744 ] :  â€œ../../â€� working fine relative path having one folder previous.... ",
				1, "EQ", (windowdata != null) ? 1 : 0, 1);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0744.", 1);

		// To disable the added relative path
		Navigator.navigateTo("Baton System Settings");
		Browser.getBrowserInstance().delay(10);
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//div[@data-dojo-attach-point = 'DCPRelatedSettings']")));
		Browser.getBrowserInstance().delay(7);
		TLM.accessTLM().addReport("Clicking on Edit button ",1, "EQ",SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit"),1);
		Browser.getBrowserInstance().delay(2);
		Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//div[@data-dojo-attach-point = 'addDCPSettingDiv']")).click();
		Browser.getBrowserInstance().delay(4);
		Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//div[@role = 'dialog']//input[@data-dojo-attach-point = 'dcpInput']")).clear();
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		Browser.getBrowserInstance().delay(6);
		TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Clicking done on the Save button of system settings .. ",1, "EQ",SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save"), 1);

		// To delete the scheduled streams.
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}
}