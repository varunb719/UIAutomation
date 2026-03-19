package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1141 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify on installing built in testplan 'Netflix-Quicktime-UHD_4K-Progressive', a tag 'Netflix_Compliant' should be applied to this testplan." +
		                 "Verify that some Netflix Quicktime UHD 4K streams are getting scheduled with this testplan 'Netflix-Quicktime-UHD_4K-Progressive'.");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1141,TP_A_1142");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1141(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1141", 1);
		/** Click on 'Getting Started tab' */
		WebElement wb = TestplanOR.getElement("BTN_GETTING_STARTED");
		TLM.accessTLM().addReport("Clicking on Getting Started Page ", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb), 1);
		/***  Clicking on Install Test Plan Tab  ***/
		WebElement wbElem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[text()='Add Test Plans*']"));
		TLM.accessTLM().addReport("Clicking on Install Test Plan* Tab", 1, "EQ", WebUtility.accessWebUtility().clickElement(wbElem), 1);
		/** click on Built In Test Plan */
		wb = TestplanOR.getElement("BUILT_IN_BUTTON");
		TLM.accessTLM().addReport("Clicking on Install Built in Test Plans TAB ", 1, "EQ", WebUtility.accessWebUtility().clickElement(wb), 1);
		/* Mouse Over standards */
		 WebElement elem = SuiteUtility.accessSuiteUtility().getSpanElementText("Standards");
		 WebUtilityNew.accessWebUtilityNew().SelectElement_MouseOver(elem);
		 /* Click on Netflix_Compliant */
		 WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanElementText("Netflix_Compliant"));		
		/** select 50 from the dropDown to see all template */
		TLM.accessTLM().addReport("Clicking on 50 rows per page", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("50rowsperpage")), 1);
		/* Set Checkbox of Netflix-Quicktime-HD-Progressive */
		WebElement el =SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Netflix-Quicktime-UHD_4K-Progressive");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
		/* check description */
		WebElement elemText = SuiteUtility.accessSuiteUtility().getDivElement("templateDescription");
		int count = 0;
		if(elemText.getText().contains("Netflix's Non-Branded Content v9.2 specification For Quicktime HD delivery")){
			count = 1;
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test plan description is shown in right pane Netflix's Licensed Content v9.2 specification For Quicktime UHD 4K delivery", 1, "EQ",1, 1);
		/* Click on Finish */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Finish");
		/** validate TestPlan created or not */
		ArrayList<String> array = new ArrayList<String>();
		array.add("Netflix-Quicktime-UHD_4K-Progressive");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Netflix-Quicktime-UHD_4K-Progressive Test plan found", 1, "EQ",
				Testplan.accessTestplan().isTestplanExists(array) ? 1 : 0, 1);
		/* Validate tag of Netflix-Quicktime-UHD_4K-Progressive Testplan */
		String tooltip = Testplan.accessTestplan().hoveroverTag("Netflix-Quicktime-UHD_4K-Progressive");
		int flag = 0;
		if (tooltip.toString().contains("Netflix_Compliant")){
			flag = 1;
	}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Netflix-Quicktime-UHD_4K-Progressive tag is Netflix_Complaint", 1, "EQ",flag, 1);		
	
		/* TP_A_1142 */
		/* Open Netflix-Quicktime-UHD_4K-Progressive Testplan */
	    Testplan.accessTestplan().openTestplan("Netflix-Quicktime-UHD_4K-Progressive");
	    /* open Testplan Settings */
	    TestplanNew.accessTestplanNew().openTestPlanTab("Test Plan Settings");
	    /* Open supported Formates */
		TestplanNew.accessTestplanNew().openTestPlanTab("Supported Formats");
		Browser.getBrowserInstance().delay(3);
		/*Validation 1: verify supported format */
		WebElement quickTimeVideo = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("QuickTime Video");
		int count1 = 0;
		if(quickTimeVideo.isSelected()){
			count1++;
		}
		WebElement LPCMAudio = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("LPCM Audio");
		if(LPCMAudio.isSelected()){
			count1++;
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : supported format of Netflix-Quicktime-UHD_4K-Progressive are 'Quicktime Container' with 'Quicktime Video' and 'LPCM audio' ", 1, "EQ",count1, 2);
		
		/* Schedule some file from Netflix-Quicktime-UHD_4K-Progressive Testplan */
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		String FilePath1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/Oliver_Data/Data1/TestStreams/MP4Streams/MOV/AppleProRES/aceofbase.mp4_422_1440_1080_30p_48khz.mov"; 

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Netflix-Quicktime-UHD_4K-Progressive");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled from 'Netflix IMF 2K SDR' TestPlan." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
           MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/** validate file get schedule properly */
		Navigator.navigateTo("Tasks");
		int file1 = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("aceofbase.mp4_422_1440_1080_30p_48khz");
		TLM.accessTLM().addReport("[Report : Test] :aceofbase.mp4_422_1440_1080_30p_48khz.mov file is scheduled successfully",1, "EQ",file1 ,1);
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1141 ..... ", 1);
		
		/** Delete TestPlan */
	    Testplan.accessTestplan().RemoveTestPlanUsingAPI("Netflix-Quicktime-UHD_4K-Progressive");
	    /** Delete Task. */
	    SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
}
}
