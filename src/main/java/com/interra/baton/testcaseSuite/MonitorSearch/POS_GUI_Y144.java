package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y144 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user is able to search on basis of multi selection for Result - > Incomplete + Failure in Recent Tasks...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y144");
		attributeMap.put("SVN_REVISION","65370");	
	}
	
	public POS_GUI_Y144(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y144 ..... ",1);
		
		TreeMap<String , String> map= new TreeMap<String, String>();
		List<String> internalList= new ArrayList<String>();
		ArrayList<String> list=new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		list.add("Incomplete");
		list.add("Failure");
		map1.put("Result", list);  

		  MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		  Browser.getBrowserInstance().delay(20);
			for(WebElement element:ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
				if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
					if(element.getText().contains("of 86 Tasks")){
	                    flag=1;
	                    break;
					}
				}
			}
		 
			
			this.objBrowser.objTLM.addReport(
						" [ REPORT | Setting ] :  user is able to search on basis of multi selection for Result - > Incomplete + Failure in Recent Tasks......"
								 + " .. ", 1, "EQ", flag, 1);
	
	}
		
	
		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y144 ..... ",1);
     }
}


