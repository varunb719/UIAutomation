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

public class POS_GUI_S740 {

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
				"Verify that new setting for DCP/IMF packages will be present in Baton System Settings.");
		attributeMap.put("JIRA_ID", "BTN-33286");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S740, POS_GUI_S741, POS_GUI_S742, POS_GUI_S752");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S740(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S740 ...",1);
		// To go to the baton system settings.
		Navigator.navigateTo("Baton System Settings");
		Browser.getBrowserInstance().delay(10);
		// To click on the Edit button.
//		TLM.accessTLM().addReport("Clicking on Edit button ",1, "EQ",SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit"),1);
		TLM.accessTLM().addReport("Clicking on Edit button ",1, "EQ",WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit"),1);
		// To get the settings name.
		String text = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[text()='DCP/IMF Package Settings']")).getText();
		System.out.println("TEXT GOT IS ::: " + text);
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Option DCP/IMF packages will be present in Baton System Settings found successfully ... ", 1, "EQ",text.contains("DCP/IMF Package Settings")?1:0, 1);
		// To click on the Add button.
		if (Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//button[@name = 'addDCPSetting']")).isDisplayed()) {
			JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
			exc.executeScript("arguments[0].scrollIntoView();", Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//button[@name = 'addDCPSetting']")));
			Browser.getBrowserInstance().delay(4);
			Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//button[@name = 'addDCPSetting']")).click();
			Browser.getBrowserInstance().delay(4);
			Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@role = 'dialog']//input[@data-dojo-attach-point = 'dcpInput']")).sendKeys("../");
			Browser.getBrowserInstance().delay(4);
			TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S740 ] :  user is able to multiple relative paths in Baton System Settings. .. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@role = 'dialog']//div[@class = 'wbPlusIcon']"))) == 1? 1 : 0,1);
			SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		}
		Browser.getBrowserInstance().delay(6);
//		TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Clicking done on the Save button of system settings .. ",1, "EQ",SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save"), 1);
		TLM.accessTLM().addReport("Clicking on save button ",1, "EQ",WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save"),1);
		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("TOASTER " + toaster);
		// To schedule the stream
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
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1");
		// To Do
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_S740 ] :new setting for DCP/IMF packages will be present in Baton System Settings......... ", 1, "EQ", (windowdata != null) ? 1 : 0, 1);
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		// To clear the settings.
		Navigator.navigateTo("Baton System Settings");
		Browser.getBrowserInstance().delay(10);
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point = 'DCPRelatedSettings']")));
		Browser.getBrowserInstance().delay(7);
//		TLM.accessTLM().addReport("Clicking on Edit button ",1, "EQ",SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit"),1);
		TLM.accessTLM().addReport("Clicking on Edit button ",1, "EQ",SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit"),1);
		Browser.getBrowserInstance().delay(4);
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@name = 'addDCPSetting']")).click();
		Browser.getBrowserInstance().delay(4);
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@role = 'dialog']//input[@data-dojo-attach-point = 'dcpInput']")).clear();
		Browser.getBrowserInstance().delay(4);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		Browser.getBrowserInstance().delay(4);
//		TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Clicking done on the Save button of system settings .. ",1, "EQ",SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save"), 1);
		TLM.accessTLM().addReport("Clicking on Save button ",1, "EQ",SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save"),1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}