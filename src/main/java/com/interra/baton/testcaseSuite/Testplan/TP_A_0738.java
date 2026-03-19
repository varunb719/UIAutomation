package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0738 {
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
		attributeMap.put("SCENARIO",
				"<Verify that proper error is displayed in the fields while defining position slate if incorrect values are entered..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0738");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0738(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_0738 ", 1);
		//Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0738");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
			TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
			TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
			WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
			WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
			WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
			WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
			DescriptionValues.put("Name:", "TP_A_0738");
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
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		// Open testplan and go to container settings
		Testplan.accessTestplan().openTestplan("TP_A_0738");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Container settings");
//		// Change slate layout settings to override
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
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define Slate Layout");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		// Set value as define option
		this.objArchive = new Archive("TESTPLAN_SLATELAYOUT");
		String xpath = this.objArchive.getXPath();
		WebElement eleouter = objBrowser.getDriverInstance()
				.findElement(By.xpath(xpath + "//select[@name='segementSelect']"));
		TLM.accessTLM().addReport("[ Report | Testcase ]:  select otion found", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleouter) == 1 ? 1 : 0, 1);
		Select select = new Select(eleouter);
		try {

			select.selectByValue("position");
			TLM.accessTLM().addReport("Selected value Position of slate ", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]: Value not found" + e.toString(), 1, "EQ", 0, 1);
		}
		// Click + icon and enter the values
		eleouter = objBrowser.getDriverInstance().findElement(By.xpath(xpath + "//span[@class='addActionButtonSpan']"));
		TLM.accessTLM().addReport("[ Report | Testcase ]: Clicked on add icon", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(eleouter) == 1 ? 1 : 0, 1);
		eleouter = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
		String tooltip = null;
		outer: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("div", eleouter)) {
			if (eleminner.getAttribute("class") != null
					&& eleminner.getAttribute("class").equals("dijitReset dijitInputField dijitInputContainer")
					&& eleminner.isDisplayed()) {
				for (WebElement ele_input : ElementParser.accessParser().getListOfElements("input", eleminner)) {
					if (ele_input.getAttribute("title") != null
							&& ele_input.getAttribute("title").equals("Slate name")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered slate name", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, "  @") == 1 ? 1 : 0, 1);
						flag++;
						try {
							Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
							actions.moveToElement(ele_input).perform();
							Browser.getBrowserInstance().delay(3);
							// Validate error message for name
							tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
							TLM.accessTLM().addReport("Report|Testcase]: error message validated for invalid slate name  :", 1, "EQ",
									tooltip.equals("Invalid Slate name") ? 1 : 0, 1);
						} 
						catch (Exception e) {
							TLM.accessTLM().addReport("Report|Testcase]: error messgae validated" + e.toString(), 1);
						}
						break;
					} 
					else
						if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("hh")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value 111 in  hour field", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, "111") == 1 ? 1 : 0, 1);
						flag++;
						try {
							Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
							actions.moveToElement(ele_input).perform();
							Browser.getBrowserInstance().delay(3);
							// Validate error message
							tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
							TLM.accessTLM().addReport("Report|Testcase]: error message validated for invalid time entry in hh field  :",1, "EQ", 
									tooltip.equals("Invalid hh value.") ? 1 : 0, 1);
							WebElement e = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
							for (WebElement eleinner : ElementParser.accessParser().getListOfElements("input",
									ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj())) 
							{
								if (eleinner.getAttribute("class") != null && eleinner.getAttribute("class")
												.equals("dijitReset dijitInputField dijitValidationIcon dijitValidationInner")
										&& eleinner.getAttribute("value") != null
										&& eleinner.getAttribute("value").equals("Χ ") && eleinner.isDisplayed()) {
									eleinner.click();
									break;
								}
							}
						}
						catch (Exception e) {
							TLM.accessTLM().addReport("Report|Testcase]: error messgae validated" + e.toString(), 1);
						}
						break;
					} 
						else if (ele_input.getAttribute("title") != null&& ele_input.getAttribute("title").equals("mm"))
						{
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value h in min field", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, "h") == 1 ? 1 : 0, 1);
						flag++;
						try {
							Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
							actions.moveToElement(ele_input).perform();
							Browser.getBrowserInstance().delay(3);
							// Validate error message
							tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
							TLM.accessTLM().addReport("Report|Testcase]: error message validated for invalid min. value  :", 1, "EQ",
									tooltip.equals("Invalid mm value.") ? 1 : 0, 1);
							WebElement e = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
							for (WebElement eleinner : ElementParser.accessParser().getListOfElements("input",
									ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj())) {
								if (eleinner.getAttribute("class") != null	&& eleinner.getAttribute("class")
												.equals("dijitReset dijitInputField dijitValidationIcon dijitValidationInner")
										&& eleinner.getAttribute("value") != null
										&& eleinner.getAttribute("value").equals("Χ ") && eleinner.isDisplayed()) {
									eleinner.click();
									break;
								}
							}
						} 
						catch (Exception e) {
							TLM.accessTLM().addReport("Report|Testcase]: error messgae validated" + e.toString(), 1);
						}
						break;
					} 
						else if (ele_input.getAttribute("title") != null && ele_input.getAttribute("title").equals("ss")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value  <?in sec field", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, "/?") == 1 ? 1 : 0, 1);
						flag++;
						try {
							Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
							actions.moveToElement(ele_input).perform();
							Browser.getBrowserInstance().delay(3);
							// Validate error message
							tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
							TLM.accessTLM().addReport("Report|Testcase]: error message validated for invalid second value  :", 1, "EQ",
									tooltip.equals("Invalid ss value.") ? 1 : 0, 1);
							WebElement e = ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj();
							for (WebElement eleinner : ElementParser.accessParser().getListOfElements("input",
									ElementParser.accessParser().processElementAsForm("TESTPLAN_SLATELAYOUT").getElementObj())) { // To handle alert and enter next value
								if (eleinner.getAttribute("class") != null
										&& eleinner.getAttribute("class")
												.equals("dijitReset dijitInputField dijitValidationIcon dijitValidationInner")
										&& eleinner.getAttribute("value") != null
										&& eleinner.getAttribute("value").equals("Χ ") && eleinner.isDisplayed()) {
									eleinner.click();
									break;
								}
							}
						} catch (Exception e) {
							TLM.accessTLM().addReport("Report|Testcase]: error messgae validated" + e.toString(), 1);
						}

						break;
					} 
					else if (ele_input.getAttribute("title") != null
							&& ele_input.getAttribute("title").equals("msec"))
					{
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value 9 in msec field", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, "9") == 1 ? 1 : 0, 1);
						flag++;
						break;
					} 
					else if (ele_input.getAttribute("title") != null
							&& ele_input.getAttribute("title").equals("Duration")) {
						TLM.accessTLM().addReport("Report|Testcase]:  Entered value + in Duration field", 1, "EQ",
								WebUtility.accessWebUtility().setElementText(ele_input, "+") == 1 ? 1 : 0, 1);
						flag++;
						try {
							Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
							actions.moveToElement(ele_input).perform();
							Browser.getBrowserInstance().delay(3);
							// Validate error message
							tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
							TLM.accessTLM().addReport("Report|Testcase]: error message validated for invalid Duration  :", 1, "EQ",
									tooltip.equals("Invalid Duration value.") ? 1 : 0, 1);
						} catch (Exception e) {
							TLM.accessTLM().addReport("Report|Testcase]: error messgae validated" + e.toString(), 1);
						}
						break;
					}
					if (flag == 6)
						break outer;
				}
			}
		}
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement elem = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		if (elem.getText().contains("Invalid criteria specified for Settings: Define Slate Layout > Slate Layout.")) {
			flag = 1;
		}
		TLM.accessTLM().addReport("Report|Testcase]: Error reported and slates not saved", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0738.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0738");
	}
}
