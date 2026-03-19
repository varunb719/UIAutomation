package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.Map;
import java.util.ArrayList;
import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import TestPlan.OR
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver.SystemProperty;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_J420 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that PSE components is shown in VR as per Harding report only for frames having PSE Flash error.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J420");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_J420(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		TLM.accessTLM().addReport(" [ Testcase | executeTestcasse ] : Execution initiated for POS_GUI_J420",1);
//		1.In testplan, enable check for "PSE Video Flash".
		Testplan.accessTestplan().copyTestplan("MP4 Test Plan","tp","OK");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TestplanNew.accessTestplanNew().openTestplan("tp");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TestplanNew.accessTestplanNew().ClickOnSection("Video");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		int count=TestplanNew.accessTestplanNew().getCheckState("Flashy Video");
		if(count==0) {
			Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//td[normalize-space(text())='PSE Video Flash']//following::input[@type='checkbox'][1]")).click();
		}
		 TestplanNew.accessTestplanNew().clickOnSaveChanges();
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 
//		2.Schedule given stream.
	   Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedCustomerStreamPath()+"\\Baton\\Baton Customer\\JIRA\\Disney LA\\BSP-1490\\PSE-TEST-SDR_PRO-HQ_1080P23_178_20190122a.mov","tp","Normal");
	   MonitorTask.accessMonitorTask().waitForTaskFinished();
//		3.Open VR.Select report template = Detailed Report.
	   Map<String,ArrayList<String>> ourmap=VerificationReport.accessVerificationReport().openVRInNewWindow("PSE-TEST-SDR_PRO-HQ_1080P23_178_20190122a.mov");
	   VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
//		4.In VR goto section "PSE Video Flash Report".
	    SuiteUtility.accessSuiteUtility().getDivElement("otherConfigurationsBtn").click();
	    SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PSE Video Flash Report");
	    
//		5.Look for data shown in PSE Video Flash Report.
	    WebElement ele=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[text()='Timecode']//following::td[1]//div[1]"));
//     String s=ele.getText();
//	     int num= Integer.parseInt(s);
//	     int count1=0;
//	     for(int i=0;i<s.length()-4;i+=3) {
//	    	 if((s.charAt(i)>=48 && s.charAt(i)<=57) && (s.charAt(i+1)>=48 && s.charAt(i+1)<=57)) {
//	    		 continue;
//	    	 }
//	    	 else {
//	    		 TLM.accessTLM().addReport("Timecode = Timecode of frame.", 1, "EQ", 0, 1);
//	    		 count1++;
//	    		 break;
//	    	 }
//	     }
	    if(ele.getText().contains("00:00:36:16")){
	    	 TLM.accessTLM().addReport("Timecode = Timecode of frame.", 1, "EQ", 1, 1);
	     }
	    else {
	    	TLM.accessTLM().addReport("Timecode = Timecode of frame.", 1, "EQ", 0, 1);
	    }
	  if(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[text()='Luma Level']//following::td[2]")).getText().contains("0.92(1.0)")) {
		  TLM.accessTLM().addReport("Level = It shows numeric values for both Luma Level and Luma Transitions in following format Luma Level Transitions",1,"EQ",1,1);
	  }
	  else {
		  TLM.accessTLM().addReport("Level = It shows numeric values for both Luma Level and Luma Transitions in following format Luma Level Transitions",1,"EQ",0,1);
	  }
	    
	  if(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[text()='Red Level']//following::td[3]")).getText().contains("0.0(0.0)")) {
		 TLM.accessTLM().addReport("Red Level = It shows numeric values for both Red Level and Red Transitions in following format Red Level(Red Transitions).",1,"EQ",1, 1);
	  }
	  else {
		  TLM.accessTLM().addReport("Red Level = It shows numeric values for both Red Level and Red Transitions in following format Red Level(Red Transitions).",1,"EQ",0, 1);
	  }
	  if(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[text()='Extended Level']//following::td[4]")).getText().contains("0.03(1.0)")){
		  TLM.accessTLM().addReport("Extended Level = It shows numeric values for both Extended Level and Extended Transitions in following format Extended Level(Extended Transitions).",1,"EQ",1,1);
		  
	  }
	  else {
		  TLM.accessTLM().addReport("Extended Level = It shows numeric values for both Extended Level and Extended Transitions in following format Extended Level(Extended Transitions).",1,"EQ",0,1);
	  }
	  if(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[text()='Spatial Pattern']//following::td[5]")).getText().contains("False")) {
		  TLM.accessTLM().addReport("Spatial Pattern = True or False value of Spatial Pattern", 1, "EQ", 1, 1);
	  }
	  else {
		  TLM.accessTLM().addReport("Spatial Pattern = True or False value of Spatial Pattern",1,"EQ",0,1);
	  }
	     
//		6.Verify that this data is shown only for video frames where PSE error is present.
	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Video");
	WebElement ele1=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//td[text()='PSE Video Flash']//following::span[1]"));
	if(ele1.getAttribute("title").contains("Failed")) {
		TLM.accessTLM().addReport("In VR, PSE Video Flash Report, data is shown only for video frames where PSE error is presen",1,"EQ",1,1);
	}
	else {
		TLM.accessTLM().addReport("In VR, PSE Video Flash Report, data is shown only for video frames where PSE error is presen",0,"EQ",1,1);
	}
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
  TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J420",1);
  
  Testplan.accessTestplan().RemoveTestPlanUsingAPI("tp");
    SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
 
    
	}

}
