package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_G_0075 {
    	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify PSE Guidelines is added under related setting of check PSE Video Flash and “ITU-R BT.1702 2018(v1.0)” is default value on creating test plan from scratch.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_G_0075");
		attributeMap.put("SVN_REVISION", "89379");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_G_0075(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	    /***  Start Here  ***/
	public final void  executeTestcase() throws XmlRpcException{
		int flag =0;
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_G_0075 ]",1);
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Flashy Video");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("PSE Guidelines", 1);
		WebElement popup = TestplanOR.getDisplayedElement("ALERT_MENU_POPUP");
		if(popup.findElements(By.xpath("//tr[contains(@aria-label,'ITU-R BT.1702 2018 (v1.0)') and @aria-selected='true']")).size()==1)
			flag=1;
//		TLM.accessTLM().addReport("Verified the value ITU-R BT.1702 2018 (v1.0) selected by default in PSE Guidelines ", 1, "EQ", 1, flag);
		
		TLM.accessTLM().addReport("The value ITU-R BT.1702 2018 (v1.0) being selected by default has been validated in the dropdown", 1, "EQ", flag, 1);
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_G_0075", 1);
	}
}
