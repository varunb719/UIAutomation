package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_N_0009 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to create reference list "
				+ " Usere is able to add words existing in default list"
				+ "USer is able to add words not existing in the default lists."
				+ "User is able to delete the created word reference list");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_N_0009, TP_N_0010, TP_N_0011, TP_N_0016");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_N_0009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_N_0009",1); 
		//NAVIGATES THROUGH ALL WORD LISTS PRESENT ON THE PAGE
		int flag =0;
		Testplan.accessTestplan().addWordList("Abusive Text");
		
		//verify the presence on screen
		WebElement webmaster = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("a", webmaster)){
			if(e.getText()!= null && e.getText().equals("Abusive Text"))
			{	flag =1;
				break;
			}
		}
		if(flag == 1)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word list verified on screen.", 1, "EQ", 1, 1);
		else 
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word list couldnt be verified.", 1, "EQ", 0, 1);
	
		//TP_N_0010
		Testplan.accessTestplan().addWordsToWordList("Abusive Text", "astext", "wop");
		//verify added word
		
		WebElement master = ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj();
		for(WebElement we : ElementParser.accessParser().getListOfElements("div", master)){
			if(we.getText()!= null && we.getText().equals("wop")){
				flag =1;
				break;
			}
		}
		
		if(flag == 1)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word WOP verified in list.", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word WOP couldnt be verified.", 1, "EQ", 0, 1);
		
		//TP_N_0011
		
		Testplan.accessTestplan().addWordsToWordList("Abusive Text", "astext", "Hhhh");
		//verify added word
		
		master = ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj();
		for(WebElement we : ElementParser.accessParser().getListOfElements("div", master)){
			if(we.getText()!= null && we.getText().equals("Hhhh")){
				flag =1;
				break;
			}
		}
		
		if(flag == 1)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word Hhhh verified in list.", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word Hhhh couldnt be verified.", 1, "EQ", 0, 1);
		
		//TP_N_0016
		
		flag =0;
		ArrayList<String> array = new ArrayList<String>();
		array.add("Abusive Text");
		Testplan.accessTestplan().deleteWordList(array);
		
		//verify the presence on screen
		webmaster = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("a", webmaster)){
			if(e.getText()!= null && e.getText().equals("Abusive Text"))
			{	flag =1;
				break;
			}
		}
		if(flag == 0)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Deletion of Abusive Text word list verified on screen.", 1, "EQ", 1, 1);
		else 
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verificatio of deletion of Abusive Text word list failed.", 1, "EQ", 0, 1);
	
		
		
		
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_N_0009 ] : Execution initiated for TP_N_0009, TP_N_0010, TP_N_0011, TP_N_0016 ..... ",1); 
     }
}