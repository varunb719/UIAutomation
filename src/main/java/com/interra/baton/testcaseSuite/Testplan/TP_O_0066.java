package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0066 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify in case all conformance checks are selected in search page and enabled/disabled.");
		attributeMap.put("JIRA_ID", "BTN-32882");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_O_0066");
		attributeMap.put("SVN_REVISION","92801");	
	}
	public TP_O_0066(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {	
		
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_O_0066", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		WebElement ele = TestplanOR.getElement("Conformance_Search_Left");
		TLM.accessTLM().addReport("Clicking on Search Button on conformance Page ",1, "EQ",WebUtility.accessWebUtility().clickElement(ele) , 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		/*** Select Format AVI ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Format");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("AVI");
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
		/*** This method is used to select checkbox before any Check ***/
		TLM.accessTLM().addReport("select global check boxx", 1, "EQ", setCheck_Id("Synopsis"), 1);
		// Click on Disable button 
		clickOnEnable_Disable_Button("Disable");
		ArrayList<String> list = new ArrayList<String>( Arrays.asList("503","504","505","506","507","508","509","510","511","512")); 
		/*** Select Format AVI  to enable all check ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Format");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("AVI");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Enabled");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("No ");
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
		/*** Verify whether check has been disabled or not ***/
		int result = Check_state("Disable",list);
		TLM.accessTLM().addReport("All the check being disabled", 1, "EQ", result,10);
		/*** Enable the all check which get disable ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Format");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("AVI");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Enabled");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("No ");
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
		/*** This method is used to select checkbox before any Check ***/
		TLM.accessTLM().addReport("select global check boxx", 1, "EQ", setCheck_Id("Synopsis"), 1);
		// Click on Enable button 
		clickOnEnable_Disable_Button("Enable");
		/*** Enable the all check which get disable ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Format");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("AVI");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Enabled");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Yes ");
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
		/*** Verify whether check has been enabled or not ***/
		result = Check_state("Enable",list);
		TLM.accessTLM().addReport("All the check being Enabled", 1, "EQ", result,10);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_O_0066 ..... ",1); 	
	}

	public int  Check_state(String status, List<String>list){
		int result = 0;
		for(String str : list) {
			if(getState(status, str)==1) {
				result++;
			}
		}
		return result;
	}
	
	/*** This method is used to get state of a check whether it is enable or disable ***/
	public int getState(String State, String checkId) {
		String flag = null;
		if(State.contains("Enable"))
			flag = "True";
		else
			flag = "False";
		String Xpath = "//div[@checkid='"+checkId+"']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		if(ele.getAttribute("alt").contains(flag))
			return 1;
		else return 0;

	}
	
	/*** This method is used to Click on Enable and Disable Button ***/
	public int clickOnEnable_Disable_Button(String Button) {
		String Xpath = null;
		WebElement ele = null;
		if(Button.contains("Enable")) {
			Xpath = "//span[@data-dojo-attach-point='enableBtnDom']";
		}
		else{
			Xpath = "//span[@class='arrowicon']";
			ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
			TLM.accessTLM().addReport("Clicing on Arrow Button : ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
			Xpath = "//a[contains(text(),'"+Button+"')]";
		}
		ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		return WebUtility.accessWebUtility().clickElement(ele);
	}
	/*** This method is used to select checkbox before any Check ***/
	public int setCheck_Id(String checkID) {
		return WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(checkID));
	}
}
