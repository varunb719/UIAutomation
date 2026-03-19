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

public class POS_GUI_Y352 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that smart folder which are registered through selected content location are only shown in the drop down of smart folder on search page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y352");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y352(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y352. ",1);
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		/**Click on Search on Menu.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search on Menu Tab.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
		/**Click on smart Folder dropdown on search page.**/
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		MonitorTask.accessMonitorTask().expandComboBoxAfterText("Smart Folder", 1);
		Browser.getBrowserInstance().delay(3);
		/**Values fetch from Dropdown.**/
		ArrayList<String> internalList = new ArrayList<String>();
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TUNDRA").getElementObj())) {
			if(elem.isDisplayed() && null != elem.getAttribute("class") && elem.getAttribute("class").trim().equals("dijit dijitMenu dijitReset dojoxCheckedMultiSelectMenu dijitMenuActive")) {
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if(ele.isDisplayed() && ele.getTagName().equals("tr") && null!= ele.getAttribute("role") && ele.getAttribute("role").equals("menuitemcheckbox")) {
						internalList.add(ele.getAttribute("title").trim());
					}
					if(internalList.size()==3) {
						break outer;
					}
				}
			}
		}
		TLM.accessTLM().addReport("List Obtained is :" +internalList, 1);
		/**Now Select the Content Location from the search**/
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, String> map = new TreeMap<String, String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("ftp://btngui@192.168.4.41");
		map1.put("Content Location", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		// TODO:to reduce Time
		Browser.getBrowserInstance().delay(10);
		/**
		 * Click on Modify Search Button.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("editsearchicon") && null != elem.getAttribute("title") && elem.getAttribute("title").equals("Modify")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Modify Search button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Look again for the options in the dropdown for the smartfolder.**/
		/**Click on smart Folder dropdown on search page.**/
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		MonitorTask.accessMonitorTask().expandComboBoxAfterText("Smart Folder", 1);
		Browser.getBrowserInstance().delay(3);
		/**Values fetch from Dropdown.**/
		ArrayList<String> internalList1 = new ArrayList<String>();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if(elem.isDisplayed() && null!= elem.getAttribute("role") && elem.getAttribute("role").equals("menuitemcheckbox")) {
				internalList1.add(elem.getAttribute("title").trim());
			}
		}
		TLM.accessTLM().addReport("LIst Obtianed after is "+internalList1, 1);
		/**Validate that now smart folder list is with respect to Content location**/
		int flag =1;
		for(String str  : internalList1) {
			if(str.equals("ftp://btngui@192.168.4.41")) {
				flag =0;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Smart folder which are registered through selected content location are only shown in the drop down of smart folder on search page.", 1, "EQ", flag, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y352. ", 1);
	}
}


