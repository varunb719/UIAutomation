package com.interra.baton.testcaseSuite.Home;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O070 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the info No. Of checker servers and no of cores is correctly shown");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O070");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_O070(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O070", 1);

		Map<String, String> map = Home.accessHome().getBatonInfo();

		WebUtility.accessWebUtility().refreshBrowser();

		Checkers.accessCheckers().gotoCheckerServerPage();

		List<String> list = new ArrayList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elm.getAttribute("class").contains("field-name")) {
				list.add(elm.getText());
			}
		}

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Information  of Total No. of Checker Servers successfully found to be correct  ......", 1, "EQ",
				(Integer.parseInt(map.get("Total No. of Checker Servers").replace(":", "").trim()) == list.size()) ? 1 : 0, 1);

		String ip = null;
		int cores = 0;
		
		for (String str : list) {
			ip = str.replace("(", ":");
			ip = ip.split(":")[1];
			ip = ip.split("@")[0];
			HashMap<String, String> detail = Checkers.accessCheckers().getCheckerDetails(ip);
			cores = cores + Integer.parseInt(detail.get("Total Cores"));
		}
		
		
		String st = map.get("Total No. of cores").replace(":", "").trim();

		int val = Integer.parseInt(st);

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Information  of Total No. of Cores successfully found to be correct......", 1,
				"EQ", (val == cores) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O070", 1);
	}
}