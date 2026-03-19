package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AA4 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that �Tasks Status Summary�info available at tasks ->  Summarize tab and Baton Health -> Task are exactly same.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AA4, POS_GUI_AA5");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_AA4(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AA4.", 1);

//		// To schedule a file.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();

		// To Schedule file.
		String Path = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/Mpeg2TPTStreams/Turner/Nielsen/TBS_20111201-1200_Home Improvement.mpg";
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		Browser.getBrowserInstance().delay(30);

		// To abort the files.
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
		String[] TaskName = { "TBS_20111201-1200_Home Improvement.mpg" };
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (String Task : TaskName) {
			WebUtility.accessWebUtility().editFormElementForLabel(wb, Task, "CheckBox", "ON", "Backward");
		}

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicking done on the  < Abort > Button....", 1, "EQ", WebUtility.accessWebUtility().selectPopupFormButton(wb, "abortbtn") == 1 ? 1 : 0, 1);
 		
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement objSpan : popup.findElements(By.tagName("span"))) {
			if (objSpan.getAttribute("class").contains("dijitButtonText")
					&& (objSpan.getText() != null && objSpan.getText().equals(SuiteUtility.accessSuiteUtility().getValue("OK")))) {
				objSpan.click();
				break;
			}
		}
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Video Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Mpeg2");
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}


		Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/example.mxf";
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
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Queue");

		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "File", "CheckBox", "ON", "Backward");
		
		//To click on the cancel button
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue(SuiteUtility.accessSuiteUtility().getValue("Cancel")))) {
				this.objBrowser.objTLM.addReport(" Clicked on Cancel button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		WebElement options = SuiteUtility.accessSuiteUtility().getBatonPopup();

		WebUtility.accessWebUtility().selectPopupFormButton(options, "okButton");
		

		Browser.getBrowserInstance().delay(20);
		
		WebUtility.accessWebUtility().refreshBrowser();

		HashMap<String, HashMap<String, String>> map = MonitorTask.accessMonitorTask().getSummarizeResult();
		System.out.println("MAP GOT IS ::: " + map);
		
		//To get the baton health result.
		/**  Click on Health Summary Tab **/

		WebElement wb1 = ElementParser.accessParser().processElementAsForm("TOP_HEADER").getElementObj();

		for(WebElement elem : wb1.findElements(By.tagName("span"))){
			if(elem.getAttribute("title").contains("Open Baton Diagnostics"))
			{
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Successfully clicked on Health Summary tab!!.",1,"EQ", 
						WebUtility.accessWebUtility().clickElement(elem),1);
				//elem.click();
				break;
			}
		}
		
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}

		Map<String, String> DashMap = new HashMap<String, String>();
		
		int flag = 0;
		DashMap = SuiteUtility.accessSuiteUtility().getDashboardInfo();
		
		System.out.println("MAP GOT IS ::: " + DashMap);
		
		if(DashMap.get("Aborted Tasks").contains(map.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Aborted")))){
			flag++;
		}
		if(DashMap.get("Finished Tasks").contains(map.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Finished")))){
			flag++;
		}
		if(DashMap.get("Cancelled Tasks").contains(map.get("Task Status Summary").get(SuiteUtility.accessSuiteUtility().getValue("Cancelled")))){
			flag++;
		}
		
		
		TLM.accessTLM().addReport(
				" [ REPORT | TestCase ] :   �Tasks Status Summary�info available at tasks ->  Summarize tab and Baton Health -> Task are exactly same.",
				1, "EQ", flag, 3);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_AA2.", 1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}