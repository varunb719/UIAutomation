package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y293 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that if open Quality issue>video/image dropdown and select 'moire pattern' in the search page and click on search tab then streams are displayed in search page whenever 'moire pattern' related errors are reported in the VR section and and save search option worked for the same.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y293");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y293(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y293. ",1);
		/**Search File via Quality Issue**/
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList1 = new ArrayList<String>();
		List<String> internalList2 = new ArrayList<String>();
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Moire Pattern");
		map1.put("Video/Image", list);
		MonitorTask.accessMonitorTask().saveSearchCriteria(map,map1, "OFF", "MoirePatternResult");
		Browser.getBrowserInstance().delay(5);
		internalList1 = this.conditionCheck();
		if (internalList1.size() == 3 && internalList1.contains("demostream.avi")) {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Correct Files are displayed from search through Video/Image Quality Issue.  ",
					1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Correct Files are displayed from search through Video/Image Quality Issue. ",
					1, "EQ", 0, 1);
		}
		/**
		 * Now Again Going on Search Page
		 */
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);

		/**
		 * Now Click on Search Query
		 * 
		 */
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("DELETESEARCHQUERY");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (null != elem.getAttribute("name") && elem.getAttribute("name").equals("MoirePatternResult")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking on   " + elem.getAttribute("name") + "..... ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}

		Browser.getBrowserInstance().delay(50);
		/**
		 * Again Checking for the table is displaying the correct Value
		 */
		internalList2 = this.conditionCheck();
		if (internalList2.equals(internalList1)) {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Proper Files are displayed from saved query of smart folder search.  ",
					1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Proper Files are displayed from saved query of smart folder search.  ",
					1, "EQ", 0, 1);
		}
		MonitorTask.accessMonitorTask().deleteSearchQuery("MoirePatternResult");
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
	public final void cleanState()
	{
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y293. ",1);
		
     }
}


