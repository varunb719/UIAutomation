package com.interra.baton.testcaseSuite.Monitor;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J387 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify help icon for \"More Options\" present in \"Configure Columns,"
				+ "Verify proper information message is given if user try to move More Options from Current Columns to Available Columns");
		attributeMap.put("JIRA_ID", "BTN");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J387, POS_GUI_J386");
		attributeMap.put("SVN_REVISION", "92649");
	}

	public POS_GUI_J387(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_J387, .", 1);
		int flag = 0;
		Navigator.navigateTo("TASKS");
		
		//POS_GUI_J387
		//WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("CONFIGICON"));
		MonitorTask.accessMonitorTask().ClickOnConfigureColumn();
		
		WebElement el = SuiteUtility.accessSuiteUtility().getHelpIconAfterText("More Options");
		
		WebUtility.accessWebUtility().SelectElement_MouseOver(el);
		flag = SuiteUtility.accessSuiteUtility().verifyToolTipText("This column cannot be removed from current columns.");		
		TLM.accessTLM().addReport("Verification of toast message for no removal of more options.", 1, "EQ", 1, flag);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		//POS_GUI_J386
		Browser.getBrowserInstance().isAPIStepMarkPresent(1);
		MonitorTask.accessMonitorTask().moveFieldToAvailableColumns("More Options");
		
		//WebUtilityNew.accessWebUtilityNew().clickElement(MonitorTaskOR.getElement("CONFIG_ICON"));
		MonitorTask.accessMonitorTask().ClickOnConfigureColumn();
		WebUtility.accessWebUtility().delayForPageLoad();
		for(WebElement e : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//li[@value='Status']")))
		{
			if(e.isDisplayed())
			{	WebUtilityNew.accessWebUtilityNew().clickElement(e);
				break;
			}
		}
		for(WebElement e : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//li[@value='More Options']")))
		{
			if(e.isDisplayed())
			{	WebUtilityNew.accessWebUtilityNew().clickElement(e);
				break;
			}
		}

		WebUtilityNew.accessWebUtilityNew().clickElement(MonitorTaskOR.getDisplayedElement("MOVETOAVAILABLECOLS_BUTTON"));
		
		flag = SuiteUtility.accessSuiteUtility().verifyToastContent("More Options column cannot be removed from Current columns, it can only be reordered.");
		
		TLM.accessTLM().addReport("Verification of msg on trying to move more options to available columns.", 1, "EQ", 1, flag);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
	}
}