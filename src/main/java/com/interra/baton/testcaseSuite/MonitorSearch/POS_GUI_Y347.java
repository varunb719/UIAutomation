package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y347 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the Summary tab is coming up properly when the Tasks are being searched in Search tab using the mentioned criteria and the Summary tab should be functional when user log in with Planner or Viewer or User role.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y347");
		attributeMap.put("SVN_REVISION","65370");
		attributeMap.put("Edition", "NotStandard");
	}
	
	public POS_GUI_Y347(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y347 ..... ",1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner", 1);
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("OFF");  
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		TreeMap<String , String> map= new TreeMap<String, String>();
		List<String> internalList= new ArrayList<String>();
		ArrayList<String> list=new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		list.add("Incomplete");
		list.add("Partial");
		list.add("Success");
		list.add("Warning");
		list.add("Unknown");
		list.add("Failure");
		map1.put("Result", list);  

		  MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		  Browser.getBrowserInstance().delay(20);
		  SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 int flag=0;
			for(WebElement element:ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
				if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
					System.out.println(element.getText());
					if(element.getText().contains("112 "+SuiteUtility.accessSuiteUtility().getValue("Tasks"))){
				            flag=1;
	                    break;
					}
				}
			}
			ElementParser elementparser = ElementParser.accessParser()
					.processElementAsForm("CENTER_FORM");
			 WebElement wb = elementparser.getElementObj();
			
			List<String> list1= new ArrayList<String>();
			for(WebElement e:ElementParser.accessParser().getListOfElements("span",wb)){
				Browser.getBrowserInstance().delay(2);	
				if(!e.getText().equals(" ")){
					list1.add(e.getText());
				}
			}
	
			System.out.println(SuiteUtility.accessSuiteUtility().getValue("Status"));
			System.out.println(SuiteUtility.accessSuiteUtility().getValue("New search (Choose filters below)"));
			System.out.println(SuiteUtility.accessSuiteUtility().getValue("Result"));
//			if(list1.contains("Status")&& list1.contains("New search (Choose filters below)")&& list1.contains("Result")){
//				flag=flag+1;
//			}
			if(list1.contains(SuiteUtility.accessSuiteUtility().getValue("Status"))&& list1.contains(SuiteUtility.accessSuiteUtility().getValue("New search (Choose filters below)"))&& list1.contains(SuiteUtility.accessSuiteUtility().getValue("Result"))){
				flag=flag+1;
			}
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :Files will be searched, files will be displayed and Search specific Summary bar should be present just like the Recent Tasks page."
					, 1, "EQ", flag, 2);
			
	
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y347 ..... ",1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		
     }
}


