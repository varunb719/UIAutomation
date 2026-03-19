package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0729 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private Archive objArchive = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user is able to define multiple position slate in Frames.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0729");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0729(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_0729 ", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0729");
		// Open testplan and go to container settings
		Testplan.accessTestplan().openTestplan("TP_A_0729");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		// Change slate layout settings to override
//		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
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
				WebUtility.accessWebUtility().clickElement(eleouter) ==1 ? 1 : 0,1);
		Select select = new Select(eleouter);
		try {

			select.selectByValue("position");
			TLM.accessTLM().addReport("Selected value Position of slate ", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Value not found" + e.toString(),1,"EQ", 0,1);
		}
		// Select unit as frames
		WebElement elemformat = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//select[@name='formatSelect']"));
		TLM.accessTLM().addReport("[ Report | Testcase ]:  select otion found", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(elemformat) ==1 ? 1 : 0,1);
		select = new Select(elemformat);
		try
		{
		select.selectByValue("frame");
		TLM.accessTLM().addReport("Selected Format frames ", 1);
		}
		catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Value not found" + e.toString(),1,"EQ", 0,1);
		}
		// Add two slates
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (eleinner.getAttribute("class") != null 	&& eleinner.getAttribute("class").equals("addActionButtonSpan"))
			{
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on add icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
				break;
			}
}
		String[] values=new String[]{"abc","10","5","slate2","20","2"};
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		int ctr=0;
		flag=0;
		outer: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", elem)) {
			if (eleminner.getAttribute("dojoattachpoint") != null && eleminner.getAttribute("dojoattachpoint").equals("SlateLayoutItemAddContainer") && eleminner.isDisplayed())
			{
				flag++;
				TLM.accessTLM().addReport("Entering value for slate"+flag,1);
		
				for (WebElement ele_input : ElementParser.accessParser().getListOfElements("input", eleminner))
				{
					if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("Slate name")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered slate name as :"+ values[ctr], 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
						ctr++;
					}
					else if(ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("Frames"))
					{
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value  as frame length :"+values[ctr], 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
                       ctr++;					
                      }
					else if(ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("Start Time"))
					{
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value  as Start time :"+values[ctr], 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, values[ctr]) == 1 ? 1 : 0, 1);
                       ctr++;					
                      }
				}
				if(flag==2)
					break outer;
			}
		}
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		String message = null;
		try {
			message = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Values saved", 1, "EQ",
					message.trim().contains("Changes have been saved") ? 1 : 0, 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Values saved" + e.toString(), 1, "EQ", 0, 1);

		}
		WebUtility.accessWebUtility().refreshBrowser();
		Testplan.accessTestplan().openTestplan("TP_A_0729");
		// Validate values saved
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		List<WebElement> list=objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//input[@title='Slate name']"));
		List<WebElement> frames= objBrowser.getDriverInstance().findElements(By.xpath("//input[@title='Frames']"));
		for( WebElement element:list)
			TLM.accessTLM().addReport("Report|Testcase]:Name validated as:"+element.getAttribute("value"), 1, "EQ",
					element.getAttribute("value").equals("abc") || element.getAttribute("value").equals("slate2") ? 1 : 0, 1);
		for(WebElement element: frames)
			TLM.accessTLM().addReport("Report|Testcase]:Duration validated as:"+element.getAttribute("value"), 1, "EQ",
					element.getAttribute("value").equals("5") || element.getAttribute("value").equals("2") ? 1 : 0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0729",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0729");
}
}

					
