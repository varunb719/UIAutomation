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
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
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

public class VR_F_0219 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that proper ratings are displayed if the ratings are given by newly created user.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0219"); 
		attributeMap.put("SVN_REVISION", "76605");
		attributeMap.put("Edition", "NotStandard");
	}

	public VR_F_0219 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_F_0219.",1);
		TreeMap<String,String> usermap;
        usermap = new TreeMap<String, String>();
		usermap.put("Name *", "User_R1153");
		usermap.put("Login ID *", "User_R1153");
		usermap.put("Password *", "User_R1153");
		usermap.put("Confirm Password *", "User_R1153");
		Accounts.accessAccounts().registerUser(usermap, 1);
		
		
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "User_R1153");
		HashMap <String, String> Roles = new HashMap <String, String>();
		Roles.put("Baton Viewer", "yes");
		Roles.put("Test Plans Manager", "yes");
		Roles.put("User", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Login ID", LoginID);
		data.put("Roles", Roles);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		
		

		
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
		Map<String, ArrayList<String>> windowdata = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().addReportComment("my comment POS_GUI_R1151 admin" , "4");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/*******************************************************************/
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		try{
			Home.accessHome().batonLogout(1);
			}catch(Exception e){
				System.out.println("Alreday baton is logout");
				}
		
		Browser.getBrowserInstance().delay(3);
		try{
			Home.accessHome().batonLogin("User_R1153","User_R1153", 1);
			}catch(Exception e){
				System.out.println("Baton is login state");
				}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/*******************************************************************/
		Map<String, ArrayList<String>> windowdata1 = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(2);
		VerificationReport.accessVerificationReport().addReportComment("my comment POS_GUI_R1151 planner" , "2");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/*******************************************************************/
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
		/*******************************************************************/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata2 = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(2);
		int result = 0;
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("BREADCRUM");
    	WebElement wb  = Elemantparse.getElementObj();
    	Outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
    		try{
    			if( elem.getAttribute("data-dojo-attach-point") != null 
    					&& elem.getAttribute("data-dojo-attach-point").endsWith("avgRatingDiv")){
    				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : rating : " + elem.getAttribute("title") ,1);
    				if( elem.getAttribute("title") != null 
        					&& elem.getAttribute("title").equals("Average Rating: 3")){
    					result = 1 ;
    					break Outer;
    					}
    				}
    			}catch(Exception e){}
    		}
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : rating shown in recent task and at top corner of "
				+ "verification report is average of rating given by all users.",1,"EQ",result, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata2);
			
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0219.", 1);
		

		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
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
		String [] account={"User_R1153"};
		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
	}
}
