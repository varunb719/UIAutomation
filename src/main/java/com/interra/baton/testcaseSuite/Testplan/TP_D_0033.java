package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0033 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	private ArrayList<String> tagname = new ArrayList<String>();

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user can tag a single testplan with two tags."
				+ "Verify that user can deselect a tag..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0033,TP_D_0034");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0033(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0033", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0033");
		
		// Select testplan and add/remove tags
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0033", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Format", "Add");
		taglist.put("Frame Rate", "Add");
		Testplan.accessTestplan().editTags(taglist);
		String confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied", 1, "EQ",
					confirm.contains("Tags applied Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied" + e.getMessage(), 1, "EQ", 0, 1);
		}
		
		// Validate on dropdownonly testplan with tag is displayed
		HashMap<String, ArrayList<String>> tags = new HashMap<>();
		ArrayList<String> subtag = new ArrayList<String>();
		//tags.put("check", subtag);
		tags.put("Format", subtag);
		Testplan.accessTestplan().selectTagsfromTagsBar(tags, 0);
	//	Home.accessHome().ClickOnLogOutDropDown();

		// Validate only 2 testplans are listed
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		int flag = 0;
		ArrayList<String> tagname = new ArrayList<String>();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
			if(eleminner.getText().isEmpty() == false) 	{
			tagname.add(eleminner.getText());
			}
			if (eleminner.getText().equals("TP_D_0033")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Selected testplans are listed", 1, "EQ", flag, 1);
		TLM.accessTLM().addReport("Report|Testcase]: Testplans with tag are only listed", 1, "EQ", tagname.size(), 1);

		
		// Deselect the tag
		Testplan.accessTestplan().selectTagsfromTagsBar(tags, 0);
		tagname.clear();
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		// Validate all testplans arelisted
		tagname.clear();
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
			if(eleminner.getText().isEmpty() == false) 	{
			tagname.add(eleminner.getText());
			TLM.accessTLM().addReport("Report|Testcase]: Testplan found" + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
		List<String> noOfTestPlan = TestplanNew.accessTestplanNew().getTestPlanList();
		TLM.accessTLM().addReport("Report|Testcase]: All Testplans  are listed", 1, "EQ", tagname.size(), noOfTestPlan.size());

		/** TP_D_34 **/
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0033", "CheckBox", "ON", "Backward");
		
		// Remove one of the tags from the testplan
		taglist.clear();
		taglist.put("Frame Rate", "Remove");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Testplan.accessTestplan().editTags(taglist);
		confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("[ Report|Testcase ]:Tags removed", 1, "EQ",
					confirm.contains("Tags removed Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]:Tags removed" + e.getMessage(), 1, "EQ", 0, 1);
		}
		
		// Click on other tag applied on tag managemnet bar
		Testplan.accessTestplan().selectTagsfromTagsBar(tags, 0);
		tagname.clear();
		
		// Validate only testplan with tag is displayed
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		flag = 0;
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
			if(eleminner.getText().isEmpty() == false) 	{
			tagname.add(eleminner.getText());
			}
			if (eleminner.getText().equals("TP_D_0033")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Selected testplans are listed", 1, "EQ", flag, 1);
		TLM.accessTLM().addReport("Report|Testcase]: Testplans with tag are only listed", 1, "EQ", tagname.size(), 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0033", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0033");
	}
}
