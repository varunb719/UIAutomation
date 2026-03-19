package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class NEG_GUI_A006 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	TreeMap<String, String> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that Baton application should not allow the user to  delete content location if no content location is selected.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_A006");
		attributeMap
				.put("SVN_REVISION",
						"64784");
	}

	public NEG_GUI_A006(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_A006 ..... ",
						1);
       
	ContentLoc.accessContentLoc().gotoContentLocationPage();
	Browser.getBrowserInstance().delay(5);
	
	
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm(
			"CENTER_FORM");
WebElement	wb = elementparser.getElementObj();
int flag=0;

for(WebElement e: ElementParser.accessParser().getListOfElements("ALL",wb)){
	if((null!=e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").equals("deleteSelected"))
			&& (null!=e.getAttribute("class") && e.getAttribute("class").contains("deleteBtnDisabled"))){
		flag=1;
		break;
		
	}

}
	this.objBrowser.objTLM.addReport(
			" [ REPORT | Negative ] : Baton application should not allow the user to  delete content location if no content location is selected................"
					 + " .. ", 1, "EQ",flag, 1);
	}
	
	
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_A006 ..... ",
						1);

	
	}
}
