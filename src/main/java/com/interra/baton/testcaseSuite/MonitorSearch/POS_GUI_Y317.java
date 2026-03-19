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
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y317 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify if the search is taking place when the full name of testplan is added to input for Chrome, IE and FireFox after navigating to tAsks�Search>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y317");
		attributeMap.put("SVN_REVISION","69845");	
	}
	
	public POS_GUI_Y317 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y317.",1);
		
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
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
			
			if(null!=e.getAttribute("title") && e.getAttribute("title").equals("Hide Saved Searches")){
				e.click();
				break;
			}
		}
		
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		
			 
		for(WebElement e: ElementParser.accessParser().getListOfElements("img", wb)){
			if(null!=e.getAttribute("src") && e.getAttribute("src").contains("/resource/image/base/planner/testplan_generic_normal.svg")){
				WebUtility.accessWebUtility().clickElement(e);
			      break;
			}
		}
		
		WebElement	webelementpop = SuiteUtility.accessSuiteUtility()
				.getBatonPopup();
						
		for(WebElement e: ElementParser.accessParser().getListOfElements("input", webelementpop)){
			if(null!=e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").contains("searchTP")){

                 e.clear();
                 e.click();
                 e.sendKeys("Mooosquito Noises TestPlan");
			      break;
			}
		}			
		Browser.getBrowserInstance().delay(5);
		webelementpop = SuiteUtility.accessSuiteUtility()
				.getBatonPopup();
		for(WebElement element:ElementParser.accessParser().getListOfElements("option", webelementpop)){
			if(element.getText().equals("50")){
				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : "
						+ "Row per page 50 selected "+ " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		List<String> testPlanName= new ArrayList<String>();
		webelementpop =SuiteUtility.accessSuiteUtility().getBatonPopup();
		try{
			for(WebElement tab : ElementParser.accessParser().getListOfElements("table",webelementpop )){
				Table objTable = new Table(tab);
				try{
					for(WebElement ele : objTable.getElementObjListOfCell(0, 1) ){
						System.out.println("The Element in the "+ele.getText());
						testPlanName.add(ele.getText());
					}
				}
			catch(Exception e){
				//                System.out.println("Inner Row error");
        }
			}
			}
			catch(Exception e){}
			System.out.println("The Test Plan for the testplan is  "+testPlanName);
						if(testPlanName.contains("Mooosquito Noises TestPlan") && testPlanName.size()==4){
					this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : As you will start typing the initial characters,the testplan will get sorted out and the user is able to select the testplan"
							, 1, "EQ", 1, 1);
					
					}
				else{
				this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :As you will start typing the initial characters,the testplan will get sorted out and the user is able to select the testplan "
						, 1, "EQ", 0, 1);
				}
	}
		
		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ REPORT | CleanState ] : Execution initiated for POS_GUI_Y317.",1);
     }
}


