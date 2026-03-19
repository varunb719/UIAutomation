package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0066 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can review the error if the error type is Fatal error.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_F_0066");
		attributeMap.put("SVN_REVISION","72734");	
	}
	public VR_F_0066 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0066.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/**  Copy a testplan **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Global Test Plan With all check enable");
		para.addElement("Copied Global Test Plan");
		try{
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Open TestPlan */
		Navigator.navigateTo("PLANNER");
		Testplan.accessTestplan().openTestplan("Copied Global Test Plan");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Container Description");
		HashMap<String, HashMap<String,HashMap<String,String>>> data4 = new HashMap<String, HashMap<String,HashMap<String,String>>>();
		HashMap<String,HashMap<String,String>> BlackFrames = new HashMap<String,HashMap<String,String>>();
		HashMap<String,String> Option = new HashMap<String,String>();
		HashMap<String,String> Option1 = new HashMap<String,String>();
		Option.put("Report as", "Fatal");
		Option1.put("more than", "0");
		BlackFrames.put("Severity", Option);
		BlackFrames.put("File Size", Option1);
		data4.put("Check", BlackFrames);
		Testplan.accessTestplan().editRestrictionPane("File Size", data4);
		/** Save Changes */
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for(WebElement elem : List2){
			try{
				if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
					elem.click();
					break;
					}
				}catch(Exception e){}
			}
		Browser.getBrowserInstance().delay(3);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Element appears.", 1);
			int flag = SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Status Message Popup closed successfully.", 1, "EQ", flag, 1);
		}
		/** Schedule a file. **/
		Browser.getBrowserInstance().delay(60);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Copied Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/trailer.gxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		WebUtility.accessWebUtility().refreshBrowser();
		Map<String, ArrayList<String>> windowdata = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("trailer.gxf");
		HashMap<String,HashMap<String,HashMap<String,String>>> data2 = VerificationReport.accessVerificationReport().getSpecificNodeErrors("GXF");
		int result = 0;
		if(data2.get("GXF").get("1").get("synopsis").equals("The file size does not match the specified criteria.")){
			if(data2.get("GXF").get("1").get("severity").equals("Fatal")){
				result = 1 ;
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Result after review is shown in Task Details.",1,"EQ",result, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0066.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Object TaskReport2 = null ;
		Vector export2 = new Vector();
		export2.addElement("Copied Global Test Plan");
		try{
			TaskReport2 = AdminBaton.execute("Planner.TestPlans.remove", export2);
			System.out.println(TaskReport2.toString());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}


