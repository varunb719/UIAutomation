package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_E_0051 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify the look and feel of the Description tab.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_E_0051");
		attributeMap.put("SVN_REVISION", "<74826>");
	}

	public TP_E_0051(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_E_0051, TP_E_0478..... ", 1);
//		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlans/Sections");
		Navigator.navigateTo("Sections");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		Browser.getBrowserInstance().delay(5);
		elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
		wb = elementparser.getElementObj();
		int flag = 0;
		List<WebElement> list = new ArrayList<WebElement>();
		// List<String> sectionList = new ArrayList<String>();
		for (WebElement div : wb.findElements(By.tagName("div"))) {
			if (flag == 2) {
				break;
			}
			if (div.getAttribute("class") != null && div.getAttribute("class").equals("dijitTreeRow")) {
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = div.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for (WebElement span : list1) {
					if (flag == 1 && span.getAttribute("class") != null && span.getAttribute("class")
							.equals("dijitInline dijitTreeExpando dijitTreeExpandoClosed")) {
						TLM.accessTLM().addReport(
								" [ MESS | Testcase ] : Format Independent is in closed now going to click on + ", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(span), 1);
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
		elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
		wb = elementparser.getElementObj();
		for (WebElement divs : wb.findElements(By.tagName("div"))) {
			if (flag == 1) {
				break;
			}
			if (divs.getAttribute("class") != null && divs.getAttribute("class").equals("dijitTreeNodeContainer")) {
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = divs.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for (WebElement span : list1) {
					if (span.getText().equals("Audio Description")) {
						flag = 1;
						TLM.accessTLM().addReport(" [ MESS | Testcase ] : Click on Audio description....", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(span), 1);
						break;
					}
				}
			}

		}
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(" [ MESS | Testcase ] : Clicked on Audio description....", 1, "EQ", flag == 1 ? 1 : 0,
				1);
//		elementparser = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM");
//		wb = elementparser.getElementObj();
//		flag = 0;
//		list = wb.findElements(By.tagName("a"));
//		for (WebElement e : list) {
//			System.out.println(e.getText());
//			if (e.getText().trim().equals("Sample section (Sample Section)")) {
//				flag = 1;
//				e.click();
//				break;
//			}
//		}
		flag=WebUtilityNew.accessWebUtilityNew().clickOnLink("Sample Section");
		Browser.getBrowserInstance().delay(3);
		
		TLM.accessTLM().addReport(" [ MESS | Testcase ] : Clicked on Sample section....", 1, "EQ", flag == 1 ? 1 : 0,
				1);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(" [ MESS | Testcase ] : Clicked on Sample section....", 1, "EQ", flag == 1 ? 1 : 0,
				1);
		elementparser = ElementParser.accessParser().processElementAsForm("SECTION_VIEW");
		wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			System.out.println(elem.getText());
			if (null != elem.getAttribute("role") && elem.getAttribute("role").equals("tab")
					&& elem.getText().equals("Description")) {
				elem.click();
				break;
			}
		}

		Browser.getBrowserInstance().delay(3);
		 elementparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION_DESCRIPTION_NORMALTABLE");
		 wb = elementparser.getElementObj();
		outer:for (WebElement elm1 : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (elm1.getAttribute("data-dojo-attach-point") != null
					&& elm1.getAttribute("data-dojo-attach-point").equals("summaryNode")) {
				for (WebElement child : ElementParser.accessParser().getListOfDescendantElements(elm1)) {
					if (child.getTagName().equals("input") && child.getAttribute("value") != null
							&& child.getAttribute("value").equals("Built-in sample Audio section")) {
						child.clear();
						child.sendKeys("Summary Filed is Editable");
						TLM.accessTLM().addReport(" [ MESS | Testcase ] : Changed the value of summary field", 1, "EQ",1,1);
						break outer;
					}
				}

				
			}
		}
		Browser.getBrowserInstance().delay(3);
		elementparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION_DESCRIPTION_COMMENT");
		wb = elementparser.getElementObj();
		
				for (WebElement child : ElementParser.accessParser().getListOfElements("iframe", wb)) {
					try{
						if(child.getTagName().equals("iframe")){
							this.objBrowser.getDriverInstance().switchTo().frame(child);
						}
					}catch(Exception e){}
			}
				wb = ElementParser.accessParser().processElementAsForm("IFRAME").getElementObj();
				for (WebElement ELEM : ElementParser.accessParser().getListOfElements("ALL", wb)){
					if(ELEM.getAttribute("contenteditable").equals("true")){
						ELEM.clear();
						ELEM.sendKeys("Comments section is Editable");
						TLM.accessTLM().addReport(" [ MESS | Testcase ] :Value of Comment field has been changed", 1, "EQ",1,1);
						break;
					}
				}
				/** Switch back to Top Window. */
		this.objBrowser.getDriverInstance().switchTo().defaultContent();	
		elementparser = ElementParser.accessParser().processElementAsForm("SECTION_EDIT_VISIBLEVIEW");
		wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("input", wb)) {
			try {
				System.out.println(Elem.getAttribute("value"));
			} catch (Exception e) {

			}
			if (Elem.getAttribute("value") != null && Elem.getAttribute("value").equals("Save Changes")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_E_0476 ] :Clicking on save changes ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Elem), 1);
				break;
			}
		}
		
		this.gotoSection("Description");
		
		/**Verify comment and Summary field is available**/
		Browser.getBrowserInstance().delay(3);
		elementparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION_DESCRIPTION_NORMALTABLE");
		wb = elementparser.getElementObj();
		outer:for (WebElement elm1 : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (elm1.getAttribute("data-dojo-attach-point") != null
					&& elm1.getAttribute("data-dojo-attach-point").contains("summaryNode")) {
				for (WebElement child : ElementParser.accessParser().getListOfDescendantElements(elm1)) {
					if (child.getTagName().equals("input") && child.getAttribute("value") != null
							&& child.getAttribute("value").equals("Summary Filed is Editable")) {
						TLM.accessTLM().addReport(" [ MESS | Testcase ] :Value of summary field has been changed", 1, "EQ",1,1);
						break outer;
					}
				}

				
			}
		}
		Browser.getBrowserInstance().delay(3);
		elementparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION_DESCRIPTION_COMMENT");
		wb = elementparser.getElementObj();
		
				for (WebElement child : ElementParser.accessParser().getListOfElements("iframe", wb)) {
					try{
						if(child.getTagName().equals("iframe")){
							this.objBrowser.getDriverInstance().switchTo().frame(child);
						}
					}catch(Exception e){}
			}
				wb = ElementParser.accessParser().processElementAsForm("IFRAME").getElementObj();
				for (WebElement ELEM : ElementParser.accessParser().getListOfElements("ALL", wb)){
					if(ELEM.getAttribute("contenteditable").equals("true")&& ELEM.getText()!=null && ELEM.getText().contains("Comments section is Editable")){
						TLM.accessTLM().addReport(" [ MESS | Testcase ] :Value of Comment field has been changed", 1, "EQ",1,1);
						break;
					}
				}
				/** Switch back to Top Window. */
		this.objBrowser.getDriverInstance().switchTo().defaultContent();	
		
	}
	public final void gotoSection(String Section) {
		
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
		WebElement wb = elementparser.getElementObj();
		int flag = 0;
		List<WebElement> list = new ArrayList<WebElement>();
		// List<String> sectionList = new ArrayList<String>();
		for (WebElement div : wb.findElements(By.tagName("div"))) {
			if (flag == 2) {
				break;
			}
			if (div.getAttribute("class") != null && div.getAttribute("class").equals("dijitTreeRow")) {
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = div.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for (WebElement span : list1) {
					if (flag == 1 && span.getAttribute("class") != null && span.getAttribute("class")
							.equals("dijitInline dijitTreeExpando dijitTreeExpandoClosed")) {
						TLM.accessTLM().addReport(
								" [ MESS | Testcase ] : Format Independent is in closed now going to click on + ", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(span), 1);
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
		elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
		wb = elementparser.getElementObj();
		for (WebElement divs : wb.findElements(By.tagName("div"))) {
			if (flag == 1) {
				break;
			}
			if (divs.getAttribute("class") != null && divs.getAttribute("class").equals("dijitTreeNodeContainer")) {
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = divs.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for (WebElement span : list1) {
					if (span.getText().equals("Audio Description")) {
						flag = 1;
						TLM.accessTLM().addReport(" [ MESS | Testcase ] : Click on Audio description....", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(span), 1);
						break;
					}
				}
			}

		}
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(" [ MESS | Testcase ] : Clicked on Audio description....", 1, "EQ", flag == 1 ? 1 : 0,
				1);
		elementparser = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM");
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
		TLM.accessTLM().addReport(" [ MESS | Testcase ] : Clicked on Sample section....", 1, "EQ", flag == 1 ? 1 : 0,
				1);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(" [ MESS | Testcase ] : Clicked on Sample section....", 1, "EQ", flag == 1 ? 1 : 0,
				1);
		elementparser = ElementParser.accessParser().processElementAsForm("SECTION_VIEW");
		wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			System.out.println(elem.getText());
			if (null != elem.getAttribute("role") && elem.getAttribute("role").equals("tab")
					&& elem.getText().equals("Description")) {
				elem.click();
				break;
			}
		}

		
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0051, TP_E_0478 ..... ", 1);
	}
}