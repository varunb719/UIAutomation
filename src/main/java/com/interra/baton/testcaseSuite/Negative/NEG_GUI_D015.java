package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class NEG_GUI_D015 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify the message produces on clicking Save changes without editing any field.>");
		attributeMap.put("JIRA_ID", "BTN-27701");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_D015");
		attributeMap.put("SVN_REVISION", "<71847>");
	}

	public NEG_GUI_D015(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for NEG_GUI_D015..... ", 1);
		
		Testplan.accessTestplan().openTestplan("Global Test Plan");

		Browser.getBrowserInstance().delay(5);
		
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL");
		WebElement elem = elementparser.getElementObj();
		for(WebElement e : ElementParser.accessParser().getListOfElements("input", elem))
		{
			if(null!= e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").equals("saveChangesButton")){
				e.click();
				break;
			}
			
		}
	String s1 = SuiteUtility.accessSuiteUtility().getToasterMessage();
	System.out.println(s1);
	if (s1.equals("No Changes")) {
		
		this.objBrowser.objTLM
		.addReport(
		" [ REPORT | Negative ] : Baton application should produce message on saving Test Plan without any change ..............."
				+ " .. ", 1, "EQ", 1, 1);
		return;
	
	}
}
/*******************
 * Clean the State *
 *******************/

  public final void cleanState(){
	this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for NEG_GUI_D015 ..... ",1); 
 }
}