package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_G_0015 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private WebDriver driver;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the functionality of the button Yes, take me to test plan edit page.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0015");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_G_0015(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		List<WebElement> List = new ArrayList<WebElement>();
		Navigator.navigateTo("PLANNER");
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
		//Selecting any container format
		int flag=0;
		TreeMap<String ,List<String> > map = new TreeMap<String,List<String> >();
		List<String> innerList = new ArrayList<String>();
		String Node= null;
		List=ElementParser.accessParser().getListOfElements("div",webelementpop);
//		for(WebElement elem:List){
//			if(flag==1 && elem.getAttribute("class")!=null && elem.getAttribute("class").equals("dijitTitlePaneContentOuter")){
//				List<WebElement> List1=ElementParser.accessParser().getListOfElements("tr",elem);
//				for(WebElement tr : List1){
//					if(tr.getAttribute("name")!=null &&  tr.getAttribute("name").equals("AVI")){
//						WebUtility.accessWebUtility().editFormElementForLabel(tr,"AVI", "CheckBox","ON","Backward");
//						break;
//					}				 
//				}
//			}
//			if(elem.getAttribute("aria-pressed")!=null && elem.getAttribute("aria-pressed").equals("true")){
//				flag=0;
//				if(elem.getText().trim().equals("Containers")){
//					flag+=1;					
//				}
//
//			}
//		}
		String Xpath = "//div[@class='dijitTitlePaneContentOuter']//table//tr[@name='AVI']/td/input";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		ele.click();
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
		List=ElementParser.accessParser().getListOfElements("textarea",webelementpop);
		if(List.get(0).getAttribute("data-dojo-attach-point").equals("tpSummary") && List.get(0).getAttribute("value").equals("My Test Plan for AVI file format(s)")){				 
			flag+=1;	
			TLM.accessTLM().addReport(" [ MESS | Testcase ] : Changing summary as  My Test Plan for AVI file format(s)..... ",	 1, "EQ",1, 1);
			List.get(0).clear();
			List.get(0).sendKeys("This is summary");							 
		}

		List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		for(WebElement elem:List){
			if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("tpName") && elem.getAttribute("value").contains("AVI Test Plan")){
				elem.clear();
				elem.sendKeys("TP_G_0015");
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Changing  name of testplan as AVI Test Plan.... ",	 1, "EQ",1, 1);
				flag+=1;
				break;				 
			}
		}

		this.objBrowser.getDriverInstance().switchTo().frame("dijit_Editor_0_iframe");
		elementparser=ElementParser.accessParser().processElementAsForm("IFRAME");
		wb = elementparser.getElementObj();
		for (WebElement ELEM : ElementParser.accessParser().getListOfElements("ALL", wb)){
			System.out.println(ELEM.getText());
			if(ELEM.getText().equals("My Test Plan for AVI file format(s)")){
				ELEM.clear();
				ELEM.sendKeys("This is Details");
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Changing details..... ",	 1, "EQ",1, 1);
				flag+=1;
				break;						
			}
		}
		this.objBrowser.getDriverInstance().switchTo().window(parent_h);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verified the look and feel of Describe the Test Plan page..... ",	 1, "EQ", flag == 3 ? 1 : 0, 1);
		List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		for(WebElement elem:List){
			if(null!=elem.getAttribute("value") && elem.getAttribute("value").equals("Finish")){				
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Finish  button is present on the required  page.... ",	 1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}		
		Browser.getBrowserInstance().delay(3);
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List=ElementParser.accessParser().getListOfElements("input",webelementpop);
		for(WebElement elem:List){
			if(null!=elem.getAttribute("class") && elem.getAttribute("class").equals("formTableBtnEnabled") && elem.getAttribute("data-dojo-attach-point").equals("okButton")){				
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Take me to Testplan editor.. ",	 1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}	
		flag=0;
		Testplan.accessTestplan().testplanSettingsSection("TP_G_0015","Description",0);
		parent_h = this.objBrowser.getDriverInstance().getWindowHandle();		
		elementparser=ElementParser.accessParser().processElementAsForm("NORMALTABLE");
		wb = elementparser.getElementObj();
		//summary is editable  
		List=ElementParser.accessParser().getListOfElements("input",wb);
		for(WebElement elem:List){
			if(null!=elem.getAttribute("id") && elem.getAttribute("id").equals("testPlanSummary") && elem.getAttribute("value").equals("This is summary") ){	
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Summary is changed sucessfully .......",	 1, "EQ",1, 1);
				flag+=1;
				break;						 				 
			}					 
		}
		//name is editable  
		List=ElementParser.accessParser().getListOfElements("td",wb);
		for(WebElement elem:List){
			if(elem.getText().contains("TP_G_0015")){				
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Name is changed sucessfully .......",	 1, "EQ",1, 1);
				flag+=1;
				break;						 				 
			}					 
		}
		// details is editable  
		this.objBrowser.getDriverInstance().switchTo().frame("testPlanDescription_iframe");
		elementparser=ElementParser.accessParser().processElementAsForm("IFRAME");
		wb = elementparser.getElementObj();
		for (WebElement ELEM : ElementParser.accessParser().getListOfElements("ALL", wb)){
			if(ELEM.getText().equals("This is Details")){								
				TLM.accessTLM().addReport(" [ MESS | Testcase ] :  Details are  changed sucessfully ....... ",	 1, "EQ",1, 1);
				flag+=1;
				break;						
			}
		}
		this.objBrowser.getDriverInstance().switchTo().defaultContent();	
		TLM.accessTLM().addReport(" [ MESS | Testcase ] :  Verified  the functionality of the button Yes, take me to test plan edit page  ",	 1, "EQ",flag==3?1:0, 1);	
	}
	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0015 ..... ",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_G_0015");
	}

}
