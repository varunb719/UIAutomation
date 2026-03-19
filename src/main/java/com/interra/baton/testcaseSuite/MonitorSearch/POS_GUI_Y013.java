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

public class POS_GUI_Y013 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<To verify the  search result (on the basis on wrong file name)..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y013");
		attributeMap.put("SVN_REVISION","64095");	
	}
	
	public POS_GUI_Y013(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y013 ..... ",1);
		
		/** Search Task on Bases of wrong Task Name */
			TreeMap<String , String> map= new TreeMap<String, String>();
			String s="Interra Systems";
	     	map.put("File Name", s);
			  
			TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
			  MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
			  Browser.getBrowserInstance().delay(5);
			  int fileName = -1;
			  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
				  Table objTable = new Table(elem);
					fileName = objTable.getColIdxOfHeader("File");
					if (fileName > 0 )
						break;
			  }
			  List<String> list= new ArrayList<String>();
		      	  List<WebElement> l= new ArrayList<WebElement>();
		      	  l=ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
			  for (WebElement elem : l){
	            Table objTable = new Table(elem);  
			  
		        	for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
	                      list.add(ele.getText());
			  }
			  }
			  list=SuiteUtility.accessSuiteUtility().removeDuplicates(list);
			if (list.size()==1 && list.contains(SuiteUtility.accessSuiteUtility().getValue("File"))){
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Setting ] :  No Search on the  basis of wrong Stream name."
								 + " .. ", 1, "EQ", 1, 1);
			return;
			}
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] :  No Search on the  basis of wrong Stream name.."
							 + " .. ", 1, "EQ", 0, 1);
		}
		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y013 ..... ",1); 
     }
}


