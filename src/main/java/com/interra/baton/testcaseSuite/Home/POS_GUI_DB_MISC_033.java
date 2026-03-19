package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_DB_MISC_033 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public WebDriver driver;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Option to Pack DB has been Removed from Database Page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_DB_MISC_033");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_DB_MISC_033(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_DB_MISC_033", 1);

		Navigator.navigateTo("Databases");
		Browser.getBrowserInstance().delay(2);

		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("button",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (elem.getAttribute("data-dojo-attach-point") != null
					&& elem.getAttribute("data-dojo-attach-point").equals("backupnow")
					&& elem.getAttribute("class") != null
					&& elem.getAttribute("class").equals("setupBtn testplanBtnEnabled") && elem.getText() != null
					&& elem.getText().trim().equals("Backup Now")) {
				flag++;
				break;
			}
		}

		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		String text = wb.getText();
		if (!text.contains("Pack") && text.contains("Backup Now")) {
			flag++;
		}

		List<WebElement> buttons = ElementParser.accessParser().getListOfElements("button",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj());
		int size = buttons.size();
		if (size == 1) {
			flag++;
		}

		for (WebElement elem : ElementParser.accessParser().getListOfElements("button",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (elem.getText() != null && elem.getText().trim().equals("Pack Now")) {
				flag = 0;
				break;
			}
		}

		TLM.accessTLM().addReport(
				" [ EXPECTED RESULT | POS_GUI_DB_MISC_033 ] : 1) Only Option to Take Backup Should be Present and Back up Should be Done Properly\r\n"
						+ "Option to Pack Should not be present",
				1, "EQ", 3, flag);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_DB_MISC_033", 1);

	}
}
