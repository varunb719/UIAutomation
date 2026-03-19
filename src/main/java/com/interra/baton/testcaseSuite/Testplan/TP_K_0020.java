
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

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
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

public class TP_K_0020 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Baton shows eyeball QC diff in case check is enabled in one test plan and disabled at other test plan. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_K_0020");
		attributeMap.put("SVN_REVISION", "76844");
	}

	public TP_K_0020(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0020", 1);
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TestPlanA");
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TestPlanB");
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().openTestplan("TestPlanA");
		Testplan.accessTestplan().selectTestplanSection("Audio");
		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map1.put("Hum", value);
		Testplan.accessTestplan().selectCheckForEyeBallQC(map1);
		/// /** Save Changes */
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}
		
		try{
			SuiteUtility.accessSuiteUtility().closeBatonPopup();
			}
			catch(Exception e){
				
			}
		Testplan.accessTestplan().gotoTestplanPage();
		sectionparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		sec = sectionparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(sec, "TestPlanA", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(sec, "TestPlanB", "CheckBox", "ON", "Backward");

		
		String previous =  objBrowser.getDriverInstance().getWindowHandle();
    	
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		sec = tabparser.getElementObj();

		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", sec)) {
			if (elem.getText().equals("Compare")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_K_0020  ] : Clicked on Compare button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		
		Browser.getBrowserInstance().delay(5);
		
	
		
		String xpath_section = "//span[contains(text(),'Sections')]";
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath_section)).click();
		
		Browser.getBrowserInstance().delay(3);
		String xpath =  "//tr[contains(@class,'EyeballQC')]/td[@name='Quality' and @group='Eyeball QC']";
				
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)).click();
		Browser.getBrowserInstance().delay(5);
		
		String xpath1 = "//div[@data-dojo-attach-point='sectionSelectionPane']/button";
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath1)).click();
		Browser.getBrowserInstance().delay(5);
		
		String xpath_chk = "//div[@data-dojo-attach-point='differenceData']//table[@class='DiffTableGenerator']//tr[2]//td//strong";
		flag = 0;
		for (WebElement elem  : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath_chk))) {
			System.out.println("Elem == " + elem.getText());
			//String xpath_chk1= "//div[@data-dojo-attach-point='differenceData']//table[@class='DiffTableGenerator']//tr[2]//td//strong";
			
			if(elem.getText().equals("Hum")  || elem.getText().contains("True")){
				flag++;
			}
		}
		
		
		TLM.accessTLM().addReport(" [ REPORT | TC_TP_1154  ] : Baton shows eyeball QC diff in case check is enabled "
				+ "in one test plan and disabled at other test plan", 1, "EQ",
				flag, 2);
		
		
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{Browser.getBrowserInstance().getDriverInstance().close();
		Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_K_0020", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanA");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanB");

		List<String> list = new ArrayList<String>();
		list.add("All");
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
		
	}
}
