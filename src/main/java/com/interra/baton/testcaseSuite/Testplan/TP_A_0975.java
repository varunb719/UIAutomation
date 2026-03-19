package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0975 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Section Support and Support of criteria has been added for Closed caption features in test plans in 7.2");
		attributeMap.put("JIRA_ID", "BTN-34220");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_A_0975");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0975(Browser browser) {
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
		
		

		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0975", 1);
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		TestplanNew.accessTestplanNew().openTestplan("Global Test Plan");
		
		int flag =0;
		String Node="Data";
		String Option="Format Specific";
		String SectionType="Closed Caption";
		String SectionName="Closed Caption_1";
		String Action="Add Section";

		//ADDING SECTION
    	/**  Select Test Plan Tab. */
    	ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_TAB");
    	WebElement tab = tabparser.getElementObj();
    	List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", tab);
    	for(WebElement elem : List1){
    		try{
    			if(elem.getText().trim().contains(Node)){
    				elem.click();
    				break;
    			}
    		}catch(Exception e){}
    	}
    	Browser.getBrowserInstance().delay(3);
    	int check =0;
    	ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION");
    	WebElement wb = sectionparser.getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb)){
    		if(check == 1){
    			try{
    				if(elem.getAttribute("title").equals("Add section")){
    					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Add section",1,"EQ",
    							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
    					break;
    					}
    				}catch(Exception e){
    					}
    			} else if(elem.getText().equals(Option)){
    				check = 1 ;
    				}
    		}
    	ElementParser popupparser = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
    	WebElement popwb = popupparser.getElementObj();
    	
    	
    	
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("select", popwb)){
    		System.out.println(">>SECTION>>" + elem);
    		Select sel = new Select(elem);
    		if(sel.getOptions().size()==1 && sel.getFirstSelectedOption().equals("Closed Caption"))
			{
				flag=1;
			}	
    	}
    	
    	
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VALIDATION OF SINGLE OPTION BEING AVAILABLE.",1,"EQ",flag, 0);    	
    	flag=0;
    	
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("option", popwb)){
    		if(elem.getText().equals(SectionType)){
    			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Section Type",1,"EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
    			break;
    			}
    		}
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popwb)){
    		try{
    			if(elem.getAttribute("type").equals("text") && elem.getAttribute("id").equals("sectionname")){
    				
    				if(elem.getAttribute("value")!= null && elem.getAttribute("value").equals("Closed Caption_1"))
    					flag =1;
    				
    				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Entered Section Name.",1,"EQ",
    				WebUtility.accessWebUtility().setElementText(elem, SectionName) == 1 ? 1 : 0, 1);
    				break;
    			}
    		} catch(Exception e){  		}
    		}
    	
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VALIDATION OF CORRECT DEFAULT NAME BEING AVAILABLE.",1,"EQ",flag, 1);    	
    	flag=0;
    	
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popwb)){
    		try{
    			if(elem.getAttribute("type").equals("button")){
    				if(elem.getAttribute("value").equals(Action)){
    					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on " + Action + " Button",1,"EQ",
    							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
    					break;
    				}
    				
    			}
    		} catch(Exception e){ }
    		}
    
		//CREATE CRITERIA
    	HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "Criteria1");
		data.put("Match", "all");
		data.put("Caption Type", "ATSC A/72");
		
		Testplan.accessTestplan().createNewCriteria("Closed Caption", data);
		
    	flag = 0;
    	
    	WebElement criwb = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA").getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", criwb)){
    		System.out.println(elem.getText());
    			if(elem.getText().equals("Criteria1")){
    				flag ++;
    				break;
    			}
    	}
		
    	TLM.accessTLM().addReport("Report|Testcase] : THE CREATED CRITERIA VERIFIED IN THE LIST ", 1, "EQ", flag, 1);
    	
    	
	
		
		
	}
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0975.",1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
	}

}