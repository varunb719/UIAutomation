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
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Folders;

public class POS_GUI_UGU115 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check that if setting is specified for any user for specific non admin user then on login with that user only tasks that are not scheduled from that test plan are displayed in Summarized Result of all Task");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU115"); 
	}

	public POS_GUI_UGU115(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU115.", 1);
		Home.accessHome().batonLogin("admin", "admin",1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Advanced Systems Format (ASF) Test Plan", "POS_GUI_UGU115");
		String shpth1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String fpath3 = shpth1+"\\AVSStreams\\stream01.avs"; 
	    Vector verifyFileParams = new Vector();
		        verifyFileParams.addElement("POS_GUI_UGU115");
		        verifyFileParams.addElement("");
		        verifyFileParams.addElement("High");
		        verifyFileParams.addElement(fpath3);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector<String>());
		}
		catch(Exception e){
			System.out.println("No Task to delete"); 
		}
		
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "GXFStreams"
				+ File.separator + "Profile.gxf";
		
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Normal");
		verifyFileParams1.addElement(Path);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}		
		Accounts.accessAccounts().createUserInGroup("POS_GUI_UGU115", "user_rights");
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU115");
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Apply Test Plan permission on Tasks");
		
		SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext(
				"POS_GUI_UGU115", "Allowed");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("POS_GUI_UGU115", "POS_GUI_UGU115",1);
		
		Navigator.navigateTo("Tasks");
		
		int fg = 0;
		WebElement elem1 = SuiteUtility.accessSuiteUtility().getAnchorTagwithText("Profile.gxf");
		if(elem1!= null) {
			fg =1;
		}
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGU] : Testplan with Allow permission is in the task list: ",1,"EQ",fg,1);
		
		int flg = 0;
	    WebElement elem = SuiteUtility.accessSuiteUtility().getAnchorTagwithText("stream01.avs");
	    if(elem == null) {
	    	flg = 1;
	    }

	    TLM.accessTLM().addReport(" [ REPORT | POS_GUI_UGU115] : Testplan with denied permission is not in the task list: ",1,"EQ",flg,1);
		
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getAnchorTagwithText("Summarize Result"));
		Browser.getBrowserInstance().delay(2);
		
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		
		  if (webelementpop == null) {
		        TLM.accessTLM().addReport("Pop-up not found after clicking Summarize Result.", 1, "EQ", 0, 1);
		        return;
		    } else {
		        TLM.accessTLM().addReport("Pop-up detected successfully.", 1);
		    }
		  
		int flag =1;
		WebElement taskStatusSummary = SuiteUtility.accessSuiteUtility().getDivElementText("Task Status Summary"); 
		if(taskStatusSummary != null) {
		flag  = 1;
		String[] statuses = {"Finished", "Aborted", "Cancelled"};
		for (String status : statuses) {
			  WebElement WB = SuiteUtility.accessSuiteUtility().getTDWithtext(status);
			  if (WB == null) {
				  flag = 0;
			        break;
			  }  
		}
	}
		if (flag == 0) {
		    TLM.accessTLM().addReport("Finished, Aborted, Cancelled not displayed in summary.", 1, "EQ", flag, 1);
		}
		int flag1 =0;
		WebElement WB =getFollowingSiblingSpan("Total Tasks",1);
		if (WB != null && WB.getText().equals("1")) {
			flag1 =1;
		}
		TLM.accessTLM().addReport("Total Task Count is 1 ",1,"EQ",flag,1);
}	
		

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU115 ..... ",
				1);
		String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		Home.accessHome().batonLogin("admin", "admin",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_UGU115");
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU115");
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Apply Test Plan permission on Tasks"), 0);
		String [] account = {"POS_GUI_UGU115"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(token);


	}
	public WebElement getFollowingSiblingSpan(String text, int siblingIndex) {
	    String xPath = "//span[text()='" + text + "']/following-sibling::span[" + siblingIndex + "]";
	    System.out.println("Generated XPath: " + xPath);
	    List<WebElement> spanExist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));
	    for (WebElement spantag : spanExist) {
	        if (spantag.isDisplayed()) {
	            return spantag;
	        }
	    }
	    return null;
	}	
}
