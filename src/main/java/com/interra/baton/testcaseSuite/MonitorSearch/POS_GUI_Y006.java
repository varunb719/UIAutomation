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


public class POS_GUI_Y006 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Search on the basis of Priority..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y006,POS_GUI_Y263");
		attributeMap.put("SVN_REVISION","63915");	
	}
	
	public POS_GUI_Y006(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y6 ..... ",1);
		int flag=0;
		TreeMap<String, String> map= new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1= new TreeMap<String, ArrayList<String>>();
		List<String> internalList= new ArrayList<String>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Low");
		map1.put("Priority", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		internalList=this.conditionCheck();
		if(internalList.size()==2 && internalList.contains("desktop.ini")){
			flag=1;
		}
     this.report(flag,"LOW");
	    // Now for Normal Priority
	    map1.clear();
	    list.clear();
	    flag=0;
	    list.add("Normal");
		map1.put("Priority", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		for(WebElement element:ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
				String tasks = SuiteUtility.accessSuiteUtility().getValue("Tasks");
				if(element.getText().contains(SuiteUtility.accessSuiteUtility().getValue("of") + " 99 " +tasks)){
                    flag=1;
                    break;
				}
			}
		}
		this.report(flag,"NORMAL");
     // Now for High Priority
	    map1.clear();
	    list.clear();
	    internalList.clear();
	    flag=0;	
	    list.add("High");
		map1.put("Priority", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		internalList=this.conditionCheck();
	    if(internalList.size()==10 && internalList.contains("Theme.mp3")&& internalList.contains("Main Hoon Don.mp3")&& internalList.contains("¥«¹«§«¹«©2.mp3")&& internalList.contains("exact_10_kB.mp3")&& internalList.contains("small.mp3")&& internalList.contains("xyz.mp3")&& internalList.contains("ABC.mxf")&& internalList.contains("aBcSDf.ts") && internalList.contains("trailer.gxf")){
	    	flag=1;
	    }
	    this.report(flag,"HIGH");
	   //Now for Immediate Priority
	    map1.clear();
	    list.clear();
	    internalList.clear();
	    flag=0;
	    list.add("Immediate");
		map1.put("Priority", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		internalList=this.conditionCheck();
	    if(internalList.size()==4 && internalList.contains("KyaMujhePyaarHai.mp3")&& internalList.contains("Lagi lagi.mp3")&& internalList.contains("Paathshala.mp3")){
	    	flag=1;
	    }
	    this.report(flag,"IMMEDIATE");
     
		//Now for Urgent Priority
	    map1.clear();
	    list.clear();
	    internalList.clear();
	    flag=0;
	    list.add("Urgent");
		map1.put("Priority", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		internalList=this.conditionCheck();
		if(internalList.size()==2 && internalList.contains("Aadat.mp3")){
			flag=1;
		}
		this.report(flag,"URGENT");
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
	public void report(int flag ,String priority){
		if(flag==1){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] :  Application Search on the basis of Stream name for  "+ priority  +" priority"
							 + " .. ", 1, "EQ", 1, 1);
			return;
		}
		else{
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] :   Application Search on the basis of Stream name for  "+ priority  +" priority"
							 + " .. ", 1, "EQ", 0, 1);
		}
	}

	

		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y6 ..... ",1); 
		
     }
}


