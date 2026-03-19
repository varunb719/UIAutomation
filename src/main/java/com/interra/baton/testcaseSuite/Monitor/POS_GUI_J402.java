package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.guiDataBase.VerificationReportOR;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J402 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify 'Execute Post QC Actions' button is not shown for manually scheduled task not having post-qc operation."
				+ "-even if hidden setting is enabled.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J402"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J402 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J402.", 1);
		
		/****  Goto Baton Hidden settings page > Baton settings. ****/
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		
		/**** Enable setting "Allow option to execute post qc actions anytime". ****/
		WebElement check = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Allow option to execute post qc actions anytime");
		((JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance()).executeScript("arguments[0].scrollIntoView(true);", check);
		if(check.isSelected()){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Already checked ", 1, "EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on check box. ", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(check), 1);
		}
		
		WebElement click = CommonUtility.getElement("SAVE");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(click), 1);
		
		WebUtility.accessWebUtility().navigateToPage("#Tasks", 1);
		
		/***** Schedule a stream manually without post-qc actions . ****/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/MXF/10 minutes.mxf";
		Browser.getBrowserInstance().delay(3);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
//		Folders.accessFolders().scheduleTask(path, "AllFormatTestPlan", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/***** Open Report preview of the stream. ****/
		MonitorTask.accessMonitorTask().getReportPreviewClick("10 minutes.mxf");
		
		WebElement action = MonitorTaskOR.getDisplayedElement("ACTION_DETAILS");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on action detail. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(action), 1);
		
		WebElement qc_action = MonitorTaskOR.getDisplayedElement("EXECUTE_POST_QC");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Button for 'Execute Post QC Actions' is not shown in 'Report Preview'", 1, "EQ",
				(qc_action==null)?1:0, 1);
		
		WebElement cancel = MonitorTaskOR.getDisplayedElement("CANCEL");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Closed POP UP", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(cancel), 1);
		
		/***** Open VR of the stream. ***/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		 
		qc_action = MonitorTaskOR.getDisplayedElement("EXECUTE_POST_QC");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Button for 'Execute Post QC Actions' is not shown in VR at top", 1, "EQ",
				(qc_action==null)?1:0, 1);
		
		WebElement task_action = VerificationReportOR.getElement("TASK_ACTION");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on task action detail button. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(task_action), 1);
		 
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : No Action is available for the task. "
				+ "Button for 'Execute Post QC Actions' is not shown in VR 'Task Action Details'.", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("No Action is available for the task."), 1);
		 
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J402.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
		
		WebElement check = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Allow option to execute post qc actions anytime");
		if(check.isSelected()){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on check box.", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(check), 1);
		}
		else{
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Already unchecked ", 1, "EQ",1,1);
		}
		
		WebElement click = CommonUtility.getElement("SAVE");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(click), 1);
	}
}
