package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0054 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that if the dialog is closed without saving, the changes done will be lost."
				+ "Verify that in PLANNER > Test Plans page any  user (say, Planner) having planner rights will be able to delete tags created by any other user (say, Admin) >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0054,TP_D_0060");
		attributeMap.put("SVN_REVISION", "79867");
	    attributeMap.put("Edition", "NotStandard");
	}

	public TP_D_0054(Browser browser) {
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
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0054", 1);
		
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		// Tag details
		tagdetail.put("abc", "desc1");
		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);
		Browser.getBrowserInstance().delay(5);

		// Rename the testplan
		ElementParser elem1 = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS");
		WebElement taglist = elem1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {

				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().equals("abc")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag abc", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (ele_icon.getAttribute("title").equals("Rename Tag") && ele_icon.isEnabled()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on rename icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
				break;
			}
		}
		WebElement pop = ElementParser.accessParser().processElementAsForm("MULTISELECTPOPUP").getElementObj();
		for (WebElement ele4 : ElementParser.accessParser().getListOfElements("input", pop)) {
			if (ele4.getAttribute("type") != null && ele4.getAttribute("type").equals("text")) {
				ele4.sendKeys("abc1");
				break;
			}
		}
		for (WebElement ele : ElementParser.accessParser().getListOfElements("button", pop)) {
			TLM.accessTLM().addReport("Report|Testcase]: Clicked on Rename button ", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
			break;
		}
		// Close popup without saving
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		int flag = 0;
		// Validate renamed tag is not saved
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (ele.getText().equals("abcabc1") && ele.isDisplayed()) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Renamed tag is  not saved", 1, "EQ", flag, 0);
		
		/********* TP_D_0060****/
		 Home.accessHome().batonLogout(1);
		 Home.accessHome().batonLogin("planner", "planner", 1);
		 // Delete admin created tag with planner login
		List<String> l1 = new ArrayList<String>();
		l1.add("abc");
		Testplan.accessTestplan().deleteTag(l1);
       // Validate it is deleted
		 elem = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (ele.getText().equals("abc") && ele.isDisplayed()) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Planner can delete admin created tag", 1, "EQ", flag, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0054", 1);
		 Home.accessHome().batonLogout(1);
		 Home.accessHome().batonLogin("admin", "admin", 1);

	}
}
