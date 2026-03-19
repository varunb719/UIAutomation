package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

//TODO:For Mac
public class NEG_GUI_G005 {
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
				"<Verify that Baton should not  display any Test Plans on clicking Create Test plan Alert>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_G005");
		attributeMap.put("SVN_REVISION", "71690");
	}

	public NEG_GUI_G005(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_G005 ", 1);

		// Delete all the test plans
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Planner.TestPlans.removeAll", new Vector());
		} catch (Exception e) {
			System.out.println("No TestPlan to delete");
		}
		// Navigate to add Test plan alert
		Alerts.accessAlerts().selectSpecifiedAlertPage("Test Plan Alerts");
		/** Click on HOme drop down button */
		Browser.getBrowserInstance().delay(3);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}

		// Click oN create Button
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Create");
		// Select Test Plan
		WebElement SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().selectPopupFormButton(SuiteBatonPopUp, "browseBtn");
		WebElement elementtitle = SuiteUtility.accessSuiteUtility().getBatonPopup("Select Test Plan");

		// Verify That No Test Plans Are There.
		int flag = 1;
		try {
			for (WebElement tab : ElementParser.accessParser().getListOfElements("table", elementtitle)) {
				Table objTable = new Table(tab);
				{
					for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
						flag = 0;
						System.out.println("The Element in the " + ele.getText());
						break;
					}

				}
			}
		} catch (Exception e) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] : In Alert Section There are no Test Plans if all the test plan has been deleted "
							+ " .. ",
					1, "EQ", 1, 1);
		}
		if (flag == 0) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] : In Alert Section There are no Test Plans if all the test plan has been deleted "
							+ " .. ",
					1, "EQ", 0, 1);

		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_G005 ", 1);
		//Insert All test Plans
		
		try {
			SuiteUtility.accessSuiteUtility().importTestPlan();
		} catch (XmlRpcException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
