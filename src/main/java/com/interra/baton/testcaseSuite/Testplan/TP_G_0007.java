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
public class TP_G_0007 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that hyperlink previous and next in the page Select container for this test plan work properly...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0007,TP_G_0008");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_G_0007(Browser browser) {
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
			 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
			 for(WebElement elem:List){
				 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("nextButton")){
					 elem.click();
					 break;
				 }
			 }
			 int flag=0;
			 TreeMap<String ,List<String> > map = new TreeMap<String,List<String> >();
			 List<String> innerList = new ArrayList<String>();
			 String Node= null;
			 List=ElementParser.accessParser().getListOfElements("div",webelementpop);
			 System.out.println(List.size());
			 
			 for(WebElement elem:List){
				 
				 Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@container='Containers' and @name='AVI']/td/input")).click();
				 break;
//				 System.out.println("classsssssssssssss" + elem.getAttribute("class"));
//				 System.out.println("Get text = "  + elem.getText());
//				 
//				 System.out.println("___");
//				 
//				 if( elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitTitlePaneContentOuter")){
//					 List<WebElement> List1=ElementParser.accessParser().getListOfElements("tr",elem);
//					 System.out.println(List1.get(0));
//					 System.out.println(elem.getAttribute("class"));
//					 System.out.println("Get text = "  + elem.getText());
//					 for(WebElement tr : List1){						 
//						 if(tr.getAttribute("name")!=null &&  tr.getAttribute("name").equals("AVI")){
//							 WebUtility.accessWebUtility().editFormElementForLabel(tr,"AVI", "CheckBox","ON","Backward");
//							 break;
//						 }				 
//				 }
//				 }
//				 if(elem.getAttribute("aria-pressed")!=null && elem.getAttribute("aria-pressed").equals("true")){
//					 flag=0;
//					if(elem.getText().trim().equals("Containers")){
//						flag+=1;					
//						}
//					 
//				 }
			 }
			 flag=0;
			 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 List=ElementParser.accessParser().getListOfElements("td",webelementpop);
			 List<String> Valuelist = new ArrayList<String>();
			 Valuelist.add("AACAudio");
			 Valuelist.add("AC3Audio");
			 Valuelist.add("DVAudio");
			 for(String node : Valuelist){
				 for(WebElement elem :List ){
					 if(elem.getAttribute("name")!=null && elem.getAttribute("name").equals(node)){
						 List<WebElement> List1=ElementParser.accessParser().getListOfElements("input",elem);
						 if(List1.get(0).isSelected() && List1.get(0).getAttribute("type")!=null && List1.get(0).getAttribute("type").equals("checkbox")){
							 flag+=1;
						 }
					 }
				 }
			 }
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] :AVI Format is selected sucessfully ..... ",	 1, "EQ", flag == 3 ? 1 : 0, 1);
			 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
			 for(WebElement elem:List){
				 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("nextButton")){
					 elem.click();
					 break;
				 }
			 }
			 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 List=ElementParser.accessParser().getListOfElements("span",webelementpop);
			 for(WebElement elem : List){
				 if(flag==3){break;}
				 if(elem.getText().equals("Name:")){
					 flag+=1;
				 }
				 if(elem.getText().equals("Summary:")){
					flag+=1;		 
					}
				 if(elem.getText().equals("Description:")){
					 flag+=1;
				 }							
			 }
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Next button is working properly and would take to Describe the Test Plan..... ",	 1, "EQ", flag == 3 ? 1 : 0, 1);
			 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
			 for(WebElement elem:List){
				 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("backButton")){
					 elem.click();
					 break;
				 }
			 }
			 flag=0;
			 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 List=ElementParser.accessParser().getListOfElements("div",webelementpop);
			 for(WebElement elem:List){
				 System.out.println(elem.getText());
				 if(elem.getText().trim().contains("Containers")){
					 flag+=1;
					 break;
				 }
			 }		
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Back button is working properly and would take to Select Container Formats for this Test Plan.... ",	 1, "EQ", flag == 1 ? 1 : 0, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0007 ..... ",1); 
   
	  }
	  
}
