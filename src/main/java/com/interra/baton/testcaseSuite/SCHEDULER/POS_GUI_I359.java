package com.interra.baton.testcaseSuite.SCHEDULER;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import javax.mail.Folder;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
public class POS_GUI_I359 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check rescheduling a task with unspecififed cores for which cores were specified earlier");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I359");
		attributeMap.put("SVN_REVISION", "92406");
	}
	public POS_GUI_I359(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Test case
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I359", 1);
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>(); 
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Allocated Cores", "4"); 
		checkerCore1.put("Cores per Task", "4");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		Browser.getBrowserInstance().delay(60);
		Folders.accessFolders().scheduleTaskWithCore(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/Animax/TEST-ANIMAX.MXF",
				"AllFormatTestPlan", "High","2");
		/** Wait for completion of file. */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("TEST-ANIMAX.MXF");
		TreeMap<String,String> data2 = VerificationReport.accessVerificationReport().getVRSumarryData("TEST-ANIMAX.MXF");
		String result1 = data2.get("Allocated Cores");
		TLM.accessTLM().addReport("Used Core " +result1, 1);
		if(result1.contains("2")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Allocated Core is same as given while Selecting Test Plan",1,"EQ",1,1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Allocated Core is same as given while Selecting Test Plan",1,"EQ",0,1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		String[] TaskName = {"TEST-ANIMAX.MXF"};
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(String Task:TaskName){
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}
		//TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Rescheduling File ", 1, "EQ",WebUtility.accessWebUtility().selectPopupFormButton(wb,"reschedulebtn") == 1 ? 1 : 0, 1);
//		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Rescheduling File ", 1, "EQ",WebUtility.accessWebUtility().selectPopupFormButton(wb,"RescheduleddButtonsPanel") == 1 ? 1 : 0, 1);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : CLicking on reschedule arrow.", 1,
				"EQ", (WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("RESCHEDULE_ARROW")) ==1 ) ? 1 : 0, 1);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  Clicking on reschedule with.", 1,
				"EQ", (WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("RESCHEDULE_WITH")) ==1 ) ? 1 : 0, 1);
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("200rowsperpage"));//function
		WebElement ReschdulePopup = SuiteUtility.accessSuiteUtility().getBatonPopup("Select Test Plan to Reschedule Task");
		
		Browser.getBrowserInstance().delay(5);
		Folders.accessFolders().clickonRadioButtonTestPlan(ReschdulePopup, "AllFormatTestPlan");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		/*** Wait for completion of file. ***/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
//		result1 = data2.get("Allocated Cores");
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("TEST-ANIMAX.MXF");
		data2 = VerificationReport.accessVerificationReport().getVRSumarryData("TEST-ANIMAX.MXF");
		result1 = data2.get("Allocated Cores");
		TLM.accessTLM().addReport("Used Core after Rescheduling " +result1, 1);
		if(result1.contains("4")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : By Rescheduling file Core is allocated as Global Core",1,"EQ",1,1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : By Rescheduling file Core is allocated as Global Core",1,"EQ",0,1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_I359", 1);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}