package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0041 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that tag Contains list of All Test Plans under the tag.>"
				+ "Verify that if user created tag is deleted then tag Should not be Displayed in Checker mapping Options");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0041,TP_D_0037");
		attributeMap.put("SVN_REVISION", "79867");
	     attributeMap.put("Edition", "NotStandard");
		
	}

	public TP_D_0041(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0041", 1);
		 HashMap<String, String> tagdetail = new HashMap<String, String>();
		 // Tag details
		 tagdetail.put("default", "desc1");
		 tagdetail.put("tag2", "tagg");
		 // Add the tag
		 Testplan.accessTestplan().createTag(tagdetail);
		 Browser.getBrowserInstance().delay(5);
		 // Select testplan and add/remove tags
		 WebElement wbj =
		 ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		 WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Material eXchange Format (MXF) Test Plan", "CheckBox", "ON", "Backward");
		 WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MPEG-2 Program Test Plan","CheckBox", "ON", "Backward");
		 Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		 LinkedHashMap<String, String> taglist = new LinkedHashMap<String,String>();
		 taglist.put("default", "Add");
		 taglist.put("tag2", "Add");
		 Testplan.accessTestplan().editTags(taglist);
		 // Validate creation
		 try {
		 String message = null;
		 message =
		 SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
		 TLM.accessTLM().addReport("Report| Testcase}: Tag saved:", 1, "EQ", message.contains("Tags applied Successfully") ? 1 : 0, 1);
		 } catch (Exception e) {
		 TLM.accessTLM().addReport("Report | Testcase]: Tag saved" + e.getMessage(), 1, "EQ", 0, 1);
		 }
		// Navigate to testplan mapping
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		int flag = 0;
		Browser.getBrowserInstance().delay(2);
		String menuitem = "Setup/CheckerServers/TestPlanMapping";
		loop: for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Checker Servers")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				WebElement wb = ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "+ element.getAttribute("menuitem").trim() + " ",
										1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						break loop;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(3);
		// Click on default tag in tagbar
		HashMap<String, ArrayList<String>> tagsToselect = new HashMap<String, ArrayList<String>>();
		ArrayList<String> subtag = new ArrayList<String>();
		tagsToselect.put("default", subtag);
		Testplan.accessTestplan().selectTagsfromTagsBar(tagsToselect, 1);
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", wbj)) {
			if (eleminner.getText().equals("") == false)
				tagname.add(eleminner.getText());
			if (eleminner.getText().equals("MPEG-2 Program Test Plan") || eleminner.getText().equals("Material eXchange Format (MXF) Test Plan")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Selected testplans are listed", 1, "EQ", flag, 2);
		TLM.accessTLM().addReport("Report|Testcase]: Testplans with tag are only listed", 1, "EQ", tagname.size(), 2);

		/** TP_D_41 **/
		tagname.clear();
		tagname.add("default");
		Testplan.accessTestplan().deleteTag(tagname);
		// Validate that ddefault tag is not displayed on tagbar in testplan mapping
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		inner: for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Checker Servers")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				WebElement wb = ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "
										+ element.getAttribute("menuitem").trim() + " .. ",
										1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						break inner;
					}
				}
			}
		}
		flag = 0;
		wb = ElementParser.accessParser().processElementAsForm("SCHEDULE_FILTERTAG").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (eleinner.getText().equals("default") && eleinner.isDisplayed()) {
				flag++;
				break;

			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Deleted tag not displayed in list", 1, "EQ", flag, 0);
		tagname.clear();
		tagname.add("tag2");
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0041", 1);

		tagname.add("default");
		Testplan.accessTestplan().deleteTag(tagname);
	}
}
