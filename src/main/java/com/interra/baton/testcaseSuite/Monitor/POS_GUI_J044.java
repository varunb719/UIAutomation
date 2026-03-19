package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J044 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Applicable only for Enterprise Edition: Verify that message will be shown in the 'Task in Queue' page if checker registered with Baton has wrong IP or port address.Not Applicable for MediaGrid>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J044");
		attributeMap.put("SVN_REVISION","63128");
	}

	public POS_GUI_J044 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J044.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Setup.Checkers.removeAll", new Vector());
		}
		catch(Exception e){
			System.out.println("No checker is registered");
		return;
		}
		
		Vector Checker = new Vector();
		Checker.addElement("192.168.4.69");
		Checker.addElement(new Integer("8000"));
		try{
			AdminBaton.execute("Setup.Checkers.register", Checker);
			}catch(Exception e){
				e.printStackTrace();
				}
MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Queue");
Browser.getBrowserInstance().delay(10);
for (WebElement elem : ElementParser.accessParser().getListOfElements("li",
		ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
	if(elem.getText().contains("There are no checkers registered with Baton. Files won't be processed.")){
		TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Baton shows the message 'None of (1) active checker(s) is connected. Tasks in queue won't be processed.�. ...........", 1, "EQ",2, 2);
		return;
	}
	}

TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Baton shows the message 'None of (1) active checker(s) is connected. Tasks in queue won't be processed.� ..........", 1, "EQ",1, 0);
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J044.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Setup.Checkers.removeAll", new Vector());
		}
		catch(Exception e){
			System.out.println("No checker is registered");
		return;
		}
		
		Vector Checker = new Vector();
		Checker.addElement(SuiteUtility.accessSuiteUtility().localChecker());
		Checker.addElement(new Integer(SuiteUtility.accessSuiteUtility().getCheckerport()));
		try{
			AdminBaton.execute("Setup.Checkers.register", Checker);
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
