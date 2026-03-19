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

public class POS_GUI_Y185 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<To verify the search result of black frame Quality check.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y185, POS_GUI_Y189");
		attributeMap.put("SVN_REVISION","68398");
		attributeMap.put("Edition", "NotStandard");
	}
	
	public POS_GUI_Y185 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y185.",1);
		/******************** Search on bases of user. ****************************/
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Test Plan Manager");
		map1.put("User Name", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		/******************** Validation of Search through user name. ****************************/
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		if(internalList.size()==4 && internalList.contains("TESTPOP3SD-30") && internalList.contains("TESTPOP1SD-30")
				&& internalList.contains("TESTPOPCC1-30")){
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
					+ "for User Name - > Test Plan Manager in Recent Tasks.", 1, "EQ", 1, 1);
			return;
			}
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
				+ "for User Name - > Test Plan Manager in Recent Tasks.", 1, "EQ", 0, 1);
		
		/******************** Validation of Search through New user name. ****************************/
		ArrayList<String> list2 = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map2 = new TreeMap<String, ArrayList<String>>();
		list2.add("New User");
		map2.put("User Name", list2); 
		MonitorTask.accessMonitorTask().searchTasks(map,map2, "OFF");
		/******************** Validation of Search through New user name. ****************************/
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		if(internalList.size()==4 && internalList.contains("example.mxf")&& internalList.contains("2232.mxf")
				&& internalList.contains("10 minutes.mxf")){
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
					+ "for User Name - > New User in Recent Tasks.", 1, "EQ", 1, 1);
			return;
			}
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
				+ "for User Name - > New User in Recent Tasks.", 1, "EQ", 0, 1);
		
		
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
		this.objBrowser.objTLM.addReport(" [ REPORT | CleanState ] : Execution initiated for POS_GUI_Y185.",1);
     }
}



