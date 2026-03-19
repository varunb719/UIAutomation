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

public class VR_A_0660 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Action Details button works fine if no actions are present for the task.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0660"); 
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_A_0660 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0660.",1);
		Browser.getBrowserInstance().delay(10);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
					+ "/MXFStreams/10 minutes.mxf");	
		  /*******************************************************************/
		 try {
		 	AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		 	} catch (Exception e2) {
		 		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
		 		return;
		 		}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/** Click on Task Actions Detail icon. **/
		WebElement wb = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			if (elem.getAttribute("title").equals("Task Actions Detail")) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Testcase ] :MESS : Clicked on task action detail  button" + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}

		}
		String msgImportTemplate = null;
		msgImportTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
	    if(msgImportTemplate.contains("No Action is available for the task."))
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Baton would not compare the error according to the timecode "
	    			+ "if both the stream are aborted. (Toaster)",1,"EQ",1, 1);
	    else
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : Baton would not compare the error according to the timecode "
	    			+ "if both the stream are aborted. " + "(Toaster)" + msgImportTemplate ,1,"EQ",0, 1);
		/** Close VR. **/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
				
		 
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0660.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
