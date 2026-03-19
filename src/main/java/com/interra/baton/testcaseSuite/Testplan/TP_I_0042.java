package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_I_0042 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user should get no error if upto 5 plans are imported");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0042");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_I_0042(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_I_0042", 1);

		String path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump" + File.separator	+ "TestPlan";

		ArrayList<String> pathlist = new ArrayList<String>();
		pathlist.add(path + File.separator + "flashy.xml");
		pathlist.add(path + File.separator + "Cinavia Watermark log.xml");
		Testplan.accessTestplan().importMultiTestplan(pathlist);
		Browser.getBrowserInstance().delay(2);
		int flag = 0;
		String[] name = { "flashy", "Cinavia Watermark log" };

		WebElement elem = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("tr", elem)) {
			if (elem1.getText().contains(name[flag])) {
				TLM.accessTLM().addReport("[Report|Testcase]:Testcase found: " + name[flag], 1);
				flag++;

			}
			if (flag == pathlist.size()) {
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcse]: All testplans imported", 1,"EQ",flag,2);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0042, ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Cinavia Watermark log");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("flashy");
	}
}
