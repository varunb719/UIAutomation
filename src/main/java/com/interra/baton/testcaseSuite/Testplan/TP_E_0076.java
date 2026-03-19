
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
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_E_0076 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Check that user can copy section template>" + "Check that user can delete section templates");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_E_0076, TP_E_0077");
		attributeMap.put("SVN_REVISION", "<77557>");
	}

	public TP_E_0076(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
		.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_E_0076, TP_J_1214 ..... ", 1);
//Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlans/Sections");
Navigator.navigateTo("Sections");

Browser.getBrowserInstance().delay(5);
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
outer : for (WebElement div : wb.findElements(By.tagName("div"))) {
	if (div.getAttribute("role") != null && div.getAttribute("role").equals("group")) {
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = div.findElements(By.tagName("span"));
		Collections.reverse(list1);
		for (WebElement span : list1) {
			if (flag == 1 && span.getAttribute("class") != null && span.getAttribute("class")
					.equals("dijitInline dijitTreeExpando dijitTreeExpandoClosed")) {
				TLM.accessTLM().addReport(
						" [ MESS | Testcase ] : Audio Quality is in closed now going to click on + ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(span), 1);
				break outer;
			}
			if (span.getText().equals("Audio Quality")) {
				flag = 1;
			}
		}
	}
}
Browser.getBrowserInstance().delay(5);
elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
wb = elementparser.getElementObj();
outer:for (WebElement divs : wb.findElements(By.tagName("div"))) {
	if (divs.getAttribute("class") != null && divs.getAttribute("class").equals("dijitTreeNodeContainer")) {
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = divs.findElements(By.tagName("span"));
		Collections.reverse(list1);
		for (WebElement span : list1) {
			if (span.getText().equals("Analog Tape Ingest")) {
				flag = 1;
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Click on Analog Tape Ingest....", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(span), 1);
				break outer;
			}
		}
	}
}
Browser.getBrowserInstance().delay(3);
TLM.accessTLM().addReport(" [ MESS | Testcase ] : Clicked on Analog Tape Ingest....", 1, "EQ",
		flag == 1 ? 1 : 0, 1);

int coumn = -1;
int coumn1 = -1;
for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
		ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())) {
	Table objTable1 = new Table(elem);
	try {
		coumn = objTable1.getColIdxOfHeader("Name");
		coumn1 = objTable1.getColIdxOfHeader("Actions");
	} catch (Exception e) {
		e.getStackTrace();
	}
	if (coumn > -1 && coumn1 > -1)
		break;
}
int flag1 = 0;
//List<WebElement> list2 = new ArrayList<WebElement>();
//for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table",
//		ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())) {
//	if (flag1 == 1) {
//		break;
//	}
//	Table objTable = new Table(tableElem);
//	int Row = objTable.getRowCount();
//	int coumns = objTable.getColCountOfRow(Row - 1);
//	if (Row > 0) {
//		for (int row = 0; row < Row; row++) {
//			if (flag1 == 1) {
//				break;
//			}
//			if (objTable.getCellInstance(row, 0).getText() != null && objTable.getCellInstance(row, 0).getText()
//					.trim().equals("Low Sensitivity (ATI Low Sensitivity)")) {
//				list = new ArrayList<WebElement>();
//				list = objTable.getElementObjListOfCell(row, coumn1);
//				for (WebElement element : list) {
//					if ((null != element.getAttribute("src"))
//							&& element.getAttribute("src").contains("copy.png")) {
//						TLM.accessTLM().addReport(
//								" [ REPORT | Testcase ] : Clicking done on the copy button for Low Sensitivity (ATI Low Sensitivity)",
//								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
//						flag1 += 1;
//						break;
//					}
//				}
//			}
//		}
//	}
//}

TestplanNew.accessTestplanNew().clickOnSectionAction("ATI Low Sensitivity", "copyicon");
Browser.getBrowserInstance().delay(2);
//WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//list = webelementpop.findElements(By.tagName("span"));
//for (WebElement e : list) {
//	if ((flag1 == 1 && null != e.getAttribute("data-dojo-attach-point")
//			&& e.getAttribute("data-dojo-attach-point").equals("containerNode"))
//			|| e.getText().equalsIgnoreCase("containerNode")) {
//		Browser.getBrowserInstance().delay(2);
//		WebUtility.accessWebUtility().clickElement(e);
//		break;
//	}
//}

SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("OK");

elementparser = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM");
wb = elementparser.getElementObj();
flag = 0;
list = wb.findElements(By.tagName("a"));
for (WebElement e : list) {
	System.out.println(e.getText());
	if (e.getText().trim().equals("Copy of ATI Low Sensitivity")) {
		flag = 1;
		break;
	}
}
Browser.getBrowserInstance().delay(3);
TLM.accessTLM().addReport(
		" [ MESS | Testcase ] :Verified that user can create copy of sample sections for any file format in the shared sections..",
		1, "EQ", flag == 1 ? 1 : 0, 1);
// DELETE SEction
//this.deletesection("Copy of ATI Low Sensitivity");

TestplanNew.accessTestplanNew().clickOnSectionAction("Copy of ATI Low Sensitivity", "deletetemplate");
Browser.getBrowserInstance().delay(2);
SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("OK");
//webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
//list = webelementpop.findElements(By.tagName("span"));
//for (WebElement e : list) {
//	if ((flag1 == 1 && null != e.getAttribute("data-dojo-attach-point")
//			&& e.getAttribute("data-dojo-attach-point").equals("containerNode"))
//			|| e.getText().equalsIgnoreCase("containerNode")) {
//		Browser.getBrowserInstance().delay(2);
//		WebUtility.accessWebUtility().clickElement(e);
//		break;
//	}
//}


//new method for deletion

elementparser = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM");
wb = elementparser.getElementObj();
flag = 1;
list = wb.findElements(By.tagName("a"));
for (WebElement e : list) {
	System.out.println(e.getText());
	if (e.getText().trim().equals("Copy of ATI Low Sensitivity")) {
		flag = 0;
		break;
	}
}
Browser.getBrowserInstance().delay(3);
TLM.accessTLM().addReport(
		" [ MESS | Testcase ] :Verified that user can delete copy of sample sections for any file format in the shared sections..",
		1, "EQ", flag == 1 ? 1 : 0, 1);

}

	private void deletesection(String Sectionname) {
		int flag1 = 0;
		int coumn = -1;
		int coumn1 = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())) {
			Table objTable1 = new Table(elem);
			try {
				coumn = objTable1.getColIdxOfHeader("Name");
				coumn1 = objTable1.getColIdxOfHeader("Actions");
			} catch (Exception e) {
				e.getStackTrace();
			}
			if (coumn > -1 && coumn1 > -1)
				break;
		}

		List<WebElement> list = new ArrayList<WebElement>();
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())) {
			if (flag1 == 1) {
				break;
			}
			Table objTable = new Table(tableElem);
			int Row = objTable.getRowCount();
			int coumns = objTable.getColCountOfRow(Row - 1);
			if (Row > 0) {
				for (int row = 0; row < Row; row++) {
					if (flag1 == 1) {
						break;
					}
					if (objTable.getCellInstance(row, 0).getText() != null
							&& objTable.getCellInstance(row, 0).getText().trim().equals(Sectionname)) {
						list = new ArrayList<WebElement>();
						list = objTable.getElementObjListOfCell(row, coumn1);
						for (WebElement element : list) {
							if ((null != element.getAttribute("src"))
									&& element.getAttribute("src").contains("delete.png")) {
								TLM.accessTLM().addReport(
										" [ REPORT | Testcase ] : Clicking done on the copy button for sample section .. ",
										1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
								flag1 += 1;
								break;
							}
						}
					}
				}
			}
		}
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		list = webelementpop.findElements(By.tagName("span"));
		for (WebElement e : list) {
			if ((flag1 == 1 && null != e.getAttribute("data-dojo-attach-point")
					&& e.getAttribute("data-dojo-attach-point").equals("containerNode"))
					|| e.getText().equalsIgnoreCase("containerNode")) {
				Browser.getBrowserInstance().delay(2);
				WebUtility.accessWebUtility().clickElement(e);
				break;
			}
		}
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0076, TP_J_1214 ..... ", 1);
	}
}