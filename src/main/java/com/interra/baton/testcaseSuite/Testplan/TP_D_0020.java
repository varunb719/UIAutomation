package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0020 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can create a tag if user log through planner credentials"
				+ "Verify that in PLANNER > Test Plans page any  user (say, admin) having planner rights will be able to delete tags created by any other user (say, Planner) >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0020,TP_D_0059");
		attributeMap.put("SVN_REVISION", "63489");
		attributeMap.put("Edition", "NotStandard");
	}

	public TP_D_0020(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_D_0020 ", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		Testplan.accessTestplan().gotoTestplanPage();
		HashMap<String, String> tagdetail = new HashMap<String, String>();

		// Tag details
		tagdetail.put("testtag", "for audio");

		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);

		// Validate creation
		try {
			String message = null;
			message = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report| Testcase}: Tag saved:", 1, "EQ",
					message.contains("Changes saved successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report | Testcase]: Tag saved" + e.getMessage(), 1, "EQ", 0, 1);
		}

		// Validate creation in tag management bar
		WebElement elem=ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleinner.getText().equals("testtag") && eleinner.isDisplayed()) {

				TLM.accessTLM().addReport(" [ REPORT | Testcase] : Tag   found from page  ..", 1);
				break;
			}
		}
		/************************End of TP_D_0020************************************************/
		// Login as admin and delete tag
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		ArrayList<String> tagname = new ArrayList<String>();
		tagname.add("testtag");
		Testplan.accessTestplan().deleteTag(tagname);
		
		// Validate tag is deleted
		try {
			String message = null;
			message = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report| Testcase}: Tag deleted:", 1, "EQ",
					message.contains("Changes saved successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report | Testcase]: Tag deleted" + e.getMessage(), 1, "EQ", 0, 1);
		}

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0020", 1);
	}
}