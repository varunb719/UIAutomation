package com.interra.baton.testcaseSuite.VerificationReport;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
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
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_E_0017 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	public TreeMap<String, ArrayList<String>> AddRemove;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify  new tab PSE flash is created in statistics tab and individual graph of "
				+ "flash component in PSE flash tab is displayed (as per data dumped in stat.dat file>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_E_0017");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_E_0017 (Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_E_0017.",1);
		 /** Schedule a file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("Global Test Plan With all check enable");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				 + "/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/Flashiness/patterns.m2v");
		 /*******************************************************************/
		 try {
			 AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			 } catch (Exception e2) {
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				 return;
				 }
		 /**  Wait for Task to schedule. **/
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("patterns.m2v");
		 VerificationReport.accessVerificationReport().clickRightSectionTab("Statistics");
		 ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("STATISTICS_CONTAINER");
		 WebElement wb  = Elemantparse.getElementObj();
		 for (WebElement elem : ElementParser.accessParser().getListOfElements("option",wb)){
			 if(elem.getText().trim().equals("PSE Flash")){
				 elem.click();
				 break;
				 }
			 }
		 Browser.getBrowserInstance().delay(3);
		 int count = 0 ;
		 wb  = ElementParser.accessParser().processElementAsForm("STATISTICS_CONTAINER").getElementObj();
		 for (WebElement elem : ElementParser.accessParser().getListOfElements("text",wb)){
			 if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("legend-text")){
				 count += 1;
				 if(count == 2)
					 break;
				 }
			 }
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : new tab PSE flash is created in statistics tab and individual graph of "
				+ "flash component in PSE flash tab is displayed (as per data dumped in stat.dat file" ,1,"EQ",count, 2);
		VerificationReport.accessVerificationReport().configureReportDisplay("baton default report");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Statistics");
		 ElementParser Elemantparse1 = ElementParser.accessParser().processElementAsForm("STATISTICS_CONTAINER");
		 WebElement wb1  = Elemantparse1.getElementObj();
		 for (WebElement elem : ElementParser.accessParser().getListOfElements("option",wb1)){
			 if(elem.getText().trim().equals("PSE Flash")){
				 elem.click();
				 break;
				 }
			 }
		 Browser.getBrowserInstance().delay(3);
		 count = 0 ;
		 wb  = ElementParser.accessParser().processElementAsForm("STATISTICS_CONTAINER").getElementObj();
		 for (WebElement elem : ElementParser.accessParser().getListOfElements("text",wb)){
			 if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("legend-text")){
				 count += 1;
				 if(count == 2)
					 break;
				 }
			 }
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : new tab PSE flash is created in statistics tab and individual graph of "
					+ "flash component in PSE flash tab is displayed (as per data dumped in stat.dat file" ,1,"EQ",count, 2);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_E_0017.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
