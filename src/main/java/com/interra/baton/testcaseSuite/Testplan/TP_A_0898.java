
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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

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


public class TP_A_0898 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify summary of the test plan while searching a task according to test plan name.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0898");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0898(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0898", 1);
		/******** Go to testplan page. ***********/
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM")
						.getElementObj())) {
			if (elem.getText().trim().equals("Search")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicking done on the "
										+ elem.getText().trim() + " .. ",
								1,
								"EQ",
								WebUtility.accessWebUtility()
										.clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		
		//To hide the Search Page left side 
		ElementParser elementparser4 = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb4 = elementparser4.getElementObj();
		List<WebElement> l= new ArrayList<WebElement>();
		l=ElementParser.accessParser().getListOfElements("ALL", wb4);
		for(WebElement e:l){
			
			if(null!=e.getAttribute("title") && e.getAttribute("title").equals("Hide Saved Searches")){
				e.click();
				break;
			}
		}
		
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb))
		{
			if(elem.getText().equals("Choose Test Plans"))
			{	WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		String tooltip = null;
		tooltip = "Test Plan for Elementary Video Files";
		wb = SuiteUtility.accessSuiteUtility().getBatonPopup();
		outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("td", wb))
		{
					if(elem.getText().equals("Video Test Plan"))
					{	WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
						Browser.getBrowserInstance().delay(1);
						String title="null";
						System.out.println("title"+ elem.getAttribute("title"));
						System.out.println("class" + elem.getAttribute("class"));
						if(elem.getAttribute("title")!=null)
							title= elem.getAttribute("title");
						
						tooltip = title;
						break;
					}	
		}
				
		System.out.println("tooltip" + tooltip);
		if(tooltip.equals("Test Plan for Elementary Video Files"))
			flag=1;
		
		TLM.accessTLM().addReport("VALIDATION OF TOOL TIP OF TEST PLAN DESCRIPTION ON SEARCH TASK. ", 1, "EQ",flag, 1);
				
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0898", 1);
		
	}
}
