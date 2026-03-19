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
import org.openqa.selenium.By;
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

public class VR_F_0104 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	public TreeMap<String, ArrayList<String>> AddRemove;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify  that user will be able to Edit/Delete any "
				+ "Error Comment Using Error Details window After the Review has been  Started using Start Review button.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_F_0104");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_F_0104 (Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0292.",1);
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
		 /** Ignore error and add comment. **/
		 HashMap<String,String> data1 = new HashMap<String,String>(); 
		 data1.put("synopsis", "The chroma format of the video does not match the specified criteria.");
		 data1.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		 data1.put("comment", "New Comment");
		 data1.put("addmore", "New Add Comment");
		 VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		 /** validate the error. **/
		 WebElement wb1 = ElementParser.accessParser().processElementAsForm("VRREPORTERROR").getElementObj();
			int error_strike = 0;
			for (WebElement elem1 : ElementParser.accessParser().getListOfElements("tr",wb1)){
				if(elem1.getText().contains("New Add Comment")){
					error_strike = 1 ;
					break;
				}
			}
		TLM.accessTLM().addReport(" [ REPORT | VR ] :user will be able to Edit/Delete any "
				+ "Error Comment Using Error Details window After the Review has been  "
				+ "Started using Start Review button.",1,"EQ", error_strike, 1);
		 /** Close VR. **/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0292.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
