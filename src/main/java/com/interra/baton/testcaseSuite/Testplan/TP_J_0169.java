package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0169 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that on selecting master check of conformance check able to enable/disable");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0169");
		attributeMap.put("SVN_REVISION", "74997");
	}

	public TP_J_0169(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_J_0169", 1);

		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().gotoConformanceChecks();

		ElementParser parser5 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb5 = parser5.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb5)) {
			if (elem.getText().equalsIgnoreCase("Dolby AC3/Atmos Audio")) {
				elem.click();
				break;

			}
		}
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb5 = elementparser1.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb5, "Check Id", "CheckBox", "ON", "Backward",
				1);

		Browser.getBrowserInstance().delay(1.5);

		elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb5 = elementparser1.getElementObj();
		int flag =0;
		WebElement element = wb5.findElements(By.xpath("/.//input[@aria-checked='true' and @type='checkbox']")).get(wb5.findElements(By.xpath("/.//input[@aria-checked='true' and @type='checkbox']")).size()-1);
		((JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance()).executeScript("arguments[0].scrollIntoView(true);", element);
		Browser.getBrowserInstance().delay(1.5);


		elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb5 = elementparser1.getElementObj();
		flag =0;
		element = wb5.findElements(By.xpath("/.//input[@aria-checked='true' and @type='checkbox']")).get(wb5.findElements(By.xpath("/.//input[@aria-checked='true' and @type='checkbox']")).size()-1);
		((JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance()).executeScript("arguments[0].scrollIntoView(true);", element);
		Browser.getBrowserInstance().delay(1.5);



		flag = wb5.findElements(By.xpath("/.//input[@aria-checked='true' and @type='checkbox']")).size();
		//        JavascriptExecutor je = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
		//        for (WebElement elem : ElementParser.accessParser().getListOfElements("input", wb5)) {
		// je.executeAsyncScript("argument[0].scrollElementIntoView", elem);
		//            if (elem.getAttribute("type")!=null && elem.getAttribute("type").equals("checkbox") && elem.isSelected ()) {
		//                flag++;
		//
		//            }
		//        }
		System.out.println("flag is "  +flag);
		if(flag==89){
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  Verify that on selecting master check of conformance check able to enable/disable",
					1, "EQ", 1, 1);
		}
		else{
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  Verify that on selecting master check of conformance check able to enable/disable",
					1, "EQ", 0, 1);



		}
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0169 ..... ", 1);
	}
}

