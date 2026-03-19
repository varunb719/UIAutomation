package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y435 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y435 :Verify that user can search by providing different regular expressions in 'File Path'.>");
		attributeMap.put("JIRA_ID", "BTN-34947");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y435");
		attributeMap.put("SVN_REVISION","95667");	
	}
	
	public POS_GUI_Y435(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y435. ",1);
		/**Navigate to Tasks and Further to Search Menu.**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().set200RowsPerPage();
		Browser.getBrowserInstance().delay(4);
		/**Click on Search on Menu.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search on Menu Tab.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		/***Enter the regular expression***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").contains(SuiteUtility.accessSuiteUtility().getValue("filepath"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on File Path textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				elem.clear();
				elem.sendKeys("/tra./");
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/** Click on search button **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")&& elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(15);
		/**Verify total number of tasks on all tasks page.**/
		List<String> internalList = new ArrayList<String>();
		internalList = this.conditionCheck();
		int flag =0;
		if(internalList.size() == 3 && internalList.contains("Transient_audio_intermitentD3B.mp3") && internalList.contains("trailer.gxf")) {
			flag ++;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Result is obtained in Search Output.", 1, "EQ", flag, 1);
		internalList.clear();
		modifySearchAndUpdateExpression("/MXF.*ms/");
		internalList = this.conditionCheck();
		flag =1;
		for(String str : internalList) {
			if(str.trim().equals(SuiteUtility.accessSuiteUtility().getValue("File"))) {
				continue;
			}
			if(!str.contains(".mxf")) {
				flag =0;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Result is obtained in Search Output.", 1, "EQ", flag, 1);
		internalList.clear();
		modifySearchAndUpdateExpression("/gxf$/");
		internalList = this.conditionCheck();
		flag =1;
		for(String str : internalList) {
			if(str.trim().equals(SuiteUtility.accessSuiteUtility().getValue(("File")))) {
				continue;
			}
			if(!str.contains(".gxf")) {
				flag =0;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Result is obtained in Search Output.", 1, "EQ", flag, 1);
		internalList.clear();
		modifySearchAndUpdateExpression("/10+/");
		internalList = this.conditionCheck();
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("PAGINATION_TESTPLAN").getElementObj())) {
			String tasks = SuiteUtility.accessSuiteUtility().getValue("Tasks");
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dgrid-status") && elem.getText().trim().contains("13 "+tasks)) {
				flag =1;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Result is obtained in Search Output.", 1, "EQ", flag, 1);
		internalList.clear();
		modifySearchAndUpdateExpression("/10*/");
		internalList = this.conditionCheck();
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("PAGINATION_TESTPLAN").getElementObj())) {
			String tasks = SuiteUtility.accessSuiteUtility().getValue("Tasks");
			
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dgrid-status") && elem.getText().trim().contains("113 "+tasks)) {
				flag =1;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Result is obtained in Search Output.", 1, "EQ", flag, 1);
		internalList.clear();
		modifySearchAndUpdateExpression("\\\\192.168.4.150");
		Browser.getBrowserInstance().delay(15);
		internalList = this.conditionCheck();
		flag =0;
		if(internalList.size() > 0 && internalList.contains("Profile.gxf") && internalList.contains("Glitch-FULL.mov") && !internalList.contains("asdf.mp3")) {
			flag ++;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Result is obtained in Search Output.", 1, "EQ", flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y435. ", 1);
	}
	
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
	
	public void modifySearchAndUpdateExpression(String expression) {
		/**Click on Modify Search**/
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
		/***Enter the regular expression***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").contains(SuiteUtility.accessSuiteUtility().getValue("filepath"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on File Path textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				elem.clear();
				elem.sendKeys(expression);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/** Click on search button **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")&& elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(15);
	}
}