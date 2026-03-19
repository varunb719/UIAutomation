package com.interra.baton.testcaseSuite.UserAccount;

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
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_UGU81 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify new owner of tasks , alerts, SF when owner deltes a user having lesser role than the owner");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU81, POS_GUI_UGU78");
		
	}
	
	public POS_GUI_UGU81(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}


	public final void executeTestcase() {
		createUserInGroup("user1" , "admin_rights");
		createUserInGroup("user2", "admin_rights");
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1",1);
		/** Schedule some files.  **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("user1", "user1");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
				+ "/BatonDump/TestStreams/MXF/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		
//		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
//				+ "/GXFStreams/Astral/C2614501.gxf","General eXchange Format (GXF) Test Plan" ,"null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
			
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2",1);
		
		String [] account = {"user1"};
		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("user1");
		map1.put("User Name", list);
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		
		List<String> list1= new ArrayList<String>();
		list1=this.conditionCheck();
		if (list1.size() == 2 && list1.contains("10 minutes.mxf")){
			this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Search on the  basis of Stream name for saved stream name.."
					, 1, "EQ", 1, 1);
			}
		else{
			this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Search on the  basis of Stream name for saved stream name.."
					, 1, "EQ", 0, 1);
			}
		
		
		
		TreeMap<String , String> map2 = new TreeMap<String, String>();
		List<String> internalList1 = new ArrayList<String>();
		ArrayList<String> list2 = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map3 = new TreeMap<String, ArrayList<String>>();
		list2.add("user1");
		map3.put("User Name", list2);
		MonitorTask.accessMonitorTask().saveSearchCriteria(map,map3, "OFF","POS_GUI_UGU81");
		
		int SaveCriteriaFound = SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("POS_GUI_UGU81");
		
		TLM.accessTLM().addReport("[UserAccount | POS_GUI_UGU81] : Save search Criteria", 1, "EQ", 1,SaveCriteriaFound );
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		TLM.accessTLM().addReport("[UserAccount | POS_GUI_UGU81] : VR Open successfully ", 1, "EQ", 1,((windowdata==null)?0:1) );
		
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		
		
		
		
		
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
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU75.",	1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
		String [] account = {"user2"};
		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
     }

}
