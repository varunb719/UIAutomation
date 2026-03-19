package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0063 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that on  selecting Test Plans and clicking on button to 'Add/ Remove Tags',the list of tags will be shown"
				+ " in a Tree Grid Form when user log in with Planner or User role.>");

		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0063");
		attributeMap.put("SVN_REVISION", "63489");
		attributeMap.put("Edition", "NotStandard");
	}

	public TP_D_0063(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		ArrayList<String> tagname = new ArrayList<String>();
		String tag;
		tagname.add("Standards");
		tagname.add("Container");
		tagname.add("Format");
		tagname.add("Resolution");
		tagname.add("Scanning");
		tagname.add("Frame Rate");
		tagname.add("VFormat");
		tagname.add("Content Type");
		tagname.add("Audio Track");

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		Testplan.accessTestplan().gotoTestplanPage();
		SuiteUtility.accessSuiteUtility().set200RowsPerPage();
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		// Validate list of tags appears
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", webelementpop)) {
			if (eleminner.getText().isEmpty() == false) {
				tag=eleminner.getText();
				TLM.accessTLM().addReport("Report|Testcase]: Tag found:" + eleminner.getText(), 1, "EQ",1,1);
				tagname.remove(tagname.indexOf(tag.trim()));
			}
		}
		
		TLM.accessTLM().addReport("Report|Testcase]:  All tags displayed in tree grid form", 1, "EQ", tagname.isEmpty() ? 1:0, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0063", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}