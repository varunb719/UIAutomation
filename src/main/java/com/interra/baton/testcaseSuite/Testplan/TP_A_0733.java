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

public class TP_A_0733 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	private Archive objArchive = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user is able to create position slate if any Audio/Video Slate already exists.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0733");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0733(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_0733 ", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0733");
		// Open testplan and go to container settings
		Testplan.accessTestplan().openTestplan("TP_A_0733");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		// Change slate layout settings to override
//		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
//		loop: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
//			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("SlateLayout")) {
//				for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
//					if (elem.getTagName().equals("span") && elem.getText().equals("Inherit")) {
//						this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] :Clicked to open the dropdown", 1,
//								"EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//						break loop;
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
		TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Define Slate Layout");
		
		this.objArchive = new Archive("TESTPLAN_SLATELAYOUT");
		String xpath = this.objArchive.getXPath();

		WebElement eleouter = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//select[@name='segementSelect']"));
		TLM.accessTLM().addReport("[ Report | Testcase ]:  select otion found", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleouter) ==1 ? 1 : 0,1);
		Select select = new Select(eleouter);
		try {

			select.selectByValue("video");
			TLM.accessTLM().addReport("Selected value Video slate ", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Value not found" + e.toString(),1,"EQ", 0,1);
		}
		eleouter = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[@class='addActionButtonSpan']"));
		TLM.accessTLM().addReport("[ Report | Testcase ]: Clicked on add icon", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleouter) == 1 ? 1 : 0, 1);

		// Add a Video slate
		int flag=0;
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		for (WebElement ele_input : ElementParser.accessParser().getListOfElements("input", elem)) {
			if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("Slate name")) {
				TLM.accessTLM().addReport("Report|Testcase]:  Entered slate name", 1, "EQ",
						WebUtility.accessWebUtility().setElementText(ele_input, "Slate1") == 1 ? 1 : 0, 1);
				flag++;
			}
			else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("hh")) {
				TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in hours field", 1, "EQ",
						WebUtility.accessWebUtility().setElementText(ele_input, "11") == 1 ? 1 : 0, 1);
				flag++;
			} 
			else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("mm")) {
				TLM.accessTLM().addReport("Report|Testcase]:  Entered value in min field", 1, "EQ",
						WebUtility.accessWebUtility().setElementText(ele_input, "25") == 1 ? 1 : 0, 1);
				flag++;						
			} 
			else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("ss")) 
			{
				TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in sec field", 1, "EQ",
						WebUtility.accessWebUtility().setElementText(ele_input, "50") == 1 ? 1 : 0, 1);
				flag++;					
			} 
			else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("msec"))
			{
				TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in msec field", 1, "EQ",
						WebUtility.accessWebUtility().setElementText(ele_input, "8") == 1 ? 1 : 0, 1);
				flag++;		
			} 
			if(flag==5)
				break;
		}

		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		String message = null;
		try {
			message = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Values saved", 1, "EQ",
					message.trim().contains("Changes have been saved") ? 1 : 0, 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Values saved" + e.toString(), 1, "EQ", 0, 1);

		}

		//	Add a position slate
		eleouter = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//select[@name='segementSelect']"));
		TLM.accessTLM().addReport("[ Report | Testcase ]:  select otion found", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleouter) ==1 ? 1 : 0,1);
		select = new Select(eleouter);
		try {
			select.selectByValue("position");
			TLM.accessTLM().addReport("Selected value Position of slate ", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Value not found" + e.toString(),1,"EQ", 0,1);
		}
		// Click + icon and enter the values
		eleouter = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[@class='addActionButtonSpan']"));
		TLM.accessTLM().addReport("[ Report | Testcase ]: Clicked on add icon", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleouter) == 1 ? 1 : 0, 1);
		flag=0;
		elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		List<WebElement> list=objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//div[@dojoattachpoint='SlateLayoutItemAddContainer']"));
		WebElement eleslate=list.get(1);
		for (WebElement ele_input : ElementParser.accessParser().getListOfElements("input", eleslate)) {
			if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("Slate name")) {
				TLM.accessTLM().addReport("Report|Testcase]:  Entered slate name", 1, "EQ",
						WebUtility.accessWebUtility().setElementText(ele_input, "slate2") == 1 ? 1 : 0, 1);
				flag++;
			} else
				if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("hh")) {
					TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in field", 1, "EQ",
							WebUtility.accessWebUtility().setElementText(ele_input, "10") == 1 ? 1 : 0, 1);
					flag++;
				} 
				else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("mm")) {
					TLM.accessTLM().addReport("Report|Testcase]:  Entered value in min field", 1, "EQ",
							WebUtility.accessWebUtility().setElementText(ele_input, "5") == 1 ? 1 : 0, 1);
					flag++;
				} 
				else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("ss")) {
					TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in sec field", 1, "EQ",
							WebUtility.accessWebUtility().setElementText(ele_input, "8") == 1 ? 1 : 0, 1);
					flag++;
				} 
				else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("msec")) {
					TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in msec field", 1, "EQ",
							WebUtility.accessWebUtility().setElementText(ele_input, "14") == 1 ? 1 : 0, 1);
					flag++;
				} 
				else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("Duration")) {
					TLM.accessTLM().addReport("Report|Testcase]:  Entered value  in Duration field", 1, "EQ",
							WebUtility.accessWebUtility().setElementText(ele_input, "25") == 1 ? 1 : 0, 1);
					flag++;
				}


			if (flag == 6)
				break;
		}

		// Validate second slate is saved
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		message = null;
		try {
			message = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("Report|Testcase]: Values saved", 1, "EQ",
					message.trim().contains("Changes have been saved") ? 1 : 0, 1);

		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Values saved" + e.toString(), 1, "EQ", 0, 1);

		}
		// Validate both slates are saved
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		list.clear();
		list=objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//div[@dojoattachpoint='SlateLayoutItemAddContainer']"));
		int count=list.size();
		for( WebElement element:objBrowser.getDriverInstance().findElements(By.xpath(xpath + "//input[@title='Slate name']")))
		{
			TLM.accessTLM().addReport("Report|Testcase]:Name validated as:"+element.getAttribute("value"), 1, "EQ",
					element.getAttribute("value").equals("Slate1") || element.getAttribute("value").equals("slate2") ? 1 : 0, 1);
		}
		TLM.accessTLM().addReport("Report|Testcase]: Both slates are present", 1, "EQ", count,2);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0733.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0733");
	}
}

