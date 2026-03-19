package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0050 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that On clicking a group, the tree will expand and show the child tags");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0050");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0050(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_0050", 1);
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		ArrayList<String> l1 = new ArrayList<String>();
		l1.add("2");
		l1.add("1");
		l1.add("6");
		l1.add("8");
		int flag = 0;
		loop: for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleinner.getText().equals("Audio Track") && eleinner.isDisplayed()) {

				TLM.accessTLM().addReport("[ REPORT | Testcase : Tag Audio track found from page  ..", 1);
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(eleinner).perform();
				for (WebElement wbchild : ElementParser.accessParser().getListOfFollowingSiblingElements(eleinner)) {
					for (WebElement elemchild : ElementParser.accessParser().getListOfElements("span", wbchild)) {
						if (l1.toString().contains(elemchild.getText().trim())) {
							flag++;
							TLM.accessTLM().addReport("[ Report |Testcase ]: tag found " + elemchild.getText(), 1, "EQ",
									1, 1);
							l1.remove(elemchild.getText());
						}
						if (l1.size() == 0)
							break loop;
					}
					TLM.accessTLM().addReport("[ Report | ALB ]: Subtag not found" + l1.toString(), 1, "EQ", l1.size(),
							0);
				}

			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: All subtags found", 1, "EQ", flag, 4);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0050", 1);
	}
}