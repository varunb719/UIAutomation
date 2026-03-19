package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_Y327 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify if all tetplans gets shown on searching irrespective of the fact if they are in warning  state  in all browsers .after navigating to tAsks�Search>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y327");
		attributeMap.put("SVN_REVISION","69845");	
	}
	
	public POS_GUI_Y327 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y327.",1);
		Testplan.accessTestplan().importTestplan("SF_FatalTP.xml");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(10);
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> list1=new ArrayList<String>();
		list1.add("SF_FatalTP");
		map1.put("Test Plan Name", list1);
		int flag=0;
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		for(WebElement element: ElementParser.accessParser().getListOfElements("div", ElementParser.accessParser()
					.processElementAsForm("CENTER_FORM").getElementObj())){
				if(null!=element.getAttribute("class")  && element.getAttribute("class").equals("dgrid-no-data")){
					if(element.getText().equals("There are no Tasks to display.")){
						flag+=1;
						break;
					}
				}
				
		  }
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :As you will start typing the initial characters,the testplan will get sorted out and the user is able to select the testplan and the file gets scheduled successfully even if the testplan has warnings"
				, 1, "EQ", flag, 1);
	}
		
		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ REPORT | CleanState ] : Execution initiated for POS_GUI_Y327.",1);
     }
}


