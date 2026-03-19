package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_Y046 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<If same day on which scheduling is done given in end date .>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y046");
		attributeMap.put("SVN_REVISION","91523");	
	}
	
	public POS_GUI_Y046(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y046",1);
		/**
		 * Navigate to All Tasks Page.
		 */
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Set the start date time and end date time.
		 */
		TreeMap<String, String> map = new TreeMap<String, String>();
		List<String> list=new ArrayList<String>();
		map.put("Start Date and Time", "2016-07-13");
		map.put("End Date and Time", "2016-07-14");

		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		list = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List obtained is :"+list, 1);
		if(list.size()==4 && list.contains("BIRD3.lxf") && list.contains("kla-02-250-a12v_MXF.mxf") && list.contains("13033b03.mp3")){
			 TLM.accessTLM().addReport("[ REPORT | executeTestcase ] : Application successfully searches the streams if same day on which scheduling is done given in end date", 1, "EQ", 1, 1);
				return;
		}
		TLM.accessTLM().addReport("[ REPORT | executeTestcase ] : Application successfully searches the streams if same day on which scheduling is done given in end date", 1, "EQ", 0, 1);
	}

	

		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y046",1); 
		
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
}


