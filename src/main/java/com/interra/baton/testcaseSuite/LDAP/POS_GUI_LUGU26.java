package com.interra.baton.testcaseSuite.LDAP;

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
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU26 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> usermap;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that any LDAP user can add 'Error Comments' for Verification Report."
				+ "Note: Check with LDAP users (which has all roles, check one by one role)");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU26");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU26(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU26.", 1);
		
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/MPEGDash/BTN-7168/SPE_The_International_Trailer/Trailer_.mpd";
		/** Schedule a File.*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/**Wait for task to be finished. */
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/**** Go to LDAP Server Page and Register ****/
		HashMap<String,String> data = new  HashMap<String,String> ();
//		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "X5b4-NoFriPH");
		data.put("Login Attribute", "sAMAccountName");
		data.put("Host", "192.168.4.19");
//		data.put("Role Attribute", "title");
		System.out.println("Keys in data before calling registerLDAPServer: " + data.keySet());
		Accounts.accessAccounts().registerLDAPServer(data);
		
		/**** Now go to advanced settings ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(1);
		
		/**** Add user Search base ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 1);
		
		/**** With this add other settings also ****/
		WebElement id = SuiteUtility.accessSuiteUtility().getInputElementAfterText("ID Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(id, "cn");
		
		WebElement title = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Title Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(title, "cn");
		
		/**** Save the settings ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/**** Click any LDAP user ****/
		WebElement user = AccountsOR.getListOfElements("USERORGROUPNAMES").get(1);
		
		String user_name = user.getText();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on user", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(user), 1);
		
		/****  Click edit and Now enable/Disable few checks(Say disable all the checks except for Baton Viewer) and click on the "Save" button.****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("System Administrator");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Test Plans Manager");
		
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Message as 'Role(s) updated successfully.' is displayed.", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("User details updated successfully"), 1);
		
//		/**** Login in Baton with LDAP user ****/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(user_name, "xp2#$kal1", 1);
		
		/**** Open VR ****/
		Navigator.navigateTo("TASKS");
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Trailer_.mpd");
		
		/**** Goto Errors tab. Click start Review and Add 2-3 error comments for 2-3 different errors. ****/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		
		VerificationReport.accessVerificationReport().AddCommentAtErrorLevel("Trailer_.mpd", "AdaptationSet mimeType for Period 1, AdaptationSet 1 found to be audio/vnd.sony.m4a.  "+"\n"
				+ "Restriction specified: audio/vnd.sony.sna, audio/mp4.", "Comment Valid 1");
		VerificationReport.accessVerificationReport().AddCommentAtErrorLevel("Trailer_.mpd", "AdaptationSet subsegmentStartsWithSAP for Period 1, AdaptationSet 1 found to be empty.  "+"\n"
				+ "Restriction specified: 1.", "Comment Valid 2");
		VerificationReport.accessVerificationReport().AddCommentAtErrorLevel("Trailer_.mpd", "AdaptationSet mimeType for Period 1, AdaptationSet 2 found to be audio/vnd.sony.m4a.  "+"\n"
				+ "Restriction specified: audio/vnd.sony.sna, audio/mp4.", "Comment Valid 3");
		
		List<WebElement> elm = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[contains(text(),'AdaptationSet mimeType for Period 1, AdaptationSet 1 found to be audio/vnd.sony.m4a.')]//following-sibling::div//div[contains(text(),'Comment Valid 1')]"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User should be able to add error comments successfully.", 1, "EQ",
				elm.size(), 1);
		
		/**** Click on finish review ****/
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		
		/**** Goto Comments -> Error Comments tab. ****/
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Error Comments");
		
		int flag = 0;
		List<WebElement> elem=Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[contains(@class,'dgrid-cell')]"));
		for(WebElement el : elem){
			if(el.isDisplayed() && (el.getText().equals("Comment Valid 1") || el.getText().equals("Comment Valid 2") || el.getText().equals("Comment Valid 3"))){
				flag++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Added comment should be displayed with comment, Added by, Added on column."
				+ "And Action (:) column should not be displayed", 1, "EQ",
				flag, 3);
		
		/**** Again click on Start review ****/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		
		/**** Edit the report comment by clicking ":" ****/
		VerificationReport.accessVerificationReport().actionOnError("Edit", "Comment Valid 1", "Comment Valid 1(Edited)");
		VerificationReport.accessVerificationReport().actionOnError("Edit", "Comment Valid 2", "Comment Valid 2(Edited)");
		VerificationReport.accessVerificationReport().actionOnError("Edit", "Comment Valid 3", "Comment Valid 3(Edited)");
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Error Comments");
		
		flag = 0;
		elem=Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[contains(@class,'dgrid-cell')]"));
		for(WebElement el : elem){
			if(el.isDisplayed() && (el.getText().equals("Comment Valid 1(Edited)") || el.getText().equals("Comment Valid 2(Edited)") || el.getText().equals("Comment Valid 3(Edited)"))){
				flag++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Action (:) column should be displayed and user should able to edit comment."
				+ "New 'edited' error comments should be shown in 'Error Comments' tab.", 1, "EQ",
				flag, 3);
		
		/**** Now delete comment by clicking ":". ****/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Error Comments");
						
		VerificationReport.accessVerificationReport().actionOnError("Delete","Comment Valid 1(Edited)",null);
		VerificationReport.accessVerificationReport().actionOnError("Delete","Comment Valid 2(Edited)",null);
		VerificationReport.accessVerificationReport().actionOnError("Delete","Comment Valid 3(Edited)",null);
				
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		
		Browser.getBrowserInstance().delay(3);
		
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Error Comments");
		
		flag = 0;
		elem=Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//td[contains(@class,'dgrid-cell')]"));
		for(WebElement el : elem){
			if(el.isDisplayed() && (el.getText().equals("Comment Valid 1(Edited)") || el.getText().equals("Comment Valid 2(Edited)") || el.getText().equals("Comment Valid 3(Edited)"))){
				flag++;
			}
		}
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Comment deleted successfully. Deleted error comment should not be shown in 'Error Comments' tab.", 1, "EQ",
				flag, 0);
		
		/**** Observe Audit trail tab ****/
		HashMap<String, HashMap<String, String>> info = VerificationReport.accessVerificationReport().getAuditTrial("Any", "All");
		
		System.out.println(info);
		
		flag=0;
		if(info.get("1").get("Comment").contains("Comment added on 1 error(s) by") && info.get("2").get("Comment").contains("Comment added on 1 error(s) by") && info.get("3").get("Comment").contains("Comment added on 1 error(s) by")
				&& info.get("4").get("Comment").contains("Comment with Id-1 is edited by") && info.get("5").get("Comment").contains("Comment with Id-2 is edited by") && info.get("6").get("Comment").contains("Comment with Id-3 is edited by")
				&& info.get("7").get("Comment").contains("Comment with Id-1 is deleted by") && info.get("8").get("Comment").contains("Comment with Id-2 is deleted by") && info.get("9").get("Comment").contains("Comment with Id-3 is deleted by")){
			flag++;
		}
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : .'Audit Trail' tab should contain information of above steps", 1, "EQ",
				flag, 1);
		
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU26", 1);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		/** Delete LDAP server. **/
		Accounts.accessAccounts().gotoLDAPServerPage();
		
		Browser.getBrowserInstance().delay(1);
		
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
		/**** Go to LDAP Server Page and Register ****/
		HashMap<String,String> data = new  HashMap<String,String> ();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "X5b4-NoFriPH");
		data.put("Login Attribute", "sAMAccountName");
//		data.put("Role Attribute", "title");

		Accounts.accessAccounts().registerLDAPServer(data);
		
		/**** Now go to advanced settings ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(1);
		
		/**** Add user Search base ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "", 1);
		
		/**** With this add other settings also ****/
		WebElement id = SuiteUtility.accessSuiteUtility().getInputElementAfterText("ID Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(id, "");
		
		WebElement title = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Title Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(title, "");
			
		/**** Save the settings ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Server Settings");
		
		Browser.getBrowserInstance().delay(1);
		
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
	}
}
