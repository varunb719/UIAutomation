package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.google.api.services.storage.Storage.BucketAccessControls.List;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
//TODO:For Mac
public class NEG_GUI_G002 {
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
		attributeMap.put("SCENARIO","<Verify that baton application fails to create alerts with invalid e-mail ids.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_G002");
		attributeMap.put("SVN_REVISION","65081");
	}

	public NEG_GUI_G002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_G002 ..... ",1);
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Task_Abort");
		alertInfo.put("When","Task is Aborted");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id,btnreg13");
		alertInfo.put("Using Template","New Template");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		this.objBrowser.setAPIStepMark(1);
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		ArrayList<WebElement> ele = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[@class='tooltipimg']"));
		for(WebElement itr : ele) {
			if(itr.isDisplayed()) {
				itr.click();
			}
		}
        WebElement ele1 = CommonUtility.getDisplayedElement("Alert_TOOLTIP");
        System.out.println(ele1.getText());
        String s = ele1.getText();
        this.objBrowser.objTLM.addReport(" [ REPORT | Negative ] : Baton application fails to create alerts with invalid e-mail ids..............."
						 + " .. ", 1, "EQ",s.contains("Please add an E-mail or Mailing list")?1:0, 1);
		}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_G002 ..... ",1);
	}
}
