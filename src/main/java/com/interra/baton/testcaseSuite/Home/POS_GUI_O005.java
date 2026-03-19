package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_O005 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","POS_GUI_O005 : Verify that Report Preview Pop-up gets closed on pressing Esc key "
				                +   "POS_GUI_O006 :  Verify that Reschedule With Pop-up gets closed on pressing Esc key.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O005, POS_GUI_O006");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public POS_GUI_O005 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O005",	1);
		/**  Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MXFStreams/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Open Report Preview. **/
		MonitorTask.accessMonitorTask().getReportPreviewClick("10 minutes.mxf");
		/**  Check for Report Preview Pop-Up. **/
		int report_pop_flag = 0;
		WebElement report_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(report_pop != null){
			report_pop_flag++;
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Report Preview has been opened successfully!!.",1,"EQ", report_pop_flag,1);
		/**  Type ESCAPE Button. **/
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		Browser.getBrowserInstance().delay(2);
		/**  Check for Reschedule Preview Pop-Up again. **/
		report_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Report Preview has been close successfully after pressing < ESC key > !!.",1,"EQ", (null == report_pop ? 1:0),1);
		/**************POS_GUI_O006*********************/
		/**
		 * Select the File to be Rescheduled.
		 */
		Browser.getBrowserInstance().delay(1);
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Checkbox selected", 1 ,"EQ", 
				WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("10 minutes.mxf")),1);
		/**
		 * Open Reschedule With Popup. 
		 */
		TLM.accessTLM().addReport("REPORT | Reschedule File : Clicking Done on Arrow .", 1, "EQ", WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("RESCHEDULE_ARROW")), 1);
		TLM.accessTLM().addReport("REPORT | Reschedule File : Clicking Done on Reschedule With .", 1, "EQ", WebUtility.accessWebUtility().clickElement(CommonUtility.getElement("RESCHEDULE_WITH")), 1);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		/**  Check for Report Preview Pop-Up. **/
		int webelementpop_flag = 0;
		if(webelementpop != null)
		{
			webelementpop_flag++;
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Reschedule Popup has been opened successfully!!.",1,"EQ", webelementpop_flag,1);
		
		/**  Type ESCAPE Button. **/
		//Actions rescheduleaction = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		Browser.getBrowserInstance().delay(2);
		
		/**  Check for Reschedule Preview Pop-Up again. **/
		report_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Reschedule With Popup has been close successfully after pressing < ESC key > !!.",1,"EQ", (null == report_pop ? 1:0), 1);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O005",1); 
		
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
     }
}

