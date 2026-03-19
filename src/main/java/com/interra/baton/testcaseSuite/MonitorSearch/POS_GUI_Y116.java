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

public class POS_GUI_Y116 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can save a filter searched on basis of file name and then user can see this searched filter using Select saved Search.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y116");
		attributeMap.put("SVN_REVISION","64095");	
	}
	
	public POS_GUI_Y116(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y116 ..... ",1);
		TreeMap<String , String> map= new TreeMap<String, String>();
		List<String> internalList= new ArrayList<String>();
		String s="10 minutes.mxf";
     	map.put("File Name", s);
		  
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		  MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		  Browser.getBrowserInstance().delay(10);
		  
		  internalList=this.conditionCheck();
			if(internalList.size()==2 && internalList.contains(s) ){
				 this.objBrowser.objTLM.addReport(
							" [ REPORT | Setting ] :  user is able to serach task on Bases of File Name..........."
									 + " .. ", 1, "EQ", 1, 1);
					
			}
			else{
			 this.objBrowser.objTLM.addReport(
						" [ REPORT | Setting ] : user is able to serach task on Bases of File Name............"
								 + " .. ", 1, "EQ", 0, 1);
                  return;
			}
		
			/**
			 * Now for Save Search Query 
			 */
			
			ElementParser elementparser = ElementParser.accessParser()
					.processElementAsForm("REPORT_DISPLAY_OPTION_TABLE");
			WebElement wb = elementparser.getElementObj();
			List<WebElement> l=new ArrayList<WebElement>();
			l=ElementParser.accessParser().getListOfElements("span", wb);
			for(WebElement elem: l){
				if(null!=elem.getAttribute("title") && elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Save Search"))){
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Search .", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
			WebElement webpopup=SuiteUtility.accessSuiteUtility().getBatonPopupNew();
			WebUtility.accessWebUtility().editFormElementForLabel(webpopup, "Name", "Edit", "FileNameSearch", "Forward");
			Browser.getBrowserInstance().delay(3);
			WebUtility.accessWebUtility().selectPopupFormButton(webpopup, "save");
			Browser.getBrowserInstance().delay(2);
//			//TODO: To Remove the Second Click as UI becomes Stable
//			WebUtility.accessWebUtility().selectPopupFormButton(webpopup, "save");
			webpopup=SuiteUtility.accessSuiteUtility().getBatonPopup();
			if(webpopup != null) {
				WebUtility.accessWebUtility().selectPopupFormButton(webpopup, "save");
			}
			/**
			 * Now Again Going on Search Page 
			 */
			Browser.getBrowserInstance().delay(5);
			Navigator.navigateTo("TASKS");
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
			
			/**
			 * Now Click on Search Query
			 * 
			 */
		 elementparser = ElementParser.accessParser()
					.processElementAsForm("DELETESEARCHQUERY");
		 wb = elementparser.getElementObj();
			for(WebElement elem:ElementParser.accessParser().getListOfElements("span", wb)){
				if(null!=elem.getAttribute("name") && elem.getAttribute("name").equals("FileNameSearch")){
					TLM.accessTLM()
					.addReport(
							" [ REPORT | Testcase ] : Clicking on   "
									+  elem.getAttribute("name") + "..... ",
							1,
							"EQ",
							WebUtility.accessWebUtility()
									.clickElement(elem) == 1 ? 1 : 0, 1);
			break;
				}
			}
			
			Browser.getBrowserInstance().delay(50);
			/**
			 * Again Checking for the table is displaying the correct Value
			 */
			  internalList.clear();
			  internalList=this.conditionCheck();
				if(internalList.size()==2 && internalList.contains(s) ){
					 this.objBrowser.objTLM.addReport(
								" [ REPORT | Setting ] :  user is able to serach task on Bases of File Name Saved Search Query..........."
										 + " .. ", 1, "EQ", 1, 1);
					 return;
				}
				
				 this.objBrowser.objTLM.addReport(
							" [ REPORT | Setting ] : user is able to serach task on Bases of File Name Saved Search Query............"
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y116 ..... ",1); 
       MonitorTask.accessMonitorTask().deleteSearchQuery("FileNameSearch");
	   
	}
}


