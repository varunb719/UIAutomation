package com.interra.baton.testcaseSuite.Testplan;

import java.awt.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0054 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify conformance check Id 1620 is added under quicktime in testplan setting of conformance check.");
		attributeMap.put("JIRA_ID", "BTN-21898");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_O_0054");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_O_0054(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_O_0054", 1);
		/**
		 * Navigate to 'ALL' Page of conformance checks.
		 */
		TestplanNew.accessTestplanNew().selectNodeforConformanceChecks("All");
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		/**
		 * Click on 50 rows from the dropdown.
		 */
		WebElement elem= TestplanOR.getElement("ROWS_PER_PAGE");
		Select option = new Select(elem);
		option.selectByVisibleText("50");
		/**
		 * Click on QuickTime .
		 */
		for(WebElement ele : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(ele.getText().trim().equals("QuickTime")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Quicktime. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		ArrayList<String > lt = new ArrayList<>();
		lt.add("1511");lt.add("1524");lt.add("1538");lt.add("1552");lt.add("1565");lt.add("1580");lt.add("1590");lt.add("1600");
		lt.add("1610");lt.add("1620");
		for(String itr : lt) {
			WebElement ele1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='"+itr+"']"));
			JavascriptExecutor exc = (JavascriptExecutor)objBrowser.getDriverInstance();
			exc.executeScript("arguments[0].scrollIntoView();", ele1);
		}
		
		/**
		 * Verify the Conformance ID 1620 and its corresponding text.
		 */
		Browser.getBrowserInstance().delay(5);
		int flag =0;
		for(WebElement ele : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(ele.getText().contains("1620") && ele.getText().contains("Invalid value of field order found in fiel box.")) {
				flag=1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Conformance check Id 1620 is added under quicktime in testplan setting of conformance check is present  ", 1, "EQ", flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0054.",1); 
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}
