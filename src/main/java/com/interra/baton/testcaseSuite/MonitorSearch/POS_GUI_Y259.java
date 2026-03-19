package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y259 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that admin user can search the comment inserted by planner user on the basis of comment field.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y259");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y259(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y259. ",1);
		/**Login using planner credentials**/
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(4);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner", 1);
		Browser.getBrowserInstance().delay(5);
		/**Click on My Groups**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elem.getText().trim().equals("My Groups")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on My Groups again as it is set as default. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
		/**Open Verification Report**/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Glitch-FULL.mov");
		/**Configure Report Template**/
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		/**Perform Start Review Action**/
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		/**Add error comment**/
		HashMap<String,String> data1 = new HashMap<String,String>(); 
		data1.put("synopsis", "The number of audio tracks in the System Stream does not match the specified criteria.");
		data1.put("nodename", "MOV File");
		data1.put("ignore", "no");
		data1.put("comment", "Planner comment");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		/** To logout and login with admin. **/
    	Home.accessHome().batonLogout(1);
        Home.accessHome().batonLogin("admin","admin", 1);
		/**Search File**/
        Browser.getBrowserInstance().delay(10);
        Navigator.navigateTo("TASKS");
        Browser.getBrowserInstance().delay(5);
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		map.put("Keyword", "Planner"); 
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : List obtained is : "+internalList, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Size of List is : "+internalList.size(), 1);
		if(internalList.size() ==2 && internalList.contains("Glitch-FULL.mov")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Admin user can search the comment inserted by planner user on the basis of comment field.", 1, "EQ", 1, 1);
			return;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Admin user can search the comment inserted by planner user on the basis of comment field.", 1, "EQ", 1, 0);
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
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y259. ", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin", 1);
	}
}


