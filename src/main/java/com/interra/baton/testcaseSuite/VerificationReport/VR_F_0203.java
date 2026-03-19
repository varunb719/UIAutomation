package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0203 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton shows custom error entry at Audit Trail for planner user.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_F_0203"); 
		attributeMap.put("SVN_REVISION", "76605");
		attributeMap.put("Edition", "NotStandard");
	}

	public VR_F_0203 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0203.",1);
		
		/**  Schedule file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		 	} catch (Exception e2) {
		 		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
		 		return;
		 		}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Browser.getBrowserInstance().delay(15);
		try{
			Home.accessHome().batonLogout(1);
			}catch(Exception e){
				System.out.println("Alreday baton is logout");
				}
		
		Browser.getBrowserInstance().delay(3);
		try{
			Home.accessHome().batonLogin("planner","planner", 1);
			}catch(Exception e){
				System.out.println("Baton is login state");
				}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		for(WebElement element: ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())){
			if(element.getText().equals("All Tasks")){
				WebUtility.accessWebUtility().clickElement(element);
				break;
				}
			}
		 /**  Open VR. **/
		 Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		 
		 HashMap<String, String> map9 = new HashMap<String, String>();
		 map9.put("Item:", "Dropout");
		 map9.put("Severity:", "Serious");
		 map9.put("Start Time:", "00:00:00:04");
		 map9.put("End Time:", "00:00:00:08");
		 map9.put("Synopsis:", "The check specified on the Audio Content Type for AAC audio failed.");
		 map9.put("Description:", "Error for Audio");
		 map9.put("Comment:", "Comment for Audio");
		 VerificationReport.accessVerificationReport().addManualError("MPEG2 Video (ID=2,Parent=2)", map9);
		 HashMap<String , HashMap<String , String >> validate1 = 
				 VerificationReport.accessVerificationReport().getAuditTrial("Any", "Eyeball QC Errors");
		 System.out.println(validate1);
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Audit Trial Data : " + validate1 ,1);
		 
		 if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			 if(validate1.get("1").get("Comment").equals("A new error was added by Anonymous")){
				 	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : manual errors are added then it is shown in "
						+ "the audit trail section under eyeball QC errors dropdown",1,"EQ",1, 1);
				 }else{
				  	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : manual errors are added then it is shown in "
						+ "the audit trail section under eyeball QC errors dropdown",1,"EQ",0, 1);
				 }
			}else{
				if(validate1.get("1").get("Comment").equals("A new error was added by Test Plan Manager")){
				 	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : manual errors are added then it is shown in "
						+ "the audit trail section under eyeball QC errors dropdown",1,"EQ",1, 1);
				 }else{
				  	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : manual errors are added then it is shown in "
						+ "the audit trail section under eyeball QC errors dropdown",1,"EQ",0, 1);
				 }
			}
		 /** Close VR. **/
		 VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		 
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0203.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		Browser.getBrowserInstance().delay(5);
		try{
			Home.accessHome().batonLogout(1);
			}catch(Exception e){
				System.out.println("Alreday baton is logout");
				}
		
		Browser.getBrowserInstance().delay(3);
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
			}catch(Exception e){
				System.out.println("Baton is login state");
				}
		
			}
}
