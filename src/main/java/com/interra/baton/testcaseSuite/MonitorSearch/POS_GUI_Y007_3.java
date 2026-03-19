package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_Y007_3 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Search on the basis of Status(Finish)..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y007_3");
		attributeMap.put("SVN_REVISION","64095");	
	}
	
	public POS_GUI_Y007_3(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y007_3 ..... ",1);
		/**
		 * Search task on Bases of Finish
		 */
	int flag=0;
		TreeMap<String, String> map= new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1= new TreeMap<String, ArrayList<String>>();
		List<String> internalList= new ArrayList<String>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Finished");
		map1.put("Status", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		//TODO: Reduce the time as table is changing as per the view
		Browser.getBrowserInstance().delay(30);
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(start)s", "1");	
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(end)s", "109");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(total)s", "109");
		for(WebElement element:ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
				System.out.println(element.getText());
				System.out.println(SuiteUtility.accessSuiteUtility().getValue("%(start)s - %(end)s of %(total)s Task"));
				if(element.getText().contains(SuiteUtility.accessSuiteUtility().getValue("%(start)s - %(end)s of %(total)s Task"))){
                    flag=1;
                    break;
				}
			}
		}
		
		if(flag==1 ){
			 this.objBrowser.objTLM.addReport(
						" [ REPORT | Setting ] :  Application Search on the basis of Finish Status"
								 + " .. ", 1, "EQ", 1, 1);
				return;
		}
		 this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] :  Application Search on the basis of Finish Status"
							 + " .. ", 1, "EQ", 0, 1);
		  }
		

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y007_3 ..... ",1); 
		
     }
}


