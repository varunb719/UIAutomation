package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.RootState;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S800 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "verify that reset to default button should be working fine");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S800");
	}

	public POS_GUI_S800(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	TreeMap<String, String> SMTP_ServerMAP = new TreeMap<String, String>();

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_S800.", 1);
		
		/**** Go to LDAP Server Page and Register ****/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LDAP Server");
		HashMap<String,String> data = new  HashMap<String,String> ();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "X5b4-NoFriPH");
		data.put("Login Attribute", "sAMAccountName");
		String message = RestApiCaller.accessRestApiCaller().addLDAPServer(data);
		System.out.println(message);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Server is  resistered successfully... ", 1, "EQ", message.equals("LDAP Server registered successfully") ? 1: 0, 1);
		
		String activate_message = RestApiCaller.accessRestApiCaller().activateLDAPServer();
		TLM.accessTLM().addReport("[REPORT | Testcase] :  Server is  activated successfully... ", 1, "EQ", activate_message.equals("LDAP activated.") ? 1: 0, 1);
		String []roleArr = {"baton.Admin","baton.Planner","baton.User","baton.Viewer"};
		String messageUpdate = RestApiCaller.accessRestApiCaller().updateLDAPServerRolesOfParticularUser("auto.u1", roleArr);
		TLM.accessTLM().addReport("[REPORT | Testcase] :  [auto.u1] is  update with new role successfully... ", 1, "EQ", messageUpdate.equals("updated successfully") ? 1: 0, 1);
		
		String []roleArr1 = {"baton.Planner","baton.User","baton.Viewer"};
		String messageUpdate1 = RestApiCaller.accessRestApiCaller().updateLDAPServerRolesOfParticularUser("auto.u2", roleArr1);
		TLM.accessTLM().addReport("[REPORT | Testcase] :   [auto.u2] is  update with new role successfully.. ", 1, "EQ", messageUpdate1.equals("updated successfully") ? 1: 0, 1);
		
		RootState.accessRootState().changeSMTPServerSettings();
		/*** Login Baton With LDAP Admin role ***/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u1", "xp2#$kal1", 1);
		TLM.accessTLM().addReport("LDAP user [auto.u1] is showing button [Reset to Default]..", 1, "EQ", checkButton("auto.u1"), 1);
		/*** Login Baton With LDAP Non Admin role ***/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u2", "xp2#$kal1", 1);
		TLM.accessTLM().addReport("LDAP user [auto.u2] is not showing button [Reset to Default]..", 1, "EQ", checkButton("auto.u2"), 0);
		
		/*** Login Baton With planner role ***/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		TLM.accessTLM().addReport("planner user is not showing button [Reset to Default]..", 1, "EQ", checkButton("planner"), 0);
		
	}
	
	
	private int checkButton(String userName){
		/******************************/
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		NetworkServices.accessNetworkSer().valuesDropDown("Mail Server");
		Browser.getBrowserInstance().delay(3);
		/********************************************/
		Browser.getBrowserInstance().delay(2);
		int flag = 0;
		WebElement buttomElem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='buttons']"));
		for (WebElement buttonName : ElementParser.accessParser().getListOfElements("button", buttomElem)) {
			System.out.println(buttonName.getText());
			if(buttonName.getText().equals("Reset to Default")) {
				flag = 1;
			}
		}
		return flag;
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S800.", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		RootState.accessRootState().changeSMTPServerSettings();
		RestApiCaller.accessRestApiCaller().deleteLDAPServer();
	}
}
