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
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0519 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that REDCODE is present as a Filter Criteria, while adding a new 'Criteria' to the all format test plan"
				+"Verify that MPEG-4 SstP is present as a Filter Criteria, while adding a new 'Criteria' to all format test plan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0519, TP_A_0522");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0519(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0519", 1);
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		Testplan.accessTestplan().selectTestplanSection("Container Description");

		
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "Criteria1");

		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().createNewCriteria("Container Description", data);
    	
    	
    	
    	Select drop = null;
    	int flag =0;
//    	ElementParser ep = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA");
    	WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//    	WebElement criwb = ep.getElementObj();
    	outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)){
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").equals("containerCell")){
				for(WebElement el : ElementParser.accessParser().getListOfElements("option", elem))
				{	
					if(el.getText().equals("REDCODE"))
					{	flag ++;
						break outer;
						
					}
				}
			}
    	}
    	
    	//verification of enabling of field


    	
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VERIFICATION OF REDCODE FOR CONTAINER DESC.  - ALL FORMAT TEST PLAN" ,1,"EQ",flag, 1);
    	flag =0;
    	
    	SuiteUtility.accessSuiteUtility().closeBatonPopup();
    	Testplan.accessTestplan().selectTestplanSection("Video Quality");

		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().createNewCriteria("Video Quality", data);

		flag =0;
//    	ep = ElementParser.accessParser().processElementAsForm("TESTPLAN_CRITERIA");
//    	criwb = ep.getElementObj();
    	popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
    	outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)){
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").equals("formatCell")){
				for(WebElement el : ElementParser.accessParser().getListOfElements("option", elem))
				{	
					if(el.getText().contains("REDCODE") || el.getText().contains("MPEG-4 SStP"))
					{	flag ++;
					}
					if(flag ==2)
						break;
				}
			}
    	}
    	
    	
    	System.out.println("flag " + flag);
    	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : VERIFICATION OF REDCODE AND MPEG-3 SStP FOR VIDEO QUALITY - ALL FORMAT TEST PLAN." ,1,"EQ",flag, 2);   	
    	
    	
	}
	/*******************
	 * Clean the State *
	 *******************/

	
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0519.",1);

	}

}



