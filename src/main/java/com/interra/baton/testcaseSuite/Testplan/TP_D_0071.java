package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.LinkedHashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0071 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that Relevant status message will be shown depending on the action performed (Adding tags, Removing tags, Adding & Removing tag, No Changes).>"); 
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0071");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0071(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0071", 1);
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0071");

		// Select testplan and add/remove tags
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0071", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Format", "Add");
		taglist.put("Frame Rate", "Add");
		Testplan.accessTestplan().editTags(taglist);
		String confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied", 1, "EQ",
					confirm.contains("Tags applied Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied" + e.getMessage(), 1, "EQ", 0, 1);
		}

		// Remove the tags and validate the message
		taglist.clear();
		taglist.put("Format", "Remove");
		taglist.put("Frame Rate", "Remove");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0071", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Testplan.accessTestplan().editTags(taglist);
		confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("[Report|Testcase]:Tags removed", 1, "EQ",
					confirm.contains("Tags removed Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags removed" + e.getMessage(), 1, "EQ", 0, 1);
		}

		// Make no changes
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0071", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		taglist.clear();
		Testplan.accessTestplan().editTags(taglist);
		confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			System.out.println(confirm);
			TLM.accessTLM().addReport("[Report|Testcase]:Tags unchanged", 1, "EQ",confirm.contains("No Tag Changes Applied") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags unchanged" + e.getMessage(), 1, "EQ", 0, 1);
		}   
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0071", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0071");
	}
}