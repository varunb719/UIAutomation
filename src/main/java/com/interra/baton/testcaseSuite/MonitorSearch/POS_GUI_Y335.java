package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_Y335 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the Change Priority button will not appear on The Search page when user log in with the viewer role.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y335");
		attributeMap.put("SVN_REVISION","69845");	
		attributeMap.put("Edition", "NotStandard");
	}
	
	public POS_GUI_Y335 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y335.",1);
		TreeMap<String,String> usermap;
        usermap = new TreeMap<String, String>();
		usermap.put("Name *", "new_user");
		usermap.put("Login ID *", "new_user");
		usermap.put("Password *", "new_user");
		usermap.put("Confirm Password *", "new_user");
		Accounts.accessAccounts().registerUser(usermap, 1);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("new_user", "new_user", 1);
		Browser.getBrowserInstance().delay(10);
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM")
						.getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | Testcase ] : Clicking done on the "
										+ elem.getText().trim() + " .. ",
								1,
								"EQ",
								WebUtility.accessWebUtility()
										.clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		
		//To hide the Search Page left side 
		ElementParser elementparser4 = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb4 = elementparser4.getElementObj();
		List<WebElement> l= new ArrayList<WebElement>();
		l=ElementParser.accessParser().getListOfElements("ALL", wb4);
		for(WebElement e:l){
			
			if(null!=e.getAttribute("title") && e.getAttribute("title").equals("Hide Saved Searches")){
				e.click();
				break;
			}
		}
		
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> web= new ArrayList<WebElement>();
		web=ElementParser.accessParser().getListOfElements("a",wb);
		for(WebElement e:web){
			if(null!=e.getAttribute("class") && e.getAttribute("class").equals("testplanBtnEnabled")){
				TLM.accessTLM().addReport(
						" [ REPORT | searchTasks ] : Clicking done on the Search "
								+ e.getText()
										.trim() + " .. ",
						1,
						"EQ",
						WebUtility.accessWebUtility().clickElement(
								e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		int flag=0;
		elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		 wb = elementparser.getElementObj();
		 web= new ArrayList<WebElement>();
		web=ElementParser.accessParser().getListOfElements("span",wb);
		for(WebElement e:web){
			if(null!=e.getAttribute("class") && e.getAttribute("class").equals("comboBtnSpan") && null!=e.getAttribute("name") && e.getAttribute("name").equals("Priority")
					&& e.getText().trim().equals("Change Priority")){
				flag=1;
				break;
			}
		}
		this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] :Change Priority button should not appear t in the Search page When user log in with viewer role."
				, 1, "EQ", flag, 0);
		
	}
		
		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ REPORT | CleanState ] : Execution initiated for POS_GUI_Y335.",1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		String [] account={"new_user"};
		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
		Browser.getBrowserInstance().delay(10);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(10);
     }
}


