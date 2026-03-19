package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y381 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that able to search conformance error files if both conformance and exclude quality issues are enable.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y381");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y381(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y381. ",1);
		/**Navigate to Tasks and Further to Search Menu.**/
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		// Looking for Audio Error : Loudness, As Glitch-FULL.mov contains both Audio error and Conformance Errors

 		/**Click on Search menu**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getAttribute("name").contains(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Tab on Menu. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(30);
		/**Click on Include/Exclude Dropdown under Quality issues.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("role") && elem.getAttribute("role").equals("option") && elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Include"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Include/Exclude Dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Click on Exclude option.**/
		/**Values fetch from Dropdown.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if(elem.isDisplayed() && null!= elem.getAttribute("aria-label") && elem.getAttribute("aria-label").trim().equals(SuiteUtility.accessSuiteUtility().getValue("Exclude"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Exclude Option in the dropdown.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**Click on Audio Dropdown.**/
		MonitorTask.accessMonitorTask().expandComboBoxAfterText("Audio", 1);
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if(elem.isDisplayed() && null!= elem.getAttribute("role") && elem.getAttribute("role").equals("menuitemcheckbox") && elem.getAttribute("title").trim().equals(SuiteUtility.accessSuiteUtility().getValue("Loudness"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Slience in Audio Dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		/**Enable checkbox for Include Conformance Checks**/
		WebElement checkbox = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Include Conformance Errors");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox for Include Conformance Errors. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(checkbox), 1);
		Browser.getBrowserInstance().delay(4);
		if(!checkbox.isEnabled()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox ONCE AGAIN for Include Conformance Errors. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(checkbox), 1);
			Browser.getBrowserInstance().delay(3);
		}
		/**Click on Search Button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		List<String> internalList = new ArrayList<String>();
		internalList.clear();
		internalList = this.conditionCheck();
		/**Verify Result that the priority of Conformance Errors is high in this case. So the file must be present even if we have exclude Audio Quality Error (Loudness) which is present in the file.**/
		if(internalList.size() >0 && internalList.contains("abc.mp3")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to search conformance error files if both conformance and exclude quality issues are enable.", 1, "EQ", 1, 1);
			return;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to to search conformance error files if both conformance and exclude quality issues are enable.", 1, "EQ", 0, 1);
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y381. ", 1);
	}
}


