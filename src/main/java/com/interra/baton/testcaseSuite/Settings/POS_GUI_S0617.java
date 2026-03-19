package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0617 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that in  Email Templates a new Field �Show icon images� has been added with a checkbox enabled by default.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0617 , POS_GUI_S0618");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0617(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0617...",
				1);

		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		
		Alerts.accessAlerts().addEmailAlertTemplate("POS_GUI_S0617");
		
		//To go to the newly created template.
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement elem : List1) {
			System.out.println(elem.getText());
			if (elem.getText().equals("POS_GUI_S0617")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}

		Browser.getBrowserInstance().delay(5);
		ElementParser buttonparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement Button = buttonparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		//To get show icons info.
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		String text = null;
		outer : for(WebElement elm : ElementParser.accessParser().getListOfElements("span", form)){
			if(elm.getText().contains("Show icons")){
				for(WebElement elem : ElementParser.accessParser().getListOfElements("input", ElementParser.accessParser().getListOfFollowingSiblingElements(elm).get(0))){
					if(null != elem.getAttribute("aria-checked")){
						text = elem.getAttribute("aria-checked");
						break outer;
					}
				}
			}
		}		
	
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Show icon images successfully found to be enabled in e-mail alert template ... ", 1,
				"EQ", (text.equals("true")) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0617.", 1);
		List<String> array = new ArrayList<String>();
		array.add("POS_GUI_S0617");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
	}
}