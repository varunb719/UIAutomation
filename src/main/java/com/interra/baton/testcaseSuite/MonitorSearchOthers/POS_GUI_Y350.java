package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y350 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	private XmlRpcClient AdminBaton;
	private String taskID = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y350 : Verify that manually added video errors can be searched in search in quality issue.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y350");
		attributeMap.put("SVN_REVISION", "91570");
	}

	public POS_GUI_Y350(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_Y350.", 1);
		/** Copy Test Plan **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null;
		Vector para = new Vector();
		para.addElement("Material eXchange Format (MXF) Test Plan");
		para.addElement("Copy of MXF Test Plan");
		try {
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if (object.toString().equals("true")) {
				TLM.accessTLM().addReport(" [ Report | Testcases ] : Testplan gets copied.", 1, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport(" [ Report | Testcases ] : Testplan gets copied.", 1, "EQ", 0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Create a custom Eyeball check for Audio. **/
		Navigator.navigateTo("PLANNER");
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		TreeMap<String, String> eyeballMap = new TreeMap<String, String>();
		eyeballMap.put("Type *", "Audio");
		eyeballMap.put("Name *", "TestY350");
		eyeballMap.put("Label *", "TestY350");
		eyeballMap.put("Description", "It is EyeBall Qc");
		Testplan.accessTestplan().CreateEyeBallQCChecks(eyeballMap);
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().openTestplan("Copy of MXF Test Plan");
		/** Select check for video error **/
		Testplan.accessTestplan().selectTestplanSection("Video");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Aspect Ratio", value);
		Testplan.accessTestplan().selectCheckForEyeBallQC(map);
		/** Select check for audio error **/
		Testplan.accessTestplan().selectTestplanSection("Audio");
		map.clear();
		value.clear();
		value.add("Check");
		map.put("TestY350", value);
		Testplan.accessTestplan().selectCheckForEyeBallQC(map);
		/** Save Changes */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON").getElementObj())) {
			try {
				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save changes. ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(2);
					break;
				}
			} catch (Exception e) {
			}
		}
		Browser.getBrowserInstance().delay(10);
		/** Schedule file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Copy of MXF Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator
				+ "MXFStreams" + File.separator + "10 minutes.mxf");
		/*******************************************************************/
		try {
			taskID = (String) AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/** Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(10);
		/** Add Eye ball QC Error. **/
		Map<String, Map<String, String>> Data = new HashMap<String, Map<String, String>>();
		Map<String, String> map7 = new HashMap<String, String>();
		map7.put("Start Time:", "00:00:00:04");
		map7.put("End Time:", "00:00:00:08");
		map7.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		map7.put("Description:", "Video Error for Mpeg");
		map7.put("Comment:", "Video Comment for Mpeg");
		Data.put("Aspect Ratio", map7);
		VerificationReport.accessVerificationReport().addEyeBallQCReview(Data);
		Browser.getBrowserInstance().delay(5);
		Data.clear();
		map7.clear();
		map7.put("Start Time:", "00:00:00:04");
		map7.put("End Time:", "00:00:00:08");
		map7.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		map7.put("Description:", "Video Error for Mpeg");
		map7.put("Comment:", "Video Comment for Mpeg");
		Data.put("TestY350", map7);
		VerificationReport.accessVerificationReport().addEyeBallQCReview(Data);
		Browser.getBrowserInstance().delay(5);
		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/** Navigate to TASKS. **/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Now Search for Video/Quality Error in Search. (Aspect Ratio) **/
		TreeMap<String, String> map3 = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();

		ArrayList<String> list = new ArrayList<String>();
		ArrayList<String> list1 = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Aspect Ratio");
		list1.add("TestY350");
		map1.put("Video/Image", list);
		map1.put("Audio", list1);

		MonitorTask.accessMonitorTask().searchTasks(map3, map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		int flag = 0;
		if (internalList.size() == 2 && internalList.contains("10 minutes.mxf")) {
			flag = 1;
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : User is able to add error for built-in eyeball errors and for custom eyeball errors .", 1,
				"EQ", flag, 1);
		/**
		 * Click on Modify Search Button.
		 */
		Browser.getBrowserInstance().delay(3);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("editsearchicon")
					&& null != elem.getAttribute("title") && elem.getAttribute("title").equals("Modify")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Modify Search button. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on Reset Button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (elem.getAttribute("data-dojo-attach-point") != null
					&& elem.getAttribute("data-dojo-attach-point").equals("resetbutton")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Reset Button. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Navigate to Tasks and then back to Search.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Navigate to Search menu.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getAttribute("name").contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Tab on Menu. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(15);
		/**POS_GUI_Y350**/
		/**Select Exclude Option in 'Quality Issues' on Search Page.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("role") && elem.getAttribute("role").equals("option") && elem.getText().trim().equals("Include")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Include/Exclude Dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Click on Exclude from Dropdown.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if(elem.isDisplayed() && null!= elem.getAttribute("aria-label") && elem.getAttribute("aria-label").trim().equals("Exclude")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Exclude Option in the dropdown.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		/**Click on Audio Dropdown.**/
		MonitorTask.accessMonitorTask().expandComboBoxAfterText("Audio", 1);
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if(elem.isDisplayed() && null!= elem.getAttribute("role") && elem.getAttribute("role").equals("menuitemcheckbox") && elem.getAttribute("title").trim().equals("TestY350")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on TestY350 in Audio Dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		/**Click on Video Dropdown.**/
		MonitorTask.accessMonitorTask().expandComboBoxAfterText("Video", 1);
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if(elem.isDisplayed() && null!= elem.getAttribute("role") && elem.getAttribute("role").equals("menuitemcheckbox") && elem.getAttribute("title").trim().equals("Aspect Ratio")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Aspect Ratio in Video Dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		/**Click on Search Button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().trim().equals("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		flag =0;
		for(WebElement element:ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Complete text used for verification is : "+ element.getText().trim(), 1);
				if(element.getText().contains("of 0 tasks")){
					flag =1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Setting ] :  Manually added audio and video errors can be searched in search with excluded option.", 1, "EQ", flag, 1);
		/**Delete the scheduled task.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector QueueTaskID = new Vector(); 
		QueueTaskID.addElement(taskID.toString());
		Vector Queuevector = new Vector();
		Queuevector.addElement(QueueTaskID);
		try {
			System.out.println("Inside try block to delete the scheduled task.");
			AdminBaton.execute("Tasks.deleteCompletedTasks", Queuevector);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck() {
		Browser.getBrowserInstance().delay(5);
		int fileName = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("File");
			if (fileName > 0)
				break;
		}
		List<String> list1 = new ArrayList<String>();
		List<WebElement> l = new ArrayList<WebElement>();
		l = ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		for (WebElement elem : l) {
			Table objTable = new Table(elem);
			for (WebElement ele : objTable.getElementObjListOfCell(0, fileName)) {
				list1.add(ele.getText());
			}
		}
		list1 = SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y350. ", 1);
		/** Delete the created Test plan. **/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("Copy of MXF Test Plan", null);
		Browser.getBrowserInstance().delay(5);
		/**Delete the created Eyeball QC check.**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		List<String> list = new ArrayList<String>();
		list.add("TestY350");
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
