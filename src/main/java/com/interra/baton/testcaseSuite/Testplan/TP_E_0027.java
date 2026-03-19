package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_E_0027 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the section actions are available for user with Planner credentials..");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_E_0027");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_E_0027(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		//TODO create testplan
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner",1);
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Browser.getBrowserInstance().delay(5);
		ArrayList<String> list1 = new ArrayList<String>();
		int flag1=this.DetailsForSpecificSection("Audio","Audio Description");
		TLM.accessTLM().addReport(" [ REPORT | TP_E_0027 ] :  the section actions are available for user with Planner credentials..",1,"EQ",flag1==1?1:0, 1);
	}
	public int DetailsForSpecificSection(String Node,String Section){
		int flag=0;
		  ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb1= elementparser1.getElementObj();
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("span", wb1)){
				if(Elem.getText().equals(Node) ){
					TLM.accessTLM().addReport(" [ REPORT | getInsideNodeFormatMap ] : Clicking done on the "+Elem.getText()+ " .. ",1,"EQ", WebUtility.accessWebUtility().clickElement(Elem), 1);	
					break;
				}
			}
			Browser.getBrowserInstance().delay(5);
			for (WebElement tableElem : ElementParser.accessParser().getListOfElements("tr", wb1)){
					if(tableElem.getText().equals(Section)){
						tableElem.click();
						break;
					}
			}
			Table objTable=null;
			elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			wb1 = elementparser1.getElementObj();
			for (WebElement objSpan : wb1.findElements(By.tagName("input"))) {
				if(flag==2){break;}
//				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").equals("button1")
				if (objSpan.getAttribute("btnname")!=null &&objSpan.getAttribute("btnname").equals("saveSectionAsBtn")
						&& (objSpan.getAttribute("value") != null && objSpan.getAttribute("value").trim().equals("Save As"))) {
					TLM.accessTLM().addReport(" [ REPORT | getInsideNodeFormatMap ] : Save as is there for"+Section+".. ",1,"EQ",1, 1);
					flag+=1;
				}
//				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").contains("button1")
				if (objSpan.getAttribute("class")!=null &&objSpan.getAttribute("class").contains("testplanBtnEnabled")
						&& (objSpan.getAttribute("value") != null && objSpan.getAttribute("value").trim().equals("Copy From"))) {
					TLM.accessTLM().addReport(" [ REPORT | getInsideNodeFormatMap ] : Copy from as is there for"+Section+".. ",1,"EQ",1, 1);
				flag+=1;
				}
				
			}
			if(flag==2){
				return 1;
				
			}
			return 0;
	}
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0027 ..... ",1); 

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
	
     }
}