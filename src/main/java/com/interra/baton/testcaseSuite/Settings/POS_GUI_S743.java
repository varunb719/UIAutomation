package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S743 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that â€œ../../â€� working fine relative path having one folder previous.");
		attributeMap.put("JIRA_ID", "BTN-33286");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S743");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S743(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S743 ...",1);
		Navigator.navigateTo("Baton System Settings");
		Browser.getBrowserInstance().delay(10);
//		TLM.accessTLM().addReport("Clicking on Edit button ",1, "EQ",SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit"),1);
		TLM.accessTLM().addReport("Clicking on Edit button ",1, "EQ",WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit"),1);
		Browser.getBrowserInstance().delay(5);
		// To click on the Add button.
		if (Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//button[@name = 'addDCPSetting']"))
				.isDisplayed()) {
			JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
			exc.executeScript("arguments[0].scrollIntoView();", Browser.getBrowserInstance().getDriverInstance()
					.findElement(By.xpath("//button[@name = 'addDCPSetting']")));
			Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//button[@name = 'addDCPSetting']")).click();
			Browser.getBrowserInstance().delay(5);
			Browser.getBrowserInstance().getDriverInstance()
			.findElement(By.xpath("//div[@role = 'dialog']//input[@data-dojo-attach-point = 'dcpInput']"))
			.sendKeys("../..");

			SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
			Browser.getBrowserInstance().delay(7);
		}
		TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Clicking done on the Save button of system settings .. ",1, "EQ",WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save"), 1);
		String Path = SuiteUtility.accessSuiteUtility().get88Location()+ "/JiraStreamArchive/BTN/Upto_2018/20th Century Fox LA/BTN-30865/Recursive_Scan/IMF_VF_Demo_Generic";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,1);
			return;
		}
		// To open the vr : BTN-33286
		List<String> list = new ArrayList<String>();
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		for (WebElement elm : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[contains(@class,'FileNameLink') ]"))) {
			list.add(elm.getText());
		}
		System.out.println("LIST GOT IS :: " + list);
		this.objBrowser.objTLM.addReport("[ Testcase | POS_GUI_S0744 ] :  â€œ../../â€� working fine relative path having one folder previous.... ",
				1, "EQ", list.contains("IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV_01_en_20_B.mxf") && list.contains("IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV_01_en_51_A.mxf") ? 1 : 0,
						1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0743.", 1);
		//To disable the added relative path
		Navigator.navigateTo("Baton System Settings");
		Browser.getBrowserInstance().delay(10);
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point = 'DCPRelatedSettings']")));
		Browser.getBrowserInstance().delay(7);
		TLM.accessTLM().addReport("Clicking on Edit button ",1, "EQ",WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit"),1);
		Browser.getBrowserInstance().delay(2);
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//button[@name = 'addDCPSetting']")).click();
		Browser.getBrowserInstance().delay(4);
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@role = 'dialog']//input[@data-dojo-attach-point = 'dcpInput']")).clear();
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		Browser.getBrowserInstance().delay(7);
		TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Clicking done on the Save button of system settings .. ",1, "EQ",WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit"), 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}
}