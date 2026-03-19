package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0053 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that Partial Quality Analysis under Selective Analysis gives error if same quality check is selected more than once......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_J_0053");
		attributeMap.put("SVN_REVISION", "71589");
	}

	public TP_J_0053(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		// Calling importing and copy testplan Api
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		
		 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			Object object = null ;
			Vector para = new Vector();
			para.addElement("Global Test Plan");
			para.addElement("TP_J_0053");
			try{
				object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
				System.out.println(object.toString());
				if(object.toString().equals("true")){
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
				}else{ 
					this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
					}
				}catch(Exception e){
					e.printStackTrace();
					}	
		// open testplan
		Testplan.accessTestplan().openTestplan("TP_J_0053");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		/**************************
		 * Change Required checks
		 ***********************************/
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Color Bar", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		/** Save Changes */
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}
		Browser.getBrowserInstance().delay(2);
		for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))) {
			if (elem.getText().trim().equals("Test Plan Settings")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | testplanSettingsSection ] : Clicking done on the " + elem.getText().trim()
										+ " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser1.getElementObj();
		WebElement Tableregion = null;
		Table objTable = null;
		List<WebElement> Divlist = ElementParser.accessParser().getListOfElements("div", wb);
		for (WebElement div : Divlist) {
			if (div.getAttribute("class") != null && div.getAttribute("class").equals("dijitTitlePaneContentOuter")) {
				if (div.isDisplayed()) {
					Tableregion = div;
					break;
				}
			}
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table", Tableregion)) {
			try {
				objTable = new Table(elem);
				break;
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		Row = objTable.getRowCount();
		Col = objTable.getColCountOfRow(Row - 1);
		for (int row = 0; row < Row; row++) {
			if (flag == 1) {
				break;
			} else if (objTable.getCellInstance(row, 0).getText() != null
					&& objTable.getCellInstance(row, 0).getText().equals("Selective Analysis")) {
				flag = 1;
				List<WebElement> list_1 = new ArrayList<WebElement>();
				List<WebElement> list2 = new ArrayList<WebElement>();
				list2 = ElementParser.accessParser().getListOfElements("input", objTable.getCellInstance(row, 2));
				if (!list2.get(0).isSelected()) {
					list2.get(0).click();
				}
				elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				wb = elementparser1.getElementObj();
				list_1 = new ArrayList<WebElement>();
				list_1 = ElementParser.accessParser().getListOfElements("ALL", objTable.getCellInstance(row + 1, 1));
				for (WebElement e : list_1) {
					if (e.getAttribute("role") != null && e.getAttribute("role").equals("radio")
							&& e.getAttribute("value").equals("partial-quality-analysis")) {
						e.click();
						break;
					}
				}
//				elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//				wb = elementparser1.getElementObj();
//				List<WebElement> list_2 = new ArrayList<WebElement>();
//				list_1 = ElementParser.accessParser().getListOfElements("td", objTable.getCellInstance(row + 1, 1));
//				for (WebElement e : list_1) {
//					if (e.getAttribute("class") != null && e.getAttribute("class").equals("testplanEditorSelect")) {
////						List<WebElement> list_3 = new ArrayList<WebElement>();
////						list_3 = ElementParser.accessParser().getListOfElements("select", e);
//						// Select dropdown = new Select(list_3.get(0));
//						// dropdown.selectByVisibleText("Color Bars");
//						// break;
//						list_2 = ElementParser.accessParser().getListOfElements("option", e);
//						for (WebElement elem : list_2) {
//							if (elem.getText().equals("Color Bars")) {
//								elem.click();
//								//elem.click();
//								break;
//							}
//							try{
//								elem.click();
//							}
//							catch(Exception e1){
//								
//							}
//						}
//					}
//				}
				elementparser1 = ElementParser.accessParser().processElementAsForm("SELECTIVE_QUALITY_ANALYSIS_INPUT");
				wb = elementparser1.getElementObj();

				List<WebElement> list_2 = new ArrayList<WebElement>();
				list_2 = ElementParser.accessParser().getListOfElements("table", wb);
				for (WebElement e : list_2) {
					if (e.getAttribute("role") != null && e.getAttribute("role").equals(
							"listbox")) {
						e.click();
						break;
					}
				}
				list_2.clear();
				elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				wb = elementparser1.getElementObj();
				list_2 = ElementParser.accessParser().getListOfElements("td", wb);
				for (WebElement elem : list_2) {
					//System.out.println(elem.getAttribute("aria-label"));
					if(elem.getText().trim().equals("Color Bars")){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on Color Bars",1,"EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
						break;
					}
				}
				WebUtility.accessWebUtility().editFormElementForLabel(objTable.getCellInstance(row + 1, 1),
						"Start Time", "Edit", "02:20:09:000", "Forward");
				WebUtility.accessWebUtility().editFormElementForLabel(objTable.getCellInstance(row + 1, 1), "End Time",
						"Edit", "02:20:19:000", "Forward");
				list_1 = ElementParser.accessParser().getListOfElements("span", objTable.getCellInstance(row + 1, 1));
				for (WebElement e : list_1) {
					if (e.getAttribute("data-dojo-attach-point") != null
							&& e.getAttribute("data-dojo-attach-point").equals("iconNode")) {
						e.click();
						break;
					}
				}
				Browser.getBrowserInstance().delay(3);
				elementparser1 = ElementParser.accessParser().processElementAsForm("SELECTIVE_QUALITY_ANALYSIS_INPUT");
				wb = elementparser1.getElementObj();
					int count =1;
				 list_2 = new ArrayList<WebElement>();
				list_2 = ElementParser.accessParser().getListOfElements("tbody", wb);
				outer: for (WebElement e : list_2) {
					for(WebElement e1 : ElementParser.accessParser().getListOfChildElements(e)){
						System.out.println(e1.getTagName());
						if(count==1){
							count++;
						}
						else{
							list_2.clear();
							list_2 = ElementParser.accessParser().getListOfChildElements(e1);
							System.out.println(list_2.get(0));
							list_2.get(0).click();
							break outer;
							
						}
					
				}
				}
				list_2.clear();
				elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				wb = elementparser1.getElementObj();
				list_2 = ElementParser.accessParser().getListOfElements("td", wb);
				for (WebElement elem : list_2) {
					//System.out.println(elem.getAttribute("aria-label"));
					if(elem.getText().trim().equals("Color Bars")){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on Color Bars",1,"EQ",WebUtility.accessWebUtility().clickElement(elem), 1);
						break;
					}
				}
				elementparser1 = ElementParser.accessParser().processElementAsForm("SELECTIVE_QUALITY_ANALYSIS_INPUT");
				wb = elementparser1.getElementObj();
				 count =1;
				list_1.clear();
				list_1 = ElementParser.accessParser().getListOfElements("tbody", wb);
				Outer: for (WebElement e : list_1) {
					for(WebElement e1 : ElementParser.accessParser().getListOfChildElements(e)){
						if(count==1){
							count++;
						}
						else{
							WebUtility.accessWebUtility().editFormElementForLabel(e1, "Start Time", "Edit", "02:20:09:000",
									"Forward");
							WebUtility.accessWebUtility().editFormElementForLabel(e1, "End Time", "Edit", "02:20:19:000",
									"Forward");
							break Outer;
							
						}
						
					}
				}
//					if (flag == 1) {
//						if (e.getAttribute("class") != null && e.getAttribute("class").equals("testplanEditorSelect")) {
//							list_2 = ElementParser.accessParser().getListOfElements("option", e);
//							for (WebElement elem : list_2) {
//								if (elem.getText().equals("Color Bars")) {
//									elem.click();
//									// break outter;
//								}
//							}
//							WebElement par = ElementParser.accessParser().getParentElement(e);
//							WebUtility.accessWebUtility().editFormElementForLabel(par, "Start Time", "Edit", "15",
//									"Forward");
//							WebUtility.accessWebUtility().editFormElementForLabel(par, "End Time", "Edit", "20",
//									"Forward");
//							break outter;
//						}
//					} else {
//						if (e.getAttribute("class") != null && e.getAttribute("class").equals("testplanEditorSelect")) {
//							flag += 1;
//						}
//					}
				
				
				
//				elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//				wb = elementparser1.getElementObj();
//				list_1 = ElementParser.accessParser().getListOfElements("td", objTable.getCellInstance(row + 1, 1));
//				int flag = 0;
//				outter: for (WebElement e : list_1) {
//					if (flag == 1) {
//						if (e.getAttribute("class") != null && e.getAttribute("class").equals("testplanEditorSelect")) {
//							list_2 = ElementParser.accessParser().getListOfElements("option", e);
//							for (WebElement elem : list_2) {
//								if (elem.getText().equals("Color Bars")) {
//									elem.click();
//									// break outter;
//								}
//							}
//							WebElement par = ElementParser.accessParser().getParentElement(e);
//							WebUtility.accessWebUtility().editFormElementForLabel(par, "Start Time", "Edit", "15",
//									"Forward");
//							WebUtility.accessWebUtility().editFormElementForLabel(par, "End Time", "Edit", "20",
//									"Forward");
//							break outter;
//						}
//					} else {
//						if (e.getAttribute("class") != null && e.getAttribute("class").equals("testplanEditorSelect")) {
//							flag += 1;
//						}
//					}
//				}
				// if(flag==1 && e.getAttribute("class")!=null &&
				// e.getAttribute("class").equals("testplanEditorSelect")){
				//// Select dropdown = new Select(e);
				//// dropdown.selectByVisibleText("Color Bars");
				//// break;
				// list_2 =
				// ElementParser.accessParser().getListOfElements("option",e);
				// for(WebElement elem : list_2){
				// if(flag==1 && elem.getText()!=null &&
				// elem.getText().equals("Color Bars")){
				// elem.click();
				// break;
				// }
				// if(e.getAttribute("class")!=null &&
				// e.getAttribute("class").equals("testplanEditorSelect")){
				// flag+=1;
				// continue;
				// }
				// }
				// }

				// WebUtility.accessWebUtility().editFormElementForLabel(objTable.getCellInstance(row+2,1),"Start
				// Time", "Edit","15","Forward");
				// WebUtility.accessWebUtility().editFormElementForLabel(objTable.getCellInstance(row+2,1),"End
				// Time", "Edit","20","Forward");
			}
		}
		/** Save Changes */
		sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		sec = sectionparser.getElementObj();
		List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("value") != null && elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}
		int error = 0;
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		for (WebElement e : List1) {
			if (e.getText().contains("Error: Same time code defined multiple times for check Color Bars")) {
				error += 1;
				break;
			}
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :Verify that Partial Quality Analysis under Selective Analysis gives error if same quality check is selected more than once",
				1, "EQ", error == 1 ? 1 : 0, 1);
	}

		/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0053 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null;
		Vector para = new Vector();
		para.addElement("TP_J_0053");
		try {
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			if (object.toString().equals("true")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......", 1, "EQ",
						1, 1);
			} else {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......", 1, "EQ",
						0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}