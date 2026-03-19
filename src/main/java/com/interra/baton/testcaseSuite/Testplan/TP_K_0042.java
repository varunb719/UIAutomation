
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
import com.interra.baton.library.appSpecificLib.Accounts;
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

public class TP_K_0042 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify only  valid xml file having eyeballqcschema can be imported");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_K_0042");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_K_0042(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0042", 1);
		/******** Go to testplan page. ***********/
//		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		String FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ File.separator + "batonDump"+ File.separator + "Bitmap" + File.separator + "Disney.jpg"; 
		
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("span", sec);
		for (WebElement elem : List2) {
			if (elem.getText().equals("Import")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Clicked on Import button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)){
			if(elem.getAttribute("type")!= null && elem.getAttribute("type").equals("file")){
				elem.sendKeys(FilePath);
				break;
			}
		}
		
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (elem.getAttribute("value")!=null && elem.getAttribute("value").equals("Import")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Clicked on Import button", 1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		flag=0;
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("li", popup)) {
			if (elem.getText().equalsIgnoreCase("Error: Invalid extension. Valid extension for the schema file is .xml.")) {
				flag++;
				break;
			}
		}
		
		this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Only XMl file can be added through Eyeball import button", 1, "EQ",
				flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_K_0042", 1);
	}
}
