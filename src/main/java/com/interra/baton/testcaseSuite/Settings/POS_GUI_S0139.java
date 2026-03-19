package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.library.appSpecificLib.Accounts;

import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0139 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on fresh installation, Autocomplete feature remains Off");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0139");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0139(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0139 ...", 1);
		
		Accounts.accessAccounts().gotoAccountsPage();
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/AccountPolicy");
		
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();

		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		Browser.getBrowserInstance().delay(5);
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		int flag = 0;
		outer: for(WebElement elm : ElementParser.accessParser().getListOfElements("tr", wb)){
			if(elm.getText().contains("Enable Account Policy")){
				for(WebElement elem : ElementParser.accessParser().getListOfElements("input", elm)){
					System.out.println("The value of the name and arie checked is  "+elem.getAttribute("name")+"    "+elem.getAttribute("aria-checked"));
					if(null!= elem.getAttribute("aria-checked") && elem.getAttribute("aria-checked").equals("false")){
						flag = 1;
						break outer;
					}
				}
			}
		}
		
		System.out.println("VALUE OF FLAG IS :::::: " + flag);	

		this.objBrowser.objTLM.addReport("[ Testcase | POS_GUI_S0139 ] : Enable Account Policy successfully found to be disabled by default... ",
				1, "EQ", flag, 1);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0139 ..... ", 1);
		
	}
}