package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU74 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	int HTTP ;
	int TCP ;
	int UDP ;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check for Alerts associated with SF if associated user is deleted.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU74");
		attributeMap.put("SVN_REVISION","");
	}
	
	public POS_GUI_UGU74(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		/*
		1.)create a smart folder and associate it with a smart folder alert
		2.)dlete the user which created this smart folder 
		3.)check for smart folder alert in smart folder
		*/
			
		
		TLM.accessTLM().addReport("[TestCase | POS_GUI_UGU74] : Execution started for POS_GUI_UGU74 ",1);
		
		
		/* Register user with blank field */
		TreeMap<String, String> map1 = new TreeMap<String, String>();
		map1.put("Name *", "POS_GUI_UGU54");
		map1.put("Login ID *", "POS_GUI_UGU54");
		map1.put("Password *", "POS_GUI_UGU54");		
		map1.put("Confirm Password *","POS_GUI_UGU54");		
		Accounts.accessAccounts().registerUser(map1, 1);
//		
		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU54");
		HashMap <String, String> Name = new HashMap <String, String>();
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "POS_GUI_UGU54");		
		HashMap <String, String> Email = new HashMap <String, String>();
		Email.put("E-mail", "abc@abc.com");
		Name.put("Name", "POS_GUI_UGU54");		
		HashMap <String, String> Role = new HashMap <String, String>();
		Role.put("User", "yes");
		Role.put("Baton Viewer", "yes");
		Role.put("Test Plans Manager", "yes");
		Role.put("System Administrator", "yes");
//		
		HashMap <String, HashMap <String, String>> data1 = new HashMap <String, HashMap <String, String>>();
		data1.put("Name", Name);
		data1.put("E-mail", Email);
		data1.put("Login ID", LoginID);
		data1.put("Roles", Role);				
		Accounts.accessAccounts().editUserAccount(data1, "Save");
//		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("POS_GUI_UGU54", "POS_GUI_UGU54", 1);

		NetworkServices.accessNetworkSer().ClearEMailQueue();
//		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
//		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
//		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
//		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MP3/Err_Omkara.mp3", path);
////
//		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
////		
////		//Adding the Pre QC condition
//		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
//		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
//		TreeMap<String, String[]> inneMap4 = new TreeMap<String, String[]>();
//		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
////		
//		map.put("Path", new String[] { path });
//		map.put("Name:", new String[] { "SmartFolderAutomation" });
//		outermap.put("Basic Information", map);
//		inneMap4.put("File Name:", new String[] { "matches", "*.*" });
//		inneMap4.put("QC with Test Plan:", new String[] { "Audio Test Plan" });
//		inneMap4.put("Priority:", new String[] { "Immediate" });
////		
//		outermap.put("Pre-QC Filters", inneMap4);
//		inneMap5.put("Quarantine Operation:", new String[] { "Move file to", moveLocation, "ON" });
//		outermap.put("Post-QC Filters", inneMap5);
////
//		TreeMap<String, TreeMap<String, String[]>> outermap1 = new TreeMap<String, TreeMap<String, String[]>>();
//		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
//		inneMap1.put("Send an E-mail Alert:", new String[] { Values.get("User") });
//		inneMap1.put("E-mail Template:", new String[] { "Detailed Alert E-mail" });
//		outermap1.put("File verified with errors", inneMap1);
//		SmartFolder.accessSmartFolder().registerSmartFolderWithAlerts(outermap, outermap1);
//
		
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		// Clean Email Queue.
				NetworkServices.accessNetworkSer().ClearEMailQueue();
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		 int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		 
		 String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/2232.mxf",path);
		 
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
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Move", new String[]{moveLocation});
		  outermap.put("Perform this action", inneMap2);
		  
		  //Alerts Details
		  TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap<String, String[]>>();
			TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
			inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
			inneMap4.put("E-mail Template:", new String[]{"New Template"});
			inneMap4.put("Send a TCP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1729"});
			inneMap4.put("Send a UDP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1234"});
			inneMap4.put("Send an HTTP Alert:", new String[]{"http://"+SuiteUtility.accessSuiteUtility().getSystemIP()+":8088"});
		  	outermap1.put("File copy or move ends", inneMap4);
		  	SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap,outermap1,path,"Pre QC");
		 
		  	
		  	
				
				
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		String [] account = {"POS_GUI_UGU54"};
		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		
		Navigator.navigateTo("TASKS");
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		
		Browser.getBrowserInstance().delay(5);
		
		SmartFolder.accessSmartFolder().openSmartFolder(path);
		String filterName = "PREQC";
		String xpath = "//a[text()='" + filterName + "']";
		int report = WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
		TLM.accessTLM().addReport(
				"[ API | editSmartFolderAdvancemode ] : Clicking on the smartfolder filter which has to be Editted  "
						+ filterName + "   .. ",
				1, "EQ", report, 1);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editFilterButton");
	//	WebElement Alerts = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Alerts:");
		WebElement Alerts = Browser.getBrowserInstance().getDriverInstance().findElement
		(By.xpath("//div[@data-dojo-attach-point='alertrow']//input[@value='"+Values.get("User") +"']"));
		
		if(Alerts != null) {
			TLM.accessTLM().addReport("[Testcase | POS_GUI_UGU74] : ", 1, "EQ", 1, 1);
			
		}else {
			TLM.accessTLM().addReport("[Testcase | POS_GUI_UGU74] : ", 1, "EQ", 0,0);
		}
				
		// TLM.accessTLM().addReport("[Testcase | POS_GUI_UGU74] : ", 1, "EQ", 1, ((Alerts != null) ? 1:0));
			
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU23.",1);
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}
