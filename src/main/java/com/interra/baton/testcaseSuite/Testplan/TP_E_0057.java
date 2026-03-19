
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
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_E_0057 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that in shared section,Baton would show all channels if user select DetectionMode=Channelwise in Silence check");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_E_0057");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_E_0057(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_E_0057 ..... ", 1);
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlans/Sections");
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
		WebElement wb = elementparser.getElementObj();
		int flag = 0;
		List<WebElement> list = new ArrayList<WebElement>();
		List<String> sectionList = new ArrayList<String>();
		for (WebElement div : wb.findElements(By.tagName("div"))) {
			if (div.getAttribute("role") != null && div.getAttribute("role").equals("group")) {
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = div.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for (WebElement span : list1) {
					System.out.println(span.getAttribute("class"));
					if (flag == 1 && span.getAttribute("class") != null && span.getAttribute("class")
							.equals("dijitInline dijitTreeExpando dijitTreeExpandoClosed")) {
						TLM.accessTLM().addReport(
								" [ MESS | Testcase ] : Quality is in closed now going to click on + ", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(span), 1);
						break;
					}
					System.out.println(span.getText());
					if (span.getText().equals("Quality")) {
						flag = 1;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(5);
		elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
		wb = elementparser.getElementObj();
		flag = 0;
		list.clear();
		sectionList.clear();
		outer: for (WebElement div : wb.findElements(By.tagName("div"))) {
			if (div.getAttribute("role") != null && div.getAttribute("role").equals("group")) {
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = div.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for (WebElement span : list1) {
					if (span.getText().equals("Audio Quality")) {
						TLM.accessTLM().addReport(" [ MESS | Testcase ] : Clicking on Audio Quality + ", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(span), 1);
						break outer;
					}
				}
			}
		}
		elementparser = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM");
		wb = elementparser.getElementObj();
		flag=0;
		list = wb.findElements(By.tagName("a"));
			for (WebElement e: list) {
				System.out.println(e.getText());
				if(e.getText().trim().equals("Sample Section")){
					flag=1;
					 e.click();
					 break;
				}}
		TLM.accessTLM().addReport(" [ MESS | Testcase ] : Clicked on Sample section....", 1, "EQ", flag == 1 ? 1 : 0,
				1);

		
		elementparser = ElementParser.accessParser().processElementAsForm("SECTION_VIEW");
		wb = elementparser.getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("tr", wb)) {
			System.out.println(e.getText());
			if (e.getAttribute("name") != null && e.getAttribute("name").equals("Silence")) {
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Clicking on to open Silence check", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e), 1);
				break;
			}
		}
		
		Testplan.accessTestplan().OpenRelatedSettings();
		flag = 0;
		elementparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		wb = elementparser.getElementObj();
		list.clear();
		list = ElementParser.accessParser().getListOfElements("td", wb);
		outer : for (WebElement e : list) {
			if (e.getAttribute("componentname") != null && e.getAttribute("componentname").equals("Detection Mode")) {
				for(WebElement desc: ElementParser.accessParser().getListOfDescendantElements(e)){
					
					if (desc.getAttribute("role") != null && desc.getAttribute("role").equals("option")) {
						TLM.accessTLM().addReport(" [ REPORT | TP_E_0057] :Clicking on dropdown to open the dropdown",
								1, "EQ", WebUtility.accessWebUtility().clickElement(desc) == 1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
			List<WebElement> list1 = new ArrayList<WebElement>();
			list1 = ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());
			for (WebElement elem1 : list1) {
				if (elem1.getText().trim().equals("Channel wise")) {
					TLM.accessTLM().addReport(
							" [ REPORT | TP_E_0057] :Click to select " + elem1.getText() + "option", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
					break;
				}
			}
			elementparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
			 wb = elementparser.getElementObj();
				flag=0;
			for(WebElement channels :ElementParser.accessParser().getListOfElements("input", wb)){
				System.out.println(channels.getAttribute("name"));
				System.out.println(channels.isSelected());
				if(flag==0 && channels.getAttribute("name")!=null && channels.getAttribute("name").equals("Left") && channels.isSelected()){
					flag++;
				}
				if(flag==1 && channels.getAttribute("name")!=null && channels.getAttribute("name").equals("Right") && channels.isSelected()){
					flag++;
				}
				if(flag==2 && channels.getAttribute("name")!=null && channels.getAttribute("name").equals("Center") && channels.isSelected()){
					flag++;
				}
				if(flag==3 && channels.getAttribute("name")!=null && channels.getAttribute("name").equals("Surround") && !channels.isSelected()){
					flag++;
					break;
				}
			}
			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that only Left, Right and Center would be selected by default if user select Detection Mode=Channelwise in Silence. ", 1,
				"EQ", flag, 4);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0057..... ", 1);
	}
}