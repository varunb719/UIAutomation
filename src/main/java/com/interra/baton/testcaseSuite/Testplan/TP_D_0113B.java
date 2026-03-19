package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0113B {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	private Archive objArchive = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on reschedule page, schedule page, testplan mapping page and smart folder testplan tags are shown"
				                      + " or hidden according to the testplan page. ");
		attributeMap.put("JIRA_ID", " BTN-26091");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_D_0113B");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0113B(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [Report | executeTestcase ] : Execution initiated for TP_D_0113B", 1);
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		// Tag details
		tagdetail.put("tag1", "for audio");
		// Add the tag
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
		// Select a tag to hide
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().equals("tag1")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag tag1", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(4);
		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (ele_icon.getAttribute("title").equals("Hide Tag(s)") && ele_icon.isEnabled()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Hide tag icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Click on save icon
		Browser.getBrowserInstance().delay(4);
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input", Elempop)) {
			if (elem1.getAttribute("value") != null && elem1.getAttribute("value").equals("Save")) {
				TLM.accessTLM().addReport("Tags saved successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		int flag = 0;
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
					WebElement elem=ElementParser.accessParser().processElementAsForm("SCHEDULE_FILTERTAG").getElementObj();
					for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
						if(eleinner.isDisplayed() && eleinner.getText().trim().equals("tag1"))
						{
                            flag=1;
                            break;
						}
					}
					TLM.accessTLM().addReport("Report|Testcase]: Tag not present on test plan mapping bar", 1, "EQ", flag,0);
					Testplan.accessTestplan().gotoTestplanPage();
					// Make tag visible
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
					// Select a tag to show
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
					// Click on save icon
					for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input", Elempop)) {
						if (elem1.getAttribute("value") != null && elem1.getAttribute("value").equals("Save"))
						{
							TLM.accessTLM().addReport("Tags saved successfully", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
							break;
						}
					}
					Browser.getBrowserInstance().delay(6);
					
					// Check tag is displayed
					flag=0;
					SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
					loop: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a",
							ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
						if (eleminner.getText().trim().equals("Checker Servers")) {
							WebUtility.accessWebUtility().SelectElement_MouseOver(eleminner);
							 wb = ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj();
							 elemList= ElementParser.accessParser().getListOfElements("a", wb);
							for (WebElement ele : elemList) {
								if (null != ele.getAttribute("menuitem") && ele.getAttribute("menuitem").equals(menuitem)) {
									TLM.accessTLM().addReport(	" [ REPORT | Testcase ] : Clicking done on the "+ ele.getAttribute("menuitem").trim() + " .. ",
											1, "EQ", WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
									break loop;
								}
							}
						}
					}
								elem=ElementParser.accessParser().processElementAsForm("SCHEDULE_FILTERTAG").getElementObj();
								for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
									if(eleinner.isDisplayed() && eleinner.getText().trim().equals("tag1"))
									{
			                            flag=1;
			                            break;
									}
								}
								TLM.accessTLM().addReport("Report|Testcase]: Tag  present on test plan mapping bar", 1, "EQ", flag,1);
								
				}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Report | cleanState ] : Execution  initiated for TP_D_0113B", 1);
		tagname.add("tag1");
		Testplan.accessTestplan().deleteTag(tagname);
	}
}
