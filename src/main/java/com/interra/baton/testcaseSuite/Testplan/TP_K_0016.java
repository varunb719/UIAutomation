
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
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_K_0016 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that user can retrieve version of testplan having EyeBall QC checks. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_K_0016");
		attributeMap.put("SVN_REVISION", "76844");
	}

	public TP_K_0016(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0016", 1);
		/******** Go to testplan page. ***********/

		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP1149");
		Navigator.navigateTo("Eyeball QC");
//		Testplan.accessTestplan().gotoTestplanPage();
//		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		Navigator.navigateTo("Eyeball QC");
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Type *", "Video");
		map.put("Name *", "QCCheck119");
		map.put("Label *", "EyeBallQC1149");
		map.put("Description", "It is EyeBall Qc");
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);

		/********Open test plan and enable check***********/
		Testplan.accessTestplan().openTestplan("TP1149");
		Testplan.accessTestplan().selectTestplanSection("Video");
		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
			value.add("Check");
			map1.put("EyeBallQC1149", value);
		Testplan.accessTestplan().selectCheckForEyeBallQC(map1);
		/// /** Save Changes */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
		Browser.getBrowserInstance().delay(5);
		/********Create Test Plan Version***********/
		
		Testplan.accessTestplan().createTestplanVersion("TP1149", "NEWEYEBALLCHECK");
		
		Testplan.accessTestplan().openTestplan("TP1149");
		Testplan.accessTestplan().selectTestplanSection("Video");
		
		
		Testplan.accessTestplan().selectCheckForEyeBallQC(map1);
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
		Testplan.accessTestplan().testplanSettingsSection("TP1149","Versions",1);
		List<WebElement> list=new ArrayList<WebElement>();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLANVERSIONFORM");
		WebElement wb = elementparser.getElementObj();
		
		for (WebElement spanObj : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (spanObj.getAttribute("class").contains("versionretrieve")) {
 				TLM.accessTLM().addReport(" [ REPORT | TP_K_0016  ] : Clicked on the retrieve version ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(spanObj), 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(5);
		
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		/********Verify check is enabled after retrieving the version ***********/
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		Testplan.accessTestplan().openTestplan("TP1149");
		Testplan.accessTestplan().selectTestplanSection("Video");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("EyeBallQC1149");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate The log and checks. *************/
		if (data.get("EyeBallQC1149").get("Check").equals("ON")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check has been enabled after retreiving the version ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check has been enabled after retreiving the version ", 1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TC_TP_1143", 1);
		List<String> list = new ArrayList<String>();
		list.add("All");
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
		//Testplan.accessTestplan().deleteTestplanVersion("TP1149", "1", "NEWEYEBALLCHECK", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP1149");
	}
}
