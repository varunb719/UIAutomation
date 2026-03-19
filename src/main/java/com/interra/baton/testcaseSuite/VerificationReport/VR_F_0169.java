package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0169 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that result after review flag is set only after Finish Review.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0169");
		attributeMap.put("SVN_REVISION","73889");	
	}
	public VR_F_0169 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0169",	1);
		
		/** Open Detailed Report Report Template. **/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		
		
		/** Enable Show Review Results option for Detailed Report Report Template. **/
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("ON");
		insidemap.put("Show Review Results",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		
		Browser.getBrowserInstance().delay(10);				
		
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

		/**  Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		
		/**  Start Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		
		TreeMap<String, String> summary_before_ignore = VerificationReport.accessVerificationReport().getVRSumarryData("10 minutes.mxf");
		System.out.println(summary_before_ignore);
    	SuiteUtility.accessSuiteUtility().dyn_values.put("%(taskType)s", "Task");
		TLM.accessTLM().addReport(summary_before_ignore.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim()),1);
		
		/**  Ignore all errors. **/
		WebElement wb  = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
    		try{
    			if(elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Ignore Errors"))  && elem.isDisplayed()){
    				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
    				}
    			}catch(Exception e){}
    		}
    	
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("a",wb)){
    		if(elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("All Errors")))
    		{
    			TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Clicked on < All Errors > present under Ignore Error dropdown  ..... ", 1, "EQ", 
    					WebUtility.accessWebUtility().clickElement(elem), 1);
    			break;
    		}
    	}
    	
    	TreeMap<String, String> summary_after_ignore = VerificationReport.accessVerificationReport().getVRSumarryData("10 minutes.mxf");
    	TLM.accessTLM().addReport(summary_after_ignore.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim()),1);
		
		int start_review_flag = 0;
		if(summary_before_ignore.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim()).contentEquals(summary_after_ignore.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim())))
		{
			start_review_flag = 1;
			
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Task results has no changes after ignoring errors and not finishing review  ..... ", 1, "EQ",
				start_review_flag,1);
		
		/**  Finish Review. **/
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		
		Browser.getBrowserInstance().delay(30);
		
		TreeMap<String, String> summary_after_review = VerificationReport.accessVerificationReport().getVRSumarryData("10 minutes.mxf");
		TLM.accessTLM().addReport(summary_after_review.get(SuiteUtility.accessSuiteUtility().getValue("Auto QC Result")),1);
		int finish_review_flag = 0;
		if(summary_after_ignore.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim()).contentEquals(summary_after_review.get(SuiteUtility.accessSuiteUtility().getValue("Auto QC Result"))))
		{
			finish_review_flag = 1;
			
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] : Auto QC Results is showing the same results after reviewing  ..... ", 1, "EQ",
				finish_review_flag,1);
		
    	
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0169",1); 
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}

     }
}

