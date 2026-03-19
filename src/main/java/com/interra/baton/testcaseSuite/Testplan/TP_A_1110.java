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
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

 

public class TP_A_1110 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on criteria should be seen as dialog box");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1110");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1110(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1110", 1);
		/******** Go to testplan page. ***********/
		
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Closed Caption");

		//CREATE CRITERIA
    	HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "Criteria1");
		data.put("Match", "all");
		data.put("Caption Type", "SMPTE 291M");
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().createNewCriteria("Closed Caption", data);
		
		flag=0;
		WebElement el = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Create New Criteria");
		if(el!=null)
			flag++;
	
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		TLM.accessTLM().addReport("VERIFICATION OF CRITERIA POPUP.",1,"EQ",flag,1);
		
		
		Testplan.accessTestplan().createNewCriteria("Closed Caption", data);
		
    	flag = 0;
    	WebElement criwb = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA").getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", criwb)){
    		System.out.println(elem.getText());
    			if(elem.getText().equals("Criteria1")){
    				flag ++;
    				break;
    			}
    	}
		
		TLM.accessTLM().addReport("VERIFICATION OF AUTO VALUES BEING SAVED.",1,"EQ",flag,1);
		HashMap <String, String> data1 = new HashMap <String, String>(); 
		data1.put("Match", "any");
		Testplan.accessTestplan().editCriteria("Closed Caption" ,"Criteria1" ,data1);
	  	flag = 0;
    	criwb = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA").getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", criwb)){
    		System.out.println(elem.getText());
    			if(elem.getText().equals("Criteria1")){
    				flag ++;
    				break;
    			}
    	}
		
    	Testplan.accessTestplan().editCriteria("Closed Caption" ,"Criteria1" ,data1);
    	Browser.getBrowserInstance().setAPIStepMark(1);
    	Testplan.accessTestplan().editCriteria("Closed Caption" ,"Criteria1" ,data1);
    	
    	flag =0;
//    	WebElement setwb = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//    	System.out.println(setwb.getText());
    	
    	Select sel = new Select(SuiteUtility.accessSuiteUtility().returnSelectAfterLabel("Match",1));
    	if(sel.getFirstSelectedOption().getText().contains("any"))
    		flag++;
    	
    	TLM.accessTLM().addReport("VERIFICATION OF VALUES BEING SAVED AFTER MODIFICATION.",1,"EQ",flag,1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1110", 1);
		
	}
}
