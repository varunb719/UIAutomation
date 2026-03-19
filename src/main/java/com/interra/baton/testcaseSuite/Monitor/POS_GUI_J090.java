package com.interra.baton.testcaseSuite.Monitor;

import java.io.IOException;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J090 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that Baton does not reschedule all the canceled tasks in "
				+ "the Canceled page if user click on Cancel in the confirmation message.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J090");
		attributeMap.put("SVN_REVISION", "63609");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J090 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J090.",1);
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		/**  Schedule a file.  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Astral/C2614501.gxf","General eXchange Format (GXF) Test Plan" ,"null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);	
		/**  Schedule a file.  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Astral/HD056849.gxf","General eXchange Format (GXF) Test Plan" ,"null");
		/**  Cancel All task in queue.  */
		MonitorTask.accessMonitorTask().adminAction("Cancel All Tasks In Queue");
		Browser.getBrowserInstance().delay(5);
		HashMap<String, String> variable1 = new HashMap<String,String>(); 
		variable1.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable1);
		Browser.getBrowserInstance().delay(5);
		/**  Delete All Cancelled Tasks with cancel.  */
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		for(WebElement element: ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())){
			if(null!=element.getAttribute("data-dojo-attach-point") && 
					element.getAttribute("data-dojo-attach-point").equals("adminactions")){
				element.click();
				break;
				}
			}
		for(WebElement e:ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TASKACTION").getElementObj())){
		      if(e.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Reschedule All Cancelled Tasks"))){
		    	  Browser.getBrowserInstance().delay(2);	
		    	  e.click();
		    	  WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		    	  TLM.accessTLM().addReport(" [ MonitorTask | Task Action ] : Clicking done on the ",1,"EQ",
		    			  WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"cancelButton") == 1 ? 1 : 0, 1);
		    	  return;
		    	  }
		      }
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/** Validation Point. **/
		int result = 0 ;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("All",
				 ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			 if(elem.getText().contains("HD056849.gxf")){
				 result += 1;
				 }
			 }
		TLM.accessTLM().addReport("[REPORT | Testcase] : Baton delete all the canceled tasks in the All Task page.",1,"EQ",result, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J090.", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String,
		String>(); variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);	
		
	}

}
