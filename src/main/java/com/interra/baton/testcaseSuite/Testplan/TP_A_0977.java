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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0977 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Default Section name of new added closed caption section can be edited"
				+ "Verify that more than 2 section of closed caption in test plan can be created.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0977, TP_A_0978");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0977(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0977", 1);
		
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		
		
		int flag =0;
		String Node="Data";
		String Option="Format Specific";
		String SectionType="Closed Caption";
		String SectionName="Closed Caption_NEW";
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
    
		//VERIFY CREATION OF CLOSED CAPTION
    	flag=0;
    	WebElement criwb = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION").getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("td", criwb)){
    		System.out.println(elem.getText());
    			if(elem.getText().equals("Closed Caption_NEW")){
    				flag ++;
    				break;
    			}
    	}
    	
    	TLM.accessTLM().addReport("Report|Testcase] : VALIDATION THAT SECTION NAME CAN BE CHANGED. ", 1, "EQ", flag, 1);
    	
    	//multiple sections verifications
    	Testplan.accessTestplan().addSection("Data", "Format Specific", "Closed Caption", "Closed Caption_MULTI", "Add Section");
    	
    	flag=0;
    	criwb = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION").getElementObj();
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("td", criwb)){
    		System.out.println(elem.getText());
    			if(elem.getText().equals("Closed Caption_NEW") || elem.getText().equals("Closed Caption_MULTI")){
    				flag ++;
    			}
    			if(flag==2)
    				break;
    	}
    	
    	TLM.accessTLM().addReport("Report|Testcase] : MULTIPLE SECTION CAN BE CREATED AND HAVE BEEN VERIFIED IN THE LIST ", 1, "EQ", flag, 2);

		
	}
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0977.",1);
	
	}

}