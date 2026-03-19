package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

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

public class TP_A_0726 {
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
		attributeMap.put("SCENARIO", "<Verify that user is able to define position slate in terms of SMPTE timecode"
				+ "Verify that user is able to edit an already created position slate.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_A_0726,TP_A_0735");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0726(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_0726 ", 1);

		try {			
			SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PLANNER");
			 SuiteUtility.accessSuiteUtility().waitForPageLoading();
			 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
				TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
				TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
				WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
				WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
				WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
				WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
				DescriptionValues.put("Name:", "TP_A_0726");
				DescriptionValues.put("Summary:", "Test Plan From Scratch");
				DescriptionValues.put("Description:", "Test Plan Description");
				WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
				WorkflowstageAndDescription.put("Description", DescriptionValues);
				TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
				ArrayList<String> arr1 = new ArrayList<String>();
				ArrayList<String> arr2 = new ArrayList<String>();
				ArrayList<String> arr3 = new ArrayList<String>();
				ArrayList<String> arr4 = new ArrayList<String>();
				ArrayList<String> arr5 = new ArrayList<String>();
				arr1.add("Containers");
				arr2.add("Elementary Video Formats");
				arr3.add("Elementary Audio Formats");
				ElementeryFormats.put("Containers",arr1);
				ElementeryFormats.put("Elementary Video Formats",arr2);
				ElementeryFormats.put("Elementary Audio Formats",arr3);
				Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		} catch(Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in importing test plan. ", 1);
		}
		
		// Open testplan and go to container settings
		Testplan.accessTestplan().openTestplan("TP_A_0726");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		// Change slate layout settings to override
//		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
//	     loop: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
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
	     TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Define Slate Layout");
		// Set value as define option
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
		// Click + icon and enter the values
		eleouter = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[@class='addActionButtonSpan']"));
		TLM.accessTLM().addReport("[ Report | Testcase ]: Clicked on add icon", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleouter) == 1 ? 1 : 0, 1);
		eleouter = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		outer: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", eleouter)) {
			if (eleminner.getAttribute("class") != null
					&& eleminner.getAttribute("class").equals("dijitReset dijitInputField dijitInputContainer")
					&& eleminner.isDisplayed()) {
				for (WebElement ele_input : ElementParser.accessParser().getListOfElements("input", eleminner)) {
					if (ele_input.getAttribute("title") != null
							&& ele_input.getAttribute("title").equals("Slate name")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered slate name", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, "abc") == 1 ? 1 : 0, 1);
						flag++;
						break;
					} else
						if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("hh")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered value 03 in field", 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input, "03") == 1 ? 1 : 0, 1);
							flag++;
							break;
						} else if (ele_input.getAttribute("title") != null
								&& ele_input.getAttribute("title").equals("mm")) {
							TLM.accessTLM().addReport("Report|Testcase]:  Entered value 3 in min field", 1, "EQ",
									WebUtility.accessWebUtility().setElementText(ele_input, "03") == 1 ? 1 : 0, 1);
							flag++;
							break;
						} else
							if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("ss")) {
								TLM.accessTLM().addReport("Report|Testcase]:  Entered value 1 in sec field", 1, "EQ",
										WebUtility.accessWebUtility().setElementText(ele_input, "01") == 1 ? 1 : 0, 1);
								flag++;
								break;
							} else if (ele_input.getAttribute("title") != null
									&& ele_input.getAttribute("title").equals("msec")) {
								TLM.accessTLM().addReport("Report|Testcase]:  Entered value 9 in msec field", 1, "EQ",
										WebUtility.accessWebUtility().setElementText(ele_input, "9") == 1 ? 1 : 0, 1);
								flag++;
								break;
							} else if (ele_input.getAttribute("title") != null
									&& ele_input.getAttribute("title").equals("Duration")) {
								TLM.accessTLM().addReport("Report|Testcase]:  Entered value 10 in Duration field", 1, "EQ",
										WebUtility.accessWebUtility().setElementText(ele_input, "10") == 1 ? 1 : 0, 1);
								flag++;
								break;
							}
					if (flag == 6)
						break outer;
				}
			}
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
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
         Browser.getBrowserInstance().delay(5);
		// Validate values saved
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		WebElement elename = objBrowser.getDriverInstance()	.findElement(By.xpath(xpath + "//input[@title='Slate name']"));
		TLM.accessTLM().addReport("Report|Testcase]:Name validated as abc", 1, "EQ",
				elename.getAttribute("value").equals("abc") ? 1 : 0, 1);

		elename = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//input[@title='hh']"));
		TLM.accessTLM().addReport("Report|Testcase] Hour validated for start time ", 1, "EQ",
				elename.getAttribute("value").equals("03") ? 1 : 0, 1);

		elename = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//input[@title='mm']"));

		TLM.accessTLM().addReport("Report|Testcase]:Minutevalue  validated", 1, "EQ",
				elename.getAttribute("value").equals("03") ? 1 : 0, 1);

		elename = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//input[@title='ss']"));

		TLM.accessTLM().addReport("Report|Testcase]:Second value  validated ", 1, "EQ",
				elename.getAttribute("value").equals("01") ? 1 : 0, 1);

		elename = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//input[@title='msec']"));

		TLM.accessTLM().addReport("Report|Testcase]:MilliSecond value  validated ", 1, "EQ",
				elename.getAttribute("value").equals("9") ? 1 : 0, 1);

		elename = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//input[@title='Duration']"));
		TLM.accessTLM().addReport("Report|Testcase]:Duration validated ", 1, "EQ",
				elename.getAttribute("value").equals("10") ? 1 : 0, 1);
		
		/***** TP_A_735**///////
		elename = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//input[@title='ss']"));
		TLM.accessTLM().addReport("Report|Testcase]: Replaced value for second as 10",1, "EQ",
				                  WebUtility.accessWebUtility().setElementText(elename, "10") == 1 ? 1 : 0, 1);
		elename = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//input[@title='Duration']"));
		TLM.accessTLM().addReport("Report|Testcase]:Durationreplaced to 30 ", 1, "EQ",
				 WebUtility.accessWebUtility().setElementText(elename, "30") == 1 ? 1 : 0, 1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		// Validate the edited values
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
         Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
		elename = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//input[@title='Duration']"));
		TLM.accessTLM().addReport("Report|Testcase]:Duration validated ", 1, "EQ",
				elename.getAttribute("value").equals("30") ? 1 : 0, 1);
		
		elename = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//input[@title='ss']"));

		TLM.accessTLM().addReport("Report|Testcase]:Second value  validated ", 1, "EQ",
				elename.getAttribute("value").equals("10") ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0726.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0726");
	}
}
