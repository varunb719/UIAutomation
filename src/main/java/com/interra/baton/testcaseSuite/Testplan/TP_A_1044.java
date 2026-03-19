package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1044 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Baton gives warning message when user enable log and check of compression score if accelerated H264 mode is enabled.");
		attributeMap.put("JIRA_ID", "BTN-33088");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_1044");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_1044(Browser browser) {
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
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for TP_A_1044", 1);
		/**
		 * Reimport Global Test Plan for its default state
		 */
		//Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		
		 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription
		 = new TreeMap<String, TreeMap<String, String>>();
		 TreeMap<String, String> WorkflowstageValues = new TreeMap<String,
		 String>();
		 TreeMap<String, String> DescriptionValues = new TreeMap<String,
		 String>();
		 DescriptionValues.put("Name:", "TP_A_1044");
		 WorkflowstageAndDescription.put("Workflowstage",
		 WorkflowstageValues);
		 WorkflowstageAndDescription.put("Description", DescriptionValues);
		 TreeMap<String, ArrayList<String>> ElementeryFormats = new
		 TreeMap<String, ArrayList<String>>();
		 ArrayList<String> Arraylist1 = new ArrayList<String>();
		 ArrayList<String> Arraylist2 = new ArrayList<String>();
		 ArrayList<String> Arraylist3 = new ArrayList<String>();
		 ArrayList<String> Arraylist4 = new ArrayList<String>();
		 ArrayList<String> Arraylist5 = new ArrayList<String>();
		 Arraylist1.add("Containers");
		 Arraylist2.add("Elementary Video Formats");
		 Arraylist3.add("Elementary Audio Formats");
		 Arraylist4.add("Elementary Image Formats");
		 Arraylist5.add("Elementary Text Formats");
		 ElementeryFormats.put("Containers", Arraylist1);
		 ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		 ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
		 ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		 ElementeryFormats.put("Elementary Text Formats", Arraylist5);
		 Testplan.accessTestplan().createTestPlanFromScratch(
		 WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(5);
		/**
		 * Copied Global Test plan to a new test plan. 
		 */
	//	Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_1044");
		Testplan.accessTestplan().openTestplan("TP_A_1044");
		
		/**
		 * Open Settings of test plan and checked the checkbox after the label H.264 Video Settings
		 */
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("H.264 Video settings");
		WebElement element = SuiteUtility.accessSuiteUtility()
				.getDisabledInputElementAfterText("Use Accelerated Mode Decoder");
		/**
		 * If the checkbox is already true then leave else click the dropdown and update the checkbox.
		 */
		boolean checked = false;
		if (element.getAttribute("type") != null && element.getAttribute("type").equals("checkbox")
				&& element.getAttribute("aria-checked").equals("true")) {
			checked = true;
		}
		if (!checked) {
			ElementParser elementparser1 = ElementParser.accessParser()
					.processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
			WebElement wb = elementparser1.getElementObj();
			outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
				if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("AcceleratedModeDecoder")) {
					for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
						if (elem.getTagName().equals("span") && elem.getText().equals("Inherit")) {
							elem.click();
							this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] :Clicked to open the dropdown", 1,
									"EQ", 1, 1);
							break outer;
						}
					}
				}
			}
			elementparser1 = ElementParser.accessParser().processElementAsForm("DEINTERLACING_METHOD_DROPDPOWN");
			wb = elementparser1.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
				if (elem.getText() != null && elem.getText().equals("Override")) {
					flag++;
					elem.click();
					break;
				}

			}
			TLM.accessTLM().addReport("[REPORT | Testcase ]: Clicked on Checkbox inorder to select.", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(
							SuiteUtility.accessSuiteUtility().getInputElementAfterText("Use Accelerated Mode Decoder")),
					1);
		}
		/** Clicked to save the changes in Settings.**/
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Testplan.accessTestplan().openTestplan("TP_A_1044");
		/**Navigated to section and feature in Test plan and select the checkbox for check and log.**/
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TLM.accessTLM().addReport("[REPORT | Testcase] : Set Checkbox for Compression Score in Video Quality", 1, "EQ",
				TestplanNew.accessTestplanNew().setCheckForFeature("CompressionScore"), 1);
		TLM.accessTLM().addReport("[REPORT | Testcase] : Set Checkbox for Compression Score in Video Quality", 1, "EQ",
				TestplanNew.accessTestplanNew().setLogForFeature("CompressionScore"), 1);
		/**Clicked on the Save changes button.**/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON").getElementObj())) {
			if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
				TLM.accessTLM().addReport(" [ Report | Testcases ] : Clicked on saved changes button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**Look for the Popup that appears. **/
		Browser.getBrowserInstance().delay(5);
		WebElement savePopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		int flag = 0;
		if (savePopup != null) {
			flag++;
		}
		Browser.getBrowserInstance().delay(4);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Popup has appeared successfully!!.", 1, "EQ", flag, 1);
		/**Verify the Label that appears that in the checkbox.**/
		for (WebElement ele : ElementParser.accessParser().getListOfElements("div", savePopup)) {
			Browser.getBrowserInstance().delay(4);
			if (ele.isDisplayed() && ele.getText().contains(
					"Compression Score Check will not be performed as accelerated mode of H264 video is enabled in the testplan settings.")) {
					 
				TLM.accessTLM().addReport("[REPORT | Testcase] : Verified the message appears on the Popup. ", 1, "EQ",	1, 1);
				return;
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Verified the message appears on the Popup. ", 1, "EQ",0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1044..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1044");
	}
}
