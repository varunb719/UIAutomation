package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0731 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private Archive objArchive = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that proper error message is displayed if user creates position slate with an existing slate ID.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0731");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0731(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_0731 ", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0731");
		// Open testplan and go to container settings
		Testplan.accessTestplan().openTestplan("TP_A_0731");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		// Change slate layout settings to override
//		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS")
//				.getElementObj();
//		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
//			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("SlateLayout")) {
//				for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
//					if (elem.getTagName().equals("span") && elem.getText().equals("Inherit")) {
//						this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] :Clicked to open the dropdown", 1,
//								"EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//						break outer;
//					}
//				}
//
//			}
//		}
//		elementparser1 = ElementParser.accessParser().processElementAsForm("DEINTERLACING_METHOD_DROPDPOWN");
//		wb = elementparser1.getElementObj();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
//			if (elem.getText() != null && elem.getText().equals("Override")) {
//				flag++;
//				TLM.accessTLM().addReport("Report|Testcase]: Clicked on override option", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//				break;
//			}
//
//		}
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define Slate Layout");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		// Change define parameter to position of slate
		this.objArchive = new Archive("TESTPLAN_SLATELAYOUT");
		String xpath = this.objArchive.getXPath();
		WebElement eleouter = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//select[@name='segementSelect']"));
		TLM.accessTLM().addReport("[ Report | Testcase ]:  select otion found", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleouter) == 1 ? 1 : 0, 1);
		Select select = new Select(eleouter);
		try {

			select.selectByValue("position");
			TLM.accessTLM().addReport("Selected value Position of slate ", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Value not found" + e.toString(), 1, "EQ", 0, 1);
		}
		// Select unit as frames
		WebElement elemformat = objBrowser.getDriverInstance()
				.findElement(By.xpath(xpath + "//select[@name='formatSelect']"));
		TLM.accessTLM().addReport("[ Report | Testcase ]:  select otion found", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(elemformat) == 1 ? 1 : 0, 1);
		select = new Select(elemformat);
		try {
			select.selectByValue("frame");
			TLM.accessTLM().addReport("Selected Format frames ", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Value not found" + e.toString(), 1, "EQ", 0, 1);
		}
		// Add two slates
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleinner.getAttribute("class") != null
					&& eleinner.getAttribute("class").equals("addActionButtonSpan")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		flag = 0;
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Define", "Edit", "SL12", "Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Define", "Edit", "12", "Forward", 2);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Define", "Edit", "5", "Forward", 3);
		// Second slate
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Define", "Edit", "SL12", "Forward", 4);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Define", "Edit", "5", "Forward", 5);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(elem, "Define", "Edit", "4", "Forward", 6);
		Browser.getBrowserInstance().setAPIStepMark(1);
		// Validate error message comes up
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
try
{
		elem = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		if (elem.getText().contains("Error: Slate(s) are not unique")) {
			flag = 1;
		}
		TLM.accessTLM().addReport("Report|Testcase]: Error reported and slates not saved", 1, "EQ", flag, 1);
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("closeButtonNode")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on close button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
		}
}
catch(Exception ex) {
	TLM.accessTLM().addReport("Report|Testcase]:"+ex.toString(), 1);
}
		List<WebElement>icon= objBrowser.getDriverInstance().findElements(By.xpath(xpath+"//td[@dojoattachpoint='RemoveLayoutControl']"));
		for(WebElement e: icon)
		{
		TLM.accessTLM().addReport("Report| Testcase]: Clicked on delete icon for  slate", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(e) ==1 ? 1 : 0,1);
	}
		TLM.accessTLM().addReport("[ Report | Testcase ]:  select otion found", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(elemformat) == 1 ? 1 : 0, 1);
		select = new Select(elemformat);
		try {
			select.selectByValue("timecode");
			TLM.accessTLM().addReport("Selected Format timecode ", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Value not found" + e.toString(), 1, "EQ", 0, 1);
		}
		
		// Add two slates with same name
		 elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
			for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
				if (eleinner.getAttribute("class") != null
						&& eleinner.getAttribute("class").equals("addActionButtonSpan")) {
					TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
					TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
					break;
				}
			}
			int ctr=0,flag=0;
			elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
			String[] values=new String[]{"slate2","10","02","05","14","08","slate2","03","08","12","04","09"}; 
			outer: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", elem)) {
				if (eleminner.getAttribute("dojoattachpoint") != null && eleminner.getAttribute("dojoattachpoint").equals("SlateLayoutItemAddContainer") && eleminner.isDisplayed())
				{
					flag++;
					TLM.accessTLM().addReport("Entering value for slate"+flag,1);
					for (WebElement ele_input : ElementParser.accessParser().getListOfElements("input", eleminner)) {
						if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("Slate name")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered slate name"+values[ctr], 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
							ctr++;
						} else
							if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("hh")) {
								TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in field"+values[ctr], 1, "EQ",
										WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
								ctr++;
							} 
							else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("mm")) {
								TLM.accessTLM().addReport("Report|Testcase]:  Entered value in min field"+values[ctr], 1, "EQ",
										WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
								ctr++;
							} 
							else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("ss")) {
								TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in sec field"+values[ctr], 1, "EQ",
										WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
								ctr++;
							} 
							else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("msec")) {
								TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in msec field"+values[ctr], 1, "EQ",
										WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
								ctr++;
							} 
							else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("Duration")) {
								TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in Duration field"+values[ctr], 1, "EQ",
										WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
								ctr++;
							}
					}

					if (flag == 2)
						break outer;
				}
			}
			flag=0;
             // Validate error comes up in timecode format
			Browser.getBrowserInstance().setAPIStepMark(1);
			Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
			try
			{
					elem = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
					if (elem.getText().contains("Error: Slate(s) are not unique")) {
						flag = 1;
					}
					TLM.accessTLM().addReport("Report|Testcase]: Error reported and slates not saved", 1, "EQ", flag, 1);
					for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", elem)) {
						if (eleminner.getAttribute("data-dojo-attach-point") != null
								&& eleminner.getAttribute("data-dojo-attach-point").equals("closeButtonNode")) {
							TLM.accessTLM().addReport("Report|Testcase]: Clicked on close button", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
							break;
						}
					}
			}
			catch(Exception ex) {
				TLM.accessTLM().addReport("Report|Testcase]:"+ex.toString(), 1);
			}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0731.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0731");
	}
}
