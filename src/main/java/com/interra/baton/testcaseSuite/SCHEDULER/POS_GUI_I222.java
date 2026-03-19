package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I222 {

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
		attributeMap.put("SCENARIO","<Check that unsupported language is detected properly "
				+ "for closed caption for the language CATALAN>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I222");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I222 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I222.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/**  Copy a testplan **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Global Test Plan");
		para.addElement("Copied Global Test Plan");
		try{
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Open TestPlan */
		Testplan.accessTestplan().openTestplan("Copied Global Test Plan");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Closed Caption");
		/** Change Required checks */
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		value.add("Log");
		map.put("CC608 Language", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		/** Save Changes */
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for(WebElement elem : List2){
			try{
				if(elem.getAttribute("value").equalsIgnoreCase("Save Changes")){
					elem.click();
					break;
					}
				}catch(Exception e){}
			}
		/**  Schedule the file. **/
		Folders.accessFolders().scheduleTask(Path + "/Mpeg2TPTStreams/Echostar/KFTEST_103108.mpg",
				"Copied Global Test Plan", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/**  Open VR.  **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("KFTEST_103108.mpg");
		Browser.getBrowserInstance().delay(3);
		/** Click on expend all button. **/
		for(WebElement wb:ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())){
			if(wb.getAttribute("data-dojo-attach-point")!=null && wb.getAttribute("data-dojo-attach-point").equals("expandAll")){
				TLM.accessTLM().addReport(	" [ REPORT | Testcase ] : Clicking done on the Expand All button of VR",1,"EQ",
						WebUtility.accessWebUtility().clickElement(wb) == 1 ? 1 : 0, 1);
				break;
				}
			}
		/** Get PCR Duration Value. **/
		int flag = 0;
		int FileResult = 0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("VR_CENTERCONTENTPANE");
		WebElement wb = elementparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb)){
			if(flag == 1){
					if(elem.getText().trim().contains("{Service: CC1, Inferred Language: English}")){
						FileResult = 1;
						break;
						}
					} else {
						if(elem.getText().trim().equals("CC608 Language")){
							flag = 1;
							}
						}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Correct for Maximum Bounding Box under Burnt in Text.",1,"EQ",FileResult, 1);
		/** Close VR of profile task.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I222.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/** Remove TestPlan. */
		Object TaskReport2 = null ;
		Vector export2 = new Vector();
		export2.addElement("Copied Global Test Plan");
		try{
			TaskReport2 = AdminBaton.execute("Planner.TestPlans.remove", export2);
			System.out.println(TaskReport2.toString());
			}catch(Exception e){
				e.printStackTrace();
				}
		}

}
