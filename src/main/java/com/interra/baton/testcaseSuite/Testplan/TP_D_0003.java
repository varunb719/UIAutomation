package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0003 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify error is thrown if user try to create tag with same name");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0003,TP_D_0004,TP_D_0005");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	ArrayList<String> tagname = new ArrayList<String>();

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0003", 1);
		
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		// Tag details
		tagdetail.put("testtag_admin", "for audio");
		/** TP_D_5 **/
		tagdetail.put("Descriptionless", "");
		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);
		/** Validate tag is saved **/
		try {
			String error = null;
			error = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			System.out.println(error);
			TLM.accessTLM().addReport("Report| Testcase}: Tag saved:", 1, "EQ",
					error.contains("Changes saved successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report | Testcase]: Tag saved" + e.getMessage(), 1, "EQ", 0, 1);
		}
		tagname.add("testtag_admin");
		tagname.add("Descriptionless");
		tagdetail.clear();
		/*** TP_D_004 **/
		tagdetail.put("", "fsss");
		this.objBrowser.setAPIStepMark(1);
		Testplan.accessTestplan().createTag(tagdetail);
		try {
			String error = null;
			error = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report| Testcase}: Error messagereported:" + error, 1, "EQ",
					error.equals("Please specify tag name") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report | Testcase]: Error message reported" + e.getMessage(), 1, "EQ", 0, 1);
		}
		
		// Set name as previously added tag- TP_D_3
		WebElement pop = ElementParser.accessParser().processElementAsForm("ALERT_POPUP").getElementObj();
		for (WebElement ele4 : ElementParser.accessParser().getListOfElements("input", pop)) {
			if (ele4.getAttribute("type").equals("text")
					&& ele4.getAttribute("data-dojo-attach-point").equals("tagName")) {
				TLM.accessTLM().addReport("Report|Testcase]: Set name of tag", 1, "EQ",
						WebUtility.accessWebUtility().setElementText(ele4, "testtag_admin") == 1 ? 1 : 0, 1);
				break;
			}
		}
		for (WebElement ele : ElementParser.accessParser().getListOfElements("button", pop)) {
			if (ele.getAttribute("data-dojo-attach-point").equals("addNewTagButton")) {
				TLM.accessTLM().addReport("Clicked on add tags successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				break;
			}
		}
		
		try {
			String error = null;
			error = SuiteUtility.accessSuiteUtility().getToasterMessage();
			TLM.accessTLM().addReport("Report| Testcase]: Error message validated", 1, "EQ",
					error.contains("This tag already exists") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase ] :Error message validated . Reason : " + e.getMessage(), 1,
					"EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0003", 1);
		Testplan.accessTestplan().deleteTag(tagname);
	}
}
