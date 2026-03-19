package com.interra.baton.testcaseSuite.VerificationReport;
import java.util.HashMap;
import java.util.List;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_G_0046 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Error Summary column is shown in preview Table");
		attributeMap.put("JIRA_ID", "BTN-33830");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_G_0046,VR_G_0043");
		attributeMap.put("SVN_REVISION","95098");	
	}
	public VR_G_0046 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase(){
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_G_0046",	1);
		MonitorTask.accessMonitorTask().restoreDefaults();
		ElementParser ConfigureColumnButton = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wbc = ConfigureColumnButton.getElementObj();
		for(WebElement e :ElementParser.accessParser().getListOfElements("span", wbc)){
			if(e.getAttribute("title").contains(SuiteUtility.accessSuiteUtility().getValue("Configure Columns"))){
				TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Clicked on configure button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement popupelem = SuiteUtility.accessSuiteUtility().getBatonPopup();
		String data = SuiteUtility.accessSuiteUtility().getValue("Error Summary");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("Available_Column");
		WebElement elementobject = elementparser.getElementObj();
		List<WebElement> elem = ElementParser.accessParser().getListOfElements("p", elementobject);
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		/***  control down   ***/
		for (WebElement ele : elem) {
			if (data.contains(ele.getText())) {
				TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Selecting Columns to Move", 1, "EQ",1, 1);
				action.keyDown(Keys.CONTROL).click(ele).keyUp(Keys.CONTROL).perform();
			}
		}
		/*** click on arrow icon ***/
		for (WebElement e : ElementParser.accessParser().getListOfElements("div", popupelem)) {
			if (e.getAttribute("class").contains("task_right_move")) {
				TLM.accessTLM().addReport(" [ REPORT | Configure Columns ] : Clicked on next Arrow", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		int flag = 0;
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("previewTable");
		Browser.getBrowserInstance().delay(5);
		flag = getcolumn("Error Summary");
		TLM.accessTLM().addReport("[Testcase :VR_G_0046  ] : Error Summary Column is being appeared On Preview Table ", 1, "EQ", flag, 1);
		flag = 0;
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Apply");
		Browser.getBrowserInstance().delay(10);
		flag = getcolumn("Error Summary");
		TLM.accessTLM().addReport("[Testcase :VR_G_0043  ] : Error Summary Column is being appeared on Task Page", 1, "EQ", flag, 1);
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_G_0046",1); 
		MonitorTask.accessMonitorTask().restoreDefaults();
	}
	public int getcolumn(String ColumnName) {
		List<WebElement> eleList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//th[@role='columnheader' and text()=\""+SuiteUtility.accessSuiteUtility().getValue(ColumnName)+"\"]"));
		int flag = 0;
		for(WebElement itr : eleList) {
			if(itr.isDisplayed()) {
				flag = 1;
				break;
			}
		}
		return flag;
	}
}