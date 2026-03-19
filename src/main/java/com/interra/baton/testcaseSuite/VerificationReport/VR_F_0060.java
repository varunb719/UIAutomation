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
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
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

public class VR_F_0060 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Rating Related Info Added by New User Should be Dispalyed in Audit trail.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0060");
		attributeMap.put("SVN_REVISION","72734");	
		attributeMap.put("Edition", "NotStandard");
	}
	public VR_F_0060 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0060.",1);
		TreeMap<String,String> usermap;
        usermap = new TreeMap<String, String>();
		usermap.put("Name *", "newuser0681");
		usermap.put("Login ID *", "newuser0681");
		usermap.put("Password *", "newuser0681");
		usermap.put("Confirm Password *", "newuser0681");
		Accounts.accessAccounts().registerUser(usermap, 1);
		
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "newuser0681");
		HashMap <String, String> Roles = new HashMap <String, String>();
		Roles.put("Baton Viewer", "yes");
		Roles.put("Test Plans Manager", "yes");
		Roles.put("	User", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Login ID", LoginID);
		data.put("Roles", Roles);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
				+ "/BatonDump/TestStreams/MXF/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		try{
			Home.accessHome().batonLogout(1);
			}catch(Exception e){
				System.out.println("Alreday baton is logout");
				}
		Browser.getBrowserInstance().delay(3);
		try{
			Home.accessHome().batonLogin("newuser0681","newuser0681", 1);
			}catch(Exception e){
				System.out.println("Baton is login state");
				}
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		 VerificationReport.accessVerificationReport().addReportComment("my comment" , "4");
		 
		 
		 
		 
		 
		 
		HashMap<String , HashMap<String , String >> validate1 = 
				VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		if(validate1.get("1").get("Comment").equals("Report rating of 4 is given by newuser0681 and added comment as: my comment")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
					+ "available in error description tab.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : ignore error manage comments options are "
					+ "available in error description tab.",1,"EQ",0, 1);
		}
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0060.",1); 
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		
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
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String [] account={"newuser0681"};
		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
     }
}

