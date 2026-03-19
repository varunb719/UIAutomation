package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0090 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that option for  Video Signal Level is present in Partial Quality Analysis."
				+ "TP_J_0933 - Verify that on creating a new test plan setting Related audio/video files is present under Common settings of the test plan."
				+ "TP_J_0935 - Verify that on creating a new test plan a new check Master File -> pattern gets added in Planner -> test Plans -> Any Tets Plan -> Master File -> pattern.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0090");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_J_0090(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {

		// open testplan
		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_J_0090, TP_J_0933, TP_J_0935", 1);
				TestplanNew.accessTestplanNew().copyTestplan("AllFormatTestPlan", "TP_J_0090", "OK");
		/** Select Section */

		Testplan.accessTestplan().openTestplan("TP_J_0090");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Out of Range Pixels", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis"), 1);
		// Click on Partial Verification 
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Partial Quality Analysis"), 1);
		/*Select format from DropDown and Pass value */ 
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextUsingListBox("Selective Analysis", 6);
		/* Select hh:mm:ss:ff format from drop down and pass the value */
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Video Signal Levels");
		
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Start Time", "02:20:09:001");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End Time", "10:03:04:002");
		/* Click on Save Button */
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
	//	String screentext = Browser.getBrowserInstance().getDriverInstance().getPageSource().toString();
		int ToastMsg = SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		if(ToastMsg == 1)
		//if(screentext.contains("Changes have been saved successfully"))
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Changes saved succesfully ",1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Changes saved succesfully ",1, "EQ", 0, 1);

		
		
		
		
				// Verify value in XML
		/** Export Required TestPlan */
		flag = 0;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object TaskReport = null;
		Vector export = new Vector();
		export.addElement("TP_J_0090");
		try {
			TaskReport = AdminBaton.execute("Planner.TestPlans.xmlExport", export);
		} catch (Exception e) {
			e.printStackTrace();
		}

		String Report = TaskReport.toString();
		System.out.println("REPOST IS>"+Report);
//		if (Report.contains(
//				"{&quot;mode&quot;:&quot;partial-quality-analysis&quot;,&quot;restriction&quot;:[{&quot;check&quot;:&quot;Video Signal Levels&quot;,&quot;from&quot;:{&quot;value&quot;:10000,&quot;restriction&quot;:&quot;10s&quot;},&quot;to&quot;:{&quot;value&quot;:25000,&quot;restriction&quot;:&quot;25s&quot;}")) {
//			flag++;
//		}
		//7.5 and 7.4 p6 change follows:
		if(Report.contains("{&quot;mode&quot;:&quot;partial-quality-analysis&quot;,&quot;restriction&quot;:{&quot;checks&quot;:[{&quot;check&quot;:&quot;Video Signal Levels&quot;,&quot;from&quot;:{&quot;value&quot;:8409001,&quot;restriction&quot;:&quot;02:20:09:001&quot;,&quot;unit&quot;:&quot;hh:mm:ss:msec&quot;},&quot;fromUnit&quot;:&quot;hh:mm:ss:msec&quot;,&quot;to&quot;:{&quot;value&quot;:36184002,&quot;restriction&quot;:&quot;10:03:04:002&quot;,&quot;unit&quot;:&quot;hh:mm:ss:msec&quot;},&quot;toUnit&quot;:&quot;hh:mm:ss:msec&quot;,&quot;tolerance&quot;:&quot;0&quot;}]}}"))
				flag++;

		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : <> Verify that user is not able to provide  End Time in frames for Partial Quality Analysis ",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0090 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0090");
	}
}