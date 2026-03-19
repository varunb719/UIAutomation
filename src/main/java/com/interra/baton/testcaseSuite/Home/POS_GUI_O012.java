package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O012 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that 'Abort' Pop-up gets closed on pressing 'Esc' key");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O012");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public POS_GUI_O012 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O012",	1);
				
		/**  Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()+ "/Mpeg2TPTStreams/Turner/Nielsen/TBS_20111201-1200_Home Improvement.mpg";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
		
		//Getting File Heading index 
		String[] TaskName = { "TBS_20111201-1200_Home Improvement.mpg" };
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (String Task : TaskName) {
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicking done on the  < Abort > Button....", 1, "EQ", WebUtility.accessWebUtility().selectPopupFormButton(wb,"abortbtn") == 1 ? 1 : 0, 1);
		
		/**  Check for Report Preview Pop-Up. **/
		WebElement abort_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
	
		/**  Type ESCAPE Button. **/
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		
		/**  Check for Report Preview Pop-Up again. **/
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Abort pop-up has been close successfully after pressing < ESC key > !!.",1,"EQ", (null == abort_pop ? 1 : 0), 0);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O012", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}