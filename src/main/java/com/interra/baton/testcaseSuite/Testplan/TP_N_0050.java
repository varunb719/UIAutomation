package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_N_0050 {

	public HashMap<String, String> attributeMap;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to add multi spaces as word in word list");
		attributeMap.put("JIRA_ID", "BTN-34203,BTN-36899");
		attributeMap.put("TESTCASE_ID", "TP_N_0050");
		attributeMap.put("SVN_REVISION", "92964");
		attributeMap.put("PRIORITY", "1");
	}
	public TP_N_0050(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_N_0050 ]",1);
		Testplan.accessTestplan().addWordList("TP_N_0050");
		Testplan.accessTestplan().addWordsToWordList("TP_N_0050", "astext", "  ");
		Testplan.accessTestplan().addWordsToWordList("TP_N_0050", "astext", "   ");
		TestplanNew.accessTestplanNew().verifyWordInWordList("  ");
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().verifyWordInWordList("   ");
	}	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_N_0050", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("TP_N_0050");
		Testplan.accessTestplan().deleteWordList(array);
	}
}