package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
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

public class TP_N_0048 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can enter words using delimiters when user created a new word list.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_N_0048");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_N_0048(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_N_0048", 1);

		
		String filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"+File.separator + "WordList" + File.separator + "wordlist.txt";
		//TP_N_0048		
		Testplan.accessTestplan().addWordList("TP_N_0048");
		TLM.accessTLM().addReport("Added word to list ", 1, "EQ", 1, 
				TestplanNew.accessTestplanNew().addWordsToWordList("TP_N_0048", ",", "text", "text,in,new list by:; comma"));
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().verifyWordInWordList("text");
		TestplanNew.accessTestplanNew().verifyWordInWordList("in");
		TestplanNew.accessTestplanNew().verifyWordInWordList("new list by:; comma");
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_N_0048..... ", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("TP_N_0048");
		Testplan.accessTestplan().deleteWordList(array);
	}
}
