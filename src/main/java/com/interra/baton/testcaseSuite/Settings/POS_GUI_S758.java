package com.interra.baton.testcaseSuite.Settings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S758 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that while creating Sytem Alerts only System Alert E-mail templates should be available for selection and vice versa for other Alerts");
		attributeMap.put("JIRA_ID", "None");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S758");
		attributeMap.put("SVN_REVISION", "95085");
	}

	public POS_GUI_S758(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S758 ...",1);
	
		/*** Tasks Plan Alert Template ***/
		Navigator.navigateTo("Alerts");
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Create");
		WebUtility.accessWebUtility().selectFormButton(null, "Create");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("taskButton");
		WebElement ele = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Send an E-mail alert");
		SuiteUtility.accessSuiteUtility().setCheckBox(ele, 1);
		int flag = 0;
		Browser.getBrowserInstance().delay(2);
		WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@role='option']")));
		ArrayList<String> list = new ArrayList<String>();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())){
			if(!elem.getText().equals("")){
				list.add(elem.getText());
			}
		}
		if(list.contains("Detailed Alert E-mail"))flag++;
		if(list.contains("Task Summary Alert E-mail"))flag++;
		if(list.contains("Short Notification Alert E-mail"))flag++;
		TLM.accessTLM().addReport("Correct Template is being shown as par Task Alert ", 1, "EQ", flag, 3);
		
		/*** Test Plan Alert Template ***/
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Back");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("testplanButton");
		ele = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Send an E-mail alert");
		SuiteUtility.accessSuiteUtility().setCheckBox(ele, 1);
		flag = 0;
		WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@role='option']")));
		list.clear();
		list = new ArrayList<String>();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())){
			if(!elem.getText().equals("")){
				list.add(elem.getText());
			}
		}
		if(list.contains("Detailed Alert E-mail"))flag++;
		if(list.contains("Task Summary Alert E-mail"))flag++;
		if(list.contains("Short Notification Alert E-mail"))flag++;
		TLM.accessTLM().addReport("Correct Testplan Template is being shown as par TestPlanAlerts ", 1, "EQ", flag, 3);
		list.clear();
		
		/*** Profile Alert Template ***/
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Back");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("profileButton");
		ele = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Send an E-mail alert");
		SuiteUtility.accessSuiteUtility().setCheckBox(ele, 1);
		flag = 0;
		WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@role='option']")));
		list.clear();
		list = new ArrayList<String>();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())){
			if(!elem.getText().equals("")){
				list.add(elem.getText());
			}
		}
		if(list.contains("Detailed Profile Alert E-mail"))flag++;
		TLM.accessTLM().addReport("Correct Profile Alert is being shown as par TestPlanAlerts ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S758.", 1);
	}
}