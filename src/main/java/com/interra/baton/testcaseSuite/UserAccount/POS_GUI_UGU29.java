package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU29 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;
	private XmlRpcClient AdminBaton;
	public static int	i = 1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that able to search task and save with 'User Name' on Search page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU29");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU29(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU29.",	1);
		
		/* Pre-Requestes : File should be scheduled with Admin/Planner/User users - Schedule file with any one user  */
		/** Schedule a file. - admin login **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+"/BatonDump/TestStreams/MXF/10 minutes.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
//				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/* 1. Login in Baton with Planner */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		
		/* 2. Navigate to Tasks --> Search page */		
		Navigator.navigateTo("TASKS");
		
		/* 3. Select 'Administrator' from dropdown under 'User Name'*/
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Administrator");
		map1.put("User Name", list);
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		
		/* 4. Check 'My Tasks'*/		
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Tasks");
		Browser.getBrowserInstance().delay(2);
//		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		int windowdata = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("10 minutes.mxf");
		TLM.accessTLM().addReport(" [USerAccount |  POS_GUI_UGU29] : No task should be displayed", 1, "EQ",1,((windowdata == 0)?1:0));
		
		/* 5. Check 'My Groups'*/		
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("My Groups");
		Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		TLM.accessTLM().addReport("[USerAccount |  POS_GUI_UGU29] : Task should be displayed which were schduled from Admin right only", 1, "EQ",1,((windowdata1 == null)?0:1));
	
		/* 6. Save search*/		
		Navigator.navigateTo("TASKS");
		/* 3. Select 'Administrator' from dropdown under 'User Name'*/
		TreeMap<String , String> map2 = new TreeMap<String, String>();
		List<String> internalList1 = new ArrayList<String>();
		ArrayList<String> list1 = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map3 = new TreeMap<String, ArrayList<String>>();
		list1.add("Administrator");
		map3.put("User Name", list1);
		MonitorTask.accessMonitorTask().saveSearchCriteria(map,map3, "OFF","POS_GUI_UGU29");			
		
		/* 7. Refresh the page*/
		Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
		
		/* 8. Now Search based on saved search which was saved on step6 */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("POS_GUI_UGU29");
		Map<String, ArrayList<String>> windowdata2 = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		TLM.accessTLM().addReport("[USerAccount |  POS_GUI_UGU29] :Task should be displayed which were schduled from Admin right only", 1, "EQ",1,((windowdata2 == null)?0:1));
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU29.",1);
		MonitorTask.accessMonitorTask().deleteSearchQuery("POS_GUI_Y448");
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
     }
}
