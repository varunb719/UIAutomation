package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y267 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that planner, user and viewer user can search tasks on basis of priorities.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y267");
		attributeMap.put("SVN_REVISION","68398");	
	}
	
	public POS_GUI_Y267 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y267.",1);
		/****************** Log in to planner. ******************************/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner", 1);
		
		Browser.getBrowserInstance().delay(3);
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		/****************** Search with Priority. ***************************/
		TreeMap<String, String> map= new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1= new TreeMap<String, ArrayList<String>>();
		List<String> internalList= new ArrayList<String>();
		ArrayList<String> list=new ArrayList<String>();
		ArrayList<String> list1=new ArrayList<String>();
		list.add("Normal");
		list.add("Urgent");
		map1.put("Priority", list);
//		list1.add("Test Plan Manager");
//		map1.put("User Name", list1); 
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		
		/******************* Validate search through Video/Image. ******************************/
		Browser.getBrowserInstance().delay(15);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/** Click on My Tasks.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("My Tasks"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on My Tasks. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("The internal list is > " + internalList, 1);
		if(internalList.size()==4 && internalList.contains("TESTPOP3SD-30") && internalList.contains("TESTPOP1SD-30")&& internalList.contains("TESTPOPCC1-30")){
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
					+ "for Priority : - > Failure and Warning in Recent Tasks.", 1, "EQ", 1, 1);
			
			}
		else{
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
				+ "for Priority : - > Failure and Warning in Recent Tasks.", 1, "EQ", 0, 1);
		
		}
		/**Click on My Groups again**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("My Groups"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on My Groups again as it is set as default. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
	/*************************************************************************************************************************/
		/****************** Log in to planner. ******************************/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user","user", 1);
		
		Browser.getBrowserInstance().delay(3);
		innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		/****************** Search with Priority. ***************************/
		TreeMap<String, String> usermap= new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> usermap1= new TreeMap<String, ArrayList<String>>();
		List<String> userinternalList= new ArrayList<String>();
		ArrayList<String> userlist=new ArrayList<String>();
		userlist.add("Low");
		userlist.add("Urgent");
		usermap1.put("Priority", userlist);
		MonitorTask.accessMonitorTask().searchTasks(usermap,usermap1, "OFF");
		
		/******************* Validate search through Video/Image. ******************************/
		Browser.getBrowserInstance().delay(5);
		userinternalList = this.conditionCheck();
		if(userinternalList.size()==3 && userinternalList.contains("desktop.ini") && userinternalList.contains("Aadat.mp3")){
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
					+ "for Priority : - > Failure and Warning in Recent Tasks.", 1, "EQ", 1, 1);
			
			}
		else{
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
				+ "for Priority : - > Failure and Warning in Recent Tasks.", 1, "EQ", 0, 1);
	}}
	
	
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
		this.objBrowser.objTLM.addReport(" [ REPORT | CleanState ] : Execution initiated for POS_GUI_Y267.",1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin", 1);
     }
}



