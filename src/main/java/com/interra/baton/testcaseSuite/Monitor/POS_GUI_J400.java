package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J400 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify option for 'Captions/Subtitles Data' is not present in 'More Options' if stream does not have closed caption/subtitle .>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J400"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J400 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J400.", 1);
		/*** Opening test plan  ***/
		Testplan.accessTestplan().copyTestPlanUsingAPI("ALLFORMATTESTPLAN_NEW", "POS_GUI_J400");
		Testplan.accessTestplan().openTestplan("POS_GUI_J400");
		/*** opening Testplan Settings ***/
		TestplanNew.accessTestplanNew().openTestPlanTab("Test Plan Settings");
		WebElement expand = TestplanOR.getDisplayedElement("EXPAND_ALL");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Expand All icon. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(expand), 1);
		
		/** Enable "Dump Text Information (Closed Captions/Subtitles). **/
		WebElement el = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Log Text Information (Closed Captions/Subtitles)");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
		
		WebElement save = TestplanOR.getDisplayedElement("SAVE_CHANGES_BUTTON");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Changes icon. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(save), 1);
		
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() 
				+ "/Baton Regression/Oliver_Data/Data1/TestStreams/MP4Streams/bodyguard.mp4";
		/************* Schedule a file *******************/
		Folders.accessFolders().scheduleTask(path,"POS_GUI_J400","Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		/** Under "More Options" for given task , look for "Captions/Subtitles Data". **/
//		WebElement options = MonitorTaskOR.getElement("MORE_OPTIONS");
//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on More Options. ", 1, "EQ",
//				WebUtility.accessWebUtility().clickElement(options), 1);
		
		for(WebElement elm : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
			if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("task_three_vertical_dots")){
				TLM.accessTLM().addReport("[ REPORT | TestCase ] : successfully clicked on the dots", 1, "EQ", WebUtility.accessWebUtility().clickElement(elm), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		
		int flag = 1;
		List<WebElement> cc_elem = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='Captions/Subtitles Data']"));
		if(cc_elem.size()==0)
			flag=1;
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Captions/Subtitles Data' is not shown under 'More Options'.", 1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J400.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_J400");
	}
}
