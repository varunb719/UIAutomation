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

public class VR_C_286 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that conformance check 5028 Errors are reproted in L1 test plan as well"+"Check that conformance check 5028 Errors are reproted in L2 test plan as well");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_286,VR_C_287");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_C_286 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_286.",1);
		
		//Go to Planner -> test Plan -> MXF test plan -> Test Plan Settings -> Conformance Checks settings, enable check for "Conformance Checks", select radio button Custom.
       SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PLANNER");
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
        TestplanNew.accessTestplanNew().copyTestplan("Material eXchange Format (MXF) Test Plan", "MXFs","OK");
        SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TestplanNew.accessTestplanNew().openTestplan("MXFs");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSettingWithoutCommon("Conformance Checks settings");
		 TestplanNew.accessTestplanNew().setCheckForTestPlanSettingWithID("ConformanceChecks", 1);
	     Browser.getBrowserInstance().delay(3);
	     TestplanNew.accessTestplanNew().overrideConformanceChecksMode("Custom");
	     Browser.getBrowserInstance().delay(2);
	     
	    // Select MXF from drodown and check ID 5028 from other dropdown and enable the checkbox, if it already is not selected. Click on Save Changes.
	     WebElement ele=SuiteUtility.accessSuiteUtility().getSpanElement("Override Conformance Checks");
	     ele.findElement(By.xpath(".//following::select[@name='format'][1]")).click();
	    ele.findElement(By.xpath(".//following::select[1]//option[@value='MXF']")).click();
	    ele.findElement(By.xpath(".//following::div[@data-dojo-attach-point='_buttonNode'][1]")).click();
	    Browser.getBrowserInstance().delay(3);
	    SuiteUtility.accessSuiteUtility().clickOnDivWithText("5028: Metadata mismatch between Package and MXF container.");
//	    if(!TestplanOR.getElement("CRITERIA_BITRATE").isSelected()){
//	    	TestplanOR.getElement("CRITERIA_BITRATE").click();
//	    }
	    WebElement temp=SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Override Conformance Checks");
	    SuiteUtility.accessSuiteUtility().setCheckBox(temp, 1);
	    SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
	    SuiteUtility.accessSuiteUtility().waitForPageLoading();
	    		  	 	  //VR_C_286 starts here
		  TestplanNew.accessTestplanNew().openTestplan("MXFs");
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
			TestplanNew.accessTestplanNew().setTestPlanLevel("1 (Only Headers)");
			 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
			    SuiteUtility.accessSuiteUtility().waitForPageLoading();
			    Folders.accessFolders().gotoFoldersPage();
			    SuiteUtility.accessSuiteUtility().waitForPageLoading();
			    Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().get88Location()+"\\BatonQA\\BatonTestingSetup\\BatonQA\\JIRA_Issues\\BTN26700\\Supplemental_1.3\\IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2\\PKL_13723521-0021-44aa-8375-ac600c5bad5d.xml", "MXFs", "Normal");
			    MonitorTask.accessMonitorTask().waitForTaskFinished();
				 Map<String,ArrayList<String>> m7=VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2");
				 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
				 HashMap<String,HashMap<String,HashMap<String,String>>> ourmap7=VerificationReport.accessVerificationReport().getAllErrors();
				 int count1=0;
				 for(String s1:ourmap7.keySet()) {
					 int count=0;
			    	 for(String s2:ourmap7.get(s1).keySet()) {
			    		 if(ourmap7.get(s1).get(s2).get("synopsis").contains("Metadata mismatch between Package and MXF container.")) {
			    			 count++;
			    			 break;
			    		 }
			    	 }
			    	 if(count==1) {
			    		 count1++;
			    		 break;
			    	 }
			     }
				 if(count1==1) {
					  TLM.accessTLM().addReport("Errors related to check ID 5028 will be reported. Same could be verified by checking the value in CPL file and by checking value in MXF files", 1, "EQ", 1, 1);
				  }
				  else {
					  TLM.accessTLM().addReport("Errors related to check ID 5028 will be reported. Same could be verified by checking the value in CPL file and by checking value in MXF files", 1, "EQ", 0, 1);
				  }
				 count1=0;
				  VerificationReport.accessVerificationReport().closeVRInNewWindow(m7);
			  //VR_C_286 Ends here
			    
//				  //VR_C_287 Starts here
				  TestplanNew.accessTestplanNew().openTestplan("MXFs");
				  SuiteUtility.accessSuiteUtility().waitForPageLoading();
				  TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
				   TestplanNew.accessTestplanNew().setTestPlanLevel("2 (Full Parsing)");
					 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
					    SuiteUtility.accessSuiteUtility().waitForPageLoading();
					    Folders.accessFolders().gotoFoldersPage();
						 SuiteUtility.accessSuiteUtility().waitForPageLoading();
						 FolderOR.getElement("BatonNavigationBar").click();
						 Browser.getBrowserInstance().delay(3);
						 FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(SuiteUtility.accessSuiteUtility().get88Location()+"\\BatonQA\\BatonTestingSetup\\BatonQA\\JIRA_Issues\\BTN26700\\Supplemental_1.3\\IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2\\PKL_13723521-0021-44aa-8375-ac600c5bad5d.xml");
						 FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(Keys.ENTER); 
						 SuiteUtility.accessSuiteUtility().waitForPageLoading();
						 WebElement t=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='arrowBtnDom']"));
						 Browser.getBrowserInstance().delay(2);
						 WebUtility.accessWebUtility().clickElement(t);
						 SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Asset");
						 SuiteUtility.accessSuiteUtility().waitForPageLoading();
						 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV']//preceding::input[1]")).click();
						 Browser.getBrowserInstance().delay(2);
						 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1']//preceding::input[1]")).click();
						 Browser.getBrowserInstance().delay(2);
						 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Verify");
						 SuiteUtility.accessSuiteUtility().waitForPageLoading();
						 SuiteUtility.accessSuiteUtility().clickOnDivWithText("MXFs");
						 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Verify");
						 MonitorTask.accessMonitorTask().waitForTaskFinished();
						 Map<String,ArrayList<String>> m8=VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2");
						 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
						 HashMap<String,HashMap<String,HashMap<String,String>>> ourmap8=VerificationReport.accessVerificationReport().getAllErrors();
						 for(String s1:ourmap8.keySet()) {
							 int count=0;
					    	 for(String s2:ourmap8.get(s1).keySet()) {
					    		 if(ourmap8.get(s1).get(s2).get("synopsis").contains("Metadata mismatch between Package and MXF container.")) {
					    			 count++;
					    			 break;
					    		 }
					    	 }
					    	 if(count==1) {
					    		 count1++;
					    		 break;
					    	 }
					     }
						 if(count1==1) {
							  TLM.accessTLM().addReport("Errors related to check ID 5028 will be reported. Same could be verified by checking the value in CPL file and by checking value in MXF files", 1, "EQ", 1, 1);
						  }
						  else {
							  TLM.accessTLM().addReport("Errors related to check ID 5028 will be reported. Same could be verified by checking the value in CPL file and by checking value in MXF files", 1, "EQ", 0, 1);
						  }
						 count1=0;
						  VerificationReport.accessVerificationReport().closeVRInNewWindow(m8);

				 //VR_C_287 Ends here
						 
		}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_284.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("MXFs");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
	}
}

