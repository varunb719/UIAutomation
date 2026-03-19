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

public class POS_GUI_Y187 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can save search on the basis of the search criteria User Name.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y187 , POS_GUI_Y188");
		attributeMap.put("SVN_REVISION","68398");	
	}
	
	public POS_GUI_Y187 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y187.",1);
		/****************** Search with User name and Save search criteria. ***************************/
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Test Plan Manager");
		map1.put("User Name", list); 
		MonitorTask.accessMonitorTask().saveSearchCriteria(map,map1, "OFF","Y187");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		if(internalList.size()==4 && internalList.contains("TESTPOP3SD-30") && internalList.contains("TESTPOP1SD-30")
				&& internalList.contains("TESTPOPCC1-30")){
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
					+ "for User Name - > Test Plan Manager in Recent Tasks.", 1, "EQ", 1, 1);
			return;
			}
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :  user is able to search on basis of multi selection "
				+ "for User Name - > Test Plan Manager in Recent Tasks.", 1, "EQ", 0, 1);
		/****************** Now open a save query. ***************************/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim(),1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
				}
			}
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("DELETESEARCHQUERY");
		WebElement wb = elementparser.getElementObj();
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", wb)){
			if(null!=elem.getAttribute("name") && elem.getAttribute("name").equals("Y187")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the abcd saved query",	1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
				}
			}
		/****************** Validation for save search. *****************************************/
		List<String> Filelist = new ArrayList<String>();
		Filelist = this.conditionCheck();
		if(Filelist.size()==4 && Filelist.contains("TESTPOP3SD-30") && Filelist.contains("TESTPOP1SD-30")
				&& Filelist.contains("TESTPOPCC1-30")){
			this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Search on the basis of User name "
					+ "for saved stream name.", 1, "EQ", 1, 1);
			}
		else{
			this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] :  Search on the basis of User name "
					+ "for saved stream name.", 1, "EQ", 0, 1);
			}
		/****************** Delete save search. *****************************************/
		MonitorTask.accessMonitorTask().deleteSearchQuery("Y187");
		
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
		this.objBrowser.objTLM.addReport(" [ REPORT | CleanState ] : Execution initiated for POS_GUI_Y187.",1);
		MonitorTask.accessMonitorTask().deleteSearchQuery("Y187");
     }
}



