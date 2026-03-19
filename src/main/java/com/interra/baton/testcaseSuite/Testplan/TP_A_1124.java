package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_1124 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that color range check is added in Mxf - > Video Track properties>Show Advanced Options and two options are shown ( full range and narrow range )");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1124");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1124(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * Author:Garima
	 ************************/
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1124", 1);
		
		TLM.accessTLM().addReport("Copy Test Plan : All Format Test plan " , 1);
		TestplanNew.accessTestplanNew().copyTestplan("AllFormatTestPlan", "TP_A_1124", "OK");
		Browser.getBrowserInstance().delay(15);
		
		TLM.accessTLM().addReport("Open Test Plan : All Format Test plan " , 1);			
		TestplanNew.accessTestplanNew().openTestplan("TP_A_1124");
		Browser.getBrowserInstance().delay(10);
		
		TLM.accessTLM().addReport("Open Section DolbyE Audio " , 1);		
		TestplanNew.accessTestplanNew().openSectionTemplate("Container");
		TestplanNew.accessTestplanNew().selectTestplanSection("MXF");
		
		TLM.accessTLM().addReport("Set Check for Feature Video track " , 1);
		TestplanNew.accessTestplanNew().setCheckForFeature("Video Track Properties");
		
		SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Show Advanced Options").click();
		
					
		WebElement  colorRange = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Color Range");
		if(colorRange != null) {
			 colorRange.click();
			TLM.accessTLM().addReport("COMPONENT COLOR RANGE VISIBLE", 1, "EQ", 1, 1);
		}
		else {		
			TLM.accessTLM().addReport("COMPONENT COLOR RANGE VISIBLE", 1, "EQ", 0, 1);
		}
		
		int colorRangeDD =  SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Color Range", 2);
		if(colorRangeDD == (int)colorRangeDD) {
			TLM.accessTLM().addReport("EXPAND DROP DOWN OF COLOR RANGE", 1, "EQ",1, 1);			
		}
		else {
			TLM.accessTLM().addReport("EXPAND DROP DOWN OF COLOR RANGE", 1, "EQ",0, 1);
		}
		
		
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Full Range");
				
		int colorRangeDV = SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Color Range", 2);
		if(colorRangeDD == (int)colorRangeDD) {
			TLM.accessTLM().addReport("EXPAND DROP DOWN OF COLOR RANGE", 1, "EQ",1, 1);			
		}
		else {
			TLM.accessTLM().addReport("EXPAND DROP DOWN OF COLOR RANGE", 1, "EQ",0, 1);
		}
			
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Narrow Range");
		
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1124", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1124");
	}
	

}
