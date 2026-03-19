package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_N_0040 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can enter any words using comma delimiters under 'as text' option.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_N_0040");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_N_0040(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_N_0040", 1);

		TLM.accessTLM().addReport("Added word to list ", 1, "EQ", 1, 
			TestplanNew.accessTestplanNew().addWordsToWordList("Seven dirty words", ",", "text", "Interra Systems,Noida"));
			
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().verifyWordInWordList("Interra Systems");
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().verifyWordInWordList("Noida");
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_N_0040..... ", 1);
		ArrayList<String> array = null;
		array.add("Seven dirty words");
		Testplan.accessTestplan().deleteWordList(array);
		Testplan.accessTestplan().RestoreWordList(array);
	}
}
