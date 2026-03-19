package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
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

public class POS_GUI_Y388 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify all saved filter is available in drop down which we have saved in search page. (all browser)");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y388");
		attributeMap.put("SVN_REVISION", "65370");
	}

	public POS_GUI_Y388(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y388 ..... ",
				1);
		
		// To schedule a file.
		String Path1 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams//MP3";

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

		// To create the search criteria.
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, String> map = new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Global Test Plan");
		map1.put("Test Plan Name", list);
		MonitorTask.accessMonitorTask().saveSearchCriteria(map, map1, "OFF", "POS_GUI_Y388");

		// To check if the search is saved successfully.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		ElementParser editElement = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement editWB = editElement.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", editWB)) {
			if (elem.getAttribute("class") != null
					&& elem.getAttribute("class").equals("dijitReset dijitStretch dijitButtonContents")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}

//		List<String> list1 = new ArrayList<String>();
//		ElementParser testplanpopup = ElementParser.accessParser().processElementAsForm("VRACTION_FORM");
//		WebElement test = testplanpopup.getElementObj();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", test)) {
//			if (elem.getAttribute("class") != null) {
//				list1.add(elem.getText());
//			}
//		}
		/* click on POS_GUI_Y388 and get text */
		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='POS_GUI_Y388']"));
		String list1 = el.getText();		
		System.out.println("List1 " + list1);
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Testcase ] : A drop down having all saved filter in option should be available on top right corner of page beside search.",
				1, "EQ", list1.contains("POS_GUI_Y388") ? 1: 0, 1);
		/* Click on POS_GUI_Y388 Saved search */
		WebUtility.accessWebUtility().clickElement(el);
		int flag = 0;
		for(WebElement element:ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Complete text used for verification is : "+ element.getText().trim(), 1);
				if(element.getText().contains("of 4 Tasks")){
					flag =1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Setting ] :  Manually added audio and video errors can be searched in search with excluded option.", 1, "EQ", flag, 1);
		
		
		
		//To delete the search query
//		MonitorTask.accessMonitorTask().deleteSearchQuery("POS_GUI_Y388");
//		
//		//To check saved search filter is not available in the drop-down.
//		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
//	
//		editElement = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//		editWB = editElement.getElementObj();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", editWB)) {
//			if (elem.getAttribute("class") != null
//					&& elem.getAttribute("class").equals("dijitReset dijitStretch dijitButtonContents")) {
//				WebUtility.accessWebUtility().clickElement(elem);
//				break;
//			}
//		}
//
//		List<String> list2 = new ArrayList<String>();
//		testplanpopup = ElementParser.accessParser().processElementAsForm("VRACTION_FORM");
//		test = testplanpopup.getElementObj();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", test)) {
//			if (elem.getAttribute("class") != null) {
//				list2.add(elem.getText());
//			}
//		}
//		
//		System.out.println("List2 " + list2);
//	
//		this.objBrowser.objTLM.addReport(
//				" [ REPORT | Testcase ] : The drop down doesnot have  all saved filter in option should be available on top right corner of page beside search.",
//				1, "EQ", list2.contains("POS_GUI_Y388") ? 1 : 0, 0);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y388 ..... ", 1);
		MonitorTask.accessMonitorTask().deleteSearchQuery("POS_GUI_Y388");
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}

	}
}