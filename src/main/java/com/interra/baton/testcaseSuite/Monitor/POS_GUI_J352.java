package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J352 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Position of scroll bar is maintained in below mentioned pages in case auto refresh is on");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J352 , POS_GUI_J353");
		attributeMap.put("SVN_REVISION", "65370");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J352(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_J352 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		// To schedule a file.
		String Path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Mpeg2";

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");
		WebUtility.accessWebUtility().refreshBrowser();

		// To create the search criteria.
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, String> map = new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation());
		map1.put("Content Location", list);
		MonitorTask.accessMonitorTask().saveSearchCriteria(map, map1, "OFF", "POS_GUI_Y391");
		
		//To logout and again login.
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);		

		// To check if the search is saved successfully.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("l3-test43.mpg");
		//WebUtility.accessWebUtility().editFormElementForLabel(wb, "l3-test43.mpg", "CheckBox", "ON", "Backward");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Reschedule"))) {
				this.objBrowser.objTLM.addReport("  Clicked on reschedule button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		for (WebElement web : list1) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("searchinput")) {
				web.clear();
				web.sendKeys("l3-test43.mpg");
				web.sendKeys(Keys.ENTER);
				this.objBrowser.objTLM.addReport(
						" The File or Folder path is set in " + "Search Box  on Right side in BreadCrum.", 1);
				break;
			}
		}

		int flag = 0;
		WebElement elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", elementparser1)) {
			if(elm.getAttribute("class").contains("FileNameLink")) {
				if(elm.getText().contains("l3-test43.mpg")) {
					flag++;
					break;
				}
			}
		}
		
		System.out.println("FLAG VALUE GOT IS ::: " + flag);

		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : User is able to search testplan after upgrade ", 1,
				"EQ",flag , 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y392 ..... ", 1);
		MonitorTask.accessMonitorTask().deleteSearchQuery("POS_GUI_Y391");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}

	}
}