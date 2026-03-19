package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_A_0265 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton would show error message if user select Atom=clapLog=enableCheck=enableRestriction=PresenceAtom=clapLog=enableCheck=enableRestriction= Not Presence");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0265");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_A_0265 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		int flag=0;
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0265", 1);
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("QuickTime MP4 Test Plan");
		Testplan.accessTestplan().openTestplan("QuickTime MP4 Test Plan");
		Testplan.accessTestplan().selectTestplanSection("MP4");
		
		WebElement we = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "Atom Presence", "CheckBox", "ON", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "Atom Presence", "CheckBox", "ON", "Forward", 2);
		
		
		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "Atom(s)", "DropDown", "clap", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "Atom(s)", "DropDown", "Present", "Forward", 2);
		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("plusIcon"))
			{
				TLM.accessTLM().addReport("CLICKING ON + ICON ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
			}
		}
		
		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "OR", "DropDown", "clap", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "OR", "DropDown", "Not Present", "Forward", 2);
		
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		we =  SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		flag=0;
		if(we.getText().contains("Error: Conflict in values for Atom"))
			flag =1;
		
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0265 ] : VERIFICATION OF ERROR ON ATOM PRESENCE CONFLICT." ,1,"EQ",flag, 1);
		
	} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0265 ..... ",1); 
	
     }
}