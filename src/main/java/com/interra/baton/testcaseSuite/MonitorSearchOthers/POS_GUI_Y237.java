package com.interra.baton.testcaseSuite.MonitorSearchOthers;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y237 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	private XmlRpcClient AdminBaton;
	private String taskID = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y237 : Verify that a stream having 'Pattern Noise' error can be searched through Task Search Option.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y237");
		attributeMap.put("SVN_REVISION", "91570");
	}

	public POS_GUI_Y237(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_Y237.", 1);
		/** Copy Test Plan **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null;
		Vector para = new Vector();
		para.addElement("Material eXchange Format (MXF) Test Plan");
		para.addElement("Copy of MXF Test Plan Y237");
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
		Testplan.accessTestplan().openTestplan("Copy of MXF Test Plan Y237");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		/** Select check for video error **/
		TestplanNew.accessTestplanNew().setCheckForFeature("PatternNoise");
		Browser.getBrowserInstance().delay(5);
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
		verifyFileParams1.addElement("Copy of MXF Test Plan Y237");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator
				+ "Baton" + File.separator + "Baton Customer" + File.separator + "JIRA" + File.separator +
				File.separator + "Infinite Framework" + File.separator + "BTN-13475" + File.separator + "flowerchildprojekts_1_2014-04-28_2107_C0001.mxf");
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
		/** Navigate to TASKS. **/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Now Search for Video Error in Search.  **/
		TreeMap<String, String> map3 = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();

		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Pattern Noise");
		map1.put("Video/Image", list);

		MonitorTask.accessMonitorTask().searchTasks(map3, map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		int flag = 0;
		if (internalList.size() == 2 && internalList.contains("flowerchildprojekts_1_2014-04-28_2107_C0001.mxf")) {
			flag = 1;
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :  Errors (Loudness ARIB) can searched from search page.", 1,
				"EQ", flag, 1);
		/**Delete the scheduled task.**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector QueueTaskID = new Vector(); 
		QueueTaskID.addElement(taskID.toString());
		Vector Queuevector = new Vector();
		Queuevector.addElement(QueueTaskID);
		try {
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y237. ", 1);
		/** Delete the created Test plan. **/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("Copy of MXF Test Plan Y237", null);
		
		Browser.getBrowserInstance().delay(5);
	}
}

