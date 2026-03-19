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

public class TP_N_0044 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can enter any words using comma delimiters under 'using file' option."
				+ "Verify that user can enter any words using Semi colon delimiters under 'using file' option."
				+ "Verify that user can enter any words using Colon delimiters under 'using file' option."
				+ "Verify that user can enter any words using Whitespace delimiters under 'using file' option.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_N_0044, TP_N_0045, TP_N_0046, TP_N_0047");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_N_0044(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_N_0044", 1);

		String filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"+File.separator + "WordList" + File.separator + "wordlist.txt";
		//TP_N_0044
		TLM.accessTLM().addReport("Added word to list ", 1, "EQ", 1, 
				TestplanNew.accessTestplanNew().addWordsToWordList("Seven dirty words", ",", "file", filepath));
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().verifyWordInWordList("hey1");
		TestplanNew.accessTestplanNew().verifyWordInWordList("hey2");
		TestplanNew.accessTestplanNew().verifyWordInWordList("hey3 space1 space2 space3:colon1:colon2:colon3;semi1;semi2;semi3");	
		
		//TP_N_0045
		TLM.accessTLM().addReport("Added word to list ", 1, "EQ", 1, 
				TestplanNew.accessTestplanNew().addWordsToWordList("Seven dirty words", ";", "file", filepath));
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().verifyWordInWordList("semi1");
		TestplanNew.accessTestplanNew().verifyWordInWordList("semi2");
		TestplanNew.accessTestplanNew().verifyWordInWordList("semi3");
		TestplanNew.accessTestplanNew().verifyWordInWordList("hey1,hey2,hey3 space1 space2 space3:colon1:colon2:colon3");	
		
		//TP_N_0046
		TLM.accessTLM().addReport("Added word to list ", 1, "EQ", 1, 
				TestplanNew.accessTestplanNew().addWordsToWordList("Seven dirty words", ":", "file", filepath));
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().verifyWordInWordList("colon1");
		TestplanNew.accessTestplanNew().verifyWordInWordList("colon2");	
		TestplanNew.accessTestplanNew().verifyWordInWordList("colon3;semi1;semi2;semi3");	
		TestplanNew.accessTestplanNew().verifyWordInWordList("hey1,hey2,hey3 space1 space2 space3");	
		
		//TP_N_0047
		TLM.accessTLM().addReport("Added word to list ", 1, "EQ", 1, 
				TestplanNew.accessTestplanNew().addWordsToWordList("Seven dirty words", " ", "file", filepath));
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().verifyWordInWordList("space1");
		TestplanNew.accessTestplanNew().verifyWordInWordList("space2");	
		TestplanNew.accessTestplanNew().verifyWordInWordList("hey1,hey2,hey3");	
		TestplanNew.accessTestplanNew().verifyWordInWordList("space3:colon1:colon2:colon3;semi1;semi2;semi3");	
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_N_0044..... ", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("Seven dirty words");
		Testplan.accessTestplan().deleteWordList(array);
		Testplan.accessTestplan().RestoreWordList(array);
	}
}
