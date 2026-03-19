package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_N_0027 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that admin / planner can edit word lists and words in them"
				+ "verify user and viewer cannot do so. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_N_0027, TP_N_0028, TP_N_0032");
		attributeMap.put("SVN_REVISION","230016");	
		attributeMap.put("Edition", "NotStandard");
		
	}
	public TP_N_0027(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_N_0027, TP_N_0028, TP_N_0032",1);	
		int flag =0;
		
		
		//verification for word list and word addition / deletion options with PLANNER ID
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		
		//add and verify addition of the new word list
		Testplan.accessTestplan().addWordList("newwordlist");
		WebElement webmaster = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("a", webmaster)){
			if(e.getText()!= null && e.getText().contains("newwordlist"))
			{	flag =1;
				break;
			}
		}
		if(flag == 1)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word list verified on screen.", 1, "EQ", 1, 1);
		else 
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word list couldnt be verified.", 1, "EQ", 0, 1);
	
		
		
		flag = 0;
		//ADD AND VERIFY WORD IN THE CREATED WORDLIST
		Testplan.accessTestplan().addWordsToWordList("newwordlist", "astext", "wop");
		WebElement master = ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj();
		for(WebElement we : ElementParser.accessParser().getListOfElements("div", master)){
			if(we.getText()!= null && we.getText().contains("wop")){
				flag =1;
				break;
			}
		}
		if(flag == 1)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word WOP verified in list.", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word WOP couldnt be verified.", 1, "EQ", 0, 1);
		

		//delete and verify deletion in the newly created wordlist
		Testplan.accessTestplan().removeWordFromWordList("newwordlist", "wop");
		flag =0;
		//verification of word being removed
		master = ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj();
		for(WebElement we : ElementParser.accessParser().getListOfElements("div", master)){
			if(we.getText()!= null && we.getText().equals("wop")){
				flag =1;
				break;
			}
		}
		if(flag == 0)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Removal of word verified in list.", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verification of Removal of word failed.", 1, "EQ", 0, 1);
		
		
		flag = 0;
		//delete and verify deletion of new word list
		ArrayList<String> array = new ArrayList<String>();
		array.add("newwordlist");
		Testplan.accessTestplan().deleteWordList(array);
		
		//verify the absence on screen
		webmaster = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		for(WebElement e: ElementParser.accessParser().getListOfElements("a", webmaster)){
			if(e.getText()!= null && e.getText().equals("Abusive Text"))
			{	flag =1;
				break;
			}
		}
		if(flag == 0)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Deletion of word list verified on screen.", 1, "EQ", 1, 1);
		else 
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verification of deletion of word list failed.", 1, "EQ", 0, 1);
	
		
		//CHECKING USER RIGHTS
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user", 1);
		
		String menuitem = "Planner/TestPlanSettings/WordLists";
		// *************************************************************
		flag = 0;
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Browser.getBrowserInstance().delay(5);
		
		flag=0;
			for (WebElement elem : ElementParser.accessParser().getListOfElements( "a",ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Test Plan Settings")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
				WebElement wb = elementparser.getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
						TLM.accessTLM().addReport(" [ REPORT | BatonSystemSettings ] : Clicking done on the "+ element.getAttribute("menuitem").trim() + " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						flag = 1 ;
						break;
						}
					}
				if(flag == 1 )
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Element Word List present on screen for ID USER.", 1, "EQ", 0, 1);
				else
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Element Word List absent on screen for ID USER.", 1, "EQ", 1, 1);
				
				break;
				}
			}
			
			
			//CHECKING VIEWER RIGHTS
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin("viewer", "viewer", 1);
			
			menuitem = "Planner/TestPlanSettings/WordLists";
			// *************************************************************
			flag = 0;
			SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
			Browser.getBrowserInstance().delay(5);
			
			flag=0;
				for (WebElement elem : ElementParser.accessParser().getListOfElements( "a",ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
				if (elem.getText().trim().equals("Test Plan Settings")) {
					WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
					ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
					WebElement wb = elementparser.getElementObj();
					List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
					for (WebElement element : elemList) {
						if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
							TLM.accessTLM().addReport(" [ REPORT | BatonSystemSettings ] : Clicking done on the "+ element.getAttribute("menuitem").trim() + " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
							flag = 1 ;
							break;
							}
						}
					if(flag == 1 )
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Element Word List present on screen for ID VIEWER.", 1, "EQ", 0, 1);
					else
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Element Word List absent on screen for ID VIEWER.", 1, "EQ", 1, 1);
					
					break;
					}
				}
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_N_0027 ] : Execution initiated for TP_N_0027, TP_N_0028, TP_N_0032 ",1); 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	  }
	  
}
