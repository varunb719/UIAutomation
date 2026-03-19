package com.interra.baton.testcaseSuite.UserAccount;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU60 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the new owner of smart folder which was created by delted user by putting more files in the folder.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU60");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_UGU60(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU60.", 1);
		
		
		String admintokenID = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		TRM.BatonToken = admintokenID;
		
		
		String HomePage = objBrowser.getDriverInstance().getWindowHandle();
		
		/* Register first user */

		TreeMap<String,String>
  		firstuser = new TreeMap<String, String>(); 
		firstuser.put("Name *","user1");
		firstuser.put("Login ID *","user1");
		firstuser.put("Password *","user1");
		firstuser.put("Confirm Password *","user1");
		Accounts.accessAccounts().registerUser(firstuser, 1);
		
		Accounts.accessAccounts().clickOnUserLoginID("user1");
		HashMap <String, String> firstUserName = new HashMap <String, String>();
		HashMap <String, String> firstUserLoginID = new HashMap <String, String>();
		firstUserLoginID.put("Login ID", "user1");		
		firstUserName.put("Name", "user1");
		HashMap <String, String> firstUserEmail = new HashMap <String, String>();
		firstUserEmail.put("E-mail", "admin_rights2@abc.com");				
		HashMap <String, String> FirstUserRole = new HashMap <String, String>();
		FirstUserRole.put("User", "yes");
		FirstUserRole.put("Baton Viewer", "yes");
		FirstUserRole.put("Test Plans Manager", "yes");
		FirstUserRole.put("System Administrator", "yes");
		
		HashMap <String, HashMap <String, String>> FirstUserdata = new HashMap <String, HashMap <String, String>>();
		FirstUserdata.put("Name", firstUserName);
		FirstUserdata.put("E-mail", firstUserEmail);
		FirstUserdata.put("Login ID", firstUserLoginID);
		FirstUserdata.put("Roles", FirstUserRole);				
		Accounts.accessAccounts().editUserAccount(FirstUserdata, "Save");
		
		/* Register User2 */
		TreeMap<String,String>
  		seconduser = new TreeMap<String, String>(); 
		seconduser.put("Name *","user2");
		seconduser.put("Login ID *","user2");
		seconduser.put("Password *","user2");
		seconduser.put("Confirm Password *","user2");
		Accounts.accessAccounts().registerUser(seconduser, 1);
		
		Accounts.accessAccounts().clickOnUserLoginID("user2");
		HashMap <String, String> secondUserName = new HashMap <String, String>();
		HashMap <String, String> secondUserLoginID = new HashMap <String, String>();
		secondUserLoginID.put("Login ID", "user2");		
		secondUserName.put("Name", "user2");
		HashMap <String, String> secondUserEmail = new HashMap <String, String>();
		secondUserEmail.put("E-mail", "admin_rights1@abc.com");				
		HashMap <String, String> secondUserRole = new HashMap <String, String>();
		secondUserRole.put("User", "yes");
		secondUserRole.put("Baton Viewer", "yes");
		secondUserRole.put("Test Plans Manager", "yes");
		secondUserRole.put("System Administrator", "yes");
		
		HashMap <String, HashMap <String, String>> secondUserdata = new HashMap <String, HashMap <String, String>>();
		secondUserdata.put("Name", secondUserName);
		secondUserdata.put("E-mail", secondUserEmail);
		secondUserdata.put("Login ID", secondUserLoginID);
		secondUserdata.put("Roles", secondUserRole);				
		Accounts.accessAccounts().editUserAccount(secondUserdata, "Save");
		System.out.println("Registered both user");
		
		
		
		/* 5.Now Logout and Login Using New User1 */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1", 1);
		
		
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("user1", "user1");
		  
		
		
		/* Register smart folder */
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();

//		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
//		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
//		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
//		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Main Hoon Don.mp3",path); 			
//		
//		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
//	    /**
//	     * Adding the Pre QC condition
//	     */
//	    TreeMap<String, TreeMap<String, String[]>> outermap=new TreeMap<String, TreeMap<String, String[]>>();
//		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
//		TreeMap<String, String[]> inneMap3= new TreeMap<String, String[]>();
//		TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
//		TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
//		TreeMap<String, String[]> inneMap6= new TreeMap<String, String[]>();
//		map.put("Path",new String[]{path});
//		map.put("Name:",new String[]{ "SmartFolderAutomation"});
//           outermap.put("Basic Information", map);
//           inneMap4.put("File Name:", new String[]{"matches","*.*"});
//			inneMap4.put("QC with Test Plan:", new String[]{"Global Test Plan"});
//			inneMap4.put("Priority:", new String[]{"Immediate"});
//			outermap.put("Pre-QC Filters", inneMap4);
//			inneMap5.put("Quarantine Operation:", new String[]{"Move file to",moveLocation,"ON"});
//			outermap.put("Post-QC Filters", inneMap5);
//			inneMap3.put("Formats :", new String[]{"PDF","XML","XLS","BVR"});
//			inneMap3.put("Using Template", new String[]{"Detailed Report"});
//			inneMap3.put("With Criteria", new String[]{"File has errors or warnings"});
//			outermap.put("Save Report:",inneMap3);
//		  
//			TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap<String, String[]>>();
//			TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
//			inneMap1.put("Send an E-mail Alert:", new String[]{Values.get("User")});
//			inneMap1.put("E-mail Template:", new String[]{"New Template"});
//			inneMap1.put("Send a TCP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1729"});
//			inneMap1.put("Send a UDP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1234"});
//			inneMap1.put("Send an HTTP Alert:", new String[]{"http://"+SuiteUtility.accessSuiteUtility().getSystemIP()+":8088"});
//			outermap1.put("Task is completed", inneMap1);
//	//		SmartFolder.accessSmartFolder().registerSmartFolderWithAlerts(outermap,outermap1);
//		  	
//		  ArrayList<String> list=new ArrayList<String>();
//		  list.add(path);
//		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");

		
			String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
			String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";   
			TreeMap<String, String[]> map= new TreeMap<String, String[]>();
			map.put("Path",new String[]{path});
			map.put("Name:",new String[]{ "SmartFolderAutomation"});
		
			SmartFolder.accessSmartFolder().registerSmartFolder(map);
			
			/**
			 * Change the Smart folder to Advance mode
			 */
		    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		    
		    /**
		     * Adding the Pre QC condition
		     */
			  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
			  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
			  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
			  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
			  innemap.put("Filter Name", new String[]{"CopyPREQC"});
			  outermap.put("Basic Information", innemap);
			  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
			  outermap.put("Criteria selection:", inneMap1);
			  inneMap2.put("QC", new String[]{"Audio Test Plan","4","Urgent"});
			  outermap.put("Perform this action", inneMap2);
			  
			  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
			 /**
			  * Post QC 
			  */
			  
			   outermap= new TreeMap<String, TreeMap<String,String[]>>();
			   innemap= new TreeMap<String, String[]>();
			   inneMap1= new TreeMap<String, String[]>();
			   inneMap2= new TreeMap<String, String[]>();
			   innemap.put("Filter Name", new String[]{"CopyPOSTQC"});
			   outermap.put("Basic Information", innemap);
			   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
			   outermap.put("Criteria selection:", inneMap1);
			   inneMap2.put("Copy", new String[]{moveLocation});
			   outermap.put("Perform this action", inneMap2);
			   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
			   /**
				   * Now Click on Resume watching 
				   */
			   
				ArrayList<String> list=new ArrayList<String>();
				list.add(path);
				SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
				String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
				SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Err_Omkara.mp3",path);
				list.clear();
				list=(ArrayList<String>) MonitorTask.accessMonitorTask().getExpectedTask_UsingAPI_For_SF();
		        if(list.isEmpty()){
		        	 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] : The File is  not Scheduled by Smart Folder .......", 1,"EQ",0,1);
		        	 return;
		        }
		        
		       MonitorTask.accessMonitorTask().waitForTaskFinished();
	
		
		/* Logout from user1 and login to user2 */  
		
		Browser.getBrowserInstance().delay(50);
		  	  
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2", 1);
		
		/* Delete user1 account */
        String [] account = {"user1"};
		
		
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU60] : DELETE USER ACCOUNT",1);
		
		/* navigate to Task */
		Navigator.navigateTo("TASKS");
		
		
		/* validate */
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.contains("Err_Omkara.mp3")){
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is not Scheduled .......", 1,"EQ",0,1);
		}
		
		/***   Add User in the current column from the configure columns.   ***/
		 MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("User",1);		
		
		WebElement userExist = MonitorTask.accessMonitorTask().getMonitorColumn("User");
		TLM.accessTLM().addReport("[UserAccount | POS_GUI_UGU30] : Showing Name of Current Logged in" + 
				"user2",userExist.getText().contains("user1"));		
		Browser.getBrowserInstance().delay(3);
		
		/* open VR */
		VerificationReport.accessVerificationReport().openVRInNewWindow("Err_Omkara.mp3");
		
		/* Get Summary Details and check file is scheduled by user2 */
		TreeMap<String, String> summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("Err_Omkara.mp3");
		String userName = summarydetails.get(SuiteUtility.accessSuiteUtility().getValue("Scheduled By").trim());
		System.out.println(userName);
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU60] : User name is user2.", 1,
				"EQ", userName.contains("user1") ? 1:0, 1);
//		
		/* Post QC operation */
		List<String> movelist= new ArrayList<String>();
		movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
		
		if(movelist.contains("Err_Omkara.mp3")){
    		this.objBrowser.objTLM.addReport(
      				" [ REPORT | Smart Folder ] :MESS : Post QC filter is working fine ......"
      						 + " .. ", 1, "EQ", 1, 1);
    		return;
    	}
    	else{
    		
    		this.objBrowser.objTLM.addReport(
      				" [ REPORT | Smart Folder ] :MESS : Post QC filter is not working fine ......"
      						 + " .. ", 1, "EQ", 0, 1);}


}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_UGU60 ..... ",1);
		try {
			TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().batonLogin("admin","admin", 1);
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			String [] account={"user2"};
			Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}catch(Exception e){
			e.printStackTrace();
		}	
}
}
