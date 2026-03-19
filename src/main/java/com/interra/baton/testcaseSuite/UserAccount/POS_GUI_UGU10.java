package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU10 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that 'change Password' button is displayed if we login with any user\r\n" + 
				"\r\n" + 
				"Note: Check with all users (Admin, Planner, User, Viewer)");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU10");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU10(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		
		
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU10.",	1);
		/* 1. Launch the application and log in as a admin/planner/user/viewer user.
		2. Go to Setup-> Account --> User account */
		ArrayList<String> user  = new ArrayList<>();
//		user.add("admin");
		user.add("planner");
		user.add("user");
		user.add("viewer");
		
		for (String userName : user) {
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin(userName, userName, 1);
			Accounts.accessAccounts().gotoAccountsPage();
			
			/* 3. Click on planner link and observe */			
			Accounts.accessAccounts().clickOnUserLoginID(userName);	
			
			/* 4. Click on 'Change' button */			
			WebElement changePassword =  SuiteUtility.accessSuiteUtility().getAnchorTag("changePassword");
			WebUtility.accessWebUtility().clickElement(changePassword);
	
			int Discard = SuiteUtility.accessSuiteUtility().checkAnchorTagExist("discard");
			TLM.accessTLM().addReport("[UserAccount | Testcase] :  Change password popup window should be open with Discard button", 1, "EQ", 1, Discard);
			
			/* 5. Click on save button */
			int Save = SuiteUtility.accessSuiteUtility().checkAnchorTagExist("save");
			TLM.accessTLM().addReport("[UserAccount | Testcase] : At step 4. Change password popup window should be open with save button", 1, "EQ", 1, Save);			
			WebElement getsaveBtn = SuiteUtility.accessSuiteUtility().getAnchorTag("save");
			int saveBtn =  WebUtility.accessWebUtility().clickElement(getsaveBtn);
			TLM.accessTLM().addReport("[UserAccount | Testcase] : CLICK SAVE Button exist", 1, "EQ", 1, saveBtn);
			int toastMsg = SuiteUtility.accessSuiteUtility().verifyToolTipText("This value is required");
			
			TLM.accessTLM().addReport("[UserAccount | Testcase] : TOAST MSG - At step5. 'This value is required' error message should be displayed ", 1, "EQ", 1, toastMsg);
			WebElement changePassword1 =  SuiteUtility.accessSuiteUtility().getAnchorTag("changePassword");
			WebUtility.accessWebUtility().clickElement(changePassword1);
			
			/* 6. Provide the old password, new password and confirm new password and Click on Discard button */
			ArrayList<String> attributes  = new ArrayList<>();
			attributes.add("Old Password");
			attributes.add("New Password");
			attributes.add("Confirm New Password");
			for (String str : attributes) {
				WebElement values = SuiteUtility.accessSuiteUtility().getInputElementAfterText(str);
				if(str.contains("Old Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName);
				}
				if(str.contains("New Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName+"1");
				}
				if(str.contains("Confirm New Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName+"1");
				}
			}	
			WebElement discardBtn = SuiteUtility.accessSuiteUtility().getAnchorTag("discard");
			
			TLM.accessTLM().addReport("[UserAccount | Testcase] : ", 1, "EQ", 1, WebUtility.accessWebUtility().clickElement(discardBtn));
			
			Accounts.accessAccounts().gotoAccountsPage();
			Browser.getBrowserInstance().delay(2);
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin(userName, userName, 1);
			Accounts.accessAccounts().gotoAccountsPage();
			/* 3. Click on planner link and observe */			
			Accounts.accessAccounts().clickOnUserLoginID(userName);	
			WebElement changePassword2 =  SuiteUtility.accessSuiteUtility().getAnchorTag("changePassword");
			WebUtility.accessWebUtility().clickElement(changePassword2);
		
			for (String str : attributes) {
				WebElement values = SuiteUtility.accessSuiteUtility().getInputElementAfterText(str);
				if(str.contains("Old Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName);
				}
				if(str.contains("New Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName+"1");
				}
				if(str.contains("Confirm New Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName+"2");
				}
			}
			
			WebElement saveClick = SuiteUtility.accessSuiteUtility().getAnchorTag("save");
			TLM.accessTLM().addReport("[UserAccount | Testcase] : Check Save Button exist", 1, "EQ", 1, WebUtility.accessWebUtility().clickElement(saveClick));
			
			int toastMsg1 = SuiteUtility.accessSuiteUtility().verifyToastContent("Password did not match");
			TLM.accessTLM().addReport("[UserAccount | Testcase] : TOAST MSG SHOWING OF NOT MATCH - At step8. Error message should be displayed as 'Password and Confirm password didn't match' ", 1, "EQ", 1, toastMsg1);		

			/* 7. Again click on 'Change' button */
			WebElement changePassword3 =  SuiteUtility.accessSuiteUtility().getAnchorTag("changePassword");
			WebUtility.accessWebUtility().clickElement(changePassword3);
		
			/* 8. Provide the old password, new password and enter wrong password in confirm new password check box and click on save button */
			for (String str : attributes) {
				WebElement values = SuiteUtility.accessSuiteUtility().getInputElementAfterText(str);
				if(str.contains("Old Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName);
				}
				if(str.contains("New Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName+"1");
				}
				if(str.contains("Confirm New Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName+"2");
				}
			}
			WebElement getsaveBtn1 = SuiteUtility.accessSuiteUtility().getAnchorTag("save");
			TLM.accessTLM().addReport("[UserAccount | Testcase] : SAVE AFTER CHANGE PASSWORD WRONG CONFIRM PASSWORD", 1, "EQ", 1, WebUtility.accessWebUtility().clickElement(getsaveBtn1));
			
			 /* Provide the old password, new password and confirm new password and click on save button */
			for (String str : attributes) {
				WebElement values = SuiteUtility.accessSuiteUtility().getInputElementAfterText(str);
				if(str.contains("Old Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName);
				}
				if(str.contains("New Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName+"1");
				}
				if(str.contains("Confirm New Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName+"1");
				}
			}
			WebElement getsaveBtn2 = SuiteUtility.accessSuiteUtility().getAnchorTag("save");
			TLM.accessTLM().addReport("[UserAccount | Testcase] : SAVE AFTER CHANGE PASSWORD", 1, "EQ", 1, WebUtility.accessWebUtility().clickElement(getsaveBtn2));
			/* 10. Login in Baton with old password */
//			Accounts.accessAccounts().gotoAccountsPage();
//			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin(userName, userName, 1);
			WebElement message = Home.accessHome().getSpanMessageOnLoginPage();
			TLM.accessTLM().addReport("[UserAccount | Testcase ]:Not able to login with old PAssword",
					(message.getText().contains("Login ID or password is incorrect. Please try again.")));
			Browser.getBrowserInstance().delay(3);	
			/* 11. Login in Baton with new password */
			Home.accessHome().batonLogin(userName, userName+"1",1);
			
			// Revert PAssword 
			
			Accounts.accessAccounts().gotoAccountsPage();
			Accounts.accessAccounts().clickOnUserLoginID(userName);	
			WebElement changePasswordRevert =  SuiteUtility.accessSuiteUtility().getAnchorTag("changePassword");
			WebUtility.accessWebUtility().clickElement(changePasswordRevert);
		
			for (String str : attributes) {
				WebElement values = SuiteUtility.accessSuiteUtility().getInputElementAfterText(str);
				if(str.contains("Old Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName+"1");
				}
				if(str.contains("New Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName);
				}
				if(str.contains("Confirm New Password")) {
					WebUtility.accessWebUtility().setElementText(values,userName);
				}
			}
			WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTag("save"));
			
		}		
	}	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU10.",1);
		
     }

}
