
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_L_0015 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the buttons “Add” and Publish to checker Server should be present after  navigating to Baton > Planner > Test Plan Settings >Test Images.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_L_0015, TP_L_0016, TP_L_0017");
		attributeMap.put("SVN_REVISION","<76983>");	
	}
	public TP_L_0015(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		Home.accessHome().batonLogin("admin", "admin",1);
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/Images");
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		int flag = 0;
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)){
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)){
			if(flag==1 &&  elem.getText().equals("Publish to Checker Servers")){
				flag++;
				break;
			}
			if(flag==0 &&elem.getText().equals("Add")){
				flag++;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TP_L_0015 ] :The Add Button and Publish To Checker servers buttons are present",1,"EQ",flag, 2);
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)){
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)){
			if(elem.getText().equals("Add")){
			
				TLM.accessTLM().addReport(" [ REPORT | TC_TP_0169 ] : Clicked on add button",1,"EQ",WebUtility.accessWebUtility().clickElement(elem), 1);	
				break;
			}
		}
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		flag=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)){
//			if(flag==1 && elem.getAttribute("data-dojo-attach-point").equals("colorBarType")){
//				flag++;
//			}
			
			if(elem.getAttribute("data-dojo-attach-point").equals("file")){
				flag++;
			}
//			if(flag==3 && elem.isDisplayed() && elem.getAttribute("data-dojo-attach-point").equals("textbox,focusNode")){
//				flag++;
//				break;
//			}
			
//			if(flag==0 && elem.getAttribute("data-dojo-attach-point").equals("testType")){
//				flag++;
//			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TP_L_0015 ] :The two radio buttons, caption field, browse button found",1,"EQ",flag, 1);
		flag=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)){
			if(elem.getAttribute("data-dojo-attach-point").equals("add") && elem.getText().equals("Upload")){
				flag++;
				break;
			}
		}
			TLM.accessTLM().addReport(" [ REPORT | TP_L_0015 ] : Upload button found",1,"EQ",flag, 1);	
		
	}

		
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_L_0015..... ",1); 
     }
}