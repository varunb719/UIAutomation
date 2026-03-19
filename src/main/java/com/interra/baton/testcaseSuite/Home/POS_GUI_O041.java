package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O041 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Create Test Plan Alert Pop-up gets closed on pressing Esc key");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O041");
		attributeMap.put("SVN_REVISION","73964");	
	}
	public POS_GUI_O041 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O041",	1);
		
		Alerts.accessAlerts().selectSpecifiedAlertPage("Test Plan Alerts");
		
		Browser.getBrowserInstance().delay(3);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}
		
		/**  Click on Create button. **/
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "Create");
		
		
		/**  Check for Test Plan Alerts Pop-Up. **/
		int alert_pop_flag = 0;
		WebElement alert_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(alert_pop != null)
		{
			alert_pop_flag++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan Alerts create pop-up has been opened successfully!!.",1,"EQ", alert_pop_flag,1);
		
		/**  Type ESCAPE Button. **/
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		
		/**  Check for Test Plan Alerts Pop-Up again. **/
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test Plan alert pop-up has been close successfully after pressing < ESC key > !!.",1,"EQ", (null == alert_pop ? 1:0), 0);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O041",1); 
     }
}

