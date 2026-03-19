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
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0064 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can review the error if the error type is Warning.>");
		attributeMap.put("JIRA_ID", "BTN-23010");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "VR_F_0064,VR_F_0065,VR_F_0067, VR_F_0068,VR_F_0071");
		attributeMap.put("SVN_REVISION","72734");	
	}
	public VR_F_0064 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0064.",1);
		/** Open Detailed Report Report Template. **/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("ON");
		insidemap.put("Show Review Results",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		Browser.getBrowserInstance().delay(10);				
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath() 
				+ "/Baton/Baton Customer/JIRA/Interra-DMG/BTN-9258/black.mpg");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("black.mpg");
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		VerificationReport.accessVerificationReport().ignoreActions("All Errors");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		HashMap<String,String> data1 = new HashMap<String,String>(); 
		data1.put("synopsis", "HDR Checks enabled but HDR Metadata missing or incomplete");
		data1.put("nodename", "MPEG2 Video (ID=224)");
		data1.put("ignore", "yes");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		HashMap<String , HashMap<String , String >> validate1 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Administrator");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(warnings)s", "1");
		if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "Anonymous");
			if(validate1.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"All errors ignored by %(user)s\"").replace("\"", ""))
					&& validate1.get("2").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"%(warnings)s warning(s) ignored by %(user)s\"").replace("\"", ""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",0, 1);
			}
		}else{
			if(validate1.get("1").get("Comment").contains(SuiteUtility.accessSuiteUtility().getValue("\"All errors ignored by %(user)s\"").replace("\"", ""))
					&& validate1.get("2").get("Comment").contains(SuiteUtility.accessSuiteUtility().getValue("\"%(warnings)s warning(s) ignored by %(user)s\"").replace("\"", ""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
						+ "available in error description tab.",1,"EQ",0, 1);
			}
		}
		VerificationReport.accessVerificationReport().clickRightSectionTab("Summary");
		TreeMap<String,String> Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("black.mpg");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(taskType)s", "Task");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "25");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(ignoredErrors)s", "22");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(warnings)s", "1");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(ignoredWarnings)s", "1");
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Task result Summary is : " + Summarydetails.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim()) ,1);
		//ignored is not traslated to ignorado in portuguese
		/** japanese **/
//		フェイル (ファイルに 25 エラー(無視済み-22), 1 ワーニング(無視済み-1), 1インフォ)
//		フェイル (ファイルに25のエラーがあります(無視されます - 22), 1 ワーニング(無視済み-1), 1 情報)
		System.out.println(Summarydetails.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim()));
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"Failure\"")+
				" ("+SuiteUtility.accessSuiteUtility().getValue("\"File has %(errors)s errors (ignored-%(ignoredErrors)s)\"")+", "+SuiteUtility.accessSuiteUtility().
				getValue("\"%(warnings)s warnings (ignored-%(ignoredWarnings)s)\"")+", 1 "+SuiteUtility.accessSuiteUtility().getValue("infos")+")");
		
		if(Summarydetails.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim()).equals(SuiteUtility.accessSuiteUtility().getValue("\"Failure\"")+
				" ("+SuiteUtility.accessSuiteUtility().getValue("\"File has %(errors)s errors (ignored-%(ignoredErrors)s)\"")+", "+SuiteUtility.accessSuiteUtility().
				getValue("\"%(warnings)s warnings (ignored-%(ignoredWarnings)s)\"")+", 1 "+SuiteUtility.accessSuiteUtility().getValue("infos")+")")){
//		if(Summarydetails.get("Task Result").equals("Failure (File has 25 errors (ignored-22), 1 warnings (ignored-1), 1 infos)")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that File Format of Stream is Correct",1,"EQ",1, 1);
     	}
     	else{ 
     		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Task result Summary is : " + Summarydetails.get(SuiteUtility.accessSuiteUtility().getValue("\"%(taskType)s Result\"").trim()) ,1);
     		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that File Format of Stream is Correct",1,"EQ",0, 1);
     	}
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0064.",1); 
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}

