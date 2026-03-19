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

public class POS_GUI_Y418 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	private XmlRpcClient AdminBaton;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y418 :Verify that Baton is able to search task based on error severity from the top strip shown at All Task page – Fatal.>" +
									"<POS_GUI_Y420 :Verify that user can search tasks based on 'Error Severity' at search page. Error Severity=Fatal.>");
		attributeMap.put("JIRA_ID", "BTN-30637");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y418, POS_GUI_Y420");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y418(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y418. ",1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/**
		 * Import Test Plan.
		 */
		TestplanNew.accessTestplanNew().importTestplan("VR_A_0718.xml");
		/**
		 * Schedule a File.
		 */
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams"
				+ File.separator + "MOV" + File.separator + "SonyDADC" + File.separator + "NG_DigitalHit_001306_Benson_Ep031_EngMono_SE2216_4x3_133_SD2997_ProResHQ_Archival.mov";
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_A_0718");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for task to be finished.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**Navigate to Tasks and Further to Search Menu.**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().set200RowsPerPage();
		Browser.getBrowserInstance().delay(4);
		/**Click on Fatal Tasks number.**/
		String seriousTasks = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").equals("Fatal") && elem.getAttribute("class").contains("content link")) {
				seriousTasks = elem.getText().trim();
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Fatal Tasks number hyperlink. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**Verify the number of tasks now shown.**/
		String seriousTasksResult = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("PAGINATION_TESTPLAN").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dgrid-status")) {
				seriousTasksResult = elem.getText().trim();
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton is able to search task based on error severity from the top strip shown at All Task page – Serious. ", 1, "EQ", seriousTasksResult.contains(seriousTasks)?1:0, 1);
		/**Change back the All tasks page to default Setting.**/
//		Navigator.navigateTo("PLANNER");
//		SuiteUtility.accessSuiteUtility().waitForPageLoading();
//		Browser.getBrowserInstance().delay(5);
//		Navigator.navigateTo("TASKS");
//		SuiteUtility.accessSuiteUtility().waitForPageLoading();
//		Browser.getBrowserInstance().delay(5);
//		/**POS_GUI_Y420 : Search selecting Fatal in the result Dropdown from Search Page.**/
//		TreeMap<String , String> map = new TreeMap<String, String>();
//		List<String> internalList = new ArrayList<String>();
//		ArrayList<String> list = new ArrayList<String>();
//		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
//		list.add("Fatal");
//		map1.put("Error Severity", list); 
//		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
//		Browser.getBrowserInstance().delay(10);
//		internalList = this.conditionCheck();
//		TLM.accessTLM().addReport("[REPORT | executeTestcase]: Obtained list is : "+internalList, 1);
//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List size is : "+internalList.size(), 1);
//		if(internalList.size() == 2 && internalList.contains("NG_DigitalHit_001306_Benson_Ep031_EngMono_SE2216_4x3_133_SD2997_ProResHQ_Archival.mov")) {
//			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks based on 'Error Severity' at search page. Error Severity=Fatal", 1, "EQ", 1, 1);
//			return;
//		}
//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks based on 'Error Severity' at search page. Error Severity=Fatal", 1, "EQ", 0, 1);
	}
	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck(){
		Browser.getBrowserInstance().delay(5);
		  int fileName = -1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("File");
				if (fileName > 0 )
					break;
		  }
		  List<String> list1= new ArrayList<String>();
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		  for (WebElement elem : l){
        Table objTable = new Table(elem);  
	        	for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
                  list1.add(ele.getText());
		  }
		  }
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y418. ", 1);
		/**Remove the imported Testplan VR_A_0718.xml**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0718", null);
	}
}

