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

public class VR_F_0028 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the rating shown in recent task and at top corner of verification report is average of rating given by all users.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0028");
		attributeMap.put("SVN_REVISION","72734");
		attributeMap.put("Edition", "NotStandard");
	}
	public VR_F_0028 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0028.",	1);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/TestStreams/MXF/10 minutes.mxf");	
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
		VerificationReport.accessVerificationReport().addReportComment("admin comment", "4");
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/** Log out. **/
		try{
			Home.accessHome().batonLogout(1);
			}catch(Exception e){
				System.out.println("Alreday baton is logout");
				}
			Browser.getBrowserInstance().delay(3);
		/** Log in**/
		Home.accessHome().batonLogin("planner","planner",1);
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata2 = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/** Validate the deletion of rating.**/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");
		int flag = 1;
		ElementParser Elemantparse2 = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
    	WebElement wb2  = Elemantparse2.getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("img",wb2)){
    		try{
    			if(elem.getAttribute("src").contains("dots-three-vertical")){
    				flag = 0;
    				break;
    				}
    			}catch(Exception e){}
    		}
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that a user cannot delete other users rating.",1,"EQ",flag, 1);
		VerificationReport.accessVerificationReport().addReportComment("planner comment", "2");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata2);
		/** Log out. **/
		try{
			Home.accessHome().batonLogout(1);
			}catch(Exception e){
				System.out.println("Alreday baton is logout");
				}
			Browser.getBrowserInstance().delay(3);
		/** Log in**/
		Home.accessHome().batonLogin("admin","admin",1);
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata3 = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/** validate the rating. **/
		int result = 0;
		ElementParser Elemantparse = ElementParser.accessParser().processElementAsForm("BREADCRUM");
    	WebElement wb  = Elemantparse.getElementObj();
    	Outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)){
    		try{
    			if( elem.getAttribute("data-dojo-attach-point") != null 
    					&& elem.getAttribute("data-dojo-attach-point").endsWith("avgRatingDiv")){
    				if( elem.getAttribute("title") != null 
        					&& elem.getAttribute("title").endsWith("Average Rating: 3")){
    					result = 1 ;
    					break Outer;
    					}
    				}
    			}catch(Exception e){}
    		}
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : rating shown in recent task and at top corner of "
				+ "verification report is average of rating given by all users.",1,"EQ",result, 1);
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata3);
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0028.",1); 
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Log out. **/
		try{
			Home.accessHome().batonLogout(1);
			}catch(Exception e){
				System.out.println("Alreday baton is logout");
				}
			Browser.getBrowserInstance().delay(3);
		/** Log in**/
		Home.accessHome().batonLogin("admin","admin",1);
     }
}

