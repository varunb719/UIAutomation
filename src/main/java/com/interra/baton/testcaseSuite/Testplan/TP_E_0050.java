package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Random;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_E_0050 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify the functionality of the push button: Save Changes in the edit tab....>"
						+"Check that user can edit the section templates");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_E_0050, TP_E_0074");
		attributeMap.put("SVN_REVISION", "<23092016>");
	}

	public TP_E_0050(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						" [ MESS | executeTestcase ] : Execution initiated for TP_E_0050, TP_E_1211..... ",
						1);
//		    Random rand = null;
//		    int randomNum = rand.nextInt((10 - 1) + 1) + 1;
		Testplan.accessTestplan().selectoptionfromDropDown(
				"Planner/TestPlans/Sections");
//		ElementParser elementparser = ElementParser.accessParser()
//				.processElementAsForm("CENTER_FORM");
//		WebElement wb = elementparser.getElementObj();
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm(
				"TASKACTION");
		WebElement wb = elementparser.getElementObj();
		int flag = 0;
		List<WebElement> list = new ArrayList<WebElement>();
		//List<String> sectionList = new ArrayList<String>();
		for (WebElement div : wb.findElements(By.tagName("div"))) {
			if (flag == 2) {
				break;
			}
			if (div.getAttribute("class") != null
					&& div.getAttribute("class").equals("dijitTreeRow")) {
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = div.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for (WebElement span : list1) {
					if (flag == 1
							&& span.getAttribute("class") != null
							&& span.getAttribute("class")
									.equals("dijitInline dijitTreeExpando dijitTreeExpandoClosed")) {
						TLM.accessTLM()
								.addReport(
										" [ MESS | Testcase ] : Format Independent is in closed now going to click on + ",
										1,
										"EQ",
										WebUtility.accessWebUtility()
												.clickElement(span), 1);
						flag += 1;
						break;
					}
					if (span.getText().equals("Format Independent")) {
						flag = 1;
					}
				}
			}
		}
		flag = 0;
		elementparser = ElementParser.accessParser().processElementAsForm(
				"TASKACTION");
		wb = elementparser.getElementObj();
		for (WebElement divs : wb.findElements(By.tagName("div"))) {
			if (flag == 1) {
				break;
			}
			if (divs.getAttribute("class") != null
					&& divs.getAttribute("class").equals(
							"dijitTreeNodeContainer")) {
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = divs.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for (WebElement span : list1) {
					if (span.getText().equals("Audio Description")) {
						flag = 1;
						TLM.accessTLM()
								.addReport(
										" [ MESS | Testcase ] : Click on Audio description....",
										1,
										"EQ",
										WebUtility.accessWebUtility()
												.clickElement(span), 1);
						break;
					}
				}
			}

		}
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(
				" [ MESS | Testcase ] : Clicked on Audio description....", 1,
				"EQ", flag == 1 ? 1 : 0, 1);
		elementparser = ElementParser.accessParser().processElementAsForm(
				"SECTIONS_FORM");
		wb = elementparser.getElementObj();
		flag = 0;
		list = wb.findElements(By.tagName("a"));
		for (WebElement e : list) {
			System.out.println(e.getText());
			if (e.getText().trim().equals("Sample Section")) {
				flag = 1;
				e.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(
				" [ MESS | Testcase ] : Clicked on Sample section....", 1,
				"EQ", flag == 1 ? 1 : 0, 1);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(
				" [ MESS | Testcase ] : Clicked on Sample section....", 1,
				"EQ", flag == 1 ? 1 : 0, 1);
		elementparser = ElementParser.accessParser().processElementAsForm(
				"SECTION_VIEW");
		wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"span", wb)) {
			System.out.println(elem.getText());
			if (null != elem.getAttribute("role")
					&& elem.getAttribute("role").equals("tab")
					&& elem.getText().equals("Edit")) {
				elem.click();
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(3);
		elementparser = ElementParser.accessParser().processElementAsForm(
				"SECTION_VIEW");
		wb = elementparser.getElementObj();
		 list = wb.findElements(By.tagName("td"));
		 for(WebElement elm1 : list){
			
			 
		 if(elm1.getAttribute("name")!=null &&
		 elm1.getAttribute("name").contains("LFE Channels") && elm1.isDisplayed()){
		 elm1.click();
		 break;
		 }
		 }
		 list.clear();
		flag = 0;
		list = wb.findElements(By.tagName("input"));
		for (WebElement elm1 : list) {
			 System.out.println("The value is dtdjffjh   "+elm1.getAttribute("name") +"  The display i   "+elm1.isDisplayed()+ elm1.isSelected());
			if (elm1.getAttribute("type") != null
					&& elm1.getAttribute("type").equals("checkbox")
					&& elm1.getAttribute("class").contains(
							"dijitReset dijitCheckBoxInput")
					&& elm1.getAttribute("name").equals("LFE Channels") && !elm1.isSelected()) {
				{
					elm1.click();
					flag++;
					
				}
				if(flag==2){
					break;
				}
			}
		}
		
		this.objBrowser.delay(5);
		ElementParser restrictparser = ElementParser.accessParser()
				.processElementAsForm("TESTPLAN_RESTRICTION_PANE");
		WebElement ris = restrictparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(ris,
				"Report as", "DropDown", "Warning", "Forward", 1);
		for (WebElement elm1 : ris.findElements(By.tagName("input"))) {
			if (elm1.getAttribute("type") != null
					&& elm1.getAttribute("type").equals("text")
					&& elm1.getAttribute("name") != null
					&& elm1.getAttribute("name").contains("LFE Channels")) {
				elm1.clear();
				elm1.sendKeys("2");
				break;
			}
		}
		for (WebElement element:ElementParser.accessParser().getListOfElements(
    			"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
    		if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
    			element.click();
    			this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
    		}
    	}
		Browser.getBrowserInstance().delay(3);
		flag = 0;
		// elementparser=ElementParser.accessParser().processElementAsForm("SECTIONVIEWPANE1");
		elementparser = ElementParser.accessParser().processElementAsForm(
				"SECTION_VIEW");

		wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements(
				"input", wb)) {
			try {
				System.out.println(Elem.getAttribute("value"));
			} catch (Exception e) {

			}
			if (Elem.getAttribute("value") != null
					&& Elem.getAttribute("value").equals("Save Changes")) {
				TLM.accessTLM().addReport(
						" [ REPORT | TP_E_0050 ] :Clicking on save changes ",
						1, "EQ",
						WebUtility.accessWebUtility().clickElement(Elem), 1);
				break;
			}
		}
//		WebElement webelementpop = SuiteUtility.accessSuiteUtility()
//				.getBatonPopup();
//		for (WebElement Elem : ElementParser.accessParser().getListOfElements(
//				"div", webelementpop)) {
//			if (Elem.getText() != null
//					&& Elem.getText().equals(
//							"Changes have been saved successfully")) {
//				TLM.accessTLM()
//						.addReport(
//								" [ REPORT | TP_E_0032 ] :Changes are sucessfully saved ",
//								1, "EQ", 1, 1);
//				break;
//			}
//		}
//		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,
//				"closeButtonNode");
		Testplan.accessTestplan().selectoptionfromDropDown(
				"Planner/TestPlans/Sections");
		this.samplesection();

	}

	public void samplesection() {
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		Browser.getBrowserInstance().delay(5);
		elementparser = ElementParser.accessParser().processElementAsForm(
				"TASKACTION");
		wb = elementparser.getElementObj();
		int flag = 0;
		List<WebElement> list = new ArrayList<WebElement>();
		List<String> sectionList = new ArrayList<String>();
		for (WebElement div : wb.findElements(By.tagName("div"))) {
			if (flag == 2) {
				break;
			}
			if (div.getAttribute("class") != null
					&& div.getAttribute("class").equals("dijitTreeRow")) {
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = div.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for (WebElement span : list1) {
					if (flag == 1
							&& span.getAttribute("class") != null
							&& span.getAttribute("class")
									.equals("dijitInline dijitTreeExpando dijitTreeExpandoClosed")) {
						TLM.accessTLM()
								.addReport(
										" [ MESS | Testcase ] : Format Independent is in closed now going to click on + ",
										1,
										"EQ",
										WebUtility.accessWebUtility()
												.clickElement(span), 1);
						flag += 1;
						break;
					}
					if (span.getText().equals("Format Independent")) {
						flag = 1;
					}
				}
			}
		}
		flag = 0;
		elementparser = ElementParser.accessParser().processElementAsForm(
				"TASKACTION");
		wb = elementparser.getElementObj();
		for (WebElement divs : wb.findElements(By.tagName("div"))) {
			if (flag == 1) {
				break;
			}
			if (divs.getAttribute("class") != null
					&& divs.getAttribute("class").equals(
							"dijitTreeNodeContainer")) {
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = divs.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for (WebElement span : list1) {
					if (span.getText().equals("Audio Description")) {
						flag = 1;
						TLM.accessTLM()
								.addReport(
										" [ MESS | Testcase ] : Click on Audio description....",
										1,
										"EQ",
										WebUtility.accessWebUtility()
												.clickElement(span), 1);
						break;
					}
				}
			}

		}
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(
				" [ MESS | Testcase ] : Clicked on Audio description....", 1,
				"EQ", flag == 1 ? 1 : 0, 1);
		elementparser = ElementParser.accessParser().processElementAsForm(
				"SECTIONS_FORM");
		wb = elementparser.getElementObj();
		flag = 0;
		list = wb.findElements(By.tagName("a"));
		for (WebElement e : list) {
			if (e.getText().trim().equals("Sample Section")) {
				flag = 1;
				e.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(
				" [ MESS | Testcase ] : Clicked on Sample section....", 1,
				"EQ", flag == 1 ? 1 : 0, 1);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(
				" [ MESS | Testcase ] : Clicked on Sample section....", 1,
				"EQ", flag == 1 ? 1 : 0, 1);
		elementparser = ElementParser.accessParser().processElementAsForm(
				"SECTION_VIEW");
		wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"span", wb)) {
			System.out.println(elem.getText());
			if (null != elem.getAttribute("role")
					&& elem.getAttribute("role").equals("tab")
					&& elem.getText().equals("Edit")) {
				elem.click();
				break;
			}
		}
		
		Browser.getBrowserInstance().delay(3);
		elementparser = ElementParser.accessParser().processElementAsForm(
				"SECTION_EDIT_VISIBLEVIEW");
		wb = elementparser.getElementObj();
		 list = wb.findElements(By.tagName("tr"));
		 for(WebElement elm1 : list){
		 if(elm1.getAttribute("name")!=null && elm1.getAttribute("name").equals("LFE Channels") && elm1.isDisplayed()){
			 elm1.click();
			 break;
		 	}
		 }
		ElementParser restrictparser = ElementParser.accessParser()
				.processElementAsForm("TESTPLAN_RESTRICTION_PANE");
		WebElement ris = restrictparser.getElementObj();
		for (WebElement elm2 : ris.findElements(By.tagName("span"))) {
			System.out.println(elm2.getText());
			if (elm2.getText() != null && elm2.getText().equals("Warning")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport(
				" [ MESS | Testcase ] : Dropdown is changed .........", 1,
				"EQ", flag, 1);
		flag = 0;
		for (WebElement elm2 : ris.findElements(By.tagName("input"))) {
			if (elm2.getAttribute("type") != null
					&& elm2.getAttribute("type").equals("text")
					&& elm2.getAttribute("name") != null
					&& elm2.getAttribute("name").equals("LFE Channels") && elm2.getAttribute("value").equals("2") ) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ MESS | Testcase ] : Value has been chanegd .........", 1,
				"EQ", flag, 1);
		
		 

	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ MESS | cleanState ] : Execution initiated for TP_E_0050, TP_E_1211 ..... ",
						1);
		
	}
}