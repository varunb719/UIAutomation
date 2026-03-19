package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU84 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify new owner of tasks , alerts, SF when owner deltes a user having lesser role than the owner");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU84");
		
	}
	
	public POS_GUI_UGU84(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}


	public final void executeTestcase() {
		Accounts.accessAccounts().createUserInGroup("user1" , "admin_rights");
		Accounts.accessAccounts().createUserInGroup("user2", "user_rights");
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1",1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3");
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2",1);
		
		Navigator.navigateTo("Users");
		int DeleteRights=1;
		try {
			DeleteRights = SuiteUtility.accessSuiteUtility().checkButtonExist("deleteSelected");
			TLM.accessTLM().addReport("[UserAccount |  POS_GUI_UGU84] : User not rights ..", 1, "EQ", (DeleteRights==1)?0:1,1);
		}
		catch(NullPointerException e) {
			TLM.accessTLM().addReport("[UserAccount |  POS_GUI_UGU84] : User not rights"+e.getMessage(),1, "EQ", 0,
					1);			
		}
			
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU75.",	1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
		String [] account = {"user1"};
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		String [] account1 = {"user2"};
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account1, "Users", 1);
     }
}
