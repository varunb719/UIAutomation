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
import com.interra.baton.guiDataBase.VerificationReportOR;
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

public class VR_A_802{

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that On clicking the error thumbnail, the corresponding error row in the background error table is highlighted."+
		"Verify navigation when some of the errors in between does not contain any large thumbnail");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_802,VR_A_803");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_802 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_802.",1);

		//goto planner
	   Testplan.accessTestplan().gotoTestplanPage();
	    SuiteUtility.accessSuiteUtility().waitForPageLoading();
	   // Create a testplan by enabling few checks from video quality like color bar, brightness,black bars etc and enable large thumbnails from testplan settings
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
			ElementeryFormats.put("Containers", arr1);
			Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
			TestplanNew.accessTestplanNew().openTestplan("TP1");
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			TestplanNew.accessTestplanNew().ClickOnSection("Video");
			TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		   TestplanNew.accessTestplanNew().setCheckForFeature("Brightness");
		   SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
		   TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");	
		   SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Video and Image settings");
//		   WebElement a=SuiteUtility.accessSuiteUtility().getSpanElement("Thumbnails");   
//			a.findElement(By.xpath(".//following::div[1]")).click();
//			Browser.getBrowserInstance().delay(3);
//			a.findElement(By.xpath(".//following::div[1]//span[normalize-space(text())='Override']")).click();
		   TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Thumbnails");
		   Browser.getBrowserInstance().delay(2);
			SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Large thumbnails for quality issues").click();
//			 WebElement a1=SuiteUtility.accessSuiteUtility().getSpanElement("Region Marking");   
//				a1.findElement(By.xpath(".//following::div[1]")).click();
//				Browser.getBrowserInstance().delay(3);
//				a1.findElement(By.xpath(".//following::div[1]//span[normalize-space(text())='Override']")).click();
			TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Region Marking");
			Browser.getBrowserInstance().delay(1);
				SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Mark Regions for quality issues").click();
				Browser.getBrowserInstance().delay(1);
				SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Mark Regions for Baton Media Player").click();
				SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
				SuiteUtility.accessSuiteUtility().waitForPageLoading();
				
				//schedule files
				AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
				Vector verifyFileParams = new Vector();
				verifyFileParams.addElement("TP1");
				verifyFileParams.addElement("");
				verifyFileParams.addElement("Normal");
				verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\StreamsForQualityChecks\\InternallyGenerated\\VideoQualityChecks\\BlackBars\\300Movie.m2v");
				
				try {
					AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
					} catch (Exception e2) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
						return;
						}
				MonitorTask.accessMonitorTask().waitForTaskFinished();
				//once verification completes, move to VR
			Map<String,ArrayList<String>> m=VerificationReport.accessVerificationReport().openVRInNewWindow("300Movie.m2v");
			VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		  List<WebElement> arr=VerificationReportOR.getListOfElements("ERROR_THUMBNAIL");
			  for(WebElement ar:arr) {
				  ar.click();
				  Browser.getBrowserInstance().delay(2);
//				  WebElement a=VerificationReportOR.getElement("NEXT_ICON");
				  WebElement a = SuiteUtility.accessSuiteUtility().getDivElement("nextImg");
				  Browser.getBrowserInstance().delay(2);
				  a.click();				  
				 WebElement el= VerificationReportOR.getElement("TEXT");
				 String str=el.findElement(By.xpath(".//b[1]")).getText().trim();
				 String s=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[contains(@class,'dgrid-row-selected')]//td[contains(@class,'field-selectedStartTimeCode')]//div[1]")).getText().trim();
				 if(str.equals(s)) {
					 TLM.accessTLM().addReport("Verify that On clicking the error thumbnail, the corresponding error row in the background error table is highlighted and Associated Error highlighted with the thumbnail navigation.", 1,"EQ", 1, 1);
				 }
				 else {
					 TLM .accessTLM().addReport("Verify that On clicking the error thumbnail, the corresponding error row in the background error table is highlighted and Associated Error highlighted with the thumbnail navigation..",1,"EQ", 0, 1);
					 
				 }
				 /*** VR_A_803 starts here***/
				 WebElement el1=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[contains(@class,'dgrid-row-selected')]//td[3]//img[1]"));
			       if(arr.get(1).equals(el1)) {
			    	   TLM.accessTLM().addReport("Navigation will be across only those errors which contain thumbnail. If the next error has no thumbnail, the navigator will navigate to the next/previous error which has the error thumbnail.", 1,"EQ", 1, 1);
			       }
			       else {
			    	   TLM.accessTLM().addReport("Navigation will be across only those errors which contain thumbnail. If the next error has no thumbnail, the navigator will navigate to the next/previous error which has the error thumbnail", 1,"EQ", 0, 1);
			       }
			       /**VR_A_803 ends here**/
			       
				 break;
				  }
		  return ;
		}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_802.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP1");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}


