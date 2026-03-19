package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
public class TP_G_0009 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the look and feel of Describe the Test Plan page...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_G_0009");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_G_0009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		 List<WebElement> List = new ArrayList<WebElement>();
		 Testplan.accessTestplan().gotoTestplanPage();
		 // Click on create button
		 Browser.getBrowserInstance().delay(5);
		 ElementParser  elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		 WebElement wb=elementparser.getElementObj();
		 for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
		  if(Elem.getText().equals("Create")){
		 	 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +Elem.getText().trim() + " .. ",1, "EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 :0, 1);		 
			 break;
			 }
			 }
			 Browser.getBrowserInstance().delay(5);
			 // Click on Built In Test Plan
			 WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 List=ElementParser.accessParser().getListOfElements("ALL",webelementpop);
			 for(WebElement elem:List){
			 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("scratchButton")){		 
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +elem.getText().trim() + " .. ",	 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);	
			 break;
			 }
			 }
			 Browser.getBrowserInstance().delay(5);
			 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
			 for(WebElement elem:List){
				 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("nextButton")){
					 elem.click();
					 break;
				 }
			 }
			 Browser.getBrowserInstance().delay(5);
			 int flag=0;
			 TreeMap<String ,List<String> > map = new TreeMap<String,List<String> >();
			 List<String> innerList = new ArrayList<String>();
			 String Node= null;
			 List=ElementParser.accessParser().getListOfElements("div",webelementpop);
			 for(WebElement elem:List){
				 if(flag==1 && elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitTitlePaneContentOuter")){
					 List<WebElement> List1=ElementParser.accessParser().getListOfElements("tr",elem);
					 for(WebElement tr : List1){
						 if(tr.getAttribute("name")!=null &&  tr.getAttribute("name").equals("AVI")){
							 WebUtility.accessWebUtility().editFormElementForLabel(tr,"AVI", "CheckBox","ON","Backward");
							 break;
						 }				 
				 }
				 }
				 if(elem.getAttribute("aria-pressed")!=null && elem.getAttribute("aria-pressed").equals("true")){
					 flag=0;
					if(elem.getText().trim().equals("Containers")){
						flag+=1;					
						}
					 
				 }
			 }
			 Browser.getBrowserInstance().delay(5);
			 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
			 for(WebElement elem:List){
				 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("nextButton")){
					 elem.click();
					 break;
				 }
			 }
			 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 String parent_h = this.objBrowser.getDriverInstance().getWindowHandle();
			 List=ElementParser.accessParser().getListOfElements("span",webelementpop);
			 for(WebElement elem : List){
				 if(flag==3){break;}
				 if(elem.getText().equals("Name:")){
					 flag+=1;
					 TLM.accessTLM().addReport(" [ MESS | Testcase ] : Name is present on the required  page ..... ",	 1, "EQ",1, 1);
				 }
				 if(elem.getText().equals("Summary:")){
					flag+=1;		
					TLM.accessTLM().addReport(" [ MESS | Testcase ] : Summary is present on the required  page ..... ",	 1, "EQ",1, 1);
					}
				 if(elem.getText().equals("Description:")){
					 flag+=1;
					 TLM.accessTLM().addReport(" [ MESS | Testcase ] : Description is present on the required  page ..... ",	 1, "EQ",1, 1);
				 }							
			 }
			 List=ElementParser.accessParser().getListOfElements("textarea",webelementpop);
			 if(List.get(0).getAttribute("data-dojo-attach-point").equals("tpSummary") && List.get(0).getAttribute("value").equals("My Test Plan for AVI file format(s)")){
				 flag+=1;
				 TLM.accessTLM().addReport(" [ MESS | Testcase ] : Getting summary as  My Test Plan for AVI file format(s)..... ",	 1, "EQ",1, 1);
			 }
			 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
			 for(WebElement elem:List){
				 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("backButton")){
					 flag+=1;
					 TLM.accessTLM().addReport(" [ MESS | Testcase ] : Back button is present on the required  page ..... ",	 1, "EQ",1, 1);
				 }
				 
				 if(null!=elem.getAttribute("value") && elem.getAttribute("value").equals("Finish")){
					 flag+=1;
					 TLM.accessTLM().addReport(" [ MESS | Testcase ] : Finish  button is present on the required  page.... ",	 1, "EQ",1, 1);
				 }
				 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("tpName") && elem.getAttribute("value").equals("AVI Test Plan")){
					 flag+=1;
					 TLM.accessTLM().addReport(" [ MESS | Testcase ] : Getting name of testplan as AVI Test Plan.... ",	 1, "EQ",1, 1);
				 }
			 }
			 Browser.getBrowserInstance().delay(5);
			 this.objBrowser.getDriverInstance().switchTo().frame("dijit_Editor_0_iframe");
			 elementparser=ElementParser.accessParser().processElementAsForm("IFRAME");
			 wb = elementparser.getElementObj();
				for (WebElement ELEM : ElementParser.accessParser().getListOfElements("ALL", wb)){
					if(ELEM.getText().equals("My Test Plan for AVI file format(s)")){
						flag+=1;
						TLM.accessTLM().addReport(" [ MESS | Testcase ] :  Getting Details as My Test Plan for AVI file format(s).... ",	 1, "EQ",1, 1);
						break;						
					}
				}
				Browser.getBrowserInstance().delay(5);
			 this.objBrowser.getDriverInstance().switchTo().window(parent_h);
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verified the look and feel of Describe the Test Plan page..... ",	 1, "EQ", flag == 8 ? 1 : 0, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0009 ..... ",1); 
   
	  }
	  
}
