package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU77 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify email template, report template editing from another user when owner gets delted");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU77");
		attributeMap.put("SVN_REVISION","BTN-30234");
	}
	
	public POS_GUI_UGU77(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU75.",	1);
		
		createUserInGroup("user1" , "admin_rights");
		createUserInGroup("user2", "admin_rights");	
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1",1);
		/**  Create new Email alert template. */
		Browser.getBrowserInstance().delay(3);
		Alerts.accessAlerts().addEmailAlertTemplate("TemplateUGU66");
		List<String> Subject = new ArrayList<String>();
		Subject.add("event");
		Subject.add("result");
		Subject.add("status");
		HashMap <String,List<String>> data1 = new HashMap<String,List<String>>();
		data1.put("Subject", Subject);
		Navigator.navigateTo("TASKS");
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Navigator.navigateTo("TASKS");
        Alerts.accessAlerts().editEmailAlertTemplate("TemplateUGU66",data1);
        
        ReportTemplates.accessReportTemplates().addReportTemplateUsingXpath("POS_GUI_UGU66");
        ReportTemplates.accessReportTemplates().openReportTemplate("POS_GUI_UGU66");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("OFF");
		insidemap.put("Show Review Results",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("POS_GUI_UGU66", map);
        
       
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2",1);
		
		String [] account = {"user1"};
		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
				
		Navigator.navigateTo("TASKS");
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Navigator.navigateTo("TASKS");
		Boolean  TemplateUGU66=  Alerts.accessAlerts().isAlertEmailTemplateExists("TemplateUGU66");
		TLM.accessTLM().addReport("[UserAccount | Testcase] : Email Template exist ", 1,"EQ", 1, ((TemplateUGU66==true)?1:0));
		
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		List<WebElement> elem = SuiteUtility.accessSuiteUtility().getlinkText("TemplateUGU66");
		for (WebElement el : elem) {
			if (el.isDisplayed()) {
				int ret = WebUtility.accessWebUtility().clickElement(el);
			}
		}
	//	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");

		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		WebElement EmailSubject = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Subject");		
		if (EmailSubject.getAttribute("value").contains("${Alert.event} ${Task.result} ${Task.status}")) {
			TLM.accessTLM().addReport("[UserAccount | Testcase] : Email Template Edit Properly showing ", 1,"EQ", 1,1);
			
		}
		else {

			TLM.accessTLM().addReport("[UserAccount | Testcase] : Email Template Edit Properly showing ", 1,"EQ", 1,0);
		}
		Boolean ReportTemplate  = ReportTemplates.accessReportTemplates().IsReportTemplateExists("POS_GUI_UGU66");
		TLM.accessTLM().addReport("[UserAccount | Testcase] : Report Template exist ", 1,"EQ", 1, ((ReportTemplate==true)?1:0));
		
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		ReportTemplates.accessReportTemplates().openReportTemplateUsingXpath("POS_GUI_UGU66");
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Errors");
		WebElement ReportChange = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Show Review Results");		
		if (ReportChange.getAttribute("aria-checked").contains("false")) {
			TLM.accessTLM().addReport("[UserAccount | Testcase] : Report Template Edit Properly showing ", 1,"EQ", 1,1);
			
		}
		else {

			TLM.accessTLM().addReport("[UserAccount | Testcase] : Report Template Edit Properly showing ", 1,"EQ", 1,0);
		}

        
	}
	
	public static void createUserInGroup(String user, String rights) {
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
		if(rights.contains("admin_rights")) {
			Role.put("Test Plans Manager", "yes");
			Role.put("System Administrator", "yes");
		}
		
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Name", Name);
		data.put("E-mail", Email);
		data.put("Login ID", LoginID);
		data.put("Roles", Role);				
		Accounts.accessAccounts().editUserAccount(data, "Save");
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU75.",	1);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin", 1);
		ReportTemplates.accessReportTemplates().deleteReportTemplateUsingxpath("POS_GUI_UGU66");
		//Alerts.accessAlerts().deleteAllEmailAlertTemplates(option);;
     }

}
