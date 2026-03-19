package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1062 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that PSE Guidelines is added in PSE video flash with all the options in drop down");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_A_1062");
		attributeMap.put("SVN_REVISION", "89663");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_A_1062(Browser browser){
		initializeTestcase();	
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/***   Start Here  ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_A_1062 ]",1);		
		/***   Open Test Plan  ***/
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("PSE Video Flash");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		int flag = 0;
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("PSE Guidelines");
		ElementParser parser = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		WebElement pane = parser.getElementObj();
		for(WebElement ele : ElementParser.accessParser().getListOfElements("td", pane))
		{
			if(flag==0 && ele.getText().equals("ITU-R BT.1702 / Ofcom (v 1.0)")) {
				TLM.accessTLM().addReport("ITU-R BT.1702 / Ofcom (v 1.0) : Found", 1);
				flag++;
			}
			if(flag==1 && ele.getText().equals("ITU-R BT.1702 / Ofcom (v 2.0)")) {
				TLM.accessTLM().addReport("ITU-R BT.1702 / Ofcom (v 2.0) : Found", 1);
				flag++;
			}
			if(flag==2 && ele.getText().equals("ITU-R BT.1702 2018 (v1.0)")) {
				TLM.accessTLM().addReport("ITU-R BT.1702 2018 (v1.0) : Found", 1);
				flag++;
			}
			if(flag==3 && ele.getText().equals("NAB-J (v 1.0)")) {
				TLM.accessTLM().addReport("NAB-J (v 1.0) : Found", 1);
				flag++;
			}
			if(flag==4)
				break;
		} 
		TLM.accessTLM().addReport("[ Validation Point ]: 4 Option is avialable.\n 1. ITU-R BT.1702 ofcom (v1.0)\n 2. ITU-R BT.1702 ofcom (v2.0)\n 3. ITU-R BT.1702 2018 (v1.0)\n 4. NAB-J (v1.0)\n " , 1, "EQ", flag, 4);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_A_1062", 1);
	}
}
