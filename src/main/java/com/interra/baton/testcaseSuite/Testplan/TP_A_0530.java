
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

public class TP_A_0530 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton should not accept negative values for Rounded Timecode Base.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0530");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0530(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0530", 1);
		/******** Go to testplan page. ***********/

		Testplan.accessTestplan().RemoveAndImportTestPlan("Material eXchange Format (MXF) Test Plan");
		Testplan.accessTestplan().openTestplan("Material eXchange Format (MXF) Test Plan");
		Testplan.accessTestplan().selectTestplanSection("MXF");	
		
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		WebElement sec = sectionparser.getElementObj();

		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "TimeCode Track (Source Package)", "CheckBox", "ON", "Forward", 2);
		
		
		
		sec = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Rounded TimeCode Base", "CheckBox", "ON", "Backward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Rounded TimeCode Base", "Edit", "-20", "Forward", 1);
		
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Origin", "CheckBox", "OFF", "Backward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Drop Frame Flag", "CheckBox", "OFF", "Backward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "TimeCode Discontinuity", "CheckBox", "OFF", "Backward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Duration", "CheckBox", "OFF", "Backward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Start TimeCode", "CheckBox", "OFF", "Backward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "TimeCode Track", "CheckBox", "OFF", "Backward", 1);
		
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		sec = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		System.out.println("POPUP" + sec.getText() + "<><>") ;
		
		flag=0;
		if(sec.getText().contains("Invalid criteria specified for TimeCode Track (Source Package) > Rounded TimeCode Base. Error: Invalid restriction v > -20. Restriction can not be negative."))
			flag++;
		
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
		TLM.accessTLM().addReport("VERIFICATION OF ERROR ON TimeCode Track (Source Package). ", 1, "EQ", flag, 1);
		
		
		/// VERIFICATION OF ERROR FOR @ND
		
		
		sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		sec = sectionparser.getElementObj();

		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "TimeCode Track (Material Package)", "CheckBox", "ON", "Forward", 2);
		
		
		
		sec = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Rounded TimeCode Base", "CheckBox", "ON", "Backward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Rounded TimeCode Base", "Edit", "-20", "Forward", 1);
		
		
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Drop Frame Flag", "CheckBox", "OFF", "Backward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "TimeCode Discontinuity", "CheckBox", "OFF", "Backward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Duration", "CheckBox", "OFF", "Backward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "Start TimeCode", "CheckBox", "OFF", "Backward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "TimeCode Track", "CheckBox", "OFF", "Backward", 1);
		
		
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		sec = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		System.out.println("POPUP" + sec.getText() + "<><>") ;
		
		flag=0;
		if(sec.getText().contains("Invalid criteria specified for TimeCode Track (Material Package) > Rounded TimeCode Base. Error: Invalid restriction v > -20. Restriction can not be negative."))
			flag++;
		
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
		TLM.accessTLM().addReport("VERIFICATION OF ERROR ON TimeCode Track (Material Package). ", 1, "EQ", flag, 1);
		
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0530", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Material eXchange Format (MXF) Test Plan");
		
	}
}
