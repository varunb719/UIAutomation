package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

//TODO:For Mac
public class NEG_GUI_D004 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	TreeMap<String, String> map1;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that Baton gives proper error message if the name of the test plan is more than 80 characters.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_D004");
		attributeMap.put("SVN_REVISION", "71737");
	}

	public NEG_GUI_D004(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_D004..... ",
				1);
		// Create Test Plan From Scratch
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		// WorkflowstageValues.put("Select Video Quality Level", "Medium
		// Quality");
		// WorkflowstageValues.put("Select Audio Quality Level", "Medium
		// Quality");
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:",
				"abcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijaaa");
		// DescriptionValues.put("Summary:", "Summary");
		// DescriptionValues.put("Description:", "Description");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();

		ElementeryFormats.put("Containers", Arraylist1);

		// Again Create Test Plan of Same Name

		List<WebElement> List = new ArrayList<WebElement>();
		Testplan.accessTestplan().gotoTestplanPage();
		// Click on create button
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			System.out.println(Elem.getText());
			if (Elem.getText().equals("Create")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + Elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		// Click on Built In Test Plan
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		for (WebElement elem : List) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("builtInButton")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(5);
		// Select the Test plan and click on next button
		webelementpop= SuiteUtility.accessSuiteUtility().getBatonPopup();
		 for(WebElement elem : ElementParser.accessParser().getListOfElements("option", webelementpop)){
			 if(elem.getText().equals("50")){
				 elem.click();
				 break;
			 }
		 }
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);

		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,
				"AVC-I 100 in MOV -  1080i50", "RadioButton", "ON",
				"Forward");
		for (WebElement elem : List) {
			if (null != elem.getAttribute("value") && elem.getAttribute("value").contains("Next")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		// Select values
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		// TreeMap < String, String> WorkflowstageValues =new
		// TreeMap<String,String>();
		WorkflowstageValues = WorkflowstageAndDescription.get("Workflowstage");
		for (String s : WorkflowstageValues.keySet()) {
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, s, "Combo", WorkflowstageValues.get(s),
					"Forward");
		}
		for (WebElement elem : List) {
			if (null != elem.getAttribute("value") && elem.getAttribute("value").contains("Next")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}

		// Select Containers and elementary formats
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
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
		List = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement elem : List) {
			System.out.println(elem.getAttribute("value"));
			if (null != elem.getAttribute("value") && elem.getAttribute("value").contains("Next")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		// Decribe the test plan step
		Browser.getBrowserInstance().delay(5);
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		// TreeMap < String, String> DescriptionValues =new
		// TreeMap<String,String>();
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
		for (WebElement elem : List) {
			if (null != elem.getAttribute("value") && elem.getAttribute("value").contains("Finish")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;

			}
		}
		
		// Validate Toaster Message

		String s = SuiteUtility.accessSuiteUtility().getToasterMessage();
//		if (s.contains("Test Plan could not be created")) {
			if (s.contains("The name specified is too long : Test Plan name cannot exceed 80 characters limit.")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] : Baton application gives Toaster Message when Name of testplan is more than 80 characters"
							+ " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] :Baton application gives Toaster Message when Name of testplan is more than 80 characters"
							+ " .. ",
					1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_D004 ..... ", 1);

	}
}
