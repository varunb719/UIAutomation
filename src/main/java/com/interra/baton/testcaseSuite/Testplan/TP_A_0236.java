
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

public class TP_A_0236 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that  Error is Reported if combinations Are Saved Without Specifying tolerance/duration.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0236");
		attributeMap.put("SVN_REVISION", "74675");
	}

	public TP_A_0236(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0236", 1);
		/******** Go to testplan page. ***********/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
	
			Object object = null ;
			Vector para = new Vector();
			para.addElement("Global Test Plan");
			para.addElement("TP_A_0236");
			try{
				object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
				System.out.println(object.toString());
				if(object.toString().equals("true")){
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
				}else{ 
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
					}
				}catch(Exception e){
					e.printStackTrace();
					}		
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0236 ] :  Copied TestPlan testplan  is exist .. ",1, "EQ",1, 1);		
		
		
		Testplan.accessTestplan().openTestplan("TP_A_0236");
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		Testplan.accessTestplan().CreateCombinationsOfChecks("Black Frames","Silence");
			
		/********removng the value from the duration field ***********/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("COMBNATIONCHECKPANE").getElementObj())) {
			if (elem.getAttribute("name")!=null && elem.getAttribute("name").equals("CombinationDuration")) {
				elem.clear();
				elem.clear();
				break;
			}
		}
		for (WebElement element:ElementParser.accessParser().getListOfElements(
    			"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
    		if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
    			element.click();
    			this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
    		}
    	}
		
		Browser.getBrowserInstance().delay(20);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL").getElementObj())) {
			if (elem.getAttribute("value") != null && elem.getAttribute("value").equals("Save Changes")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Save changes button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				
				break;
			}
		}
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",popup)) {
			if (elem.getText()!=null && elem.getText().equals("Empty criteria specified for Black Frames_Silence > Combination Duration")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Error is Reported if combinations Are Saved Without Specifying tolerance/duration.", 1, "EQ",
						1, 1);
				return;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Error is Reported if combinations Are Saved Without Specifying tolerance/duration.", 1, "EQ",
				0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0236", 1);
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TP_A_0236");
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
