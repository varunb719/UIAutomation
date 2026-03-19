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

public class POS_GUI_Y095 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user is able to select the multiple content location at Baton->Monitor->Search tab with the help of �Ctrl� key pad under � content location�section...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y095");
		attributeMap.put("SVN_REVISION","65150");	
	}
	
	public POS_GUI_Y095(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y095 ..... ",1);
		ArrayList<String> list=new ArrayList<String>();
		TreeMap<String , String> map= new TreeMap<String, String>();
		List<String> internalList= new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		list.add("\\\\192.168.4.85");
		list.add("ftp://btngui@192.168.4.41");
		list.add("ftp://btngui@192.168.5.112");
		map1.put("Content Location", list);  
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		  Browser.getBrowserInstance().delay(10);
		  
		  internalList=this.conditionCheck();
		  if(internalList.size()==11 && internalList.contains("Short Documentary On The Niqab In France [English Subtitles] [Francais].mp4")  && internalList.contains("exact_10_kB.mp3")&& internalList.contains("small.mp3")
					
					&& internalList.contains("xyz.mp3") && internalList.contains("small.mp3")) {
				 this.objBrowser.objTLM.addReport(
							" [ REPORT | Setting ] :  user is able to select the multiple content location at Baton->Monitor->Search tab with the help of �Ctrl� key pad under � content location�section........"
									 + " .. ", 1, "EQ", 1, 1);
					return;
			}
			 this.objBrowser.objTLM.addReport(
						" [ REPORT | Setting ] :  user is able to select the multiple content location at Baton->Monitor->Search tab with the help of �Ctrl� key pad under � content location�section....."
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y095 ..... ",1); 
     }
}


