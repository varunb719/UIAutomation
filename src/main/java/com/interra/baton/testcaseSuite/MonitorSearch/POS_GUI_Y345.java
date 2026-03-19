package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_Y345 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the Summary tab is Present in the Search Page just Like it is there in the Recent Tasks Page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y345");
		attributeMap.put("SVN_REVISION","69845");	
	}
	
	public POS_GUI_Y345 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y345.",1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("OFF");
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
		
		//To hide the Search Page left side 
		ElementParser elementparser4 = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb4 = elementparser4.getElementObj();
		List<WebElement> l= new ArrayList<WebElement>();
		l=ElementParser.accessParser().getListOfElements("ALL", wb4);
		for(WebElement e:l){
			
			if(null!=e.getAttribute("title") && e.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Hide Saved Searches"))){
				e.click();
				break;
			}
		}
		
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> web= new ArrayList<WebElement>();
		web=ElementParser.accessParser().getListOfElements("a",wb);
		for(WebElement e:web){
			if(null!=e.getAttribute("class") && e.getAttribute("class").equals("testplanBtnEnabled")){
				TLM.accessTLM().addReport(
						" [ REPORT | searchTasks ] : Clicking done on the Search "
								+ e.getText()
										.trim() + " .. ",
						1,
						"EQ",
						WebUtility.accessWebUtility().clickElement(
								e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		int flag=0;
		Browser.getBrowserInstance().delay(20);
		for(WebElement element:ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
				if(element.getText().contains("113 "+SuiteUtility.accessSuiteUtility().getValue("Tasks"))){
		            flag=1;
                    break;
				}
			}
		}
		
		elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		 wb = elementparser.getElementObj();
		 web= new ArrayList<WebElement>();
		web=ElementParser.accessParser().getListOfElements("span",wb);
		for(WebElement s:web){
			if(null!=s.getAttribute("title") && s.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Run again"))){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Run Again Button"+ " .. ",	1,"EQ",
						WebUtility.accessWebUtility().clickElement(s) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		for(WebElement element:ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dgrid-status")){
				System.out.println(SuiteUtility.accessSuiteUtility().getValue("Tasks"));
				if(element.getText().contains("113 "+SuiteUtility.accessSuiteUtility().getValue("Tasks"))){
                    flag=flag+1;
                    break;
				}
			}
		}
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : A Summary Bar should be present on the top of the  Search page when user clicks on the �Run again�icon to view All the existing files with certain Status and Result. "
				, 1, "EQ", flag, 2);
		
	}
		
		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ REPORT | CleanState ] : Execution initiated for POS_GUI_Y345.",1);
     }
}


