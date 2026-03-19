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

public class VR_C_284 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check this conformance check 5028 when setting Analyze Each Essence Separately is disabled"
		+"Check this conformance check 5028 when setting \"Analyze Each Essence Separately\" is enabled");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_284,VR_C_285");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_C_284 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_284.",1);
		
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
  		  
  //VR_C_285 starts here
		 Folders.accessFolders().gotoFoldersPage();
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 FolderOR.getElement("BatonNavigationBar").click();
		 Browser.getBrowserInstance().delay(3);
		 FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(SuiteUtility.accessSuiteUtility().get88Location()+"\\BatonQA\\BatonTestingSetup\\BatonQA\\JIRA_Issues\\BTN26700\\tc4\\BSP-1210\\IndependenceDay_006996_ORIG_V54535_IMP2160pML7SDR_23_ENG_239_Rev1-0523\\PKL_7f228e22-b1d8-4d87-9183-b51bd9d92734.xml");
		 FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(Keys.ENTER); 
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 Browser.getBrowserInstance().delay(2);
		 WebElement b=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='arrowBtnDom']"));
	      Browser.getBrowserInstance().delay(2);
	      WebUtility.accessWebUtility().clickElement(b);
		 SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Asset");
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_006996_ORIG_V54535_IMP2160pML7SDR_23_ENG_239']//preceding::input[1]")).click();
		 Browser.getBrowserInstance().delay(2);
		 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_006996_ORIG_V54535_IMP2160pML7SDR_23_ENG_239_Rev1-0523']//preceding::input[1]")).click();
		 Browser.getBrowserInstance().delay(2);
		 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_006996_ORIG_V54535_IMP2160pML7SDR_23_ENG_239_Rev2-0524']//preceding::input[1]")).click();
	      Browser.getBrowserInstance().delay(2);
		 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Verify");
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 SuiteUtility.accessSuiteUtility().clickOnDivWithText("MXFs");
		 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Verify");
		 MonitorTask.accessMonitorTask().waitForTaskFinished();
		 Map<String,ArrayList<String>> m5=VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_006996_ORIG_V54535_INT_C_ASM_IMP2160pML7SDR_23_ENG_239_ENG-51ST_RT000245_Rev1-0523");
		 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		 HashMap<String,HashMap<String,HashMap<String,String>>> ourmap5=VerificationReport.accessVerificationReport().getAllErrors();
		 int count1=0;
		 for(String s1:ourmap5.keySet()) {
			 int count=0;
	    	 for(String s2:ourmap5.get(s1).keySet()) {
	    		 if(ourmap5.get(s1).get(s2).get("synopsis").contains("Metadata mismatch between Package and MXF container.")) {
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
		  VerificationReport.accessVerificationReport().closeVRInNewWindow(m5);
		  //VR_C_285 Ends here
		  
		  //VR_C_284 Starts here
		  TestplanNew.accessTestplanNew().openTestplan("MXFs");
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
			TestplanNew.accessTestplanNew().OpenSettingInTestPlanSettingWithoutCommon("Container settings");
			TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Analyze each essence file separately");
			WebElement e1=SuiteUtility.accessSuiteUtility().getSpanElement("Analyze each essence file separately");
			e1.findElement(By.xpath(".//following::td[4]//input[1]")).click();
			 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
              SuiteUtility.accessSuiteUtility().waitForPageLoading();
              Folders.accessFolders().gotoFoldersPage();
     		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
     		 FolderOR.getElement("BatonNavigationBar").click();
     		 Browser.getBrowserInstance().delay(3);
     		 FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(SuiteUtility.accessSuiteUtility().get88Location()+"\\BatonQA\\BatonTestingSetup\\BatonQA\\JIRA_Issues\\BTN26700\\tc4\\BSP-1210\\IndependenceDay_006996_ORIG_V54535_IMP2160pML7SDR_23_ENG_239_Rev1-0523\\PKL_7f228e22-b1d8-4d87-9183-b51bd9d92734.xml");
     		 FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(Keys.ENTER); 
     		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
     		 Browser.getBrowserInstance().delay(2);
     		 WebElement b1=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='arrowBtnDom']"));
     	      Browser.getBrowserInstance().delay(2);
     	      b1.click();
     		 SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Asset");
     		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
     		 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_006996_ORIG_V54535_IMP2160pML7SDR_23_ENG_239']//preceding::input[1]")).click();
     		 Browser.getBrowserInstance().delay(2);
     		 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_006996_ORIG_V54535_IMP2160pML7SDR_23_ENG_239_Rev1-0523']//preceding::input[1]")).click();
     		 Browser.getBrowserInstance().delay(2);
     		 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_006996_ORIG_V54535_IMP2160pML7SDR_23_ENG_239_Rev2-0524']//preceding::input[1]")).click();
     	      Browser.getBrowserInstance().delay(2);
     		 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Verify");
     		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
     		 SuiteUtility.accessSuiteUtility().clickOnDivWithText("MXFs");
     		 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Verify");
     		 MonitorTask.accessMonitorTask().waitForTaskFinished();
			    Map<String,ArrayList<String>> m6=VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_006996_ORIG_V54535_INT_C_ASM_IMP2160pML7SDR_23_ENG_239_ENG-51ST_RT000245_Rev1-0523");
				 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
				 HashMap<String,HashMap<String,HashMap<String,String>>> ourmap6=VerificationReport.accessVerificationReport().getAllErrors();
			 for(String s1:ourmap6.keySet()) {
				 int count=0;
		    	 for(String s2:ourmap6.get(s1).keySet()) {
		    		 if(ourmap6.get(s1).get(s2).get("synopsis").contains("Metadata mismatch between Package and MXF container.")) {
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
			  VerificationReport.accessVerificationReport().closeVRInNewWindow(m6);
		  //VR_C_284 Ends here
	 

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

