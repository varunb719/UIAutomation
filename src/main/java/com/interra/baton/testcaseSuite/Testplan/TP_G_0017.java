package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_G_0017 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private int flag=0;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton application allows to create a test plan having all  File Format with level 3 (Full Decoding).....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_G_0017");
		attributeMap.put("SVN_REVISION","<72646>");	
	}
	public TP_G_0017(Browser browser) {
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
		List=ElementParser.accessParser().getListOfElements("select",webelementpop);
		if(List.get(0).getAttribute("data-dojo-attach-point").equals("levelSelect") && List.get(0).getAttribute("value").equals("3 (Full Decoding)")){
			flag=1;			
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Testplan level is set to 3 (Full Decoding) by default ",1, "EQ",flag, 1); 
		List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		for(WebElement elem:List){
			if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("nextButton")){
				elem.click();
				break;
			}
		}

		Browser.getBrowserInstance().delay(5);
		//Selecting any container format	
		TreeMap<String ,String > Traversalmap = new TreeMap<String,String>();
		Traversalmap.put("Containers","AVI");
		Traversalmap.put("Elementary Video Formats","Cineon Video");
		Traversalmap.put("Elementary Audio Formats","AAC Audio");
		TreeMap<String ,List<String> > map = new TreeMap<String,List<String> >();
		List<String> innerList = new ArrayList<String>();
		String Node= null;
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List=ElementParser.accessParser().getListOfElements("div",webelementpop);
		for(String Key :Traversalmap.keySet() ){
			for(WebElement elem:List){
				if(flag==1 && elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitTitlePaneContentInner")){
					List<WebElement> List1=ElementParser.accessParser().getListOfElements("tr",elem);
					for(WebElement tr : List1){
						try{System.out.println(tr.getAttribute("name"));}
						catch(Exception e){}
						String fileformat = Traversalmap.get(Key).replaceAll("/s+","");
						if(tr.getAttribute("name")!=null &&  tr.getAttribute("name").equals(fileformat)){
							WebUtility.accessWebUtility().editFormElementForLabel(tr,Traversalmap.get(Key), "CheckBox","ON","Backward");
							break;
						}				 
					}
				}

				Browser.getBrowserInstance().delay(5);
				if(elem.getAttribute("aria-pressed")!=null && elem.getAttribute("aria-pressed").equals("true")){
					flag=0;
					if(elem.getText().trim().equals(Key)){
						flag+=1;					
					}						 
				}
			}	
		}
		//click on next button for describe testplan page 
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		for(WebElement elem:List){
			if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("nextButton")){
				elem.click();
				break;
			}
		}
		flag=0;
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		String parent_h = this.objBrowser.getDriverInstance().getWindowHandle();					
		List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		for(WebElement elem:List){
			if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("tpName")){
				elem.clear();
				elem.sendKeys("ڪݪԪ㪔");
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Changing  name of testplan as AVI Test Plan.... ",	 1, "EQ",1, 1);
				flag+=1;
				break;				 
			}
		}

		List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		for(WebElement elem:List){
			if(null!=elem.getAttribute("value") && elem.getAttribute("value").equals("Finish")){				
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Finish  button is present on the required  page.... ",	 1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}		
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		for(WebElement elem:List){
			if(null!=elem.getAttribute("class") && elem.getAttribute("class").equals("formTableBtnEnabled") && elem.getAttribute("data-dojo-attach-point").equals("okButton")){				
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Take me to Testplan editor.. ",	 1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}	
		Testplan.accessTestplan().testplanSettingsSection("ڪݪԪ㪔","Settings",1);
		elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb=elementparser.getElementObj();
		//	 for (WebElement Elem : ElementParser.accessParser().getListOfElements("input", wb)) {
		//		 if(Elem.getAttribute("type")!=null && Elem.getAttribute("type").equals("radio") && Elem.getAttribute("value").equals("3 (Full Decoding)")){
		//			 TLM.accessTLM().addReport(" [ MESS | Testcase ] : Baton application allows to create a test plan having all  File Format with level 3 (Full Decoding)",	 1, "EQ",1, 1);
		//			 return;
		//		 }
		//	 }	 
		Browser.getBrowserInstance().delay(5);
		//   /////////////////////////////////////
		WebElement elem1 = TestplanOR.getElement("TESTPLAN_LEVEL_DROPDOWN");
		if(elem1.getText().trim().equals("3 (Full Decoding)"))
			flag=1;

		TLM.accessTLM().addReport(" [ MESS | Testcase ] : Baton application allows to create a test plan having all  File Format with level 3 (Full Decoding)",	 1, "EQ",flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0017 ..... ",1); 
		//		ArrayList<String> array = new ArrayList<String>();
		//		array.add("ڪݪԪ㪔");
		//		Testplan.accessTestplan().deleteTestplan(array,"OK");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("ڪݪԪ㪔");
	}

}
