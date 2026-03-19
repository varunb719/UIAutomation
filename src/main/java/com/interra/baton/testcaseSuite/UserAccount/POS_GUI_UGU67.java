package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU67 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verfiy tasks shown on my groups page when tasks of delted user and current user both are part of the same group");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU67");
		attributeMap.put("SVN_REVISION","");
	}
	
	public POS_GUI_UGU67(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU67.",	1);

		/* 1.)Login to baton using admin user
		2.)move to setup>accounts>users page */
		
//		Accounts.accessAccounts().gotoAccountsPage();
//		Browser.getBrowserInstance().delay(2);
//		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		/* Create New Group */
		TreeMap<String, String> map1= new TreeMap<String, String>();
		map1.put("Name *", "Group_UGU67");
		Accounts.accessAccounts().registerGroup(map1, 1);
		
		/* 3.)create 2 users with admin rights say user1 and user2 
		4.)make both users part of group grouP1 
		5.)login with user1 and schedule some tasks 
		6.)login with user 2 an schedule some tasks */
		
		createUserInGroup("user1" , "10 minutes.mxf");
		createUserInGroup("user2","¥«¹«§.mxf");			
		
		/* logout and login with user2 */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2","user2", 1);
		Browser.getBrowserInstance().delay(2);
		Accounts.accessAccounts().gotoAccountsPage();
	//	Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");

		//7.)delted user1 from user2 
		String [] account = {"user1"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		

		//8.)Verfiy tasks shown on my groups page from user2 login
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Groups");
		// Need to ask to anurag which way is correct 
//		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
//		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
//		Map<String, ArrayList<String>> windowdata1  = VerificationReport.accessVerificationReport().openVRInNewWindow("�����.mxf");
//		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
		
		int user1File = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("10 minutes.mxf");
		int user2File = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("ABC.mxf");
		TLM.accessTLM().addReport("[UserAccount | POS_GUI_UGU67] : "
				+ "-all tasks belonging to the group should be shown here even if the user of the group is"
				+ " delted tasks scheduled before creation of group are not shown as a part of the group", 1,"EQ",1, (((user1File>0) && (user2File>0)) ?1:0));
		
		
		
	}
	
	public void createUserInGroup(String user, String fileName) {
		/* Register user  */
		String userName = user;
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", userName);
		map.put("Login ID *", userName);
		map.put("Password *", userName);		
		map.put("Confirm Password *",userName);		
		Accounts.accessAccounts().registerUser(map, 1);
				
		/* Give Admin rights to assign all roles */
		Accounts.accessAccounts().clickOnUserLoginID(userName);
		HashMap <String, String> Name = new HashMap <String, String>();
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", userName);		
		HashMap <String, String> Email = new HashMap <String, String>();
		Email.put("E-mail", "abc@abc.com");
		Name.put("Name", userName);		
		HashMap <String, String> Role = new HashMap <String, String>();
		Role.put("User", "yes");
		Role.put("Baton Viewer", "yes");
		Role.put("Test Plans Manager", "yes");
		Role.put("System Administrator", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Name", Name);
		data.put("E-mail", Email);
		data.put("Login ID", LoginID);
		data.put("Roles", Role);				
		Accounts.accessAccounts().editUserAccount(data, "Save");
		
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
	//	Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		Accounts.accessAccounts().clickOnUserLoginID(user);
		//Accounts.accessAccounts().clickOnButton("edit");

		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		Accounts.accessAccounts().clickOnButton("addGroup");
		Browser.getBrowserInstance().delay(5);
	
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Group_UGU67");
		Browser.getBrowserInstance().delay(5);
		AccountsOR.getDisplayedElement("ADD_GROUP").click();
		Browser.getBrowserInstance().delay(5);
		//Accounts.accessAccounts().clickOnButton("save");

		WebUtility.accessWebUtility().selectFormButton(null, "Save");
				
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(user, user,1);
		
		if(userName == "user1") {
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject(user,user);
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+"/BatonDump/TestStreams/MXF/"+fileName);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
			}
		}
		else if(userName == "user2") {
			/** Schedule a file. **/
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject(user,user);
			Vector verifyFileParams = new Vector();
			verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
			verifyFileParams.addElement("");
			verifyFileParams.addElement("High");
			verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().
					getSharedLocationPath()+"/BatonDump/TestStreams/MP3/ABC.mxf");
			/*******************************************************************/
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
				} catch (Exception e2) {
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
					return;
				}
		}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU67.",	1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}
		catch(Exception e){
				e.printStackTrace();
		}
		
		String [] account = {"Group_UGU67"};
		Accounts.accessAccounts().deleteAccounts(account, "Groups", 1);

		String [] account1 = {"user2"};
		Accounts.accessAccounts().deleteAccounts(account1, "Users", 1);
	}

}
