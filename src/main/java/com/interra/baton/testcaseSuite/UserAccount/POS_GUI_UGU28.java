package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU28 {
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
		attributeMap.put("SCENARIO","Verify that check box for logged in user should be displayed grayed out And logged in user should not be removed");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU28");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU28(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU28.",	1);
		CheckMyTask("admin");
				
	}
	
	public void CheckMyTask(String user) {
		ArrayList<String> attributes  = new ArrayList<>();
		attributes.add("admin");
		attributes.add("planner");
		attributes.add("user");
		
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(user,user, 1);
		
		/** Schedule a file. **/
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
				return;
				}
		/** Wait for task finished.**/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		for (String str : attributes) {
			System.out.println(str);
			System.out.println(str.contains(user));
			if(str.contains(user) != true) {
				Home.accessHome().batonLogout(1);
				Home.accessHome().batonLogin(str, str, 1);
				Navigator.navigateTo("TASKS");		
				SuiteUtility.accessSuiteUtility().waitForPageLoading();
				Browser.getBrowserInstance().getDriverInstance().
				findElement(By.xpath("//div[contains(text(),'My Tasks')]")).click();
				int flg=0;				
				
				try {
					Browser.getBrowserInstance().delay(5);
					String s = Browser.getBrowserInstance().getDriverInstance().				
					findElement(By.xpath("//div[contains(@class,'FileNameLink')]")).getText();
					if(s.contains("10 minutes.mxf")) {				
						flg++;
					}
					TLM.accessTLM().addReport("Not exist", 1, "EQ", 0, 1);
				}
				catch(Exception e) {
					TLM.accessTLM().addReport("Not exist", 1, "EQ", 1, 1);
				}
			}
		}
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
	}
	
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
//		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU8.",1);
//		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0078.",1); 
//		/**  Delete Task. */
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		try{
//			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
//			}catch(Exception e){
//				e.printStackTrace();
//				}
     }

}
