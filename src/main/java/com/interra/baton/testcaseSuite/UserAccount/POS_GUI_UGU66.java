package com.interra.baton.testcaseSuite.UserAccount;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU66 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verfiy reallocation of testplan,content locations ,report template,email template created by deleted user");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU66,POS_GUI_UGU77");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU66(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		createUserInGroup("user1" , "admin_rights");
		createUserInGroup("user2", "admin_rights");	
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1",1);
		/**  Create new Email alert template. */
		Browser.getBrowserInstance().delay(3);
		List<String> array = new ArrayList<String>();
		array.add("TemplateUGU66");
	//	Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		Alerts.accessAlerts().addEmailAlertTemplate("TemplateUGU66");
		
		//RestApiCaller.accessRestApiCaller().addEmailTemplate(array, null);
		List<String> Subject = new ArrayList<String>();
		Subject.add("event");
		Subject.add("result");
		Subject.add("status");
		List<String> Template = new ArrayList<String>();
		Template.add("Baton Default Report");
		HashMap <String,List<String>> data1 = new HashMap<String,List<String>>();
		data1.put("Subject", Subject);
		data1.put("Report Template", Template);
        Alerts.accessAlerts().editEmailAlertTemplate("TemplateUGU66",data1);
        
        
        ReportTemplates.accessReportTemplates().addNewReportTemplate("POS_GUI_UGU66");
        
        Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "UGU66");
        
       // String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"watch_1";
        Path Path = Paths.get(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump");

        TreeMap<String, String> map;
//		map = new TreeMap<String, String>();
//		map.put("Location *", Path + "\\GXF");
//		map.put("Login", "batonQA");
//		map.put("Name", "POS_GUI_UGU66");
//		map.put("Password", "B@70nQ@D#c17");
//		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba",map, 1);
//		Browser.getBrowserInstance().delay(5);
//		RestApiCaller.accessRestApiCaller().registerContentLocation(Path, map, Path)
    	TreeMap<String, String> contentLoc = new TreeMap<>();
		contentLoc.put("Name *", "POS_GUI_UGU66");
		contentLoc.put("Login", "media");
		contentLoc.put("Password", "CMmzG^t6HUhw");
		// Convert Path to String and use it in the map
		contentLoc.put("Location *", Path.toString());

		Object returnjson = RestApiCaller.accessRestApiCaller().registerContentLocation("UNC", contentLoc, null);
		

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2",1);
		
		String [] account = {"user1"};
		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		
		Navigator.navigateTo("TASKS");
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Navigator.navigateTo("TASKS");
		Boolean  TemplateUGU66=  Alerts.accessAlerts().isAlertEmailTemplateExists("TemplateUGU66");
		TLM.accessTLM().addReport("[] : Email Template exist ", 1,"EQ", 1, ((TemplateUGU66==true)?1:0));
		
		Boolean ReportTemplate  = ReportTemplates.accessReportTemplates().IsReportTemplateExists("POS_GUI_UGU66");
		TLM.accessTLM().addReport("[] : Report Template exist ", 1,"EQ", 1, ((ReportTemplate==true)?1:0));
		
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("50rowsperpage"));
		
		Boolean TP = Testplan.accessTestplan().isTestplanExists("UGU66");
		TLM.accessTLM().addReport("[] : Testplan  exist ", 1,"EQ", 1, ((TP==true)?1:0));
		
		Boolean CLExist = ContentLoc.accessContentLoc().isContentLocationExists(Path.toString() ,1);
		TLM.accessTLM().addReport("[] : CL  exist ", 1,"EQ", 1, ((CLExist==true)?1:0));
		
        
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
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGG6.",1);
		

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
		String [] account = {"user2"};
		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Path Path = Paths.get(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "watch_1");
		RestApiCaller.accessRestApiCaller().deleteSpecificContentLocation(Path.toString(), null);
		
	
		
	}

}


