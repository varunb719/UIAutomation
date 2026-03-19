package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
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
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0211 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can search entry by using criteria Ignore Errors at Audit Trail tab of VR.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0211,VR_F_0212,VR_F_0213,VR_F_0214,VR_F_0105,VR_F_0074,VR_F_0168,VR_F_0106"); 
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_F_0211(Browser browser) {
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
		 this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0211.",1);
		 /** Schedule a file. **/
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 Vector verifyFileParams = new Vector();
		 verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		 verifyFileParams.addElement("");
		 verifyFileParams.addElement("High");
		 verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
					+ "/MXFStreams/10 minutes.mxf");	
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
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		 /** Ignore error and add comment. **/
		 HashMap<String,String> data1 = new HashMap<String,String>(); 
		 data1.put("synopsis", "The chroma format of the video does not match the specified criteria.");
		 data1.put("nodename", "MPEG2 Video (ID=2,Parent=2)");
		 data1.put("ignore", "yes");
		 data1.put("comment", "New Comment");
		 VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		 
		 VerificationReport.accessVerificationReport().addReportComment("This report is valid","4");
		 
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		 VerificationReport.accessVerificationReport().ignoreActions("All Errors");
		 WebUtility.accessWebUtility().refreshBrowser();
		 VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		 try{
			 /** Start review done again because in some corner case Start Review not worked. Its just for safety.   **/
			 VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		 }catch(Exception e){}
		 VerificationReport.accessVerificationReport().restoreActions("All Errors");
		 VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		 String user = null ;
		 if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			 user = "Anonymous";
		 }else{
			 user = "Administrator";
		 }
		 Browser.getBrowserInstance().delay(5);
		 HashMap<String , HashMap<String , String >> validate1 = 
				 VerificationReport.accessVerificationReport().getAuditTrial("Any", "Ignored Errors");
		 System.out.println(validate1);
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Audit Trial Data 1 : " + validate1 ,1);
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", user);
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(errors)s", "1");
		 System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) ignored by %(user)s\"").replace("\"",""));
			if(validate1.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"%(errors)s error(s) ignored by %(user)s\"").replace("\"",""))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : user can search entry by using criteria Ignore Errors at Audit Trail tab of VR.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : user can search entry by using criteria Ignore Errors at Audit Trail tab of VR.",1,"EQ",0, 1);
			}
		 HashMap<String , HashMap<String , String >> validate2 =
				 VerificationReport.accessVerificationReport().getAuditTrial("Any", "Restored Errors");
		 System.out.println(validate2);
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Audit Trial Data 2 : " + validate2 ,1);
		 if(validate2.get("1").get("Comment").equals
				 (SuiteUtility.accessSuiteUtility().getValue("\"All errors restored by %(user)s\"").replace("\"",""))){
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : user can search entry by using criteria Restored Errors at Audit Trail tab of VR.",1,"EQ",1, 1);
			 }else{
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : user can search entry by using criteria Restored Errors at Audit Trail tab of VR.",1,"EQ",0, 1);
				 }
		 HashMap<String , HashMap<String , String >> validate3 =
				 VerificationReport.accessVerificationReport().getAuditTrial("Any", "Error Comments");
		 System.out.println(validate3);
		 
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Audit Trial Data 3 : " + validate3 ,1);
		 if(validate3.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"Comment added on %(errors)s error(s) by %(user)s\"").replace("\"",""))){
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : user can search entry by using criteria Error Comments at Audit Trail tab of VR.",1,"EQ",1, 1);
			 }else{
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : user can search entry by using criteria Error Comments at Audit Trail tab of VR.",1,"EQ",0, 1);
				 }
		 HashMap<String , HashMap<String , String >> validate4 =
				 VerificationReport.accessVerificationReport().getAuditTrial("Any", "Report Comments");
		 System.out.println(validate4);
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Audit Trial Data 4 : " + validate4 ,1);
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(comment)s", "This report is valid");
		 SuiteUtility.accessSuiteUtility().dyn_values.put("%(rating)s", "4");
		 System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"Report rating of %(rating)s is given by %(user)s \"")+
				 SuiteUtility.accessSuiteUtility().getValue("\"and added comment as: %(comment)s\"").replace("\"",""));
		 if(validate4.get("1").get("Comment").equals(SuiteUtility.accessSuiteUtility().getValue("\"Report rating of %(rating)s is given by %(user)s \"").replace("\"","")
				 + SuiteUtility.accessSuiteUtility().getValue("\"and added comment as: %(comment)s\"").replace("\"",""))){
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : user can search entry by using criteria Report Comments at Audit Trail tab of VR.",1,"EQ",1, 1);
			 }else{
				 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : user can search entry by using criteria Report Comments at Audit Trail tab of VR.",1,"EQ",0, 1);
				 }
		 /** Close VR. **/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0211.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
