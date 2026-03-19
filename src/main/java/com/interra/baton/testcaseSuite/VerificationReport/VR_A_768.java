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
import java.util.*;

import org.apache.axis.wsdl.toJava.JavaSkelWriter;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.google.common.util.concurrent.Monitor;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_A_768{

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that “CAVLC444Intra” is added for profile 44 in Profile check--> H264 video format and properly displyed in PDF/XLS.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_768");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_768 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_768.",1);
		//Step 1: Goto Planner and create Video testplan.
		  Testplan.accessTestplan().gotoTestplanPage();
		   SuiteUtility.accessSuiteUtility().waitForPageLoading();
		   TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
			TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
			TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
			WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
			WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
			WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
			WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
			DescriptionValues.put("Name:", "TP1");
			DescriptionValues.put("Summary:", "Test Plan From Scratch");
			DescriptionValues.put("Description:", "Test Plan Description");
			WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
			WorkflowstageAndDescription.put("Description", DescriptionValues);
			TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
			ArrayList<String> arr1 = new ArrayList<String>();
			ArrayList<String> arr2 = new ArrayList<String>();
			ArrayList<String> arr3 = new ArrayList<String>();
			ArrayList<String> arr4 = new ArrayList<String>();
			ArrayList<String> arr5 = new ArrayList<String>();
			arr1.add("Containers");
			arr2.add("Elementary Video Formats");
		ElementeryFormats.put("Elementary Video Formats",arr2);
			ElementeryFormats.put("Containers",arr1);
			Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		 Browser.getBrowserInstance().delay(3);
		  Testplan.accessTestplan().openTestplan("TP1");
		  SuiteUtility.accessSuiteUtility().waitForPageLoading();	
		   
		//Step 2: Go to H.264 Video > Profile and enable the check and log.
		  TestplanNew.accessTestplanNew().ClickOnSection("Video");
			TestplanNew.accessTestplanNew().selectTestplanSection("H.264 Video");
			TestplanNew.accessTestplanNew().setLogForFeature("Profile");
			Browser.getBrowserInstance().delay(1);
			TestplanNew.accessTestplanNew().setCheckForFeature("Profile");
			Browser.getBrowserInstance().delay(1);
			SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			
		//Step 3: Schedule the given file and open its VR/PDF/XLS and observe the error.
//		  Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"\\Baton Customer\\JIRA\\ORF\\BSP-1196\\CANON_C300.MXF", "TP1", "Normal");
			 Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().get88Location() +"\\JiraStreamArchive\\BSP\\2019\\ORF\\BSP-1196\\CANON_C300.MXF", "TP1", "Normal");
		  MonitorTask.accessMonitorTask().waitForTaskFinished();
		  Map<String,ArrayList<String>> m=VerificationReport.accessVerificationReport().openVRInNewWindow("CANON_C300.MXF");
		  VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		  HashMap<String,HashMap<String,HashMap<String,String>>> ourmap=VerificationReport.accessVerificationReport().getAllErrors();
		  int count=0;
		  for(String s1:ourmap.keySet()) {
			  for(String s2:ourmap.get(s1).keySet()) {
				  if(ourmap.get(s1).get(s2).get("description").contains("The H.264 Video Profile is CAVLC444Intra. Specified criteria: Report as Serious if  'Profile' is not Main.")) {
		    			 count++;
		    			 break;
		    		 }
			  }
		  }
		  if(count==1) {
			  TLM.accessTLM().addReport(" Error should be reported as The H.264 Video Profile is CAVLC444Intra. Specified criteria: Report as Serious if 'Profile' is not Main.", 1, "EQ", 1, 1);
		  }
		  else {
			  TLM.accessTLM().addReport(" Error should be reported as The H.264 Video Profile is CAVLC444Intra. Specified criteria: Report as Serious if 'Profile' is not Main.", 1, "EQ", 0, 1);
		  }
		  VerificationReport.accessVerificationReport().closeVRInNewWindow(m);
		  
		}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_768.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP1");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	
		
	}
}


