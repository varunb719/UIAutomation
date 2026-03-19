package com.interra.baton.testcaseSuite.UserAccount;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_UGU80 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

		/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify realloaction of profiled tasks whose owner gets delted");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU80");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU80(Browser browser) {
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
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression"
				+ File.separator + "Oliver_Data" + File.separator + "Data1" + File.separator + "TestStreams"
				+ File.separator + "GXFStreams"+ File.separator+"Profile.gxf";
		// Profile a file
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("user1", "user1");
		Vector parameters = new Vector();
		parameters.addElement(path);
		try {
			AdminBaton.execute("Profiles.profileFile", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Profiler.accessProfiler().waitForTaskFinished();
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2",1);
		String [] account = {"user1"};
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);		
		Navigator.navigateTo("Tasks");
		Browser.getBrowserInstance().delay(10);
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("All Tasks");
		Browser.getBrowserInstance().delay(10);
//		int Userflg = MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("User",1);		
//		TLM.accessTLM().addReport("[UserAccount| POS_GUI_UGU30] : User Config Column Working", (Userflg > 0));
		
		Navigator.navigateTo("Profiles");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("All Tasks");		
		WebElement DeletedUser = SuiteUtility.accessSuiteUtility().getDivElementText("user1");
		TLM.accessTLM().addReport("[REPORT | Testcase] : Deleted user Name showing in Task Page.",1,"EQ",0, (DeletedUser==null)?1:0);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Profile.gxf");
		Browser.getBrowserInstance().delay(8);
		TLM.accessTLM().addReport("[ UserAccount  | POS_GUI_UGU68 ] : VR Open Properly ", 1, "EQ",1 , (windowdata==null)?0:1);
		
		TreeMap<String,String> Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("Profile.gxf");
		if(Summarydetails.get("Scheduled By").contains("user1(deleted)")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : User1 Name showing in VR.",1,"EQ",1, 1);
		}else {
			TLM.accessTLM().addReport("[REPORT | Testcase] : : User1 Name showing in VR.",1,"EQ",0, 1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		
//		TreeMap<String , String> map = new TreeMap<String, String>();
//		ArrayList<String> list2 = new ArrayList<String>();
//		TreeMap<String, ArrayList<String>> map2 = new TreeMap<String, ArrayList<String>>();
//		List<String> internalList = new ArrayList<String>();
//		list2.add("New User");
//		map2.put("User Name", list2); 
//		MonitorTask.accessMonitorTask().searchTasks(map,map2, "OFF");
//		/******************** Validation of Search through New user name. ****************************/
//		Browser.getBrowserInstance().delay(5);
//		internalList = this.conditionCheck();
//		if(internalList.size()==2 && internalList.contains("Profile.gxf")){
//			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : Search based on user1 .", 1, "EQ", 1, 1);
//			return;
//			}
//		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :   Search based on user1 .", 1, "EQ", 0, 1);
		
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0684.", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		String [] account = {"user2"};
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
	}
	
	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck(){
		Browser.getBrowserInstance().delay(5);
		  int fileName = -1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("File");
				if (fileName > 0 )
					break;
		  }
		  List<String> list1= new ArrayList<String>();
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		  for (WebElement elem : l){
        Table objTable = new Table(elem);  
	        	for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
                  list1.add(ele.getText());
		  }
		  }
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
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
}
