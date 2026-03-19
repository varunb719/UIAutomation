package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU27 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that any user can view and open the task from Tasks page --> My Groups if user is not a part of group "
				+ "Check that user can view his scheduled tasks on my tasks page");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU27,POS_GUI_UGU28");
		attributeMap.put("SVN_REVISION","");
	}
	
	public POS_GUI_UGU27(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	
	public void ScheduleProfileFile(String user) {
		
		String fileName = null ;
		String ProfileFile = null;
		if(user.contains("admin")) {
			fileName = "MXF/10 minutes.mxf";
			ProfileFile="/MP4Streams/test2.mp4";
		}
		else if(user.contains("user")) {
			fileName = "MP3/ABC.mxf";
			ProfileFile="/MXFStreams/MediaSet/MDS_SD_dolby_10_2.mxf";
		}
		
		else {
			
		}
		
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject(user, user);
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+"/BatonDump/TestStreams/"+fileName);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		/* Profile File */
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/************* Profile a file. *******************/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject(user, user);
		Vector parameters = new Vector();
		parameters.addElement(Path + ProfileFile);
			try{
				AdminBaton.execute("Profiles.profileFile", parameters);
				}catch(Exception e){
					e.printStackTrace();
					}
		Profiler.accessProfiler().waitForTaskFinished();
		
	}
	
	
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU27 , POS_GUI_UGU28.",	1);
		
		/* All User accounts */
		ArrayList<String> UserAccount  = new ArrayList<>();
		UserAccount.add("admin");
		UserAccount.add("user");	
		
		/*  Check for each user */
		for (String user : UserAccount) {			
				ScheduleProfileFile(user);	
				
		}
		
	
		TLM.accessTLM().addReport("Logout user ", 1);
		Home.accessHome().batonLogout(1);		
		Home.accessHome().batonLogin("user", "user", 1);
		Browser.getBrowserInstance().delay(4);
		TLM.accessTLM().addReport("Navigate to TAsk ", 1);	
		
		
		ArrayList<String> ScheduleProfile  = new ArrayList<>();
		ScheduleProfile.add("Schedule");
		ScheduleProfile.add("Profile");
			
		for(String SP : ScheduleProfile) {
			if(SP.contains("Schedule")) {
				Navigator.navigateTo("TASKS");
			}
			else if(SP.contains("Profile")) {
				Profiler.accessProfiler().gotoProfiler();
			}
			else {
				
			}
			
			/*Check in My Groups */
			ArrayList<String> TaskPage  = new ArrayList<>();
			TaskPage.add("My Groups");
			TaskPage.add("My Tasks");
				
			for(String task : TaskPage) {
				TLM.accessTLM().addReport("Task page " + task, 1);				
				Browser.getBrowserInstance().delay(4);
				TLM.accessTLM().addReport("Click on Div " + task, 1);				
				SuiteUtility.accessSuiteUtility().clickOnDivWithText(task);
				if(task.contains("My Groups")) {
					if(SP.contains("Schedule")) {
						int UserFileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("ABC.mxf");
						TLM.accessTLM().addReport(" [ UserAccount | POS_GUI_UGU27 ] : All the task schduled from Admin/Planner/User should be displayed.",1,"EQ",1, UserFileExist);
						int AdminFileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("10 minutes.mxf");
						TLM.accessTLM().addReport(" [ UserAccount | POS_GUI_UGU27 ] : All the task schduled from Admin/Planner/User should be displayed.",1,"EQ",1, AdminFileExist);
						}
					else if(SP.contains("Profile")) {
						int UserFileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("MDS_SD_dolby_10_2.mxf");
						TLM.accessTLM().addReport(" [ UserAccount | POS_GUI_UGU27 ] : All the task schduled from Admin/Planner/User should be displayed.",1,"EQ",1, UserFileExist);
						int AdminFileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("test2.mp4");
						TLM.accessTLM().addReport(" [ UserAccount | POS_GUI_UGU27 ] : All the task schduled from Admin/Planner/User should be displayed.",1,"EQ",1, AdminFileExist);
						
					}
					else {
						
					}
//					try {
//						ArrayList<String> files  = new ArrayList<>();
//						if(SP.contains("Schedule")) {
//							files.add("ABC.mxf");
//							files.add("10 minutes.mxf");
//						}
//						else if(SP.contains("Profile")) {
//							files.add("test2.mp4");
//							files.add("MDS_SD_dolby_10_2.mxf");
//						}
//						else {
//							
//						}
//						for (String file : files) {
//							Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow(file);
//							VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
//							TLM.accessTLM().addReport(" [ UserAccount | POS_GUI_UGU27 ] : All the task schduled from Admin/Planner/User should be displayed.",1,"EQ",1, 1);
//						}
//					}
//					catch(Exception e) {
//						TLM.accessTLM().addReport(" [  UserAccount | POS_GUI_UGU27 ] : All the task schduled from Admin/Planner/User should be displayed " ,1,"EQ",0, 1);
//						
//					}
				}
				else if(task.contains("My Tasks")) {
					if(SP.contains("Schedule")) {
						int UserFileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("ABC.mxf");
						TLM.accessTLM().addReport(" [  UserAccount | POS_GUI_UGU28 ] : Only Tasks scheduled form particular user should be displayed in My Task section.",1,"EQ",1, UserFileExist);
						int AdminFileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("10 minutes.mxf");
						TLM.accessTLM().addReport(" [  UserAccount | POS_GUI_UGU28 ] : Only Tasks scheduled form particular user should be displayed in My Task section.",1,"EQ",0, AdminFileExist);
					}
					else if(SP.contains("Profile")) {
						int UserFileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("MDS_SD_dolby_10_2.mxf");
						TLM.accessTLM().addReport(" [  UserAccount | POS_GUI_UGU28 ] : Only Tasks scheduled form particular user should be displayed in My Task section.",1,"EQ",1, UserFileExist);
						int AdminFileExist = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("test2.mp4");
						TLM.accessTLM().addReport(" [  UserAccount | POS_GUI_UGU28 ] : Only Tasks scheduled form particular user should be displayed in My Task section.",1,"EQ",0, AdminFileExist);
					
					}
					else {
						
					}
				}			
			}
		
	}
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU27.",	1);
		
     }

}
