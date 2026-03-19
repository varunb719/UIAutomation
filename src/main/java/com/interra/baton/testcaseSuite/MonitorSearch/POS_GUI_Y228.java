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

public class POS_GUI_Y228 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that if we given stream path in the search tab File Path  text then according to input stream path should be displayed same stream in the search tab and save search option worked for the same.....>");
		attributeMap.put("JIRA_ID", "BTN-26786");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y228");
		attributeMap.put("SVN_REVISION","65370");	
	}
	
	public POS_GUI_Y228(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y228 ..... ",1);
		
		TreeMap<String , String> map= new TreeMap<String, String>();
		List<String> internalList= new ArrayList<String>();
		ArrayList<String> list=new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		list.add("Finished");
		map1.put("Status", list);  
		ArrayList<String> list1=new ArrayList<String>();
		list1.add("GlobalTestPlan");
        map1.put("Test Plan Name",list1);
        ArrayList<String> list2=new ArrayList<String>();
        list2.add("\\\\192.168.4.150");
		map1.put("Content Location", list2);
		map.put("File Path","\\\\192.168.4.150\\Data1\\TestStreams\\StreamsForQualityChecks\\InternallyGenerated\\AudioQualityChecks\\AudioLevel");
		  map.put("Task ID", "00000155c9629e89052ae86900c000a80004005b");
		
         System.out.println("The Value under map is  "+map);
         System.out.println("The Value under the amap i s  "+map1);
		  MonitorTask.accessMonitorTask().saveSearchCriteria(map,map1, "OFF","FilePathSave");
		  
		  
			/**
			 * Now open a save query
			 */
		  	Browser.getBrowserInstance().delay(5);
			SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
			Browser.getBrowserInstance().delay(5);
			for (WebElement elem : ElementParser.accessParser().getListOfElements(
					"a",
					ElementParser.accessParser().processElementAsForm("MENU_FORM")
							.getElementObj())) {
				if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
					TLM.accessTLM()
							.addReport(
									" [ REPORT | Testcase ] : Clicking done on the "
											+ elem.getText().trim() + " .. ",
									1,
									"EQ",
									WebUtility.accessWebUtility()
											.clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
			Browser.getBrowserInstance().delay(5);
			
			ElementParser elementparser = ElementParser.accessParser()
					.processElementAsForm("DELETESEARCHQUERY");
			WebElement wb = elementparser.getElementObj();
			for(WebElement elem:ElementParser.accessParser().getListOfElements("span", wb)){
				if(null!=elem.getAttribute("name") && elem.getAttribute("name").equals("FilePathSave")){

					TLM.accessTLM()
					.addReport(
							" [ REPORT | Testcase ] : Clicking done on the FilePathSave saved query  "
									 + "..... ",
							1,
							"EQ",
							WebUtility.accessWebUtility()
									.clickElement(elem) == 1 ? 1 : 0, 1);
			break;
				}
			}
		  Browser.getBrowserInstance().delay(10);
			
		 
		  internalList=this.conditionCheck();
			if(internalList.size()==2 && internalList.contains("average_level_check.wav") ){
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Setting ] :  user  given stream path in the search tab File Path  text then according to input stream path should be displayed same stream in the search tab and save search option worked for the same......."
								 + " .. ", 1, "EQ", 1, 1);
				return;
			}
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] :  user given stream path in the search tab File Path  text then according to input stream path should be displayed same stream in the search tab and save search option worked for the same......"
							 + " .. ", 1, "EQ", 0, 1);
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y228 ..... ",1);
    
		MonitorTask.accessMonitorTask().deleteSearchQuery("FilePathSave");
	}
}


