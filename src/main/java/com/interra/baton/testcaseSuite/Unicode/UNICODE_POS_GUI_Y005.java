package com.interra.baton.testcaseSuite.Unicode;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class UNICODE_POS_GUI_Y005 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<SSearch on the basis of test plan  name when test plan name is in Unicode chars.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_Y005");
		attributeMap.put("SVN_REVISION","71047");
	}

	public UNICODE_POS_GUI_Y005 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_Y005.",1);
		// Schedule a few files.
//		Testplan.accessTestplan().copyTestplan("Global Test Plan", "뮻호뮻호005", "OK");
		Navigator.navigateTo("PLANNER");
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan", "뮻호뮻호005", "OK");
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Video Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/Animax/TEST-ANIMAX.MXF");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Audio Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MP3/Main Hoon Don.mp3");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/LXFStreams/Bell/TESTPOP1SD-30","뮻호뮻호005" ,"Normal");
		// Wait for finish.
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/*******************************************************************/
		// Goto task page.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		// Enter value in search box.
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if( elem.getAttribute("class") != null && elem.getAttribute("class").equals("searchinput")){
				// Search stream testplan.
				elem.sendKeys("Audio Test Plan");
                elem.sendKeys(Keys.ENTER);
				break;
				}
			}
		int flag = 0;
		// Validation. 
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			
			try{
				String text = elem.getText();
				if(text.contains("Main Hoon Don.mp3") && !text.contains("TESTPOP1SD-30") && !text.contains("TEST-ANIMAX.MXF") ){
					flag++;
					break;
					}
				}catch(Exception e){}
			}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Correct file get searched.", 1, "EQ",flag,1);
		/*******************************************************************/
		// Goto task page.
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		// Enter value in search box./Search On the basis of Unicode Name TestPlan
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(elem.getAttribute("class") != null && elem.getAttribute("class").equals("searchinput")){
				// Search stream priority.
				elem.sendKeys("뮻호뮻호005");
				elem.sendKeys(Keys.ENTER);
				break;
				}
			}
		// Validation.
		flag=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			
			try{
				String text = elem.getText();
				if(!text.contains("TEST-ANIMAX.MXF") && !text.contains("Main Hoon Don.mp3") && text.contains("TESTPOP1SD-30")){
					flag++;
					break;
					}
				}catch(Exception e){}
			}
		
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Correct file get searched.", 1, "EQ",flag,1);
		
	}



	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_Y005.",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/********************** Remove TestPlan *************************/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("뮻호뮻호005");
//		Vector export = new Vector();
//		export.addElement("뮻호뮻호005");
//		try{
//			AdminBaton.execute("Planner.TestPlans.remove", export);
//			}catch(Exception e){
//				e.printStackTrace();
//				}
//		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}

}
