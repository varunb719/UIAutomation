package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E158 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Checking for the search box at the Test plan Mapping page and all the testplans are present at the Testplan Mapping page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E158, POS_GUI_E159, POS_GUI_E160, POS_GUI_E161, POS_GUI_E162");
		attributeMap.put("SVN_REVISION", "64587");
		attributeMap.put("EDITION", "NotStandard");
	}

	public POS_GUI_E158 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E158.",1);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		int flag = 0;
		// Click on testplan mapping
		String menuitem = "Setup/CheckerServers/TestPlanMapping";
		loop: for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Checker Servers")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				WebElement wb = ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
						TLM.accessTLM().addReport(	" [ REPORT | Testcase ] : Clicking done on the "+ element.getAttribute("menuitem").trim() + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						break loop;
					}
				}
			}
		}
		
		/** To search for the Testplans. */
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		for (WebElement web : list1) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("searchinput")) {
				web.clear();
				web.sendKeys("Advanced Systems Format (ASF) Test Plan");
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport(
						" The Testplan is set in " + "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}
	
		int flag1 = 0;
		WebElement elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("td", elementparser1)) {
			if(elm.getAttribute("class").contains("field-testplan")) {
				if(elm.getText().contains("Advanced Systems Format (ASF) Test Plan")) {
					flag++;
				}
			}
		}
		
		System.out.println("FLAG VALUE GOT IS ::: " + flag);

		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : User is able to search testplan in Mapping page", 1,
				"EQ",flag , 1);
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E158.", 1);
       
	}
}