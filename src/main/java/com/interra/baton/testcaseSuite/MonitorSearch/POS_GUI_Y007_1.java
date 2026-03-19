package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_Y007_1 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Search on the basis of Status(Abort)..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y007_1");
		attributeMap.put("SVN_REVISION","64095");	
	}
	
	public POS_GUI_Y007_1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y007_1 ..... ",1);
		/**
		 * Search task on Bases of Abort
		 */
	
		TreeMap<String, String> map= new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1= new TreeMap<String, ArrayList<String>>();
		List<String> internalList= new ArrayList<String>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Aborted");
		map1.put("Status", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		internalList=this.conditionCheck();
//		System.out.println("The Value in the Internal list   "+internalList);
		if(internalList.size()==4 && internalList.contains("Shakira.mp4") && internalList.contains("Naam Adaa Likhna.mp3") && internalList.contains("Dulhania.mp3")){
			 this.objBrowser.objTLM.addReport(
						" [ REPORT | Setting ] :  Application Search on the basis of Aborted Status"
								 + " .. ", 1, "EQ", 1, 1);
				return;
		}
		 this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] :  Application Search on the basis of Aborted Status"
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y007_1 ..... ",1); 
		
     }
}


