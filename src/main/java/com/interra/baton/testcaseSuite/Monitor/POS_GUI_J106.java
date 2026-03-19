package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J106 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to open the HTML verification report for "
				+ "Aborted tasks by clicking on Result Flag when partial report is generated.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J106");
		attributeMap.put("SVN_REVISION", "72962");
	}

	public POS_GUI_J106 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J106.", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/**  Schedule a file.  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Astral/HD056849.gxf","Global Test Plan With all check enable","null");
		/**  Wait for completion of file.  */
		Browser.getBrowserInstance().delay(40);
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		MonitorTask.accessMonitorTask().adminAction("Abort All Running Tasks");
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		String previous = objBrowser.getDriverInstance().getWindowHandle();
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("img", form)) {
			if(elm.getAttribute("src") != null  &&  elm.getAttribute("src").contains("result")){
				WebUtility.accessWebUtility().clickElement(elm);
				break;
			}
		}
		/** Switch to new browser. **/
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			 objBrowser.getDriverInstance().switchTo().window(winHandle);
			 }
		Browser.getBrowserInstance().delay(5);
		/** Check VR open properly. **/
		int result = 0;
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") &&
					element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				TLM.accessTLM().addReport(" Report : New VR open successfully...", 1,"EQ",1,1);
				result = 1;
				break;
				}
			}
		TLM.accessTLM().addReport("user is able to open the HTML verification report for "
				+ "Aborted tasks by clicking on Result Flag when partial report is generated.", 1,"EQ",result,1);
		
		
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{ objBrowser.getDriverInstance().close();
		}
		/** Switch to previous browser. **/
		 objBrowser.getDriverInstance().switchTo().window(previous);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J106.", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}