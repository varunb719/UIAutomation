package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J005 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", " Verify that �Tasks in Queue�  tab is working fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J005");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J005(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J005.", 1);

		// To schedule a file.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams
				.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/GXFStreams/trailer.gxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Queue");
//		Navigator.navigateTo("Tasks in Queue");
		// Getting File Heading index
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		List<String> list = new ArrayList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("ALL", wb)) {
			if (elm.getTagName().equals("th")) {
				list.add(elm.getText());
			}

			if (elm.getTagName().equals("a") && elm.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Cancel"))) {
				list.add(elm.getText());
			}
		}
		
		System.out.println("List got is :::::: " + list);
		
		int flag = 0;
		
		for(String str : list){
			if(str.contains(SuiteUtility.accessSuiteUtility().getValue("File"))){
				flag++;
			}
			if(str.contains(SuiteUtility.accessSuiteUtility().getValue("Test Plan"))){
				flag++;
			}
			if(str.contains(SuiteUtility.accessSuiteUtility().getValue("Priority"))){
				flag++;
			}
			if(str.contains(SuiteUtility.accessSuiteUtility().getValue("Scheduled At"))){
				flag++;
			}
			if(str.contains(SuiteUtility.accessSuiteUtility().getValue("Cancel"))){
				flag++;
			}
		}
		
		System.out.println("FLAG VALUE " + flag);
		
		TLM.accessTLM().addReport(" Task in Queue tab successfully found to be working properly ..........", 1, "EQ", flag , 5);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J005.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		

	}
}