package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0952 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can specify multiple criteria under MXF section in test plan."
				+ "Verify that user can delete MXF criteria."
				+ "Verify that user can delete MXF section.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0952, TP_A_0956, TP_A_0957");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0952(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0952", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Material eXchange Format (MXF) Test Plan", "TP_A_0952");
		Testplan.accessTestplan().openTestplan("TP_A_0952");
		/***   Add new section   ***/
		Testplan.accessTestplan().addSection("Container", "Format Specific", "MXF", "MXFSECTION", "Add Section");
		Browser.getBrowserInstance().delay(5);
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "Criteria1");
		data.put("Essence Type", "Package Data");
		Testplan.accessTestplan().createNewCriteria("MXFSECTION", data);
		data = new HashMap<String, String>();
		data.put("Name", "Criteria2");
		data.put("Essence Type", "Package Data");
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().createNewCriteria("MXFSECTION", data);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		int flag =0;
		ElementParser ep = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA");
    	WebElement criwb = ep.getElementObj();
    	System.out.println(criwb);
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", criwb)){
    		System.out.println(">"+elem.getText()+"<");
    			if(elem.getText().equals("Criteria1") || elem.getText().equals("Criteria2")){
    				flag ++;
    			}
    	}
		Browser.getBrowserInstance().delay(5);
    	TLM.accessTLM().addReport("Report|Testcase] : BOTH THE CREATED CRITERIAS VERIFIED IN THE LIST ", 1, "EQ", flag, 2);
    	/***   DELETION OF CRITERIA   ***/
    	ep = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA");
    	criwb = ep.getElementObj();
    	System.out.println(criwb);
//    	for(WebElement elem : ElementParser.accessParser().getListOfElements("img", criwb)){
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("div", criwb)){
    			if(elem.getAttribute("name")!= null && elem.getAttribute("name").equals("Criteria1") && elem.getAttribute("alt")!= null && elem.getAttribute("alt").equals("delete")){
    				TLM.accessTLM().addReport("Clicking on delete button for criteria 1", 1, "EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
    				break;
    			}
    	}
    	TLM.accessTLM().addReport("Clicking on delete button for criteria 1 popup ",1);
    	SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
    	Browser.getBrowserInstance().delay(5);
    	flag=0;
    	ep = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA");
    	criwb = ep.getElementObj();
    	System.out.println(criwb);
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", criwb)){
    		System.out.println(">"+elem.getText()+"<");
    			if(elem.getText().equals("Criteria1")){
    				flag ++;
    			}
    	}
    	TLM.accessTLM().addReport("Report|Testcase] : DELETION OF CRITERIA VERIFIED ", 1, "EQ", flag, 0);
    	/***  deletion of section  ***/
    	Testplan.accessTestplan().selectTestplanSection("MXFSECTION");
    	Browser.getBrowserInstance().delay(3);
    	String Xpath = "//div[@sectionname='MXFSECTION' and @alt='delete']";
    	WebElement ele2 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
    	TLM.accessTLM().addReport("Deleteing MXF Section ", 1);
    	if(ele2.isDisplayed())
    		ele2.click();
    	SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
    	Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
    	flag =0;
    	ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION");
    	WebElement sec = sectionparser.getElementObj();
    	List<WebElement> List21 = ElementParser.accessParser().getListOfElements("ALL", sec);
    	for(WebElement elem : List21){
    		try{  
    			if(elem.getText().trim().equals("MXFSECTION")){    				
    				flag =1;
    				break;
    			}
    		}catch(Exception e){}
    	}
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VERIFICATION OF SECTION DELETION." ,1,"EQ",flag, 0);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0952.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0952");
	}
}