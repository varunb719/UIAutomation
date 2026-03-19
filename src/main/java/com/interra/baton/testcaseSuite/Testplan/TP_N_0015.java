package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_N_0015 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to delete default reference list");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_N_0015");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_N_0015(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_N_0015",1); 
		
		int flag =0;
		ArrayList<String> array = new ArrayList<String>();
		array.add("Most used");
		Testplan.accessTestplan().deleteWordList(array);
		
		//verify the presence on screen
		WebElement webmaster = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("a", webmaster)){
			if(e.getText()!= null && e.getText().equals("Most used"))
			{	flag =1;
				break;
			}
		}
		if(flag == 0)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Deletion of default word list Most used verified on screen.", 1, "EQ", 1, 1);
		else 
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Deletion of default word list Most used couldnt be verified.", 1, "EQ", 0, 1);
	
	
		
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_N_0015 ] : Execution initiated for TP_N_0015 ..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("Most used");
		Testplan.accessTestplan().RestoreWordList(array);
		
     }
}