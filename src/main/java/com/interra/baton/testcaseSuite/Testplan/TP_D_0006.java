package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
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

public class TP_D_0006 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user can rename or delete any user created tag and same can be reflected everywhere.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0006");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0006(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0006", 1);
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		// Tag details
		tagdetail.put("abc", "desc1");
		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);
		Browser.getBrowserInstance().delay(5);

		//Select the created tag and check that rename ,delete icons are enabled
		int flag=0;
		ElementParser elem1=ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS");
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
						WebUtility.accessWebUtility().clickElement(elename) == 1 ?1 :0 ,1);
				break;
			}
		}
		flag=0;
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement ele_icon : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (ele_icon.getAttribute("title").equals("Rename Tag")  && ele_icon.isEnabled() ) {
				flag++;
				TLM.accessTLM().addReport(" Tag enabled"+ele_icon.getAttribute("title"),1);
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on rename icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele_icon) ==1 ? 1:0 , 1);
				break;
			}
		}
		WebElement pop = ElementParser.accessParser().processElementAsForm("MULTISELECTPOPUP").getElementObj();
		for (WebElement ele4 : ElementParser.accessParser().getListOfElements("input", pop)) {
			if ( ele4.getAttribute("type") != null && ele4.getAttribute("type").equals("text")) 
			{
				ele4.sendKeys("abc1");
				break;
			}
		}
		for (WebElement ele : ElementParser.accessParser().getListOfElements("button", pop)) {
			TLM.accessTLM().addReport("Report|Testcase]: Clicked on Rename button ",1 ,"EQ",WebUtility.accessWebUtility().clickElement(ele) ==1 ? 1:0 ,1);
			break;
		}
		// Save the tags
		for (WebElement elemouter : ElementParser.accessParser().getListOfElements("input", Elempop)) {
			if (elemouter.getAttribute("value") != null && elemouter.getAttribute("value").equals("Save")) {
				TLM.accessTLM().addReport("Tags saved successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemouter) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// Validate renamed tag is displayed in tags available on tagbar
		flag=0;
		WebElement elem=ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (ele.getText().equals("abcabc1") && ele.isDisplayed()) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Renamed tag is displayed on tag management bar", 1, "EQ", flag, 1);

		//Validate tag is there while applying to a testplan
		flag=0;
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elemin : ElementParser.accessParser().getListOfElements("div", webelementpop)) {
			if (elemin.getText().trim().equals("abcabc1")) {
				flag=1;
				SuiteUtility.accessSuiteUtility().closeBatonPopup();
				break;
			}
		}

		TLM.accessTLM().addReport("Report|Testcase]: Tag is displayed",1, "EQ",flag , 1);

		//  Tag can be deleted 
		flag=0;
		List<String> listtag=new ArrayList<String>();
		listtag.add("abcabc1");
		Testplan.accessTestplan().deleteTag(listtag);
		Browser.getBrowserInstance().delay(4);
		//Validate tag is no longer present in taglist
		elem=ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();

		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleinner.getText().equals("abcabc1") && eleinner.isDisplayed()) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Tag abcabc1 not visible in taglist ", 1,"EQ",flag,0);

		// Validate tag not displayed to apply to a testplan
		flag=0;
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elemin : ElementParser.accessParser().getListOfElements("div", webelementpop)) {
			if (elemin.getText().trim().equals("abcabc1")) {
				flag=1;
				SuiteUtility.accessSuiteUtility().closeBatonPopup();
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Tag abcabc1 not visible in tags while applying to a testplan ", 1,"EQ",flag,0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0006", 1);
	}
}

