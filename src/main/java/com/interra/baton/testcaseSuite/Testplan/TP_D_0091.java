package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0091 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that new tags are saved according to the order defined");
		attributeMap.put("JIRA_ID", " BTN-28629 + BTN-28461");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0091");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0091(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0091", 1);
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {

				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Create a new tag
		WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (elem1.getAttribute("title").equals("Create a new Tag")) {

				TLM.accessTLM().addReport("Clicked on add tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);

				break;
			}
		}
		// Set name and description for tag
		WebElement pop = ElementParser.accessParser().processElementAsForm("ALERT_POPUP").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("input", pop)) {
			if (eleminner.getAttribute("type").equals("text")
					&& eleminner.getAttribute("data-dojo-attach-point").equals("tagName")) {
				TLM.accessTLM().addReport("Report|Testcase]: Set name of tag ", 1, "EQ",
						WebUtility.accessWebUtility().setElementText(eleminner, "Checktag") == 1 ? 1 : 0, 1);
			}
			if (eleminner.getAttribute("type").equals("text")
					&& eleminner.getAttribute("data-dojo-attach-point").equals("tagDescription")) {
				TLM.accessTLM().addReport("Report|Testcase]: Set description of tag", 1, "EQ",
						WebUtility.accessWebUtility().setElementText(eleminner, "desc") == 1 ? 1 : 0, 1);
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
		// Change the tag order to descending
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (eleminner.getText().equals("Tag Preferences") && eleminner.isDisplayed()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Tag preferences", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
			
		}
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Browser.getBrowserInstance().delay(3);
//		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("i", Elempop)) {
//			if (eleminner.getAttribute("class") != null
//					&& eleminner.getAttribute("class").equals("fa fa-sort-alpha-desc") && eleminner.isDisplayed()) {
//				TLM.accessTLM().addReport("Report|Testcase]: Clicked on descending order icon", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
		

		Browser.getBrowserInstance().getDriverInstance().findElement(
				By.xpath("//i[contains(@class,'fa fa-sort-alpha-asc')]")).click();
		
		Browser.getBrowserInstance().getDriverInstance().findElement(
				By.xpath("//i[contains(@class,'fa fa-sort-alpha-desc')]")).click();
		// Click on save icon
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input", Elempop)) {
			if (elem1.getAttribute("value") != null && elem1.getAttribute("value").equals("Save")) {
				TLM.accessTLM().addReport("Tags saved successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(4);
		// Validate new tag matches the order set
		WebElement element = null;
		List<String> tagname = new ArrayList<String>();
		ArrayList<String> tagdesc = new ArrayList<String>();
		tagname.add("VFormat");
		tagname.add("Standards");
		tagname.add("Scanning");
		tagname.add("Resolution");
		tagname.add("Frame Rate");
		tagname.add("Format");
		tagname.add("Content Type");
		tagname.add("Container");
		tagname.add("Checktag");
		tagname.add("Audio Track");
		taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", taglist)) {
			if (eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("tagListingDiv")) {
				element = eleminner;
				break;
			}
		}
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", element)) {
			if (ele.getText().isEmpty() == false) {
				tagdesc.add(ele.getText());
				System.out.println("Tag desc=  "  +  tagdesc);
			}
		}
		
		System.out.println("TAG NAME  =  " + tagname);
		System.out.println("TAG DESC == " +  tagdesc);
		Boolean res = tagname.equals(tagdesc);
		TLM.accessTLM().addReport("Report|Testcase]: Tags are displayed in order selected", 1, "EQ",
				res.equals(true) ? 1 : 0, 1);

		// Delete the tag
		ArrayList<String> tag = new ArrayList<String>();
		tag.add("testtag");
		Testplan.accessTestplan().deleteTag(tagname);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_D_0091", 1);
	}
}
