package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0108 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that sorting is working fine for new added tag");
		attributeMap.put("JIRA_ID", " BTN-26091");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0108");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0108(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_00108", 1);
		HashMap<String, String> tagdetail = new HashMap<String, String>();

		// Create tag
		tagdetail.put("133gfd", "for audio");
		tagdetail.put("abc", "for audio");

		// Add the tag
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().createTag(tagdetail);
          //  Set tag order to descending 
		WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		loop: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", Elempop)) 
		{
			if (eleminner.getText().equals("Tag Preferences") && eleminner.isDisplayed()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Tag preferences", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
				for (WebElement eleinner : ElementParser.accessParser().getListOfElements("i", Elempop))
				{
					if (eleinner.getAttribute("class") != null
							&& eleinner.getAttribute("class").contains("fa fa-sort-alpha-desc")
							&& eleinner.isDisplayed())
					{
						TLM.accessTLM().addReport("Report|Testcase]: Clicked on descending order icon", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
						break loop;
					}
				}
			}
		}
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input", Elempop)) 
		{
			if (elem1.getAttribute("value") != null && elem1.getAttribute("value").equals("Save"))
			{
				TLM.accessTLM().addReport("Tags saved successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(4);
		// Validate tags are displayed in descending order
		List<String> tagname = new ArrayList<String>();
//		tagname.add("Workflow");
		tagname.add("VFormat");
		tagname.add("Standards");
		tagname.add("Scanning");
		tagname.add("Resolution");
		tagname.add("Frame Rate");
		tagname.add("Format");
		tagname.add("Content Type");
		tagname.add("Container");
		tagname.add("Audio Track");
		tagname.add("abc");
		tagname.add("133gfd");
		validate(tagname);

		// Change order to ascending
		WebElement taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", taglist)) {
			if (elem.getAttribute("title").equals("Manage Tags"))
			{
			TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		loop: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", Elempop))
		{
			if (eleminner.getText().equals("Tag Preferences") && eleminner.isDisplayed())
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Tag preferences", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
				for (WebElement eleinner : ElementParser.accessParser().getListOfElements("i", Elempop))
				{
					if (eleinner.getAttribute("class") != null
							&& eleinner.getAttribute("class").contains("fa fa-sort-alpha-asc")
							&& eleinner.isDisplayed()) 
					{
						TLM.accessTLM().addReport("Report|Testcase]: Clicked on ascending order icon", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
						break loop;
					}
				}
			}
		}
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input", Elempop))
		{
			if (elem1.getAttribute("value") != null && elem1.getAttribute("value").equals("Save"))
			{
				TLM.accessTLM().addReport("Tags saved successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(4);
		Collections.reverse(tagname);
		validate(tagname);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		ArrayList<String> tagname = new ArrayList<String>();
		this.objBrowser.objTLM.addReport(" [ Report | cleanState ] : Execution  initiated for TP_D_0108", 1);
		tagname.add("abc");
		tagname.add("133gfd");
		Testplan.accessTestplan().deleteTag(tagname);
	}

	/*************** Function to validate tag order on testplan page ************************************/
	void validate(List<String> tags)
	{
		ArrayList<String> tagdesc = new ArrayList<String>();
		WebElement element = null;
		WebElement taglist = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", taglist)) {
			if (eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("tagListingDiv")) {
				element = eleminner;
				break;
			}
		}
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", element)) {
			if (ele.getText().isEmpty() == false)
			{
				tagdesc.add(ele.getText());
			}
		}
		System.out.println(tagdesc);
		System.out.println(tags);
		Boolean res = tags.equals(tagdesc);
		System.out.println("res =  " + res);
		TLM.accessTLM().addReport("Report|Testcase]: Tags are displayed in order selected", 1, "EQ",
				res.equals(true) ? 1 : 0, 1);
		
		tagdesc.clear();

	}
}
