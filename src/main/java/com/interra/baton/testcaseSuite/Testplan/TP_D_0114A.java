package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0114A {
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
		attributeMap.put("TESTCASE_ID", "TP_D_0114A,TP_D_0115A");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0114A(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_0114A", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0089");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0090");
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		// Tag details
		tagdetail.put("tag1", "for audio");
		tagdetail.put("tag2", "for video");
		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);
		Testplan.accessTestplan().gotoTestplanPage();

		// Apply tags to testplans
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0089", "CheckBox", "ON", "Backward");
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
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0090", "CheckBox", "ON", "Backward");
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
						message.contains("Settings saved Successfully") ? 1 : 0, 1);
			} catch (Exception e) {
				TLM.accessTLM().addReport("Report|Testcase]:Saved the changes" + e.getMessage(), 1, "EQ", 0, 1);
			}
			// Schedule a file and check the filter criteria
			String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression"
					+ File.separator + "Oliver_Data" + File.separator + "Data1" + File.separator + "TestStreams"
					+ File.separator + "MP4Streams" + File.separator + "output.mp4";
			this.objBrowser.objTLM.addReport("This API schedule File/Folder for verification.", 1);
			SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
			Browser.getBrowserInstance().delay(2);
			for (WebElement web : ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
				if (web.getAttribute("title") != null
						&& web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
					web.click();
					this.objBrowser.objTLM.addReport(" Clicked on explore registered locations", 1);
					break;
				}
			}

			Browser.getBrowserInstance().delay(2);
			for (WebElement web : ElementParser.accessParser().getListOfElements("input",
					ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
				if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
					web.sendKeys(path);
					web.sendKeys(Keys.ENTER);
					this.objBrowser.objTLM.addReport("The File or Folder path is set in " + "Search Box  on Right side in BreadCrum.", 1);
					break;
				}

			}
			this.objBrowser.objTLM.addReport("Working for Scheduling  for Verification.", 1);
			Browser.getBrowserInstance().delay(2);
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
			WebElement wb = elementparser.getElementObj();

			WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox", "ON", "Backward");
			// Clicking on the Verification button
			elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
			wb = elementparser.getElementObj();
			WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
			// Check  the filter criteria
			WebElement	webelementpop=check(res);
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "TP_D_0090", "RadioButton", "ON",
					"Backward");
			// Click verify button
			webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
			Folders.accessFolders().clickverifybutton(webelementpop);
			MonitorTask.accessMonitorTask().waitForTaskFinished();

			// Check on reschedule bar
			SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
			WebElement elem = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
			WebUtility.accessWebUtility().editFormElementForLabel(elem, "output.mp4", "CheckBox", "ON", "Backward");
			elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj();
			try
			{
				loop: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", elem)) {
					if (eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("Reschedule")) {
						TLM.accessTLM().addReport("Report|Testcase]:Clicked on dropdown icon to reschedule with", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);

						WebElement inner = ElementParser.accessParser().processElementAsForm("RESCHEDULE_WITH")	.getElementObj();
						for (WebElement element : ElementParser.accessParser().getListOfElements("a", inner)) {
							if (element.getText().equals("Reschedule With") && element.isDisplayed()) {
								TLM.accessTLM().addReport("Report|Testcase]:Clicked on reschedule with", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
								break loop;
							}
						}
					} 
				}
			}
			catch (Exception e) {
				TLM.accessTLM().addReport("Report|Testcase]:Clicked on reschedule with" + e.toString(), 1);
			}
			Browser.getBrowserInstance().delay(4);
			webelementpop=check(res);
			SuiteUtility.accessSuiteUtility().closeBatonPopup();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		ArrayList<String> tagname = new ArrayList<String>();
		this.objBrowser.objTLM.addReport(" [ Report | cleanState ] : Execution  initiated for TP_D_0114A", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0089");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0090");
		tagname.add("tag1");
		tagname.add("tag2");
		Testplan.accessTestplan().deleteTag(tagname);
	}

	// Function to change filtering criteria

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

	// Function to validate the testplans listed after filtering

	WebElement check(String res)
	{
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		HashMap<String,ArrayList<String>>tagsToselect=new HashMap<String,ArrayList<String>>();
		ArrayList<String> subtags = new ArrayList<String>();
		tagsToselect.put("tag1", subtags);
		tagsToselect.put("tag2", subtags);
		Testplan.accessTestplan().selectTagsfromTagsBar(tagsToselect, 1);
		WebElement wbj = ElementParser.accessParser().processElementAsForm("TESTPLAN_TEMPLATE_LISTING").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", wbj))
		{
			if (eleminner.getText().isEmpty() == false)
			{
				subtags.add(eleminner.getText());
			}
		}
		if (res.contains("All")) {
			TLM.accessTLM().addReport("Report|Testcase]: Condition for all filter validated", 1, "EQ",
					subtags.size() == 2 ? 1 : 0, 1);
		}
		else if (res.contains("Any")) {
			TLM.accessTLM().addReport("Report|Testcase]: Condition for Any filter validated", 1, "EQ",
					subtags.size() == 3 ? 1 : 0, 1);
		}
		subtags.clear();
		return webelementpop;
	}
}

