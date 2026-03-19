package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0294 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that User is Not Allowed to Input Alphabets And Special Characters in Item “M And N”");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0294,TP_A_0295,TP_A_0296,TP_A_0299");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_A_0294(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
				this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0294", 1);
				/******** Open testplan and select section . ***********/
				Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
				Testplan.accessTestplan().copyTestPlanUsingAPI("Video Test Plan", "TP_A_0294");
				Testplan.accessTestplan().openTestplan("TP_A_0294");
				Testplan.accessTestplan().selectTestplanSection("Video Description");
				// Select check for GOP Structure feature
				HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
				ArrayList<String> action = new ArrayList<String>();
				action.add("Check");
				map.put("GOP Structure", action);
				Testplan.accessTestplan().selectFeturesLogAndCheck(map);
				TestplanNew.accessTestplanNew().openRelatedSettings();
				int flag1 = 0, flag2 = 0;
				WebElement elem = null;
				flag1 = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("M and N", "hh@", 1);
				WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
				flag2 = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("M and N", "hh@", 2);
				TLM.accessTLM().addReport("[Report|Testcase]: Set values in both fields", 1, "EQ", flag1+flag2, 2);
				// Click on save changes
				int flag = 0;
				Browser.getBrowserInstance().setAPIStepMark(1);
				Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
				// Validate error comes up
				try {
					elem = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
					for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", elem)) {
						if (eleminner.getText().contains("Invalid criteria specified for GOP Structure")) {
							flag = 1;
							break;
						}
					}
					TLM.accessTLM().addReport("Report| Testcase]:Error reported", 1, "EQ", flag, 1);
					SuiteUtility.accessSuiteUtility().closeBatonPopup();
				} catch (Exception e) {
					TLM.accessTLM().addReport("Report| Testcase] : Pop up not appear : " + e.toString(), 1, "EQ", 0, 1);
				}
		
				/** TP_A_299 **/
				
				flag1=0; flag2=0;
				flag1 = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("M and N", "7-8", 1);
				WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
				flag2 = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("M and N", "4-5", 2);
				TLM.accessTLM().addReport("[Report|Testcase]: Set values in both fields", 1, "EQ", flag1+flag2, 2);
				Browser.getBrowserInstance().setAPIStepMark(1);
				Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
				flag = 0;
				try {
					elem = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
					for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", elem)) {
						if (eleminner.getText().contains("Invalid criteria specified for GOP Structure")) {
							flag = 1;
							break;
						}
					}
					TLM.accessTLM().addReport("Report| Testcase]:Error reported", 1, "EQ", flag, 1);
					SuiteUtility.accessSuiteUtility().closeBatonPopup();
				} catch (Exception e) {
					TLM.accessTLM().addReport("Report| Testcase] : Pop up not appear : " + e.toString(), 1, "EQ", 0, 1);
				}

		/** TP_A_0295 **/
		// Add new restriction

		flag = 0;
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='fullpane']"));
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleminner.getAttribute("class") != null
					&& eleminner.getAttribute("class").equals("dijitReset dijitInline dijitIcon plusIcon")
					&& eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("iconNode")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='fullpane']"));
		String value = "4";
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("input", elem)) {
			if (eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("M")
					|| eleminner.getAttribute("name").equals("N") && eleminner.getAttribute("type") != null
					&& eleminner.getAttribute("type").equals("text") && eleminner.isDisplayed()) {
				TLM.accessTLM().addReport("Report|Testcase]:  Editbox for" + eleminner.getAttribute("name") + "found",1);
				TLM.accessTLM().addReport("Report|Testcase]: Added new value", 1, "EQ", 
						WebUtility.accessWebUtility().setElementText(eleminner, String.valueOf(Integer.parseInt(value) + 1)) == 1 ? 1 : 0,1);
				value = String.valueOf(Integer.parseInt(value) + 1);
				flag++;
			}
			if (flag == 4)
				break;
		}
		TLM.accessTLM().addReport("[Report|Testcase]: + icon displays new editbox", 1, "EQ", flag, 4);

		/** TP_A_296 **/
		ArrayList<String> val_new = new ArrayList<String>();
		flag = 0;
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='fullpane']"));
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", elem)) {

			if (eleminner.getAttribute("class") != null
					&& eleminner.getAttribute("class").equals("dijitReset dijitInline dijitIcon minusIcon")
					&& eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("iconNode")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Remove icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='fullpane']"));
		for (WebElement elinner : ElementParser.accessParser().getListOfElements("input", elem)) {
			if (elinner.getAttribute("name") != null && elinner.getAttribute("value") != null
					&& elinner.getAttribute("name").equals("M") || elinner.getAttribute("name").equals("N")) {
				val_new.add(elinner.getAttribute("value"));
			}
		}

		TLM.accessTLM().addReport("Report| Testcase]: A pair of values removed", 1, "EQ", val_new.size(), 2);
		// Click on remove icon again
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='fullpane']"));
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", elem)) {

			if (eleminner.getAttribute("class") != null
					&& eleminner.getAttribute("class").equals("dijitReset dijitInline dijitIcon minusIcon")
					&& eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("iconNode")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Remove icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		for (WebElement ele : ElementParser.accessParser().getListOfElements("input", elem)) {
			if (ele.getAttribute("name") != null && ele.getAttribute("value") != null
					&& ele.getAttribute("name").equals("M") || ele.getAttribute("name").equals("N")) {
				flag++;
			}
			if (flag == 2)
				break;
		}
		TLM.accessTLM().addReport("Report| Testcase]: Single pair of Values not removed", 1, "EQ", flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0294.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0294");
	}
}
