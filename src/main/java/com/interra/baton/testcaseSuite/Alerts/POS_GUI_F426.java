package com.interra.baton.testcaseSuite.Alerts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import org.openqa.selenium.WebElement;

public class POS_GUI_F426 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that alert is created through unicode names of same testpla>");
		attributeMap.put("JIRA_ID", "BTN-21076");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F426");
		attributeMap.put("SVN_REVISION", "64587");
	}

	public POS_GUI_F426 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F426.",1);
	//	SuiteUtility.accessSuiteUtility().killPythonProcess();
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		ArrayList<String> array = new ArrayList<String>();
		 array.add("뮻호뮻호426");
		 if(Testplan.accessTestplan().isTestplanExists("뮻호뮻호426")){
			 Testplan.accessTestplan().deleteTestplan(array, "OK");
			 }
		/** Create testplan and versions  */
		Testplan.accessTestplan().copyTestplan("AllFormatTestPlan", "뮻호뮻호426", "OK");
		Testplan.accessTestplan().createTestplanVersion("뮻호뮻호426", "뮻호");
		Testplan.accessTestplan().createTestplanVersion("뮻호뮻호426", "뮻");
		String Testplanpage = "Test Plan Alerts";
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String,String> alertInfo1 = new HashMap<String,String>();
	    alertInfo1.put("Name","TestAlert");
		alertInfo1.put("Test Plan","뮻호뮻호426:2");
		alertInfo1.put("When","Task is Completed");
		alertInfo1.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo1.put("Using Template","New Template");
		alertInfo1.put("Send a TCP Message","ON,"+ Localchecker + ",1729");
	    alertInfo1.put("Send a UDP Message","ON,"+ Localchecker + ",1234");
	    alertInfo1.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
	    alertInfo1.put("Send this alert for tasks scheduled by","Current User");
		Alerts.accessAlerts().addAlerts(Testplanpage, alertInfo1);
		/*   Validate the alert* */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if(elem.getText().trim().contains( "(뮻호뮻호426[version:2])")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Alert is successfully created through"
					                   	+ " multiple versions of same testplan ",1,"EQ",1, 1);
				return;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Alert is successfully created through "
			                     	+ "multiple versions having unicode names of same testplan ",1,"EQ",0, 1);
      }
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F426.", 1);
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/**  Delete Task. */
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Delete testplan  */
		ArrayList<String> array = new ArrayList<String>();
		array.add("뮻호뮻호426");
		Testplan.accessTestplan().deleteTestplan(array, "OK");
		}
	}

