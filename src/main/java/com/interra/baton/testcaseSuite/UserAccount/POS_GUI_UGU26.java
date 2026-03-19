package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

//import javax.jws.soap.SOAPBinding.Use;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU26 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that 'All Tasks, My Tasks, My Groups' option work properly in Task page for all users if there is no tasks present ");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU26");
		attributeMap.put("SVN_REVISION","");
	}
	
	public POS_GUI_UGU26(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU26.",	1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
		/* All User accounts */
		ArrayList<String> UserAccount  = new ArrayList<>();
		UserAccount.add("admin");
		UserAccount.add("planner");
		UserAccount.add("user");
		UserAccount.add("viewer");
		
		/*  Check for each user */
		for (String user : UserAccount) {
			TLM.accessTLM().addReport("Logout user ", 1);
			Home.accessHome().batonLogout(1);
			TLM.accessTLM().addReport("Login user " + user, 1);			
			Home.accessHome().batonLogin(user, user, 1);
			Browser.getBrowserInstance().delay(4);
			TLM.accessTLM().addReport("Navigate to TAsk ", 1);			
			Navigator.navigateTo("TASKS");
			
			/* List for Pages of Task */
			ArrayList<String> TaskPage  = new ArrayList<>();
			
			/* Only Admin has rights to view All TASKS  */
			if(user.contains("admin")) {
				TaskPage.add("All Tasks");
			}
			
			TaskPage.add("My Tasks");
			TaskPage.add("My Groups");
			
			for(String task : TaskPage) {
				TLM.accessTLM().addReport("Task page " + task, 1);
				
				Browser.getBrowserInstance().delay(4);
				TLM.accessTLM().addReport("Click on Div " + task, 1);
				
				Browser.getBrowserInstance().delay(3);
				SuiteUtility.accessSuiteUtility().clickOnDivWithText(task);
				String message = "There are no Tasks to display.";
				
				/* Check for Proper Mesage */
				Browser.getBrowserInstance().delay(3);
				TLM.accessTLM().addReport("[UserAccount | Testcase ] : TASK " + task + "MESSAGE (" + message  + ") ", 1);
				SuiteUtility.accessSuiteUtility().CheckDivTextExist(message);
				
			}
		}
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU26.",	1);
		
     }
}

