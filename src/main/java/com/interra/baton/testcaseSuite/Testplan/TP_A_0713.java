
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

public class TP_A_0713 {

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
				"<Verify that user can delete multiple test plan at a time.>");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_A_0713");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_A_0713(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] : Execution initiated for TP_A_0713", 1);
		ArrayList<String> array = new ArrayList<String>();
		 array.add("Material eXchange Format (MXF) Test Plan");
		 array.add("Audio Test Plan");
		 array.add("Video Test Plan");
		 Testplan.accessTestplan().deleteTestplan(array,"OK");
		 if(Testplan.accessTestplan().isTestplanExists(array))
		 {
			 this.objBrowser.objTLM.addReport("MESS : Given test plans have been deleted",1, "EQ", 0,1);
		 }
		 else{
			 this.objBrowser.objTLM.addReport("MESS : Given test plans have been deleted",1, "EQ", 1,1);
		 }
}

	/*******************
	 * Clean the State 
	 * @throws XmlRpcException *
	 *******************/
	public final void cleanState() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0713", 1);
		SuiteUtility.accessSuiteUtility().importTestPlan();
	}
}