package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1050 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check the value of speech content under program loudness in a newly created testplan in fresh setup");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_A_1050");
		attributeMap.put("SVN_REVISION", "89594");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_A_1050(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	//Start Here
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_A_1050 ]",1);
		Testplan.accessTestplan().openTestplan("TP_A_AllFormatTestPlan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
		//expand dropdown
		TestplanNew.accessTestplanNew().clickToOpenSubSettings("Program Loudness");
		ElementParser parser =  ElementParser.accessParser().processElementAsForm("SPEECH_CONTENT");
		WebElement element   =   parser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", element)){
			if(elem.getAttribute("value").equals("20")) {
				TLM.accessTLM().addReport("[ Validation Point ] : Speech Content is 20 ", 1, "EQ", 1, 1);
				return;
			}
		}
		TLM.accessTLM().addReport("[ Validation Point ] : Speech Content is 20 ", 1, "EQ", 0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_A_1050", 1);
	}
}