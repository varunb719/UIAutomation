package com.interra.baton.testcaseSuite.VerificationReport;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.FolderOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_C_281 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that if conformance check 5028 is enabled , and there is mismatch in MXF and CPL metadata, proper error is reported."+
		"Verify that if conformance check 5028 is enabled , and there is no mismatch in MXF and CPL metadata, no error is reported."+
				"Verify that if conformance check 5028 is disabled , and there is mismatch in MXF and CPL metadata, no error is reported.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_281,VR_C_282,VR_C_283");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_C_281 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_281.",1);
		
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
	    
	   // Select MXF from drodown and check ID 5028 from other dropdown and enable the checkbox, if it already is not selected. Click on Save Changes.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("MXFs");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().get88Location()+ "\\BatonQA\\BatonTestingSetup\\BatonQA\\JIRA_Issues\\BTN26700\\1.1\\IMF_OV_ENG\\PKL_f9c53fc8-7884-4200-a46a-8a06b0ba11db.xml");
		
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
	    //Folders.accessFolders().scheduleTask("\\\\192.168.4.66\\sata\\Baton QA\\BatonTestingSetup\\BatonQA\\JIRA_Issues\\BTN26700\\1.1\\IMF_OV_ENG\\PKL_f9c53fc8-7884-4200-a46a-8a06b0ba11db.xml","Material eXchange Format (MXF) Test Plan", "Normal");
	    MonitorTask.accessMonitorTask().waitForTaskFinished();
	    MonitorTask.accessMonitorTask().waitForTaskFinished();
	   Map<String,ArrayList<String>> m=VerificationReport.accessVerificationReport().openVRInNewWindow("CLIPSTER_Tangled_IMF_SMI_Plugfest_05-06-14_ENG");
	   VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
	   VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
	    HashMap<String,HashMap<String,HashMap<String,String>>> ourmap=VerificationReport.accessVerificationReport().getAllErrors();
	    int count1=0;
	     for(String s1:ourmap.keySet()) {
	    	 int count=0;
	    	 for(String s2:ourmap.get(s1).keySet()) {
	    		 if(ourmap.get(s1).get(s2).get("synopsis").contains("Metadata mismatch between Package and MXF container.")) {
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
		  TLM.accessTLM().addReport("errors related to check ID 5028 will be reported in mxf file", 1, "EQ", 1, 1);
	  }
	  else {
		  TLM.accessTLM().addReport("errors related to check ID 5028 will be reported in mxf file", 1, "EQ", 0, 1);
	  }
	  count1=0;
	  verifyFileParams.clear();
	 VerificationReport.accessVerificationReport().closeVRInNewWindow(m);
	 
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams.addElement("MXFs");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().get88Location()+ "\\BatonQA\\BatonTestingSetup\\BatonQA\\JIRA_Issues\\BTN26700\\multipleCPL_1.2\\DPP_STIM_007\\PKL_DPP_STIM_007.xml" );
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
	 //Folders.accessFolders().scheduleTask("\\\\192.168.4.66\\sata\\Baton QA\\BatonTestingSetup\\BatonQA\\JIRA_Issues\\BTN26700\\multipleCPL_1.2\\DPP_STIM_007\\PKL_DPP_STIM_007.xml","Material eXchange Format (MXF) Test Plan", "Normal");
	    MonitorTask.accessMonitorTask().waitForTaskFinished();
	    MonitorTask.accessMonitorTask().waitForTaskFinished();
	   Map<String,ArrayList<String>> m1=VerificationReport.accessVerificationReport().openVRInNewWindow("DPP_STCP_003");
	    VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
	    HashMap<String,HashMap<String,HashMap<String,String>>> ourmap1=VerificationReport.accessVerificationReport().getAllErrors();
	     for(String s1:ourmap1.keySet()) {
	    	 int count=0;
	    	 for(String s2:ourmap1.get(s1).keySet()) {
	    		 if(ourmap1.get(s1).get(s2).get("synopsis").contains("Metadata mismatch between Package and MXF container.")) {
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
		  TLM.accessTLM().addReport("errors related to check ID 5028 will be reported in mxf file", 1, "EQ", 1, 1);
	  }
	  else {
		  TLM.accessTLM().addReport("errors related to check ID 5028 will be reported in mxf file", 1, "EQ", 0, 1);
	  }
	  VerificationReport.accessVerificationReport().closeVRInNewWindow(m1);
	  count1=0;
	  verifyFileParams.clear();
	 
	 Folders.accessFolders().gotoFoldersPage();	 
	 SuiteUtility.accessSuiteUtility().waitForPageLoading();
	 SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Refresh");
	 FolderOR.getElement("BatonNavigationBar").click();
	 Browser.getBrowserInstance().delay(3);
	 FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(SuiteUtility.accessSuiteUtility().get88Location()+"\\BatonQA\\BatonTestingSetup\\BatonQA\\JIRA_Issues\\BTN26700\\Supplemental_1.3\\IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2\\PKL_13723521-0021-44aa-8375-ac600c5bad5d.xml");
	 FolderOR.getElement("INPUT_BatonNavigationBar").sendKeys(Keys.ENTER); 
	 SuiteUtility.accessSuiteUtility().waitForPageLoading();
	 WebElement elem=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='arrowBtnDom']"));
	 Browser.getBrowserInstance().delay(2);
	 WebUtility.accessWebUtility().clickElement(elem);
	 SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Asset");
	 SuiteUtility.accessSuiteUtility().waitForPageLoading();
	 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV']//preceding::input[1]")).click();
	 Browser.getBrowserInstance().delay(2);
	 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='dialogContainer']//span[text()='IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF1']//preceding::input[1]")).click();
	 Browser.getBrowserInstance().delay(1);
	 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Verify");
	 SuiteUtility.accessSuiteUtility().waitForPageLoading();
	 SuiteUtility.accessSuiteUtility().clickOnDivWithText("MXFs");
	 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Verify");
	 Browser.getBrowserInstance().delay(4);
	 MonitorTask.accessMonitorTask().waitForTaskFinished();
	 MonitorTask.accessMonitorTask().waitForTaskFinished();
	 WebUtility.accessWebUtility().refreshBrowser();
	 Map<String,ArrayList<String>> m2=VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_FTR_C_FR-XX_US-NR_51_QHD_20180126_VF2");
	 WebUtility.accessWebUtility().delayForPageLoad();
	 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
	 HashMap<String,HashMap<String,HashMap<String,String>>> ourmap2=VerificationReport.accessVerificationReport().getAllErrors();
	 for(String s1:ourmap2.keySet()) {
		 int count=0;
    	 for(String s2:ourmap2.get(s1).keySet()) {
    		 if(ourmap2.get(s1).get(s2).get("synopsis").contains("Metadata mismatch between Package and MXF container.")) {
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
		  TLM.accessTLM().addReport("errors related to check ID 5028 will be reported in mxf file", 1, "EQ", 1, 1);
	  }
	  else {
		  TLM.accessTLM().addReport("errors related to check ID 5028 will be reported in mxf file", 1, "EQ", 0, 1);
	  }
	 count1=0;
	  VerificationReport.accessVerificationReport().closeVRInNewWindow(m2);

	  
		 //VR_C_282 starts here
		  AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			verifyFileParams.addElement("MXFs");
			verifyFileParams.addElement("");
			verifyFileParams.addElement("Normal");
			verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().get88Location()+"\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV\\PKL_850b4237-dea5-428c-819a-1409ee98bf82.xml");
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
				} catch (Exception e2) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
					return;
					}
		
		 // Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().get88Location()+"\\JiraStreamArchive\\BTN\\Upto_2018\\20th Century Fox LA\\BTN-30865\\Recursive_Scan\\IMF_VF_Demo_Generic\\IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV\\PKL_850b4237-dea5-428c-819a-1409ee98bf82.xml","Material eXchange Format (MXF) Test Plan","Normal");
		  MonitorTask.accessMonitorTask().waitForTaskFinished();
		  MonitorTask.accessMonitorTask().waitForTaskFinished();
		  Map<String,ArrayList<String>> m3=VerificationReport.accessVerificationReport().openVRInNewWindow("IndependenceDay_FTR_C_EN-XX_US-NR_51_QHD_20180126_OV");
			 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
			 HashMap<String,HashMap<String,HashMap<String,String>>> ourmap3=VerificationReport.accessVerificationReport().getAllErrors();
			 for(String s1:ourmap3.keySet()) {
				 int count=0;
		    	 for(String s2:ourmap3.get(s1).keySet()) {
		    		 if(ourmap3.get(s1).get(s2).get("synopsis").contains("Metadata mismatch between Package and MXF container.")) {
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
				  TLM.accessTLM().addReport("No Error related to check ID 50298 should be reported", 1, "EQ", 0, 1);
			  }
			  else {
				  TLM.accessTLM().addReport("No Error related to check ID 50298 should be reported", 1, "EQ", 1, 1);
				  
			  }
			 count1=0;
			  verifyFileParams.clear();
			  VerificationReport.accessVerificationReport().closeVRInNewWindow(m3);
			  
		  //VR_C_282 ends here
		 count1=0;
		
			  
				//VR_C_283 starts here
			  TestplanNew.accessTestplanNew().openTestplan("MXFs");
				SuiteUtility.accessSuiteUtility().waitForPageLoading();
				TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
				TestplanNew.accessTestplanNew().OpenSettingInTestPlanSettingWithoutCommon("Conformance Checks settings");
//				 if(TestplanOR.getElement("CRITERIA_BITRATE").isSelected()){
//				    	TestplanOR.getElement("CRITERIA_BITRATE").click();
//				    }
			//	WebElement a=SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Override Conformance Checks");
			WebElement 	a=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//*[normalize-space(text())='Override Conformance Checks']//following::input[@type='checkbox'][1]"));
				Browser.getBrowserInstance().delay(2);
			    SuiteUtility.accessSuiteUtility().setCheckBox(a,0);
				    SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
				    SuiteUtility.accessSuiteUtility().waitForPageLoading();
				    Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().get88Location()+"\\BatonQA\\BatonTestingSetup\\BatonQA\\JIRA_Issues\\BTN26700\\1.1\\IMF_OV_ENG\\PKL_f9c53fc8-7884-4200-a46a-8a06b0ba11db.xml", "MXFs", "Normal");
				    MonitorTask.accessMonitorTask().waitForTaskFinished();
				    Map<String,ArrayList<String>> m4=VerificationReport.accessVerificationReport().openVRInNewWindow("CLIPSTER_Tangled_IMF_SMI_Plugfest_05-06-14_ENG");
					 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
					 HashMap<String,HashMap<String,HashMap<String,String>>> ourmap4=VerificationReport.accessVerificationReport().getAllErrors();
					 for(String s1:ourmap4.keySet()) {
						 int count=0;
				    	 for(String s2:ourmap4.get(s1).keySet()) {
				    		 if(ourmap4.get(s1).get(s2).get("synopsis").contains("Metadata mismatch between Package and MXF container.")) {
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
						  TLM.accessTLM().addReport("No Error related to check ID 50298 should be reported", 1, "EQ", 0, 1);
					  }
					  else {
						  TLM.accessTLM().addReport("No Error related to check ID 50298 should be reported", 1, "EQ", 1, 1);
						  
					  }    
			  
			  VerificationReport.accessVerificationReport().closeVRInNewWindow(m4);
			  
		  //VR_C_283Ends here.
			  
		}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_281.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("MXFs");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
	}
}

