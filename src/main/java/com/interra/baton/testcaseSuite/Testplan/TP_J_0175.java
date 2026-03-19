package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_J_0175 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Validate a new field Fatal is shown under setting severity for conformance check.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0175");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_J_0175(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0175",1);
	
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/ConformanceChecks");
		
		int flag =0;
		ElementParser epo = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE");
		for(WebElement we : ElementParser.accessParser().getListOfElements("a", epo.getElementObj()))
		{
			
			if(we.getText()!= null &&  we.getText().equals("AAC Audio"))
			{		
				WebUtility.accessWebUtility().clickElement(we);
				break;
			}				
		}
		
		
		epo = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", epo.getElementObj()))
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", epo.getElementObj()))
		{
			if(elem.getText()!= null && elem.getText().equals("Edit Severity"))
			{
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}

		epo = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", epo.getElementObj()))
		{
			if((elem.getAttribute("data-dojo-attach-point")!= null ) && ( elem.getAttribute("data-dojo-attach-point").equals("containerNode,textDirNode")))
			{	WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
					
		}
		String temp = "";
		epo = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_DROPDOWN");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", epo.getElementObj()))
		{
			if((elem.getAttribute("role")!= null )  && ( elem.getAttribute("role").equals("option")))
			{	
				if(elem.getText()!= null &&( elem.getText().equals("Fatal")  || elem.getText().equals("Warning") || elem.getText().equals("Serious") ))
				{	temp = temp + elem.getText() + ", ";
					flag ++;
				}
			}
			if (flag == 3)
				break;
		}
		
		if(flag == 3)
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The values verified in the dropdown for severity. Values found: " + temp, 1, "EQ", 1, 1);
		}else
		{
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : The values couldnt be verified in the dropdown for severity. Values found: " + temp, 1, "EQ", 0, 1);
		}
		
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_J_0175 ] : Clean state execution initiated for TP_J_0175. Nothing to do. ",1); 
	
		
	  }
}