package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.DRM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I333 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String> User1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that other than Admin user should not be import and delete the csv file in DRM option");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I333");
		attributeMap.put("SVN_REVISION", "82770");
	}

	public POS_GUI_I333(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I333.", 1);
		/**Log out and Log in. **/
		try{
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin("planner","planner", 1);
			}catch(Exception e){
				System.out.println(e.toString());
			}
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Display Language", new String[] { TRM.Language, "DropDownMenuForm"});
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		Browser.getBrowserInstance().delay(3);
		/** Goto DRM Page.**/
		DRM.accessDRM().goto_DRM_Page();
		/** Validation : Check Button. **/
		Browser.getBrowserInstance().delay(3);
		int flag = 1;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",wb)){
			if(elem.getText().equals("Upload CSV File") && elem.getText().equals("Delete") ){
				flag = 0;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : other than Admin user should not be import and delete the csv file in DRM option.",1,"EQ",flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I333.", 1);/**Log out and Log in. **/
		try{
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin("admin","admin", 1);
			}catch(Exception e){
				System.out.println(e.toString());
			}
		}
}