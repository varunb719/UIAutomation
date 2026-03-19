package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J313 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that drop down of task table on the tasks pages itself act as setting(..............");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J313");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J313(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J313.", 1);
		/**Delete All Tasks**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		//To start 
		String Path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/Mpeg1/layer1";
		String largeFilePath = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/GXF/Foxtel/296163103.gxf";
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()+ "/Mpeg2TPTStreams";

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0, 1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		//to schedule a large file such that we have a file in Progress.
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(largeFilePath);
		
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0, 1);
			return;
		}
		Browser.getBrowserInstance().delay(20);
		//To check in the tasks in progress page.
				MonitorTask.accessMonitorTask().gotoSelectedTaskPages(SuiteUtility.accessSuiteUtility().getValue("Tasks in Progress"));
				Browser.getBrowserInstance().delay(5);
				String text1 = null;
				for (WebElement element : ElementParser.accessParser().getListOfElements("option", 
						ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
					if (element.getText().equals("10")) {
						WebUtility.accessWebUtility().clickElement(element);
						break;
					}
				}
				for(WebElement elm : ElementParser.accessParser().getListOfElements("div", 
						ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
					if(elm.getAttribute("class").contains("dgrid-status")){
						text1 = elm.getText();
						break;
					}
				}
				
				TLM.accessTLM().addReport("TEXT111  GOT IS ::::: "+ text1, 1);
				MonitorTask.accessMonitorTask().adminAction(SuiteUtility.accessSuiteUtility().getValue("Abort All Running Tasks"));
		//To schedule large no. of files.
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);
		
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0, 1);
			return;
		}
		
		Browser.getBrowserInstance().delay(20);
		
		//To get the rows per page option.
		WebUtility.accessWebUtility().refreshBrowser();
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages(SuiteUtility.accessSuiteUtility().getValue("All Tasks"));
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().refreshBrowser();
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		String text = null;
		for (WebElement element : ElementParser.accessParser().getListOfElements("option", form)) {
			if (element.getText().equals("20")) {
				WebUtility.accessWebUtility().clickElement(element);
				break;
			}
		}
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", form)){
			if(elm.getAttribute("class").contains("dgrid-status")){
				text = elm.getText();
				break;
			}
		}
		
		TLM.accessTLM().addReport("TEXT GOT IS ::::: "+ text, 1);		
		//To check in the tasks in queue page.
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages(SuiteUtility.accessSuiteUtility().getValue("Tasks in Queue"));
		Browser.getBrowserInstance().delay(5);
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		String text2 = null;
		for (WebElement element : ElementParser.accessParser().getListOfElements("option", form)) {
			if (element.getText().equals("10")) {
				WebUtility.accessWebUtility().clickElement(element);
				break;
			}
		}
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", form)){
			if(elm.getAttribute("class").contains("dgrid-status")){
				text2 = elm.getText();
				break;
			}
		}
		
		TLM.accessTLM().addReport("TEXT222  GOT IS ::::: "+ text2, 1);
		
		if (text.contains("1 - 20") && text1.contains("1 - 1") && text2.contains("1 - 10")) {
           TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J313 ] : Pagination through the drop down button is working fine for all the given pages.........",
					1, "EQ", 1, 1);
		} 
		else {
		   TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J313 ] : Pagination through the drop down button is working fine for all the given pages.........",
					1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J313", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}