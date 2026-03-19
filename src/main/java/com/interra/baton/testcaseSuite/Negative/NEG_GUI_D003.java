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
public class NEG_GUI_D003 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton gives error message if user does not select any essence format in Select essence formats for <container format name> and then click on Next.>");
		attributeMap.put("JIRA_ID", "BTN-27637");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_D003");
		attributeMap.put("SVN_REVISION", "71847");
	}

	public NEG_GUI_D003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_D003 ..... ", 1);
		/***   Create Test Plan From Scratch  ***/
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "New");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		Arraylist1.add("Containers");
		ElementeryFormats.put("Containers", Arraylist1);
		/***   Create Test Plan of Same Name  ***/
		Navigator.navigateTo("PLANNER");
		Browser.getBrowserInstance().delay(5);
		/***  Click on create button  ***/
		TLM.accessTLM().addReport("clicking on create button ", 1, "EQ", SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("createTestPlanButton"),1);
		Browser.getBrowserInstance().delay(5);
		TLM.accessTLM().addReport("Clicking on Buitin Button on Baton PopUP ",1);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("builtInButton");
		Browser.getBrowserInstance().delay(5);
		/***  Select the Test plan and click on next button  ***/
		WebElement webelementpop= SuiteUtility.accessSuiteUtility().getBatonPopup();
		SuiteUtility.accessSuiteUtility().setRowPerPageOnAnyPopUp("50");
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"AVC-I 100 in MOV -  1080i60","RadioButton","ON","Forward");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Next");
		/***   Select values  ***/
		webelementpop= SuiteUtility.accessSuiteUtility().getBatonPopup();
		WorkflowstageValues=WorkflowstageAndDescription.get("Workflowstage");
		for(String s:WorkflowstageValues.keySet()){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,s,"Combo",WorkflowstageValues.get(s),"Forward");
		}
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Next");
		/***   Select Containers and elementary formats  ***/
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (String Container : ElementeryFormats.keySet()) {
			if (ElementeryFormats.get(Container).isEmpty()) {
				break;
			}
			if (ElementeryFormats.get(Container).get(0).equals("Containers")) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Containers", "CheckBox", "ON","Forward");
				break;
			} else {
				for (String Elems : ElementeryFormats.get(Container)) {
					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, Elems, "CheckBox", "ON","Forward");
				}
				break;
			}
		}
		/***  Again Click on containers to uncheck the containers.  ***/
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Containers", "CheckBox", "OFF","Forward");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Next");		
		/***   Validate Toaster Message  ***/
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Please select at least one Format");
		Browser.getBrowserInstance().delay(5);
		TLM.accessTLM().addReport(" [ REPORT | Negative ] : Baton application does not allow to move forward If No Essesnce Format is selected",1, "EQ", flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_D003 ..... ", 1);
	}
}
