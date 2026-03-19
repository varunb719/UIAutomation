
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
import org.openqa.selenium.Keys;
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

public class TP_K_0018 {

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
		attributeMap.put("SCENARIO", "Verify that EyeBall checks can be visible at flat view of test plan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_K_0018");
		attributeMap.put("SVN_REVISION", "76844");
	}

	public TP_K_0018(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0018", 1);
		/******** Go to testplan page. ***********/

//		Testplan.accessTestplan().gotoTestplanPage();
		Navigator.navigateTo("Eyeball QC");
//		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Type *", "Video");
		map.put("Name *", "QCCheck1151");
		map.put("Label *", "EyeBallQC1151");
		map.put("Description", "It is EyeBall Qc");
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);

		/******** Open test plan and enable check ***********/
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Video");
		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map1.put("EyeBallQC1151", value);
		Testplan.accessTestplan().selectCheckForEyeBallQC(map1);
		/// /** Save Changes */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
//		for (WebElement elem : List2) {
//			try {
//				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
//					elem.click();
//					break;
//				}
//			} catch (Exception e) {
//			}
//		}
//		try{
//			SuiteUtility.accessSuiteUtility().closeBatonPopup();
//			}
//			catch(Exception e){
//				
//			}

		/******** Click on See Flat View ***********/
		Browser.getBrowserInstance().delay(3);
		
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("FEATURESEARCH_TESTPLAN");
		WebElement tab = tabparser.getElementObj();
		List2.clear();
		List2 = ElementParser.accessParser().getListOfElements("div", tab);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("data-dojo-attach-point") != null
						&& elem.getAttribute("data-dojo-attach-point").equals("flatViewNode")) {
					TLM.accessTLM().addReport(" [ REPORT | TC_TP_1149  ] : Clicked on See Flat View button", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			} catch (Exception e) {
			}
		}

		tabparser = ElementParser.accessParser().processElementAsForm("FLATVIEW");
		tab = tabparser.getElementObj();
		List2.clear();
		List2 = ElementParser.accessParser().getListOfElements("div", tab);
		outer: for (WebElement elem : List2) {

			if (elem.getText().equals("Eyeball QC Video")) {
				{
					WebElement parent = ElementParser.accessParser().getParentElement(elem);
					for (WebElement elem1 : ElementParser.accessParser().getListOfElements("td", parent)) {
						if (elem1.getText().equals("EyeBallQC1151")) {

							flag++;
							break outer;
						}

					}
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_K_0018  ] : User Can see newly added Eye Ball Check on Flat View", 1, "EQ",
				flag, 1);

		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_K_0018", 1);
		List<String> list = new ArrayList<String>();
		list.add("All");
//		Testplan.accessTestplan().gotoTestplanPage();
		Navigator.navigateTo("PLANNER");
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
		
	}
}
