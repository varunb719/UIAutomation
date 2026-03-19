
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_N_0001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that a new section as ProfaneWords tab is added up in the Baton->Planner ->testplan->GlobalSettings>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_N_0001");
		attributeMap.put("SVN_REVISION","<23092016>");	
	}
	public TP_N_0001(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_N_0001 ..... ",1); 
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements( "a",ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Test Plan Settings")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				break;
			}}
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);	
		try{
			for (WebElement element : elemList) {
				try{			
					}catch(Exception e ){}						
					if(element.getText()!=null && element.getText().contains("Word Lists")){
						TLM.accessTLM().addReport(" [ REPORT | TP_N_0001 ] : ProfaneWords tab is added up in the Baton->Planner ->testplan settings",1,"EQ",1, 1);
						return;
					}
				}}catch(Exception e1 ){}			
			
	TLM.accessTLM().addReport(" [ REPORT | TP_N_0001 ] : ProfaneWords tab is added up in the Baton->Planner ->testplan settings ",1,"EQ", 0, 1);					
	}
	
		
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_N_0001 ] : Execution initiated for TP_N_0001 ..... ",1); 
     }
}