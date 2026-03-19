package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y042 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<If no files were scheduled between given time interval...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y042");
		attributeMap.put("SVN_REVISION","65150");	
	}
	
	public POS_GUI_Y042(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		
		 
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y042 ..... ",1);
		
		TreeMap<String , String> map= new TreeMap<String, String>();
     	map.put("Start Date and Time", "2016-08-08");
     	map.put("End Date and Time", "2016-08-11");
		  
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		  MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		  Browser.getBrowserInstance().delay(10);
		  for(WebElement element: ElementParser.accessParser().getListOfElements("div", ElementParser.accessParser()
					.processElementAsForm("CENTER_FORM").getElementObj())){
				if(null!=element.getAttribute("class")  && element.getAttribute("class").equals("dgrid-no-data")){
					if(element.getText().equals(SuiteUtility.accessSuiteUtility().getValue("There are no Tasks to display."))){
						flag+=1;
						break;
					}
				}
				
		  }
           
				 this.objBrowser.objTLM.addReport(
							" [ REPORT | Setting ] :  Application does not show any search result and prompt message �There are no tasks matching the specified search criteria�......."
									 + " .. ", 1, "EQ", flag, 1);
			  }
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y042 ..... ",1); 
     }
}


