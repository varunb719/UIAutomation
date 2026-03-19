package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0124 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that System name field do not accept special characters......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0124");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0124(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0124 ..... ",
				1);


		 
		Others.accessOthers().gotoOthers();
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		Browser.getBrowserInstance().delay(5);
		int flag=0;
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		 wb = elementparser.getElementObj();
		 List<WebElement> List = new ArrayList<WebElement>();
		 List = ElementParser.accessParser().getListOfElements(
				"ALL",wb);
		 for (WebElement e : List) {
				if (null != e
						.getAttribute("name")
						&& e.getAttribute("name")
								.equals("systemName")) {
					e.clear();
					e.sendKeys("Interra@!@#123");
					break;
				}
			}
		
		 elementparser = ElementParser.accessParser()
					.processElementAsForm("CENTER_FORM");
			 wb = elementparser.getElementObj();
			 List = ElementParser.accessParser().getListOfElements(
						"ALL",wb);
		 
			 for(WebElement element:List){
				    if(null!=element.getAttribute("class") && element.getAttribute("class").equals("dijitReset dijitInputField dijitValidationIcon dijitValidationInner") && element.isDisplayed() ){ 	
				    	flag+=1;
				    }
				}
			 
			 
		if(flag==1){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : Error Message is shown when System Name is put on as special characters"
							 + " .. ", 1, "EQ", 1, 1);
			 return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : Error Message is shown when System Name is put on as special characters"
						 + " .. ", 1, "EQ", 0, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0124 ..... ",
				1);
		
     }
}


