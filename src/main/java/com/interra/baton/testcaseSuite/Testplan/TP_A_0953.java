package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0953 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton takes section name and criteria as unicode characters."
				+ "Verify that mxf section is also copied if user copy test plan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0953, TP_A_0955");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0953(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0953", 1);
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0953");
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().openTestplan("TP_A_0953");
		Browser.getBrowserInstance().delay(3);
		
		Testplan.accessTestplan().addSection("Container", "Format Specific", "MXF", "호뮻호", "Add Section");
		
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "호뮻호");
		data.put("Essence Type", "Package Data");

		Testplan.accessTestplan().createNewCriteria("호뮻호", data);
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		//Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		int flag =0;
		ElementParser ep = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA");
    	WebElement criwb = ep.getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", criwb)){
    		System.out.println(elem.getText());
    			if(elem.getText().equals("호뮻호")){
    				flag ++;
    				break;
    			}
    	}
		
    	TLM.accessTLM().addReport("Report|Testcase] : THE CREATED UNICODE CRITERIA IN UNICODE SECTION VERIFIED IN THE LIST ", 1, "EQ", flag, 1);
		
    	Browser.getBrowserInstance().delay(5);
    	TestplanNew.accessTestplanNew().copyTestplan("TP_A_0953", "TP_A_0953_Copy", "OK");
    	Browser.getBrowserInstance().delay(10);
		
    	Testplan.accessTestplan().openTestplan("TP_A_0953_Copy");
    	Browser.getBrowserInstance().delay(3);
		
    	Testplan.accessTestplan().selectTestplanSection("호뮻호");
    	
    	ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION");
    	WebElement sec = sectionparser.getElementObj();
    	List<WebElement> List2 = ElementParser.accessParser().getListOfElements("ALL", sec);
    	for(WebElement elem : List2){
    		try{
    			System.out.println(elem.getText());
    			if(elem.getText().trim().equals("호뮻호")){
    				System.out.println(elem.getText());
    				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
    				break;
    			}
    		}catch(Exception e){}
    	}
    	
    	ElementParser criteriaparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION");
    	WebElement cri = criteriaparser.getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("div", cri)){
    		try{
    			if(elem.getAttribute("alt").equals("setting") && elem.getAttribute("name").equals("호뮻호")){
    				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on " + "호뮻호" + " ...",1,"EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
                    elem.click();
    				break;
    			}
    		}catch(Exception e){}
    	}
    	flag = 0;
    	ep = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA");
    	criwb = ep.getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", criwb)){
    		System.out.println(elem.getText());
    			if(elem.getText().equals("호뮻호")){
    				flag ++;
    				break;
    			}
    	}
		
    	TLM.accessTLM().addReport("Report|Testcase] : THE CLONED SECTIONE CRITERIA VERIFIED IN THE LIST ", 1, "EQ", flag, 1);
    	
    	
	}
	/*******************
	 * Clean the State *
	 *******************/
	
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0953.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0953");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0953_Copy");
	}

}



