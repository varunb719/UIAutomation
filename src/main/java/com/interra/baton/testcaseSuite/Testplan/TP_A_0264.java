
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
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0264 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that for a newly created Test Plan, the Error will be thrown when value of the Frame < 2 is entered in the   “Freeze Frame Persists” field of the Freeze Frame check.>");
		attributeMap.put("JIRA_ID", "NONE");	
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0264");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0264(Browser browser) {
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
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0264", 1);

		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0264");
		Testplan.accessTestplan().openTestplan("TP_A_0264");
		Testplan.accessTestplan().selectTestplanSection("MP4");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Log");
		value.add("Check");
		map.put("Atom Presence", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(3);

		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		int flag = 0;
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Atom(s)", "DropDown", "nclc",
				"Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Atom(s)", "DropDown", "Present",
				"Forward", 2);

		// Click on plus icon
		for (WebElement tab1 : ElementParser.accessParser().getListOfElements("span", tablist)) {
			if (tab1.getAttribute("class") != null
					&& tab1.getAttribute("class").equals("dijitReset dijitInline dijitIcon plusIcon")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :  Clicked on Plus icon", 1, "EQ", WebUtility.accessWebUtility().clickElement(tab1), 1);
				break;
			}
		}
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "OR", "DropDown", "nclc",
				"Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "OR", "DropDown", "Not Present",
				"Forward", 2);

		/** Save Changes */
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		flag = 0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement tab1 : ElementParser.accessParser().getListOfElements("div", popup)) {
			if (tab1.getText().equals(
					"Invalid criteria specified for Atom Presence > Atom Presence. Error: Conflict in values for Atom.")) {
				flag++;
				break;

			}
		}

		this.objBrowser.objTLM.addReport(
				" [ Report | Testcases ] :  Baton would show the error message and error will be displayed corresponding to the atom presence check.",
				1, "EQ", flag, 1);

		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
		/*******************
		 *TP_A_589 *
		 *******************/
		
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Atom(s)", "DropDown", "clap",
				"Forward", 1);
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Atom(s)", "DropDown", "Present",
//				"Forward", 2);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Atom(s)", "DropDown", "clap",
				"Forward", 3);
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Atom(s)", "DropDown", "Not Present",
//				"Forward", 4);

		/** Save Changes */
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		flag = 0;
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement tab1 : ElementParser.accessParser().getListOfElements("div", popup)) {
			if (tab1.getText().equals(
					"Invalid criteria specified for Atom Presence > Atom Presence. Error: Conflict in values for Atom.")) {
				flag++;
				break;

			}
		}

		this.objBrowser.objTLM.addReport(
				" [ Report | Testcases ] :  Baton would show the error message and error will be displayed corresponding to the atom presence check.",
				1, "EQ", flag, 1);

		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		

		//
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0264", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0264");
	}
}