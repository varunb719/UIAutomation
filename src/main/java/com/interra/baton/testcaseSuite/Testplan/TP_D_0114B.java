package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0114B {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	private XmlRpcClient AdminBaton;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on reschedule page, schedule page, testplan mapping page and smart folder testplan page tags are shown according to select"
				+ " filter criteria AND the testplan page."
				+ "Verify that on reschedule page, schedule page, testplan mapping page and smart folder testplan page tags are shown according to select filter criteria ANY "
				+ "          the testplan page.."
				+ "Verify that Filtering Criteria is working when and is applied ");
		attributeMap.put("JIRA_ID", " BTN-26091");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0114B,TP_D_0115B");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0114B(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_0114B", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0114");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0115");
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		// Tag details
		tagdetail.put("tag1", "for audio");
		tagdetail.put("tag2", "for video");
		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);
		Testplan.accessTestplan().gotoTestplanPage();

		// Apply tags to testplans
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0114", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("tag1", "Add");
		Testplan.accessTestplan().editTags(taglist);
		String confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied", 1, "EQ",
					confirm.contains("Tags applied Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied" + e.getMessage(), 1, "EQ", 0, 1);
		}
		Browser.getBrowserInstance().delay(4);
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0115", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
//		taglist.put("tag2", "Add");
//		Testplan.accessTestplan().editTags(taglist);
		WebElement plusicon1 = SuiteUtility.accessSuiteUtility().getDivElementText("tag1");
		WebElement plusicon2 = SuiteUtility.accessSuiteUtility().getDivElementText("tag2");
		WebUtility.accessWebUtility().clickElement(plusicon1.findElement(By.xpath(".//following::div[contains(@class,'addIcon')]")));
		WebUtility.accessWebUtility().clickElement(plusicon2.findElement(By.xpath(".//following::div[contains(@class,'addIcon')]")));
		WebUtility.accessWebUtility().clickElement(plusicon2.findElement(By.xpath(".//following::div[contains(@class,'addIcon')]")));
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Apply");
		confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied", 1, "EQ",
					confirm.contains("Tags applied Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied" + e.getMessage(), 1, "EQ", 0, 1);
		}
		Browser.getBrowserInstance().delay(4);

		// Goto change the tag preferences
		for (int ctr = 0; ctr < 2; ctr++) 
		{
			Testplan.accessTestplan().gotoTestplanPage();
			String res = null;
			Browser.getBrowserInstance().delay(4);
			WebElement eleinner = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div", eleinner)) {
				if (elem.getAttribute("title").equals("Manage Tags")) {

					TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
			WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", Elempop)) {
				if (eleminner.getText().equals("Tag Preferences") && eleminner.isDisplayed()) {
					TLM.accessTLM().addReport("Report|Testcase]: Clicked on Tag preferences", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
					break;
				}
			}
			Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for (WebElement ele : ElementParser.accessParser().getListOfElements("span", Elempop)) {
				if (ele.getAttribute("id") != null && ele.getAttribute("id").equals("on")) {
					TLM.accessTLM().addReport("Report|Testcase]: Found the filter options ", 1);

					// Change the tag preference
					res = func(ele);
					break;
				}
			}
			TLM.accessTLM().addReport("Report|Testcase]: Value obtained is:" + res, 1);
			// Click on save icon
			for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input", Elempop)) {
				if (elem1.getAttribute("value") != null && elem1.getAttribute("value").equals("Save")) {
					TLM.accessTLM().addReport("Tags saved successfully", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
					break;
				}
			}
			try {
				String message = SuiteUtility.accessSuiteUtility().getToasterMessage();
				TLM.accessTLM().addReport("Report|Testcase]: Saved the changes", 1, "EQ",
						message.contains("Changes saved successfully") ? 1 : 0, 1);
			} catch (Exception e) {
				TLM.accessTLM().addReport("Report|Testcase]:Saved the changes" + e.getMessage(), 1, "EQ", 0, 1);
			}

			// Function to check testplans on testplan mapping page
			func_tpmapping(res);
		}		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		ArrayList<String> tagname = new ArrayList<String>();
		this.objBrowser.objTLM.addReport(" [ Report | cleanState ] : Execution  initiated for TP_D_0114B", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0114");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0115");
		tagname.add("tag1");
		tagname.add("tag2");
		Testplan.accessTestplan().deleteTag(tagname);
	}

	/***** Function to check the testplans filtered on testplan mapping**************************************/

	void func_tpmapping(String res)
	{
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		List<WebElement> elemList ;
		// Click on testplan mapping
		String menuitem = "Setup/CheckerServers/TestPlanMapping";
		loop: for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Checker Servers")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				WebElement wb = ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj();
				elemList= ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
						TLM.accessTLM().addReport(	" [ REPORT | Testcase ] : Clicking done on the "+ element.getAttribute("menuitem").trim() + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						break loop;
					}
				}
			}
		}
		HashMap<String,ArrayList<String>>tagsToselect=new HashMap<String,ArrayList<String>>();
		ArrayList<String> subtags = new ArrayList<String>();
		tagsToselect.put("tag1", subtags);
		tagsToselect.put("tag2", subtags);
		Testplan.accessTestplan().selectTagsfromTagsBar(tagsToselect, 1);

		//Validate the testplan names
		int ctr=0;
		String tp1="TP_D_0115";
		String tp2="TP_D_0114";
		WebElement element=ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("tr", element))
		{
			if(elem.getText() != null && elem.getText().contains(tp1) || elem.getText().contains(tp2))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found:",1);
				ctr++;
			}
		}
		if (res.contains("All")) {
			TLM.accessTLM().addReport("Report|Testcase]: Condition for all filter validated", 1, "EQ",
					ctr == 1? 1 : 0, 1);
		}
		else if (res.contains("Any")) {
			TLM.accessTLM().addReport("Report|Testcase]: Condition for Any filter validated", 1, "EQ",
					ctr==2 ? 1 : 0, 1);
		}
	}
	/**************** Function to change filter criteria*****************************************/

	String func(WebElement ele)
	{
		String value = null;
		JavascriptExecutor exe = (JavascriptExecutor) objBrowser.getDriverInstance();
		try {
			TLM.accessTLM().addReport("Report|Testcase]: Clicked on filter options", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
			value = exe	.executeScript("return window.getComputedStyle(arguments[0], ':after').getPropertyValue('content');", ele).toString();
			if (value.equals("none"))
				value = exe.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", ele).toString();

		} catch (Exception ex) {
			value = exe.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", ele).toString();
		}

		return value;
	}
}
