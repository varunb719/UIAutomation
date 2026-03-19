package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O009 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Delete Pop-up gets closed on pressing Esc key"
				+ "Verify that Cancel  Pop-up  on Tasks in Queue page gets closed on pressing Esc key");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O009, POS_GUI_O010");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public POS_GUI_O009 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O009, POS_GUI_O010",	1);

		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().makecheckerSecondary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		/**  Schedule file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MXFStreams/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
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

		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Queue");

		//Getting File Heading index 
		String[] TaskName = {"10 minutes.mxf"};
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(String Task:TaskName){
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicking done on the  < Cancel > Button....", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(wb,"cancelbtn") == 1 ? 1 : 0, 1);

		/**  Check for Report Preview Pop-Up. **/
		int cancel_pop_flag = 0;
		WebElement cancel_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(cancel_pop != null)
		{
			cancel_pop_flag++;
		}

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Report Preview has been opened successfully!!.",1,"EQ", cancel_pop_flag,1);

		/**  Type ESCAPE Button. **/
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();

		/**  Check for Report Preview Pop-Up again. **/
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Cancel task pop-up has been close successfully after pressing < ESC key > !!.",1,"EQ", (null == cancel_pop ? 1:0), 0);

		/* ************************************************************************************************************************* */

		/**  Schedule file. **/
		Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MXFStreams/example.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		String[] TaskName1 = {"10 minutes.mxf", "example.mxf"};
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(String Task:TaskName1){
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicking done on the  < Delete > Button....", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(wb,"deletebtn") == 1 ? 1 : 0, 1);

		/**  Check for Report Preview Pop-Up. **/
		int delete_pop_flag = 0;
		WebElement delete_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(delete_pop != null)
		{
			delete_pop_flag++;
		}

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Report Preview has been opened successfully!!.",1,"EQ", delete_pop_flag,1);

		/**  Type ESCAPE Button. **/
		action.sendKeys(Keys.ESCAPE).build().perform();

		/**  Check for Report Preview Pop-Up again. **/
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Cancel task pop-up has been close successfully after pressing < ESC key > !!.",1,"EQ", (null == delete_pop ? 1:0), 0);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O009, POS_GUI_O010",1); 
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/**  Change back to Primary. */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().makecheckerPrimary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
	}
}

