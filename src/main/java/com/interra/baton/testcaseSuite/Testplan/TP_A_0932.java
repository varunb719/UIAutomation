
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

public class TP_A_0932 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that from 7.1, advance setting of testtone in Combination check should also display frequency and level components with duration.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0932");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0932(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0932", 1);
		/******** Go to testplan page. ***********/
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		Testplan.accessTestplan().CreateCombinationsOfChecks("Test Tone","Color Bar");
			
		/********Setting the value in the duration field ***********/
		ElementParser parser = ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE");
		WebElement Pane  = parser.getElementObj();
		
		/********Click on the Settings button***********/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",Pane)) {
			if (elem.getAttribute("title")!=null && elem.getAttribute("title").contains("Advance Settings")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on the Advance Settings icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		flag = 0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("td",popup)) {
			System.out.println(elem.getText());
			if (elem.getText()!=null && elem.getText().equalsIgnoreCase("Level")) {
				
				for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input",elem)) {
					System.out.println(elem1.getAttribute("type"));
					if (elem1.getAttribute("type")!=null && elem1.getAttribute("type").equals("checkbox") && !elem1.isSelected()) {
						flag++;
						break outer;
					}
				}
			}	
		}
		
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input",popup)) {
			System.out.println(elem1.getText());
			if (elem1.getAttribute("name")!=null && elem1.getAttribute("name").equals("Level") && elem1.getAttribute("value").equals("-9")) {
				flag++;
				break;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The value of the Level in combination advance setting is same as given in the checks ", 1, "EQ",
				flag, 2);
		
		flag=0;
		outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("td",popup)) {
			System.out.println(elem.getText());
			if (elem.getText()!=null && elem.getText().equalsIgnoreCase("Frequency")) {
				
				for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input",elem)) {
					System.out.println(elem1.getText());
					if (elem1.getAttribute("type")!=null && elem1.getAttribute("type").equals("checkbox") && !elem1.isSelected()) {
						flag++;
						break outer;
					}
				}
			}	
		}
		int count =0;
		outer : for (WebElement elem2 : ElementParser.accessParser().getListOfElements("tr",popup)) {
				System.out.println(elem2.getText());
			if (elem2.getText()!=null && elem2.getText().contains("Frequency")) {
				for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input",elem2)) {
					System.out.println(elem2.getText());
					if (count ==0 & elem1.getAttribute("value")!=null && elem1.getAttribute("value").equals("750")) {
						count++;
						
					}
					if (count ==1 & elem1.getAttribute("value")!=null && elem1.getAttribute("value").equals("1250")) {
						count++;
						break outer;
						
					}
				}
			}	
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The value of the Frequency in combination advance setting is same as given in the checks ", 1, "EQ",
				count==2 && flag==1 ?1:0, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0932", 1);
	}
}
