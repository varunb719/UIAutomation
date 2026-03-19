package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

//TODO:For Mac
public class NEG_GUI_D007 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that application prompts error message when the name of the test plan is given as\" \".>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_D007");
		attributeMap.put("SVN_REVISION", "71737");
	}

	public NEG_GUI_D007(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_D007..... ",1);
		/***  Create Test Plan From Scratch  ***/
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:","\"\"");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		ElementeryFormats.put("Containers", Arraylist1);
		/***  Create  testplan  ***/
		Navigator.navigateTo("PLANNER");
		Browser.getBrowserInstance().delay(5);
		/***  Click on create button  ***/
		TLM.accessTLM().addReport("clicking on create button ", 1, "EQ", SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("createTestPlanButton"),1);
		Browser.getBrowserInstance().delay(5);
		/***   Click on Built In Test Plan  ***/
		TLM.accessTLM().addReport("Clicking on Buitin Button on Baton PopUP ",1);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("builtInButton");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().setRowPerPageOnAnyPopUp("50");
		/***    Select the Test plan and click on next button  ***/
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"AVC-I 100 in MOV -  1080i60", "RadioButton", "ON","Forward");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Next");
		/***   Select values  ***/
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WorkflowstageValues = WorkflowstageAndDescription.get("Workflowstage");
		for (String s : WorkflowstageValues.keySet()) {
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, s, "Combo", WorkflowstageValues.get(s),"Forward");
		}
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Next");
		/***   Select Containers and elementary formats  ***/
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (String Container : ElementeryFormats.keySet()) {
			if (ElementeryFormats.get(Container).isEmpty()) {
				break;
			}
			if (ElementeryFormats.get(Container).get(0).equals("Containers")) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Containers", "CheckBox", "ON",
						"Forward");
				break;
			} else {
				for (String Elems : ElementeryFormats.get(Container)) {
					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, Elems, "CheckBox", "ON",
							"Forward");
				}
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Next");
		/***   Decribe the test plan step  ***/
		Browser.getBrowserInstance().delay(5);
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		DescriptionValues = WorkflowstageAndDescription.get("Description");
		for (String s : DescriptionValues.keySet()) {
			if (s.equals("Name:")) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Name:", "Edit",
						DescriptionValues.get(s), "Forward");
			}
			if (s.equals("Summary:")) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Summary:", "Textarea",
						DescriptionValues.get(s), "Forward");
			}
		}
		Browser.getBrowserInstance().delay(10);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Finish");
		int flag = 0;
		if(SuiteUtility.accessSuiteUtility().getToasterMessage().contains("Test Plan name cannot contain characters like ")){
			flag=1;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Negative ] : Baton application does not accept special characters(\"\") inside Name Field while creating Test Plan"+ " .. ",1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_D007 ..... ", 1);
	}
}

















//NEG_GUI_D008
//
//DescriptionValues.put("Name:","\' \' ");
//WorkflowstageAndDescription.put("Description", DescriptionValues);
//Browser.getBrowserInstance().delay(5);
//webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
//List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
//// TreeMap < String, String> DescriptionValues =new
//// TreeMap<String,String>();
//DescriptionValues = WorkflowstageAndDescription.get("Description");
//for (String s1 : DescriptionValues.keySet()) {
//	if (s1.equals("Name:")) {
//		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Name:", "Edit",
//				DescriptionValues.get(s1), "Forward");
//	}
//	if (s1.equals("Summary:")) {
//		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Summary:", "Textarea",
//				DescriptionValues.get(s1), "Forward");
//	}
//}
//Browser.getBrowserInstance().delay(10);
//for (WebElement elem : List) {
//	if (null != elem.getAttribute("value") && elem.getAttribute("value").contains("Finish")) {
//		WebUtility.accessWebUtility().clickElement(elem);
//		break;
//	}
//}
//Browser.getBrowserInstance().delay(10);
//
//String s1 = SuiteUtility.accessSuiteUtility().getToasterMessage();
//if(s1.contains("Test plan name can not contain characters like")){
//	this.objBrowser.objTLM.addReport(
//			" [ REPORT | Negative ] : Baton application does not accept special characters('') inside Name Field while creating Test Plan"
//					+ " .. ",
//			1, "EQ", 1, 1);
//}else{
//	this.objBrowser.objTLM.addReport(
//			" [ REPORT | Negative ] :Baton application does not accept special characters('') inside Name Field while creating Test Plan"
//					+ " .. ",
//			1, "EQ", 0, 1);
//}
//if (s1.equals("Test plan name can not contain characters like /;*?\"<>|\\")) {
//	this.objBrowser.objTLM.addReport(
//			" [ REPORT | Negative ] : Baton application does not accept special characters('') inside Name Field while creating Test Plan"
//					+ " .. ",
//			1, "EQ", 1, 1);
//} else {
//	this.objBrowser.objTLM.addReport(
//			" [ REPORT | Negative ] :Baton application does not accept special characters('') inside Name Field while creating Test Plan"+s1
//					+ " .. ",
//			1, "EQ", 0, 1);
//}
