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
public class TP_A_0267 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can add as much choice as we  want by using “+”  in the atom presence check."
				+ "Verify that user can remove the choices by clicking on “-” button.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0267, TP_A_0268");
		attributeMap.put("SVN_REVISION","");	
	}
	public TP_A_0267 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		int flag=0;
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0267", 1);
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("QuickTime MP4 Test Plan");
		Testplan.accessTestplan().openTestplan("QuickTime MP4 Test Plan");
		Testplan.accessTestplan().selectTestplanSection("MP4");
		
		WebElement we = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "Atom Presence", "CheckBox", "ON", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "Atom Presence", "CheckBox", "ON", "Forward", 2);

		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "Atom(s)", "DropDown", "nclc", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "Atom(s)", "DropDown", "Present", "Forward", 2);
		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("plusIcon"))
			{
				TLM.accessTLM().addReport("CLICKING ON + ICON ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "OR", "DropDown", "clap", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "OR", "DropDown", "Not Present", "Forward", 2);
		
		
		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("plusIcon"))
			{
				TLM.accessTLM().addReport("CLICKING ON + ICON ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "OR", "DropDown", "fiel", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "OR", "DropDown", "Not Present", "Forward", 2);
		
		
		//4
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("plusIcon"))
			{
				TLM.accessTLM().addReport("CLICKING ON + ICON ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "OR", "DropDown", "pasp", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "OR", "DropDown", "Not Present", "Forward", 2);
		
		
		//5
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("plusIcon"))
			{
				TLM.accessTLM().addReport("CLICKING ON + ICON ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "OR", "DropDown", "chan", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(we, "OR", "DropDown", "Not Present", "Forward", 2);
		
		
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		flag = 0;
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(		elem.getText().equals("chan") ||
					elem.getText().equals("pasp") ||
					elem.getText().equals("fiel") ||
					elem.getText().equals("nclc") ||
					elem.getText().equals("clap") )
			{
				flag++;
			}
			if(flag ==5)
				break;
		}
		
		System.out.println("FLAG" + flag);
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0267 ] : VERIFICATION OF USAGE OF + BUTTON TO ADD VALUES." ,1,"EQ",flag, 5);
		
		
		
		
		
		//deletion of values
		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("minusIcon"))
			{
				TLM.accessTLM().addReport("CLICKING ON + ICON ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("minusIcon"))
			{
				TLM.accessTLM().addReport("CLICKING ON + ICON ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("minusIcon"))
			{
				TLM.accessTLM().addReport("CLICKING ON + ICON ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		
		
		flag = 0;
		we =  ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", we))
		{
			if(		elem.getText().equals("chan") ||
					elem.getText().equals("pasp") ||
					elem.getText().equals("fiel") ||
					elem.getText().equals("nclc") ||
					elem.getText().equals("clap") )
			{
				flag++;
			}
		}
		
		System.out.println("FLAG" + flag);
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0267 ] : VERIFICATION OF USAGE OF - BUTTON TO REMOVE VALUES." ,1,"EQ",flag, 2);
		
		
		
		
	} 
		   
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0267 ..... ",1); 
		Testplan.accessTestplan().RemoveAndImportTestPlan("QuickTime MP4 Test Plan");
     }
}