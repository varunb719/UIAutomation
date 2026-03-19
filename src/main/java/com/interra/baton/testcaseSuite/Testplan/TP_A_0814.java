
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
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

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

public class TP_A_0814 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify for combinational filter.-Color bar with TestTone>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0814");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0814(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0814", 1);
		/******** Go to testplan page. ***********/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0814");
		Testplan.accessTestplan().openTestplan("TP_A_0814");
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		Testplan.accessTestplan().CreateCombinationsOfChecks("Color Bar","Test Tone");
			
		/********Setting the value in the duration field ***********/
		ElementParser parser = ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE");
		WebElement Pane  = parser.getElementObj();
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",Pane)) {
			if (elem.getAttribute("name")!=null && elem.getAttribute("name").equals("CombinationDuration")) {
				elem.clear();
				elem.sendKeys("5");
				elem.click();
				break;
			}	
		}
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(Pane, "Test Tone", "DropDown","sec" , "Forward", 2);
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL").getElementObj())) {
			if (elem.getAttribute("value") != null && elem.getAttribute("value").equals("Save Changes")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Save changes button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		/********Click on the Settings button***********/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",Pane)) {
			if (elem.getAttribute("title")!=null && elem.getAttribute("title").contains("Advance Settings")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on the Advance Settings icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",popup)) {
			if (elem.getAttribute("name")!=null && elem.getAttribute("name").equals("Duration in Beginning")) {
				elem.clear();
				elem.sendKeys("1");
				elem.click();
				break;
			}	
		}
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Duration", "DropDown","min" , "Forward", 2);
		
		Browser.getBrowserInstance().delay(3);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",popup)) {
			if (elem.getAttribute("value")!=null && elem.getAttribute("value").equals("OK")) {
				elem.click();
				break;
			}	
		}
		try{
			for (WebElement elem : ElementParser.accessParser().getListOfElements("input",popup)) {
				if (elem.getAttribute("value")!=null && elem.getAttribute("value").equals("OK")) {
					elem.click();
					break;
				}	
			}
		}
		catch(Exception e){
			
		}
		Browser.getBrowserInstance().delay(10);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL").getElementObj())) {
			if (elem.getAttribute("value") != null && elem.getAttribute("value").equals("Save Changes")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Save changes button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(10);
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		flag=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj())) {
			if (elem.getAttribute("name")!=null && elem.getAttribute("name").equals("CombinationDuration") &&  elem.getAttribute("value").equals("5")) {
				flag++;
				break;
			}	
		}
		System.out.println("Teh value of the flag  "+flag);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj())) {
				System.out.println(elem.getText());
			if (elem.getText().equals("sec")&& elem.isDisplayed()) {
				flag++;
				break;
			}	
		}
		System.out.println("Teh value of the flag final  "+flag);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The value has been updated to 5 secs", 1, "EQ",
				flag, 2);
		
		/********Click on the Settings button***********/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj())) {
			if (elem.getAttribute("title")!=null && elem.getAttribute("title").contains("Advance Settings")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on the Advance Settings icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		flag= 0;
		 popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",popup)) {
			if (elem.getAttribute("name")!=null && elem.getAttribute("name").equals("Duration in Beginning")&& elem.getAttribute("value").equals("1")) {
				flag++;
				break;
			}	
		}
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",popup)) {
				System.out.println(elem.getText());
			if (elem.getText().equals("min")&& elem.isDisplayed()) {
				flag++;
				break;
			}	
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The value of the duration in advacne settings has been updated", 1, "EQ",
				flag, 2);
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",popup)) {
			if (elem.getAttribute("value")!=null && elem.getAttribute("value").equals("OK")) {
				elem.click();
				break;
			}	
		}
		
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
//				ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj())) {
//			if (elem.getAttribute("src")!=null && elem.getAttribute("src").contains("delete_dark_color.png")) {
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on the delete icon", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0814", 1);
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TP_A_0814");
		try{
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Copied TestPlan......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Copied TestPlan......",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}	
	}
}
