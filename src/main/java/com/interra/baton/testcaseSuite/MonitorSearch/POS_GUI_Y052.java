package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.google.common.collect.Multimap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y052 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton is able to open up the Report Preview page successfully in the Search page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y052");
		attributeMap.put("SVN_REVISION","65150");	
	}
	
	public POS_GUI_Y052(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y052 ..... ",1);
			TreeMap<String , String> map4= new TreeMap<String, String>();
			String s="10 minutes.mxf";
	     	map4.put("File Name", s);
			TreeMap<String, ArrayList<String>> map5=new TreeMap<String, ArrayList<String>>();
			MonitorTask.accessMonitorTask().searchTasks(map4,map5, "OFF");
			Browser.getBrowserInstance().delay(5);
			int flag=0;
			TreeMap<String, TreeMap<String,String>> map= new TreeMap<String, TreeMap<String,String>>();
			map=MonitorTask.accessMonitorTask().getReportPreviewInfo("10 minutes.mxf", "File Info");
			System.out.println("The value of the map is   "+map);
			if(map.get("File Info").get("File Format").equals("MXF") && map.get("File Info").get("File Name:").equals("\\\\192.168.4.150\\Data1\\TestStreams\\MXFStreams\\10 minutes.mxf") 
					&& (map.get("File Info").get("File Size").equals("3.07 MB (3,215,848 bytes)") || map.get("File Info").get("File Size").equals("3.07 MB (32,15,848 bytes)")) ){
			flag+=1;	
			}
			map.clear();
			Navigator.navigateTo("TASKS");
			/*Click on HOme drop down button*/
			Browser.getBrowserInstance().delay(3);
			for (WebElement element:ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
				if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
					element.click();
					this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
				}
			}
			Browser.getBrowserInstance().delay(5);
			map=MonitorTask.accessMonitorTask().getReportPreviewInfo("10 minutes.mxf", "Task Information");
			if(map.get("Task Information").get("Priority").equals("Normal")){
			flag+=1;	
			}
			TreeMap<String, Multimap<String, TreeMap<String,String>>> map1= new TreeMap<String, Multimap<String, TreeMap<String,String>>>();
			/*Click on HOme drop down button*/
			Browser.getBrowserInstance().delay(3);
			Navigator.navigateTo("TASKS");
			for (WebElement element:ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
				if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
					element.click();
					this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
				}
			}
			map1=MonitorTask.accessMonitorTask().getReportPreviewInfo("10 minutes.mxf");
			System.out.println("The Value under the File Structure is   "+map1);
			if(!map1.isEmpty()){
				flag+=1;
			}
			
			this.objBrowser.objTLM.addReport(
					" [ REPORT | SCHEDULER ] :   Baton is able to open up the Report Preview page successfully in the Search page............."
							 + " .. ", 1, "EQ", flag, 3);	
			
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y052 ..... ",1);
		
     }
}


