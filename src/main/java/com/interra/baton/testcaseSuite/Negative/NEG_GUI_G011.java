package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
//TODO:For Mac
public class NEG_GUI_G011 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	TreeMap<String, String> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify That Alert Can't be Created if User Does not Specify Alert Event>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_G011");
		attributeMap
				.put("SVN_REVISION",
						"65081");
	}

	public NEG_GUI_G011(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_G011 ..... ",1);
		/** Get mail details. */
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Task_Abort");
		alertInfo.put("Using Template","New Template");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		this.objBrowser.setAPIStepMark(1);
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		WebElement element=SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement ele:ElementParser.accessParser().getListOfElements("span", element)){
			if(null!=ele.getAttribute("class") && ele.getAttribute("class").contains("tooltipimg") && ele.isDisplayed() ){
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(ele).build().perform();
			    WebElement webelement=SuiteUtility.accessSuiteUtility().getBatonPopup();
			     for(WebElement e: ElementParser.accessParser().getListOfElements(
				 			"div",webelement)){
			    	 if(e.getText().trim().equals("Please select an alert condition")){
			    		 this.objBrowser.objTLM.addReport(
		              				" [ REPORT | Negative ] : Baton application does not Create Alert if User Does not Specify Alert Event.............."
		              						 + " .. ", 1, "EQ",1, 1);
		                  return;	    		 
			    	 	}
			 	   }
				}
			}
		
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application does not Create Alert if User Does not Specify Alert Event............"
						 + " .. ", 1, "EQ",0, 1);
        
		}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_G011 ..... ",1);
	
	}
}
