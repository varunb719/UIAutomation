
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
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0864 {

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
				"<Verify that for a newly created Test Plan,no Error will be thrown when value of the Frame >= 2 is entered in the   “Freeze Frame Persists” field of the Freeze Frame check and the values will be Saved Successfully.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0864, TP_A_0866");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0864(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0864, TP_A_0866",1);

		JavascriptExecutor je = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();

		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_A_0866");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		Arraylist2.add("Elementary Video Formats");
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		Testplan.accessTestplan().createTestPlanFromScratch( WorkflowstageAndDescription, ElementeryFormats, 0);

		Testplan.accessTestplan().copyTestPlanUsingAPI("Video Test Plan", "TP_A_0864");
		Browser.getBrowserInstance().delay(5);

		Testplan.accessTestplan().openTestplan("TP_A_0864");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		map.put("Freeze Frames", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(3);


		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		int flag =0;
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Freeze Frame persists", "DropDown","frame(s)" , "Forward", 2);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Freeze Frame persists", "Edit","3" , "Forward", 1);


		/** Save Changes */
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tablist)){
			if(elem.getAttribute("value")!= null)
				System.out.println("Elem value" + elem.getAttribute("value"));
			if(elem.getAttribute("name")!=null && elem.getAttribute("name").equals("Duration") && elem.getAttribute("value").equals("3")){
				flag++;
				System.out.println("Matched 3.");
				break;
			}

		}
		this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :  The error will not be thrown when value of the Frame >= 2 is entered in the   “Freeze Frame Persists” field of the Freeze Frame check.",1,"EQ", flag, 1);
		//TP_A_1407
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		flag = 0;
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Freeze Frame persists", "DropDown","between" , "Forward", 1);
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Freeze Frame persists", "Edit","2" , "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Freeze Frame persists", "Edit","3" , "Forward", 2);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		flag=0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement tab1 : ElementParser.accessParser().getListOfElements("div",popup )){
			if(tab1.getText().equals("Invalid criteria specified for Freeze Frames > Freeze Frame persists. Error: Minimum allowed duration value is 3 frames.")){
				flag++;
				break;
			}
		}
		this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Error will be thrown when value of the Freeze Frame Persists field is entered less than or equal to 2 value in any of the lower limit or Upper Limit and the between option is selected.",1,"EQ", flag, 1);
		//TP_A_1408
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		flag =0;
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Freeze Frame persists", "Edit","3" , "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Freeze Frame persists", "Edit","4" , "Forward", 2);
		Browser.getBrowserInstance().delay(3);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		//Validation 
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", tablist)){
			if(flag==1 &&elem.getTagName().equals("input") && elem.getAttribute("name")!=null 
					&& elem.getAttribute("name").equals("Duration") && elem.getAttribute("value").equals("4")){
				flag++;
				break;

			}
			if(flag==0 && elem.getTagName().equals("input") && elem.getAttribute("name")!=null 
					&& elem.getAttribute("name").equals("Duration") && elem.getAttribute("value").equals("3")){
				flag++;
			}

		}
		this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : no error will be thrown when value of the Freeze Frame Persists field is entered more than value 2  in any of the lower limit or Upper Limit and the between option is selected.",1,"EQ", flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0864, TP_A_0866", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0866");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0864");
	}
}