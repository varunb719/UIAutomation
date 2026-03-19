package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0113A {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	private Archive objArchive = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on reschedule page, schedule page, testplan mapping page and smart folder testplan tags are shown or"
				+ " hidden according to the testplan page. ");
		attributeMap.put("JIRA_ID", " BTN-26091");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_D_0113A");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0113A(Browser browser) {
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
		TLM.accessTLM().addReport(" [Report | executeTestcase ] : Execution initiated for TP_D_0113A", 1);
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		/***  Tag details  ***/
		tagdetail.put("tag1", "for audio");
		/*** Add the tag  ***/
		Testplan.accessTestplan().createTag(tagdetail);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS");
		WebElement tagbar = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", tagbar)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {
				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		/***   Select a tag to hide  ***/
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().equals("tag1")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag tag1", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(4);
		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("img", Elempop)) {
			if (ele_icon.getAttribute("title").equals("Hide Tag(s)") && ele_icon.isEnabled()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Hide tag icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/***  Click on save icon  ***/
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Save");
		/*** Check tag is hidden while scheduling file   ***/
		String path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator + "Baton Regression"
				+ File.separator + "Oliver_Data" + File.separator + "Data1" + File.separator + "TestStreams"
				+ File.separator + "MP4Streams" + File.separator + "output.mp4";
		TLM.accessTLM().addReport("This API schedule File/Folder for verification.", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("title") != null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")) {
				web.click();
				TLM.accessTLM().addReport(" Clicked on explore registered locations", 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")) {
				web.sendKeys(path);
				web.sendKeys(Keys.ENTER);
				TLM.accessTLM().addReport("The File or Folder path is set in " + "Search Box  on Right side in BreadCrum.", 1);
				break;
			}

		}
		TLM.accessTLM().addReport("Working for Scheduling  for Verification.", 1);
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("SCHEDULE");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name", "CheckBox", "ON", "Backward");
		/*** Clicking on the Verification button   ***/
		elementparser = ElementParser.accessParser().processElementAsForm("FOLDERBUTTON");
		wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "verifyBtnDom");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "MP4 Test Plan", "RadioButton", "ON","Backward");
		/***  Click verify button   ***/
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Folders.accessFolders().clickverifybutton(webelementpop);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/***  Check tag is hidden in reschedule file ***/
		reschedule_tag();
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		/***  Make the tag visible  ***/
		Testplan.accessTestplan().gotoTestplanPage();
		tagbar = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("div", tagbar)) {
			if (ele.getAttribute("title").equals("Manage Tags"))
			{
				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		/***  Select a tag to show  ***/
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().equals("tag1"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag tag1", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(4);
		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (ele_icon.getAttribute("title").equals("Show Tag(s)") && ele_icon.isEnabled()) 
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Show tag icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/***   Click on save icon  ***/
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Save");
		Browser.getBrowserInstance().delay(6);

		/***   Check on the schedule page  ***/
		Browser.getBrowserInstance().setAPIStepMark(1);
		Folders.accessFolders()	.scheduleTask(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation() + File.separator + "Baton"
				+ File.separator + "Baton Customer" + File.separator + "JIRA" + File.separator + "Bayerischer Rundfunk" + File.separator + "BTN-28670" +
				File.separator	+ "NET-02365 - BR" + File.separator + "151215EXMM00780_P12_FAIL.mxf",
				"Material eXchange Format (MXF) Test Plan", "Normal");

		func(1, "visible");
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		/***    Check for reschedule  ***/
		reschedule_tag();
		func(1, "visible");
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Report | cleanState ] : Execution  initiated for TP_D_0113A", 1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		tagname.add("tag1");
		Testplan.accessTestplan().deleteTag(tagname);

	}
	/************************** Function to check tag is hidden/visible*********************************************************/
	void func(int ctr, String state) {
		int flag = 1;
		this.objArchive = new Archive("SCHEDULE_FILTERTAG");
		String xpath = this.objArchive.getXPath();
		if (objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//span[normalize-space(text())='tag1']")).size() == 0)
		{
			if(objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//img[@data-dojo-attach-point='rightIcon']")).size()>0)
				objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//img[@data-dojo-attach-point='rightIcon']")).click();
			if (objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//span[normalize-space(text())='tag1']")).size() == 0) 
			{
				flag = 0;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]:Tag " + state, 1, "EQ", ctr == flag ? 1 : 0, 1);
	}
	/****************************Function to reschedule a file************************************************************/
	public void reschedule_tag() {

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		WebElement elem = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(elem, "output.mp4", "CheckBox", "ON", "Backward");
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj();
		loop: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleminner.getAttribute("name") != null && eleminner.getAttribute("name").equals("Reschedule")) {
				TLM.accessTLM().addReport("Report|Testcase]:Clicked on dropdown icon to reschedule with", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				try {
					WebElement inner = ElementParser.accessParser().processElementAsForm("RESCHEDULE_WITH")
							.getElementObj();
					for (WebElement element : ElementParser.accessParser().getListOfElements("a", inner)) {
						if (element.getText().equals("Reschedule With") && element.isDisplayed()) {
							TLM.accessTLM().addReport("Report|Testcase]:Clicked on reschedule with", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
							break loop;
						}
					}
				} catch (Exception e) {
					TLM.accessTLM().addReport("Report|Testcase]:Clicked on reschedule with" + e.toString(), 1);
				}
			}
		}
		Browser.getBrowserInstance().delay(4);
	}
}
