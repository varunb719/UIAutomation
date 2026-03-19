package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0066 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	TreeMap<String, String> usermap;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that  an admin user will be able to select multiple test plans and remove  the  tags from all of them.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0066");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0066(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0066", 1);

		Testplan.accessTestplan().gotoTestplanPage();
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Audio Test Plan", "CheckBox", "ON", "Backward");

		// Add tags
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Format@4K", "Add");
		taglist.put("Audio Track@2", "Add");
		Testplan.accessTestplan().editTags(taglist);
		// Remove tags
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Audio Test Plan", "CheckBox", "ON", "Backward");
		// Remove tags
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		taglist.put("Format@4K", "Remove");
		taglist.put("Audio Track@2", "Remove");
		Testplan.accessTestplan().editTags(taglist);
		String confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage();
			System.out.println(confirm);
			TLM.accessTLM().addReport("Report|Testcase]: Tags removed successfully", 1, "EQ",
					confirm.contains("Tags removed Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[ Report| Testcase ] : Tags removed Successfully" + e.getMessage(), 1, "EQ", 0,
					1);
		}
		int tooltip = Testplan.accessTestplan().TagExist("MP4 Test Plan");
		TLM.accessTLM().addReport("Report|Testcase]: Tags removed ", 1, "EQ",
			0, tooltip);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0066", 1);
	}
}
