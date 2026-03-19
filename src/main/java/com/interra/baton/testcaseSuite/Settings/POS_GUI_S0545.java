package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0545 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that there is an option to set priority for reattempted tasks in task manager settings.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0545");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0545 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0545 ...",1);
		
		//To go to the baton system settings.
		Others.accessOthers().gotoOthers();
		
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		
		//To check for the new setting.
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		int flag = 0;
		for(WebElement elm  : ElementParser.accessParser().getListOfElements("th", form)){
			if(elm.getText().toLowerCase().equals("always re-attempt aborted tasks")){
				flag = 1;
				break;
			}
		}
			
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Option to re- attempt aborted tasks found successfully ... ",1, "EQ", flag ,1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0545.", 1);

	}
}