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
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0275 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that if Start review at admin account login then logout "
				+ "and open another account like user or planner or other account then message displayed in vr "
				+ "as Currently this task is being reviewed by admin. and rotating wheel is rotating.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0275,VR_F_0171");
		attributeMap.put("SVN_REVISION","73889");
		attributeMap.put("Edition", "NotStandard");
	}
	public VR_F_0275 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0275",	1);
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
		String Startmsg = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(Startmsg);
		if (Startmsg.equals(SuiteUtility.accessSuiteUtility().getValue("You have initiated process to review this report."))) {
			this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : Proper Toaster msg generated.", 1, "EQ", 1, 1);
			} else {
				this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : Proper Toaster msg generated. Reason : " + Startmsg , 1, "EQ", 0, 1);
			}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/**  Login using planner. **/
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(5);
		Home.accessHome().batonLogin("planner", "planner", 1);
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VR to be launched again!!!.",1);
		/**  Open VR again for verification of comment. **/
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		Browser.getBrowserInstance().delay(5);
		
		/**  Verify Finish Review option is still available instead of Start Review. **/
		int finish_flag = 0;
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(user)s", "admin");
    	WebElement wb  = ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj();
    	for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
    		if(elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("\"Currently this task is being reviewed by %(user)s\"")+".")
    				|| elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("\"Currently this task is being reviewed by %(user)s\""))){
    			finish_flag++;
    			break;
    		}
    	}
		
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : < Other user is being reviewed > message is appearing successfully!!!.",1,"EQ", finish_flag,1);
    	/**Logout and login by admin again.**/
    	Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(5);
		Home.accessHome().batonLogin("admin", "admin", 1);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		/**  Finish Review. **/
		Browser.getBrowserInstance().delay(3);
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		String Finishmsg = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(Finishmsg);
		if (Finishmsg.equals(SuiteUtility.accessSuiteUtility().getValue("Review process is finished. Changes are saved."))) {
			this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : Proper Toaster msg generated.", 1, "EQ", 1, 1);
			} else {
				this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : Proper Toaster msg generated. Reason : " + Finishmsg , 1, "EQ", 0, 1);
			}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0275",1); 
		/**  Delete Task. */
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
     }
	  
}

