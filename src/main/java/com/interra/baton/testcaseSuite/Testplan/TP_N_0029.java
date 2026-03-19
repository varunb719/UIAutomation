package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_N_0029 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Wordlists are displayed correctly in Testplan->Data->Closed Caption-> Word Matcher check."
				+ " Usere is able to create unicode word list");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_N_0029, TP_N_0033");
		attributeMap.put("SVN_REVISION","230016");	
	}
	public TP_N_0029(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_N_0029",1); 
		
		int flag =0;
		Navigator.navigateTo("PLANNER");
		Testplan.accessTestplan().addWordList("뮻호뮻호뮻호뮻호");
		
		Testplan.accessTestplan().addWordsToWordList("뮻호뮻호뮻호뮻호", "astext", "zzzz wwwwhiz oooop");
		
		Testplan.accessTestplan().publishWordList();

		//String msg = SuiteUtility.accessSuiteUtility().getToasterMessage();
		int msg = SuiteUtility.accessSuiteUtility().verifyToastContent("Word list(s) published to checkers");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Message for wordlists being published verified on screen.", 1, "EQ", msg, 1);
		
		//verify that word list is published to checkers ... verification for 
//			if(msg!=null && msg.equals("Word list(s) published to checkers"))
//			{	
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Message for wordlists being published verified on screen.", 1, "EQ", 1, 1);
//			}else
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Message for wordlists being published couldnt be verified on screen. Msg: " + msg, 1, "EQ", 0, 1);
		
			
		// UNICODE CHECK - ERROR MSG VERIFICATION FOR DUPLICATES "TP_N_0034", "TP_N_0025"
		
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Closed Caption");
		
	
		WebElement we = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		for(WebElement ele : ElementParser.accessParser().getListOfElements("td", we))
		{	if((ele.getText()!=null) && (ele.getText().equals("Word Matcher")))
				WebUtility.accessWebUtility().clickElement(ele);
		}
			//Word Matcher
		
		//TESTPLAN_RESTRICTION_TAB
		we = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement ele : ElementParser.accessParser().getListOfElements("span", we))
		{	if((ele.getText()!=null) && (ele.getText().equals("Related Settings")))
				WebUtility.accessWebUtility().clickElement(ele);
		}
		
		//verify presence of the value in dropdown
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	WebElement tablist = tabparser.getElementObj();
    	outer : for(WebElement tab : ElementParser.accessParser().getListOfElements("td",tablist )){
    		if(tab.getAttribute("componentname")!=null && tab.getAttribute("componentname").equals("ProfaneWordsDictionary")){
    			for(WebElement desc : ElementParser.accessParser().getListOfDescendantElements(tab)){
//    				System.out.println(desc.getTagName());
//    				System.out.println(desc.getAttribute("role"));
//    				System.out.println("The data dojo aj=ttach point is  "+desc.getAttribute("data-dojo-attach-point"));
    				if(desc.getAttribute("role")!=null && desc.getAttribute("role").equals("button presentation")){
    					desc.click();
    					//desc.click();
    					break outer;
    				}
    			}
    		}
    	}
		
		
		//verification in dropdown
		tabparser = ElementParser.accessParser().processElementAsForm("COMBOBOX_POPUP_RELATED_SETTINGS");
	    tablist = tabparser.getElementObj();
	     for(WebElement desc : ElementParser.accessParser().getListOfElements("div", tablist)){
	    	 System.out.println(desc.getText());
			if(desc.getText()!= null && desc.getText().contains("뮻호뮻호뮻호뮻호")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Error message for duplicate word verified on screen.", 1, "EQ", 1, 1);
				break;
			}else
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Error message for duplicate word couldnt be verified on screen.", 1, "EQ", 0, 1);
		}
		
	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | TP_N_0029 ] : Execution initiated for TP_N_0029, TP_N_0033 ..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("뮻호뮻호뮻호뮻호");
		Testplan.accessTestplan().deleteWordList(array);
     }
}