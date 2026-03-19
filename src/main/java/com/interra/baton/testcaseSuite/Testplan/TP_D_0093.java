package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0093 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that USER Log-in is able to use Filtering Criteria and ordering of tags ");
		attributeMap.put("JIRA_ID", " BTN-28629 + BTN-28461");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0093");
		attributeMap.put("SVN_REVISION", "79867");
		attributeMap.put("Edition", "NotStandard");
	}

	public TP_D_0093(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_0093", 1);
		// Login as an user
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user", 1);
		Browser.getBrowserInstance().delay(4);
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title").contains("Set Tag Preferences")) {

				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (eleminner.getText().equals("Tag Preferences") && eleminner.isDisplayed()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Tag preferences", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
		}

		// Change order of tags to descending
		int flag = 0;
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("i", Elempop)) {
			if (eleminner.getAttribute("class") != null
					&& eleminner.getAttribute("class").contains("fa fa-sort-alpha-desc") && eleminner.isEnabled()) {
                flag++;
                
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: ordering is possible for user ", 1, "EQ",flag, 1);
		flag=0;
		// Check user can change the filter criteria
		String value=null;
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (ele.getAttribute("id") != null && ele.getAttribute("id").equals("on")) {
				TLM.accessTLM().addReport("Report|Testcase]: Found the filter options ", 1);
				JavascriptExecutor exe = (JavascriptExecutor) objBrowser.getDriverInstance();
				try {
					TLM.accessTLM().addReport("Report|Testcase]: Clicked on filter options", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
					flag++;
					value = exe.executeScript("return window.getComputedStyle(arguments[0], ':after').getPropertyValue('content');", ele).toString();
					if (value.equals("none"))
						value = exe.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", ele).toString();

				} catch (Exception ex) {
					value = exe.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", ele).toString();
				}

	}
		}
       TLM.accessTLM().addReport("Report|Testcase]: Value changed to"+value ,1);
		TLM.accessTLM().addReport("Report|Testcase]: Filtering criteria is possible for user ", 1, "EQ",flag, 1);
	
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
	}	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0093", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}
