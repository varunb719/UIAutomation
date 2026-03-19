package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0032 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify the user options for  �Task Monitor settings� in preferences");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0032");
		attributeMap.put("SVN_REVISION", "67051");
	}

	public POS_GUI_S0032(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0032 ..... ", 1);

		Browser.getBrowserInstance().delay(5);
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Auto Refresh on Task Monitor Pages", new String[] {"ON" , "CheckBox"});
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		String hex = null;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)){
			if(elem.getAttribute("class").equals("sliderbutton round"))
			{
				String color = 	elem.getCssValue("background-color");
				String[] numbers = null;
				if(Browser.getBrowserInstance().getBrowserName().equals("firefox"))
					numbers = color.replace("rgb(", "").replace(")", "").split(",");
				else
					numbers = color.replace("rgba(", "").replace(")", "").split(",");
				int r = Integer.parseInt(numbers[0].trim());
				int g = Integer.parseInt(numbers[1].trim());
				int b = Integer.parseInt(numbers[2].trim());
				hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);
			}
		}
				
		TLM.accessTLM().addReport(" [ Report | TestCase ] : Auto refresh on task monitor pages successfully found to be enabled", 1, "EQ" , hex.contains("#534b78") || hex.contains("#575971") ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0532 ..... ",
				1);

		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Auto Refresh on Task Monitor Pages", new String[] {"OFF" , "CheckBox"});
		Home.accessHome().editUserPreferancesSettings(innerMap2);
	}
}
