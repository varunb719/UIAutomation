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
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0055 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	TreeMap<String, String> usermap;
	private XmlRpcClient AdminBaton;


	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that for filtering Test Plans, the groups will be displayed in the UI, and on hovering on a group, its child tags can be selected");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0055");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0055(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0055", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0055");
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0055", "CheckBox", "ON", "Backward");
		
          // Apply tag 2 under audio track to the MP4 testplan
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Audio Track@2", "Add");
		Testplan.accessTestplan().editTags(taglist);
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		
		// Validate 
		HashMap<String, ArrayList<String>> tags = new HashMap<>();
		ArrayList<String> subtag = new ArrayList<String>();
		tags.put("Audio Track", subtag);
		subtag.add("2");
		Testplan.accessTestplan().selectTagsfromTagsBar(tags, 0);
		Browser.getBrowserInstance().delay(2);
		
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		int flag = 0;
		ArrayList<String> tagname = new ArrayList<String>();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
			if (eleminner.getText().equals("") == false)
			tagname.add(eleminner.getText());
			if (eleminner.getText().equals("TP_D_0055")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Selected testplans are listed", 1, "EQ", flag, 1);
		TLM.accessTLM().addReport("Report|Testcase]: Testplans with tag are only listed", 1, "EQ", tagname.size(), 1);
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0055", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0055");
	}
}
