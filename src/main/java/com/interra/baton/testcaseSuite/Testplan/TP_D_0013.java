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
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0013 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	TreeMap<String, String> usermap;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can tag two or more testplan in one tag.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0012,TP_D_0013,TP_D_0049");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0013(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0013", 1);

		Testplan.accessTestplan().gotoTestplanPage();
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Audio Test Plan", "CheckBox", "ON", "Backward");

		// Add tags
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Audio Track@2", "Add");
		Testplan.accessTestplan().editTags(taglist);
		
		// Validate tagicon appears with correct tag : TP_D_0049
		String tooltip = Testplan.accessTestplan().hoveroverTag("MP4 Test Plan");
		int flag = 0;
		if (tooltip.equals("2"))
			flag = 1;
		TLM.accessTLM().addReport("Report|Testcase]: Correct tag applied on testplan", 1, "EQ", flag, 1);
		// Hover over tag on tag managemnet bar
		HashMap<String, ArrayList<String>> tags = new HashMap<>();
		ArrayList<String> subtag = new ArrayList<String>();
		subtag.add("2");
		tags.put("Audio Track", subtag);
		Testplan.accessTestplan().selectTagsfromTagsBar(tags, 0);

		// Validate only 2 testplans are listed
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		flag = 0;
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
			if (eleminner.getText().equals("MP4 Test Plan") || eleminner.getText().trim().equals("Audio Test Plan")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
				if (flag == 2)
					break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Both testplans are listed", 1, "EQ", flag, 2);
		taglist.clear();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Testplan.accessTestplan().gotoTestplanPage();
		
		

		/** TP_D_0012 **////
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Audio Test Plan", "CheckBox", "ON", "Backward");
		// Remove tags
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		taglist.put("Audio Track@2", "Remove");
		Testplan.accessTestplan().editTags(taglist);
		String confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage();
			TLM.accessTLM().addReport("Report|Testcase]: Tags removed successfully", 1, "EQ",
					confirm.contains("Tags removed Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[ Report| Testcase ] : Tags removed Successfully" + e.getMessage(), 1, "EQ", 0,
					1);
		}
		int icon = Testplan.accessTestplan().TagExist("Audio Test Plan");
		TLM.accessTLM().addReport("Report|Testcase]: Tags removed ", 1, "EQ", icon,	0);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0013", 1);
	}
}
