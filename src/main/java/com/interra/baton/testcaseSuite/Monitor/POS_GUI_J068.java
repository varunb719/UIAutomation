package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J068 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton show confirmation message when cancelling a task from "
				+ "Task in queue tab when there is only one task in queue");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J068");
		attributeMap.put("SVN_REVISION", "72962");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J068 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J068.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/**  Change Checker priority. */
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		/**  Schedule a file.*/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "\\AAC\\GeneratedStreams\\AACSSR22050\\cow2.aac","Video Test Plan" ,"null");
		/**  Go to task in queue page. */
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Queue");
		/** Select task.  **/
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "File", "CheckBox", "ON","Backward");
		/**  Click on cancel button.. */
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Cancel"))){
				this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Clicked on Cancel button.", 1, "EQ", 
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | deleteChecker ] : Click on OK Button successfully... ", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton") == 1 ? 1 : 0, 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		int result = 1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			try{
				if(elem.getAttribute("src") != null && elem.getAttribute("src").contains("status")){
					if(elem.getAttribute("src").contains("status_cancelled")){
						result = 1 ;
						break;
						}
					}
				}catch(Exception e){
					}
			}
		this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Baton show confirmation message when cancelling a task from "
				+ "Task in queue tab when there is only one task in queue.", 1, "EQ", result, 1);
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J068.", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/**  Change Checker priority. */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
	}
}