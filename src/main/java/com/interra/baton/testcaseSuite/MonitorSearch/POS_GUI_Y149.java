package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y149 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user is able to search on basis of multi selection for Result - > Success+ Partial in Recent Tasks...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y149");
		attributeMap.put("SVN_REVISION","65439");	
	}
	
	public POS_GUI_Y149(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y149 ..... ",1);
		
		TreeMap<String , String> map= new TreeMap<String, String>();
		List<String> internalList= new ArrayList<String>();
		ArrayList<String> list=new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		list.add("Success");
		list.add("Partial");
		map1.put("Result", list);  

		  MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		  Browser.getBrowserInstance().delay(10);
			for(WebElement element:ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
				if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
					if(element.getText().contains("of 25 Tasks")){
	                    flag=1;
	                    break;
					}
				}
			}
		 
		  internalList=this.conditionCheck();
		  System.out.println("Teh Value of the internal list is   "+internalList.size());
			if(internalList.size()==22 ){
				flag+=1;
			}
			this.objBrowser.objTLM.addReport(
						" [ REPORT | Setting ] :  user is able to search on basis of multi selection for Result - > Success+ Partial in Recent Tasks......"
								 + " .. ", 1, "EQ", flag, 2);
	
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
		  ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj(); 
			List<WebElement> list = new ArrayList<WebElement>();
//			Rows per page is not working fine so thats why need to change to 100 
			list = ElementParser.accessParser().getListOfElements("option",wb);
			for (WebElement elem : list){
				if(elem.getText().equals("100")){
					WebUtility.accessWebUtility().clickElement(elem);
				}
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y149 ..... ",1);
     }
}


