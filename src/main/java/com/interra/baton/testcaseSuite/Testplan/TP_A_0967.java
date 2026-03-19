package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0967 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a new Field “m3u8 bitrate” has been added in the criteria section of Video Quality, Video Description and all Video Format specific formats with a help icon displaying the information about the same when User creates a new Test Plan and will be in the disabled state."
				+ "Verify that the new field “m3u8 bitrate” will be enabled  when user selects “MPEG 2 Transport” in the field “Container” while adding a new crieria.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0967, TP_A_0968");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0967(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0967", 1);
		
//		Testplan.accessTestplan().openTestplan("TP_A_AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("TP_A_AllFormatTestPlan", "TP_A_0967");
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().openTestplan("TP_A_0967");
		//Add new section
		Testplan.accessTestplan().addSection("Video", "Quality", "Video Quality", "New Section", "Add Section");

		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "Criteria1");

		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().createNewCriteria("New Section", data);

		 
		int flag =0;
//		ElementParser ep = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA");
//    	WebElement criwb = ep.getElementObj();
   
    	WebElement criwb = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Create New Criteria");
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("th", criwb)){
    		System.out.println(">"+elem.getText()+"<");
    			if(elem.getText().contains("Package Bitrate")){
    				flag ++;
//    				if(elem.findElement(By.tagName("img")).getAttribute("src").contains("about.png"))
    			if(elem.findElement(By.tagName("div")).getAttribute("class").contains("testplan_about"))
    				flag++;
    				break;	
    			}
    	}
		
    	TLM.accessTLM().addReport("Report|Testcase] : BOTH THE LABEL AND INFO ICON FOUND ON PAGE ", 1, "EQ", flag, 2);
    	
    	
//    	ep = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA");
//    	criwb = ep.getElementObj();
    	criwb = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Create New Criteria");
    	flag=0;
    	System.out.println(criwb);
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("input", criwb)){
    			if(elem.getAttribute("name")!= null && elem.getAttribute("name").equals("m3u8bitrate")){
    				if(elem.getAttribute("aria-disabled").equals("true"))
    				{	flag++;
    					break;
    				
    				}
    			}
    	}
    	
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VERIFICATION OF DISABLED FIELD." ,1,"EQ",flag, 1);
    	
    	Select drop = null;
//    	ep = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA");
//    	criwb = ep.getElementObj();
    	criwb = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Create New Criteria");
    	outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("span", criwb)){
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").equals("containerCell")){
				for(WebElement el : ElementParser.accessParser().getListOfElements("select", elem))
				{	
					drop = new Select(el);
					drop.selectByValue("MPEG2TS");
					break outer;
				}
			}
    	}
    	
    	//verification of enabling of field
    	flag =0;
//    	ep = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA");
//    	criwb = ep.getElementObj();
    	criwb = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Create New Criteria");
    	flag=0;
    	System.out.println(criwb);
    	for(WebElement elem : ElementParser.accessParser().getListOfElements("input", criwb)){
    			if(elem.getAttribute("name")!= null && elem.getAttribute("name").equals("m3u8bitrate")){
    				if(elem.getAttribute("aria-disabled").equals("false"))
    				{	flag++;
    					break;
    				
    				}
    			}
    	}
    	
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VERIFICATION OF FIELD BEING ENABLED." ,1,"EQ",flag, 1);
    	
    	
    	
    	
    	
	}
	/*******************
	 * Clean the State *
	 *******************/

	
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0967.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0967");

	}

}



