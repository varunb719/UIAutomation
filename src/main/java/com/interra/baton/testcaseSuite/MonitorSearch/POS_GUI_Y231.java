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

public class POS_GUI_Y231 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y231 :Verify that if we open search tab and select any two same format scheduled streams at search page and click on compare tab then Tracks, summary and Export reports displayed for the same.>");
		attributeMap.put("JIRA_ID", "BTN-31828");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y231");
		attributeMap.put("SVN_REVISION","92632");	
	}
	
	public POS_GUI_Y231(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y231.",1);
		/****************** Search with Watch Folder Name. ***************************/
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Smart Folder");
		map1.put("Task Source", list); 
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		/******************* Validate search through Watch Folder. ******************************/
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		/**As the list would be containing 'File as one of the element'***/
		if(internalList.size() > 2) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Size of Obtained list is greater than 1. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Size of Obtained list is greater than 1. ", 1, "EQ", 0, 1);
		}
		/**Now select the two files of the same format.**/
		WebElement elem1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Err_Omkara.mp3");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox before file name : Err_Omkara.mp3", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem1), 1);
		Browser.getBrowserInstance().delay(3);
		if(!elem1.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking ONCE AGAIN on checkbox before file name : Err_Omkara.mp3", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem1), 1);
			Browser.getBrowserInstance().delay(3);
		}
		/**Now Selecting checkbox in front of another file with filename : 13033b03.mp3**/
		elem1 = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("13033b03.mp3");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox before file name : 13033b03.mp3", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem1), 1);
		Browser.getBrowserInstance().delay(3);
		if(!elem1.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking ONCE AGAIN on checkbox before file name : 13033b03.mp3", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem1), 1);
			Browser.getBrowserInstance().delay(3);
		}
		/**Now Click on Compare Button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("comparebtnText") && elem.getText().trim().equals("Compare")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Compare Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement	wb = elementparser.getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("a", wb)){
			System.out.println(e.getText().trim());
			if(e.getText().trim().equals("Compare Reports")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking on "+ e.getText() 
				+ " button for Compare Reports Files",1,"EQ",	WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(10);
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TABLIST").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("tabLabel")) {
				if(elem.getText().trim().equals("Tracks") || elem.getText().trim().equals("Summary") || elem.getText().trim().equals("Export")) {
					flag ++;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Tracks, summary and Export reports are displayed.", 1, "EQ", flag, 3);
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y231. ", 1);
	}
}


