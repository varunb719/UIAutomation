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

public class POS_GUI_UGU116 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>(); 
		attributeMap.put("SCENARIO",
				"Check that if setting is specified for any user for specific non admin user then on login with that user only tasks count that are not scheduled from that test plan are displayed in status, Result and severity Table");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU116");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_UGU116(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU116.", 1);
	Home.accessHome().batonLogin("admin", "admin",1);
	Testplan.accessTestplan().copyTestPlanUsingAPI("Advanced Systems Format (ASF) Test Plan", "POS_GUI_UGU116");
	String shpth1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		String fpath3 = shpth1+"\\AVSStreams\\stream01.avs"; 
	    Vector verifyFileParams = new Vector();
		        verifyFileParams.addElement("POS_GUI_UGU116");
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
	Accounts.accessAccounts().createUserInGroup("POS_GUI_UGU116", "user_rights");
	Browser.getBrowserInstance().delay(5);
	Navigator.navigateTo("Users");
	Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU116");
	Accounts.accessAccounts().NavigateToPermissionsinAccountSection();

	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
	Browser.getBrowserInstance().delay(5);
	WebUtility.accessWebUtility().selectFormButton(null, "Edit");
	SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Apply Test Plan permission on Tasks");
	SuiteUtility.accessSuiteUtility().clickonsliderbtnaftertext(
				"POS_GUI_UGU116", "Allowed");
	WebUtility.accessWebUtility().selectFormButton(null, "Save");
	Home.accessHome().batonLogout(1);
	Home.accessHome().batonLogin("POS_GUI_UGU116", "POS_GUI_UGU116",1);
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

    //Status
    int statusCheckFlag = 0;
    int finished = 0, inQueue = 0, inProgress = 0, cancelled = 0, aborted = 0;
    int totalStatus = 0;
    int statusSectionVisible1 = 0;
    // Get each status
    try {
        List<WebElement> statusHeader = SuiteUtility.accessSuiteUtility().getspanDOJO("StatusText");
        if (statusHeader != null && !statusHeader.isEmpty()) {
            statusSectionVisible1 = 1;
        }
    } catch (Exception e) {
        System.out.println("Exception checking Status label: " + e.getMessage());
    }
    TLM.accessTLM().addReport("Check 'Status:' label is visible", 1, "EQ", 1, statusSectionVisible1);
    String[] statusFields = {"Finished", "Ready", "Running"};
    for (String key : statusFields) {
        try {
            List<WebElement> list = SuiteUtility.accessSuiteUtility().getspanDOJO(key);
            if (list != null && !list.isEmpty()) {
                int value = Integer.parseInt(list.get(0).getText().trim());
                switch (key) {
                    case "Finished": finished = value; break;
                    case "Ready": inQueue = value; break;
                    case "Running": inProgress = value; break;
                }
                System.out.println("Status '" + key + "' has value: " + value);
            }
        } catch (Exception e) {
            System.out.println("Status value error for " + key + ": " + e.getMessage());
        }
    }
    int statusSum = finished + inQueue + inProgress;
    if (statusSum == 1) {
        statusCheckFlag = 1;
    }
    TLM.accessTLM().addReport("Check STATUS: Total=1 and Finished+InQueue+InProgress=1", 1, "EQ", 1, statusCheckFlag);
    
    //Result
    int resultCheckFlag = 0;
    int success = 0, failure = 0, warning = 0;
    int resultSectionVisible =0;
    try {
        List<WebElement> resultHeader = SuiteUtility.accessSuiteUtility().getspanDOJO("ResultText");
        if (resultHeader != null && !resultHeader.isEmpty()) {
            resultSectionVisible = 1;
        }
    } catch (Exception e) {
    	System.out.println("Exception checking Result label: " + e.getMessage());
    }
    TLM.accessTLM().addReport("Check 'Result:' label is visible", 1, "EQ", 1, resultSectionVisible);

    String[] resultFields = {"rSuccess", "rFailure", "rWarning"};
    for (String key : resultFields) {
        try {
            List<WebElement> list = SuiteUtility.accessSuiteUtility().getspanDOJO(key);
            if (list != null && !list.isEmpty()) {
                int value = Integer.parseInt(list.get(0).getText().trim());
                switch (key) {
                    case "rSuccess": success = value; break;
                    case "rFailure": failure = value; break;
                    case "rWarning": warning = value; break;
                }
                System.out.println("Status '" + key + "' has value: " + value);
            }
        } catch (Exception e) {
            System.out.println("Result value error for " + key + ": " + e.getMessage());
        }
    }
    int resultSum = success + failure + warning;
    if (resultSum == 1) {
        resultCheckFlag = 1;
    }
    TLM.accessTLM().addReport("Check RESULT: Total=1 and Success+Failure+Warning=1", 1, "EQ", 1, resultCheckFlag);
    
    // SEVERITY SECTION
    int severitySectionVisible = 0;
    int seriousValue = -1;  
    int seriousExpected = 1; 
    
    try {
        List<WebElement> severityHeader = SuiteUtility.accessSuiteUtility().getspanDOJO("SeverityText");
        if (severityHeader != null && !severityHeader.isEmpty()) {
            severitySectionVisible = 1;
        }
    } catch (Exception e) {
        System.out.println("Exception checking Severity label: " + e.getMessage());
    }

    TLM.accessTLM().addReport("Check 'Severity:' label is visible", 1, "EQ", 1, severitySectionVisible);
    if (severitySectionVisible == 1) {
        try {
            List<WebElement> seriousList = SuiteUtility.accessSuiteUtility().getspanDOJO("rSerious");
            if (seriousList != null && !seriousList.isEmpty()) {
                seriousValue = Integer.parseInt(seriousList.get(0).getText().trim());
                System.out.println("Serious value: " + seriousValue);
            }
        } catch (Exception e) {
            System.out.println("Exception in Severity section values: " + e.getMessage());
        }
    }
    int severityCheckFlag = (severitySectionVisible == 1 && seriousValue == seriousExpected) ? 1 : 0;
    TLM.accessTLM().addReport("Check Severity section: Serious=" + seriousExpected,1, "EQ", 1, severityCheckFlag);

    //  TOTAL VALUE CHECK 
    int totalValueFlag = 0;
    WebElement totalValueSpan = getFollowingSiblingSpan("Total", 2);
    if (totalValueSpan != null && totalValueSpan.getText().trim().equals("1")) {
        totalValueFlag = 1;
    }
    TLM.accessTLM().addReport("Check Total count: Total=1", 1, "EQ", 1, totalValueFlag);

    // FINAL SUMMARY FLAG 
    int finalFlag = statusCheckFlag & resultCheckFlag & severityCheckFlag & totalValueFlag;
    TLM.accessTLM().addReport("FINAL SUMMARY: Status, Result, Severity, Total all validated", 1, "EQ", 1, finalFlag);
}	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU116 ..... ",
				1);
		String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		Home.accessHome().batonLogin("admin", "admin",1);
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().clickOnUserLoginID("POS_GUI_UGU116");
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plans");
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Apply Test Plan permission on Tasks"), 0);
		String [] account = {"POS_GUI_UGU116"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_UGU116");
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


