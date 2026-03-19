package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1182 {
	public HashMap<String,String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check that between criteria added in shot transition should be working fine");
		attributeMap.put("JIRA_ID", "None");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_1182");
		attributeMap.put("SVN_REVISION", "");
	}
	public TP_A_1182(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_A_1182", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_1182");
		Testplan.accessTestplan().openTestplan("TP_A_1182");

		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Shot Transition");
		
		ArrayList<WebElement> restrictions = new ArrayList<WebElement>();
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		
		try{
			TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Shot Length", 1);
		}
		catch(Exception e){
			System.out.println(e);
		}
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebElement SC1 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Frequency", 0);
		WebUtility.accessWebUtility().setElementText(SC1, "20");
		
		WebElement SC2 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Frequency", 1);
		WebUtility.accessWebUtility().setElementText(SC2, "50");	
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath()  + 
		File.separator + "Baton" + File.separator + "Baton Customer"+ File.separator + "JIRA" + File.separator + "France3" +
		File.separator + "BTN-48543" + File.separator + "VIDEO_Image_unie_non_souhaitee_et_Dropout_00-00-51-01_PG016PKS-A.mxf" ;
	    HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "TP_A_1182");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		System.out.println(Path);
		
		Navigator.navigateTo("TASKS");
		VerificationReport.accessVerificationReport().openVRInNewWindow("VIDEO_Image_unie_non_souhaitee_et_Dropout_00-00-51-01_PG016PKS-A.mxf");
		 HashMap<String,HashMap<String,HashMap<String,String>>> ourmap=VerificationReport.accessVerificationReport().getAllErrors();
		  int count=0;
		  for(String s1:ourmap.keySet()) {
			  for(String s2:ourmap.get(s1).keySet()) {
				  if(ourmap.get(s1).get(s2).get("description").contains
						  ("The shot  duration is 00:00:00:01, starting from 00:00:51:02 to 00:00:51:02. Specified criteria: Report as Serious if  'Shot Length'  between 00:00:00:020 and 00:00:00:050")) {
					     count++;
		    			 break;
		    		 }
			  }
		  }
		  if(count==1) {
			  TLM.accessTLM().addReport(" The shot  duration is 00:00:00:01, starting from 00:00:51:02 to 00:00:51:02. Specified criteria: Report as Serious if  'Shot Length'  between 00:00:00:020 and 00:00:00:150", 1, "EQ", 1, 1);
		  }
		  else {
			  TLM.accessTLM().addReport(" The shot  duration is 00:00:00:01, starting from 00:00:51:02 to 00:00:51:02. Specified criteria: Report as Serious if  'Shot Length'  between 00:00:00:020 and 00:00:00:150", 1, "EQ", 0, 1);
		  }
		//  VerificationReport.accessVerificationReport().closeVRInNewWindow();
		
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1182", 1);
		try{
			this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Clean State initiated for TP_A_1182.", 1);
		
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_1182", null);
		}catch (Exception e) {
			objBrowser.objTLM.addReport("[CLEANUP ERROR] : Failed to delete test plan - " + e.getMessage(), 0);
		}
	}
}
