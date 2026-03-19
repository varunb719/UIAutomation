package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;



public class POS_GUI_S0282 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	public HashMap<String,String> attributeMap;
	TreeMap<String, String> map;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that User name is Properly Specified>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0282");
		attributeMap.put("SVN_REVISION","67051");
		attributeMap.put("Edition", "NotStandard");
	}
	
	public POS_GUI_S0282(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0282 ..... ",1);
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/Err_Omkara.mp3","Audio Test Plan","Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
//     	SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");
//     	TreeMap<String, TreeMap<String,String>> map= new TreeMap<String, TreeMap<String,String>>();
//		map=MonitorTask.accessMonitorTask().getReportPreviewInfo("Err_Omkara.mp3", "File Info");		
     	TreeMap<String,String> Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("Err_Omkara.mp3");
     	if(Summarydetails.get("Scheduled By").equals("Administrator")){
     		TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0282 ] :Verify that User name for Administrator",1,"EQ",1,1);
     	}
     	else{
     		TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0282 ] :Verify that User name for Administrator",1,"EQ",0, 1);
     	}
    	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
     	//MonitorTask.accessMonitorTask().adminAction("Delete All Tasks");
//     	AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		try{
//			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
//			}catch(Exception e){
//				e.printStackTrace();
//				}
     	 /* planner
     	 */
    	SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
     	Home.accessHome().batonLogout(1);
		/** Login */
		Home.accessHome().batonLogin("planner","planner",1);
		
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/Err_Omkara.mp3","Audio Test Plan","Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
//     	SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
     	//map= new TreeMap<String, TreeMap<String,String>>();
		//map=MonitorTask.accessMonitorTask().getReportPreviewInfo("Err_Omkara.mp3", "File Info");	
		Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");
     	Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("Err_Omkara.mp3");
     	if(Summarydetails.get("Scheduled By").trim().equals("Test Plan Manager")){
     		TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0282 ] :Verify that User name for planner",1,"EQ",1,1);
     	}
     	else{
     		TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0282 ] :Verify that User name for planner",1,"EQ",0, 1);
     	}
    	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
//    	try{
//			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
//			}catch(Exception e){
//				e.printStackTrace();
//				}
    	SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
     	/*
     	 * user
     	 */
     	Home.accessHome().batonLogout(1);
		/** Login */
		Home.accessHome().batonLogin("user","user",1);
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/Err_Omkara.mp3","Audio Test Plan","Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
//     	SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
     	//map= new TreeMap<String, TreeMap<String,String>>();
		//map=MonitorTask.accessMonitorTask().getReportPreviewInfo("Err_Omkara.mp3", "File Info");		
		Map<String, ArrayList<String>> windowdata2 = VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");
		Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("Err_Omkara.mp3");
     	if(Summarydetails.get("Scheduled By").equals("User")){
     		TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0282 ] :Verify that User name for user",1,"EQ",1, 1);
     	}
     	else{
     		TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0282 ] :Verify that User name for user",1,"EQ",0, 1);
     	}
    	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata2);
//    	try{
//			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
//			}catch(Exception e){
//				e.printStackTrace();
//				}
        	
     	
	}
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0282 ..... ",1);
	//	MonitorTask.accessMonitorTask().adminAction("Delete All Tasks");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
     }
}


