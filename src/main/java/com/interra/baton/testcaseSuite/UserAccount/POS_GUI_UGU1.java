package com.interra.baton.testcaseSuite.UserAccount;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_UGU1 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that User, Group, Roles, Account policy and Ldap server page launch successfully.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU1");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU1.",	1);
		// Go to Account PAge
		Accounts.accessAccounts().gotoAccountsPage();
		
		/* Check all menu items available in setup/Accounts  */
		try {
			Browser.getBrowserInstance().delay(3);
			Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
			Browser.getBrowserInstance().delay(3);
			Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Groups");
			Browser.getBrowserInstance().delay(5);
			Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LDAP");
			Browser.getBrowserInstance().delay(3);
			Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/AccountPolicy");
			Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Roles");
			TLM.accessTLM().addReport("Users, Groups, Roles,Account Policy, LDAP server options should be displayed from dropdown.\r\n" + 
					"", 1, "EQ", 1, 1);
			
		}catch(Exception e) {
			TLM.accessTLM().addReport("At step1. Users, Groups, Roles,Account Policy, LDAP server options should be displayed from dropdown", 1, "EQ", 0, 1);
		}
		Browser.getBrowserInstance().delay(3);
		Accounts.accessAccounts().gotoAccountsPage();
		
		/* Check User header and  4 column are available */
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");		
		List<WebElement> e = AccountsOR.getListOfElements("USER_HEADER");		
		e.remove("#");
		e.remove(" ");
		int headerFlg = 0;
		for(WebElement e1 :e) {
			System.out.println(e1.getText());			
			if(e1.getText().contains("Login ID") 
					|| e1.getText().contains("Name") || e1.getText().contains("Roles") || e1.getText().contains("Groups")) {
				headerFlg++;
				TLM.accessTLM().addReport("Columns Found" + e1.getText(), 1, "EQ", 1, 1);
			}				
		}	
		TLM.accessTLM().addReport("[UserAccount | UserPage- POS_GUI_UGU1]: Number of Columns 4 - User Page : (Login ID, Name, Roles and Groups) ", 1, "EQ", 4, headerFlg);
		
		
		/* Check Add and Delete Button available */
		//int addUser = SuiteUtility.accessSuiteUtility().checkButtonExist("addUser");
		int addUser = SuiteUtility.accessSuiteUtility().checkButtonText("Add User");
		TLM.accessTLM().addReport("[UserAccount | UserPage- POS_GUI_UGU1]: ADD USER BUTTON EXIST  ", 1, "EQ", 1, addUser);
		
		//int deleteUser  = SuiteUtility.accessSuiteUtility().checkButtonExist("deleteSelected");
		WebElement deleteUser  = SuiteUtility.accessSuiteUtility().getSpanElementText("Delete");
			
		
		//TLM.accessTLM().addReport("[UserAccount | UserPage- POS_GUI_UGU1]: DELETE BUTTON EXIST  ", 1, "EQ", 1,deleteUser );
		
		if (deleteUser != null && !deleteUser.getText().isEmpty()) {
            // Report that the delete button exists
			TLM.accessTLM().addReport("[UserAccount | UserPage- POS_GUI_UGU1]: DELETE BUTTON EXISTS", 1);
           // TLM.accessTLM().addReport("[UserAccount | UserPage- POS_GUI_UGU1]: DELETE BUTTON EXISTS", 1, "EQ", 1, deleteUser);
            System.out.println("Delete button exists");
        } else {
            // Report that the delete button does not exist
           // TLM.accessTLM().addReport("[UserAccount | UserPage- POS_GUI_UGU1]: DELETE BUTTON DOES NOT EXIST", 1, "EQ", 0, "Delete button not found");

			TLM.accessTLM().addReport("[UserAccount | UserPage- POS_GUI_UGU1]: DELETE BUTTON EXISTS", 0);
            System.out.println("Delete button does not exist");
        }
		
		/* Check default User available */
		int userFlg = 0;
		List<WebElement> userList = Accounts.accessAccounts().getUserList();
		for (WebElement user : userList) {
			System.out.println(user.getText());
			if((user.getText().contains("admin")) || (user.getText().contains("planner")) || 
					(user.getText().contains("user")) || (user.getText().contains("viewer"))){
				userFlg++;
			}
		}
		System.out.println("USer flag  = " + userFlg);
		TLM.accessTLM().addReport("[UserAccount | UserPage- POS_GUI_UGU1]: displayed with default users say 'Admin Planner and user' ", 1, "EQ", 4, userFlg);
		
		Browser.getBrowserInstance().delay(3);
		
		/* Group : No registered message showing in Group Page*/
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(3);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Groups");
		Browser.getBrowserInstance().delay(2);
		WebElement groupMessage = AccountsOR.getDisplayedElement("GROUP_MESSAGE"); 
		TLM.accessTLM().addReport("[USERGROUP | GroupPage- POS_GUIUGU1] : Blank page should be displayed with messgae 'No group registered.'",  groupMessage.isDisplayed());
		
		Browser.getBrowserInstance().delay(2);
		/* Add / Delete button available in Group area */
		//int AddGroupBtn = SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Group");
	//	int AddGroupBtn = SuiteUtility.accessSuiteUtility().checkButtonExist("addGroup");
		
		int AddGroupBtn = SuiteUtility.accessSuiteUtility().checkButtonText("Add Group");
		
		TLM.accessTLM().addReport("[UserAccount | GroupPage- POS_GUI_UGU1]: ADD GROUP BUTTON EXIST  ",1, "EQ", 1,AddGroupBtn);
		//int deletedSelected = SuiteUtility.accessSuiteUtility().checkButtonExist("deleteSelected");	

		WebElement deletedSelected = SuiteUtility.accessSuiteUtility().getSpanElementText("Delete");
		int dltFlg=0;
		if(deletedSelected.isDisplayed()) {
			dltFlg = 1;
		}
		
		//int deletedSelected = WebUtility.accessWebUtility().selectFormButton(null, "Delete");
		TLM.accessTLM().addReport("[UserAccount | GroupPage- POS_GUI_UGU1]: DELETE BUTTON EXIST  ", 1, "EQ", 1,dltFlg);
				
		Browser.getBrowserInstance().delay(3);
		
		/* Roles : Check Roles header and number of columns */
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Roles");
		Browser.getBrowserInstance().delay(2);
		List<WebElement> RoleHeader = AccountsOR.getListOfElements("USER_HEADER");	
		int RoleHeaderFlg = 0;
		for(WebElement e1 :RoleHeader) {
			System.out.println(e1.getText());			
			if(e1.getText().contains("Baton Roles") 
					|| e1.getText().contains("Description") || e1.getText().contains("Users") ) {
				RoleHeaderFlg++;
				TLM.accessTLM().addReport("Columns Found in Roles" + e1.getText(), 1, "EQ", 1, 1);
			}				
		}	
		
		TLM.accessTLM().addReport("[UserAccount | GroupPage- POS_GUI_UGU1]: Three tabs should be displayed as 'Baton Roles, Description and Users'", 1, "EQ", 3, RoleHeaderFlg);
		
		Browser.getBrowserInstance().delay(3);
		
		/* Account Policy :Check header and number of column in account policy area */
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/AccountPolicy");
		Browser.getBrowserInstance().delay(2);
		List<WebElement> AccountPolicy = AccountsOR.getListOfElements("USER_HEADER");	
		int AccountPolicyFlg = 0;
		for(WebElement e1 :AccountPolicy) {
			System.out.println(e1.getText());			
			if(e1.getText().contains("Account Policy") 
					|| e1.getText().contains("Password Policy") ) {
				AccountPolicyFlg++;
				TLM.accessTLM().addReport("Header Found in Account Policy" + e1.getText(), 1, "EQ", 1, 1);
			}				
		}	
		
		TLM.accessTLM().addReport("[UserAccount | Account Policy- POS_GUI_UGU1]: Account Policy and Password Policy option should be displayed with 'Edit' button.", 1, "EQ", 2, AccountPolicyFlg);
		
		
		int Edit = SuiteUtility.accessSuiteUtility().checkButtonText("Edit");
		TLM.accessTLM().addReport("[UserAccount | Account Policy - POS_GUI_UGU1]: EDIT BUTTON EXIST  ", 1, "EQ" , 1,Edit);
		/* LDAP  : Check LDAP page message and button of register */
		Browser.getBrowserInstance().delay(3);
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LDAP");
		Browser.getBrowserInstance().delay(2);
		
		WebElement LDAPMessage = AccountsOR.getDisplayedElement("LDAP_MESSAGE");
		TLM.accessTLM().addReport("[USERGROUP | LDAP - POS_GUIUGU1] : There is no LDAP Server registered messgae should be displayed",  LDAPMessage.isDisplayed());		
		int RegisterBtnExist = SuiteUtility.accessSuiteUtility().checkButtonText("Register");
		TLM.accessTLM().addReport("USERGROUP | LDAP- POS_GUIUGU1] : REGISTER BUTTON EXIST"  , 1, "EQ" , 1,RegisterBtnExist);
	
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU1.",1);
		
		
	}

}
