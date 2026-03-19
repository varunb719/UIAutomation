package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0104 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that able to hide any tag (parent and child) ");
		attributeMap.put("JIRA_ID", " BTN-26091");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0104,TP_D_0105");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0104(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0104", 1);
		Testplan.accessTestplan().gotoTestplanPage();
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS");
		WebElement taglist = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {

				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		// Select a tag to hide
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().equals("Standards")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag Standards", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
//		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("img", Elempop)) {
		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (ele_icon.getAttribute("title").equals("Hide Tag(s)") && ele_icon.isEnabled()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Hide tag icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
				break;
			}
		}
		WebElement element = null;
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", Elempop)) {
			if (eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("containerNode")
					&& eleminner.getAttribute("role") != null && eleminner.getAttribute("role").equals("group")) {
				element = eleminner;
				break;
			}
		}
		List<WebElement> tags = new ArrayList<WebElement>();
		tags = ElementParser.accessParser().getListOfChildElements(element);
		outer: for (WebElement el : tags) {
			if (el.getText().equals("Scanning")) {
				for (WebElement eleinner : ElementParser.accessParser().getListOfElements("img", el)) {
					if (eleinner.getAttribute("data-dojo-attach-point") != null
							&& eleinner.getAttribute("data-dojo-attach-point").equals("expandoNode")) {
						eleinner.click();
						break outer;
					}
				}
			}
		}
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().equals("Progressive")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag under Scanning", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}
		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (ele_icon.getAttribute("title").equals("Hide Tag(s)") && ele_icon.isEnabled()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Hide tag icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
				break;
			}
		}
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
					SuiteUtility.accessSuiteUtility().verifyToastContent("Changes saved successfully"), 1);
//			message.contains("") ? 1 : 0
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]:Saved the changes" + e.getMessage(), 1, "EQ", 0, 1);
		}

		// Validate the tag is hidden on tag management bar
		int flag = 0;
//		taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
//		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", taglist)) {
//			if (eleinner.getText().equals("8") && eleinner.isDisplayed()) {
//				flag++;
//			} else if (eleinner.getText().equals("Scanning")) {
//				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
//				actions.moveToElement(eleinner).perform();
//				actions.keyDown(Keys.LEFT_CONTROL);
//				loop: for (WebElement wbchild : ElementParser.accessParser()
//						.getListOfFollowingSiblingElements(eleinner)) {
//
//					for (WebElement elemchild : ElementParser.accessParser().getListOfElements("span", wbchild)) {
//						if (elemchild.getText().trim().equals("Progressive")) {
//							flag++;
//							break loop;
//						}
//					}
//				}
//			}
//			if (flag == 2) {
//				break;
//			}
//		}
		flag =0;
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[contains(text(),'Standards')]")).size()>0)
			flag++;
		
		WebElement we = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(text(),'Scanning')]"));
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.moveToElement(we).perform();
		actions.keyDown(Keys.LEFT_CONTROL);
		
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[contains(text(),'Progressive')]")).size()>0)
			flag++;
		
		TLM.accessTLM().addReport("Report|Testcase]:  tag is hidden from tag management bar", 1, "EQ", flag, 0);

		// TP_D_105
		taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {

				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		tags.clear();
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", Elempop)) {
			if (eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("containerNode")
					&& eleminner.getAttribute("role") != null && eleminner.getAttribute("role").equals("group")) {
				element = eleminner;
				break;
			}
		}
		tags = ElementParser.accessParser().getListOfChildElements(element);
		outer: for (WebElement el : tags)
		// Get the inner tags under Scanning tag
		{
			if (el.getText().equals("Scanning")) {
				for (WebElement eleinner : ElementParser.accessParser().getListOfElements("img", el)) {
					if (eleinner.getAttribute("data-dojo-attach-point") != null
							&& eleinner.getAttribute("data-dojo-attach-point").equals("expandoNode")) {
						eleinner.click();
						break outer;
					}
				}
			}
		}
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		// Select a tag to show
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().equals("Standards")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag Standards", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Click on show
//		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("img", Elempop)) {
//			if (ele_icon.getAttribute("title").equals("Show Tag(s)") && ele_icon.isEnabled()) {
//				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Show tag icon", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(@class,'unhidetag')]")));
		// Select tag under Scanning tag
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elename : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elename.getText().trim().equals("Progressive")) {
				TLM.accessTLM().addReport("Report|Testcase]: Selected tag under Scanning", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}
//		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("img", Elempop)) {
//			if (ele_icon.getAttribute("title").equals("Show Tag(s)") && ele_icon.isEnabled()) {
//				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Show tag icon", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(ele_icon) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(@class,'unhidetag')]")));

		// Click on save icon
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input", Elempop)) {
			if (elem1.getAttribute("value") != null && elem1.getAttribute("value").equals("Save")) {
				TLM.accessTLM().addReport("Tags saved successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(4);
		// Validate tags are present on tag managemnet bar
		flag = 0;
//		taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
//		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", taglist)) {
//			if (eleinner.getText().equals("Standards") && eleinner.isDisplayed()) {
//				flag++;
//			} else if (eleinner.getText().equals("Scanning")) {
//				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
//				actions.moveToElement(eleinner).perform();
//				actions.keyDown(Keys.LEFT_CONTROL);
//				loop: for (WebElement wbchild : ElementParser.accessParser()
//						.getListOfFollowingSiblingElements(eleinner)) {
//
//					for (WebElement elemchild : ElementParser.accessParser().getListOfElements("span", wbchild)) {
//						if (elemchild.getText().trim().equals("Progressive")) {
//							flag++;
//							break loop;
//						}
//					}
//				}
//			}
//			if (flag == 2) {
//				break;
//			}
//		}
		if(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(text(),'Standards')]")).isDisplayed())
			flag++;
		
		we = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(text(),'Scanning')]"));
		actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.moveToElement(we).perform();
		actions.keyDown(Keys.LEFT_CONTROL);
		
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[contains(text(),'Progressive')]")).size()>0)
			flag++;
		
		TLM.accessTLM().addReport("Report|Testcase]:  tag is visible from tag management bar", 1, "EQ", flag, 2);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0104", 1);
	}
}
