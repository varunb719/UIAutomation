package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0027 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the conformance checks added for RDD 25 compliance are listed in the Baton UI.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0027");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_O_0027(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Test case
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_O_0027", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		Browser.getBrowserInstance().delay(3);
		List<String> elements = new ArrayList<String>();
		elements.add("4603");
		elements.add("4619");
		elements.add("4952");
		elements.add("4988");
		elements.add("4989");
		elements.add("5001");
		elements.add("5002");
		elements.add("5003");
		elements.add("5004");
		elements.add("5005");
		elements.add("5006");
		elements.add("5007");
		elements.add("5008");
		elements.add("5009");
 
		Navigator.navigateTo("TASKS");
		Testplan.accessTestplan().gotoConformanceChecks();
	    WebElement ele1 = TestplanOR.getElement("Conformance_Search_Left");
		TLM.accessTLM().addReport("Clicking on Search Button on conformance Page ",1, "EQ",WebUtility.accessWebUtility().clickElement(ele1) , 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		int flag1 = 0, flag2 = 0;
		for(String itr : elements) {
			WebUtility.accessWebUtility().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Check Id"),itr);
			WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
			flag1 += this.getEnableDisableState(itr);
			flag2 += this.getSeverity(itr);
		}
		TLM.accessTLM().addReport("Correct value is visible for all the checks ", 1, "EQ", flag1,flag2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0027..... ", 1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
	
	public int getEnableDisableState(String Id) {
		String Xpath = "//span[text()='"+Id+"']//parent::*//parent::*//div[1]";
		return Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath)).getAttribute("alt").contains("True") ? 1:0;
	}
	
	public int getSeverity(String Id) {
		String Xpath = "//span[text()='"+Id+"']//following::td[3]//span";
		return Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath)).getText().contains("Serious") ? 1:0;
	}
}
