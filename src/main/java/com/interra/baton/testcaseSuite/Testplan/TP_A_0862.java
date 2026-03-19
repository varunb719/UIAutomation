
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

public class TP_A_0862 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that for a newly created Test Plan, the Error will be thrown when value of the Frame < 2 is entered in the   “Freeze Frame Persists” field of the Freeze Frame check.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0862");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0862(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0862",1);
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TestPlanFromScratch1403");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		Arraylist2.add("Elementary Video Formats");
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		Testplan.accessTestplan().createTestPlanFromScratch( WorkflowstageAndDescription, ElementeryFormats, 0);
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		map.put("Freeze Frames", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(3);
		
		
    	 ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	 WebElement tablist = tabparser.getElementObj();
    	 int flag =0;
    	WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Freeze Frame persists", "DropDown","frame(s)" , "Forward", 2);
    	
        WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Freeze Frame persists", "Edit","1" , "Forward", 1);
        
        for (WebElement element : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
				element.click();
				this.objBrowser.objTLM
						.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
			}
		}
    					
		
	/** Save Changes */
        Browser.getBrowserInstance().setAPIStepMark(1);
    	Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
    	flag=0;
    	WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
    	for(WebElement tab1 : ElementParser.accessParser().getListOfElements("div",popup )){
    		if(tab1.getText().equals("Invalid criteria specified for Freeze Frames > Freeze Frame persists. Error: Minimum allowed duration value is more than 2 frames.")){
    			flag++;
    			break;
    			
    		}
    	}
    	
    	this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :  The error will be thrown when value of the Frame < 2 is entered in the   “Freeze Frame Persists” field of the Freeze Frame check.",1,"EQ", flag, 1);
    	
    	SuiteUtility.accessSuiteUtility().closeBatonPopup();
    	
//    
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0862", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TestPlanFromScratch1403");
		try{
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}	
	
		
	}
}