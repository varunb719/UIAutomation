package com.interra.baton.testcaseSuite.UserAccount;

import java.io.File;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Folders;

public class POS_GUI_UGU126 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Validate API Token Creation by “User” Role" + "Validate API Token Creation by Planner Role" + "Validate API Token Creation by “Self-Created” Role");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU126 ,POS_GUI_UGU127,POS_GUI_UGU128");
	}

	public POS_GUI_UGU126(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU127.", 1);
		Home.accessHome().batonLogin("admin", "admin",1);
		
		Accounts.accessAccounts().createUserInGroup("user2", "admin_rights");
		Browser.getBrowserInstance().delay(5);
		 ArrayList<String> userRoles = new ArrayList<>();
	        userRoles.add("planner");
	        userRoles.add("user");
	        userRoles.add("user2");
	        
	        for (String role : userRoles) {
	        	 Home.accessHome().batonLogin("admin", "admin", 1);
	     		Navigator.navigateTo("Users");
	     		Accounts.accessAccounts().clickOnUserLoginID(role);
	     		Accounts.accessAccounts().deleteApiTokenIfExists();
	     		
	     		Home.accessHome().batonLogin(role, role, 1);
	     		Navigator.navigateTo("Users");
	    		Accounts.accessAccounts().clickOnUserLoginID(role);
	    		
 int ret1 = 0;
	 try {
	   		  WebElement generateBtn = SuiteUtility.accessSuiteUtility().getAnchorTag("apiToken");
	   			 generateBtn.click();
	   			  this.objBrowser.objTLM.addReport("Clicked on 'Generate API Token' button", 1);
	   			  WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopup();
	   				SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Create API Token with an expiry date");
	   				 WebElement expiryInput = Accounts.accessAccounts().getExpiryInput();
	   				 expiryInput.clear();
	   			     expiryInput.sendKeys("21"); 
	   			     this.objBrowser.objTLM.addReport("Entered integer expiry value '21'", 1);
	   			     SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Generate");
	   			  TLM.accessTLM().addReport("API Token generation:",1,"EQ",ret1 == 1 ? 1 : 0,1 );
	   		       
	    } catch (Exception e) {
			        System.out.println("Unexpected error in API token logic: " + e.getMessage());
			  }
	      }	        
}	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
try {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU126 ..... ",
				1);
		String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		Home.accessHome().batonLogin("admin", "admin",1);
		String [] account = {"user2"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Accounts.accessAccounts().deleteApiTokenIfExists(); 

    } catch (Exception e) {
    System.out.println("Unexpected error in API token logic: " + e.getMessage());
    }
}
	
	
}

