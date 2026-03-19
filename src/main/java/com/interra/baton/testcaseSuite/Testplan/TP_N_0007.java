package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_N_0007 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to edit existing reference list by adding/deleting words.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_N_0007, TP_N_0008");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_N_0007(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_N_0007",1); 
		//NAVIGATES THROUGH ALL WORD LISTS PRESENT ON THE PAGE
		int flag =0;
		Testplan.accessTestplan().addWordsToWordList("Seven dirty words","astext","flux");
		
		//click on done
		
		//verification of word being added
		WebElement master = ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj();
		for(WebElement we : ElementParser.accessParser().getListOfElements("div", master)){
			System.out.println(we.getText());
			if(we.getText()!= null && we.getText().contains("flux")){
				flag =1;
				break;
			}
		}
		
		if(flag == 1)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word verified in list.", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word couldnt be verified.", 1, "EQ", 0, 1);
		
		
		//REMOVAL OF WORD
		Testplan.accessTestplan().removeWordFromWordList("Seven dirty words", "flux");
		
		flag =0;
		//verification of word being removed
		master = ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj();
		for(WebElement we : ElementParser.accessParser().getListOfElements("div", master)){
			if(we.getText()!= null && we.getText().equals("flux")){
				flag =1;
				break;
			}
		}
		
		if(flag == 0)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Removal of word verified in list.", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Removal of word couldnt be verified.", 1, "EQ", 0, 1);
		

		/*
		WebElement webmaster = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("a", webmaster)){
			if(e.getText()!= null && e.getText().equals("Seven dirty words"))
				WebUtility.accessWebUtility().clickElement(e);
		}
		
		
		//click edit
		webmaster = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("div", webmaster)){
			if(e.getAttribute("data-dojo-attach-point")!= null && e.getAttribute("data-dojo-attach-point").equals("edit"))
				WebUtility.accessWebUtility().clickElement(e);
		}
		
		//click add
		webmaster = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("div", webmaster)){
			if(e.getAttribute("data-dojo-attach-point")!= null && e.getAttribute("data-dojo-attach-point").equals("add"))
				WebUtility.accessWebUtility().clickElement(e);
		}
				
		*/
		
		
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_N_0007 ] : Execution initiated for TP_N_0007 ..... ",1); 
     }
}