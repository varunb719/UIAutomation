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

public class POS_GUI_Y127 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y127: Check that if a smart folder is selected from the search section proper files are displayed.>" +
									"POS_GUI_Y128 : Check that the button “Reset” is working fine for “Smart Folder” search");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y127, POS_GUI_Y128");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y127(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y127. ",1);
		/**Search File via Smart Folder**/
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("ftp://btngui@192.168.4.41/BatonDump/WatchDump/watch_3");
		map1.put("Smart Folder", list); 
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		internalList = this.conditionCheck();
		if(internalList.size() ==4 && internalList.contains("Main Hoon Don.mp3")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : smart folder is selected from the search section proper files are displayed.  ", 1 ,"EQ" , 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : smart folder is selected from the search section proper files are displayed.  ", 1 ,"EQ" , 0, 1);
		}
		/**
		 * Click on Modify Search Button.
		 */
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("editsearchicon") && null != elem.getAttribute("title") && elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Modify"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Modify Search button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Look for 1 item(s) selected first.
		 */
		int count =0;
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("formPane")) {
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					System.out.println(" item selected = " +SuiteUtility.accessSuiteUtility().getValue("item(s) selected"));
					System.out.println("SmartFolder =  " + SuiteUtility.accessSuiteUtility().getValue("Smart Folder"));
					System.out.println("Ele  == " + ele.getText());
					if(ele.getTagName().equals("tr") && ele.getText().contains("1 "+SuiteUtility.accessSuiteUtility().getValue("item(s) selected")) && ele.getText().trim().contains(SuiteUtility.accessSuiteUtility().getValue("Smart Folder"))) {
						TLM.accessTLM().addReport("Text of Element obtained is : "+ele.getText().trim(), 1);
						count ++;
						break outer; 
					}
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value of Count initially is : "+count, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Initially shows 1 item(s) Selected under Smart Folder. ", 1, "EQ", count, 1);		
		/**
		 * Click on Reset Button.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getAttribute("data-dojo-attach-point") != null && elem.getAttribute("data-dojo-attach-point").equals("resetbutton")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Reset Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		count =0;
		/**
		 * Look for 1 item(s) selected first.
		 */
		count =0;
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("formPane")) {
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if(ele.getTagName().equals("tr") && ele.getText().contains("1 item(s) selected") && ele.getText().trim().contains(SuiteUtility.accessSuiteUtility().getValue("Smart Folder"))) {
						TLM.accessTLM().addReport("Text of Element obtained is : "+ele.getText().trim(), 1);
						count ++;
						break outer; 
					}
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value of Count is : "+count, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : 1 item(s) selected is not shown after reset button.", 1, "EQ", count, 0);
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y127. ",1);
		
     }
}


