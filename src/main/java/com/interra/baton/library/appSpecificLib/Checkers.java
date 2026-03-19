package com.interra.baton.library.appSpecificLib;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class Checkers {
	// Local Variables Declaration
	private Browser objBrowser;
	private WebDriver driver;
	private static Checkers objCheckers = null;
	private XmlRpcClient AdminBaton;

	// Class constructor declared here
	private Checkers() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
	}

	public static Checkers accessCheckers() {
		if (objCheckers == null) {
			synchronized (Checkers.class) {
				if (objCheckers == null) {
					objCheckers = new Checkers();
				}
			}
		}
		return objCheckers;
	}

	/****************************************************************************************
	 * GO TO CHECKER SERVER PAGE
	 ****************************************************************************************/
	public void gotoCheckerServerPage() {
		/********************************************************************************************
		 * <This API takes user to checker server page.
		 * 
		 * Parameters : No parameter required.
		 *
		 * Calling : Checkers.accessCheckers().gotoCheckerServerPage(); *
		 *********************************************************************************************/
		this.objBrowser.objTLM
				.addReport("ALB [Checker::gotoCheckerServerPage] : This API takes user to Checker Server Page.", 1);
		Navigator.navigateTo("SETUP");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
	}

	/****************************************************************************************
	 * SELECT REQUIRED CHECKER Mapping Page
	 ****************************************************************************************/
	public void selectMappingPage(String Location) {
		/********************************************************************************************
		 * <This API click on required checker.>
		 * 
		 * Parameters : No parameter required.
		 *
		 * Calling : Checkers.accessCheckers().selectMappingPage();
		 *********************************************************************************************/
		this.objBrowser.objTLM.addReport("ALB [Checker::selectMappingPage] : This API click on required checker.", 1);
		Browser.getBrowserInstance().delay(5);
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Checker Servers")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
				WebElement wb = elementparser.getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(Location)) {
						TLM.accessTLM().addReport(
								" [ REPORT | BatonSystemSettings ] : Clicking done on the "
										+ element.getAttribute("menuitem").trim() + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}
		// Click on Drop Down
		Browser.getBrowserInstance().delay(3);
		for (WebElement element : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section",
						1);
			}
		}
	}

	/****************************************************************************************
	 * CHECK EXISTENCE OF A CHECKER
	 ****************************************************************************************/
	public boolean isCheckersServerExists(String Name) {
		/********************************************************************************************
		 * <This API return true if checker is exist and not than false.>
		 * 
		 * Parameters : Checker Name : "192.168.5.112"
		 *
		 * Calling : Checkers.accessCheckers().isCheckersServerExists("192.168.5.112");
		 *********************************************************************************************/
		boolean flag = false;
		/** Checker Server Exists or not using RestAPI **/
		if (master.UI_REST == "REST") {
			HashMap<String, Integer> scanResponse = RestApiCaller.accessRestApiCaller().getListOfAllCheckers(null);
			if (scanResponse.containsKey(Name)) {
				this.objBrowser.objTLM.addReport("[ REPORT | isCheckersServerExists ] : Checker server is exists...",
						1);
				flag = true;
			} else {
				this.objBrowser.objTLM
						.addReport("[ REPORT | isCheckersServerExists ] : Checker server is does not exists...", 1);
				flag = false;
			}
		} else if (master.UI_REST == "UI") {
			this.objBrowser.objTLM.addReport(
					"ALB [Checker :: isCheckersServerExists] : This API return true if checker is exist and not than false.",
					1);
			this.gotoCheckerServerPage();
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			List<WebElement> elemList = ElementParser.accessParser().getListOfElements("ALL", wb);
			for (WebElement elem : elemList) {
				System.out.println(elem.getText());
				if (elem.getText().trim().contains(Name)) {
					this.objBrowser.objTLM
							.addReport("[ REPORT | isCheckersServerExists ] : Checker server is exists...", 1);
					flag = true;
				}
			}
			int CheckerCol = 0;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
				Table objTable = new Table(elem);
				CheckerCol = objTable.getColIdxOfHeader("Checker Server Address");
				if (CheckerCol > 0) {
					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
						try {
							Table innerobjTable = new Table(elemObj);
							System.out.println(innerobjTable.getCellInstance(0, CheckerCol).getText());
							if (innerobjTable.getCellInstance(0, CheckerCol).getText().contains(Name + "@9000")) {
								return true;
							}
						} catch (Exception e) {
						}
					}
				}
			}
			flag = false;
		}
		return flag;
	}

	/****************************************************************************************
	 * CHECK EXISTENCE OF A CHECKER
	 ****************************************************************************************/
	public void registerCheckerServers(TreeMap<Integer, HashMap<String, String>> checkersMap) {
		/********************************************************************************************
		 * <This API register a checker.>
		 * 
		 * Parameter : TreeMap<Integer, HashMap<String, String>> checkersMap = new
		 * TreeMap<Integer, HashMap<String, String>>(); HashMap<String, String> innerMap
		 * = new HashMap<String, String>(); innerMap.put("Address", "192.168.5.112");
		 * innerMap.put("Port", "9000"); checkersMap.put(1, innerMap);
		 *
		 * Calling : Checkers.accessCheckers().registerCheckerServers(checkersMap);
		 *********************************************************************************************/

		if (master.UI_REST == "REST") {
			this.objBrowser.objTLM.addReport("ALB [Checker :: registerCheckerServers] : This API register a checker.",
					1);
			for (int key : checkersMap.keySet()) {
				if (!this.isCheckersServerExists(checkersMap.get(key).get("Address"))) {
					String resp = RestApiCaller.accessRestApiCaller().registerChecker(
							checkersMap.get(key).get("Address"), Integer.parseInt(checkersMap.get(key).get("Port")),
							null);
					if (resp.equals("Checker registered.")) {
						this.objBrowser.objTLM.addReport("ALB [Checker :: registerCheckerServers] : <"
								+ checkersMap.get(key).get("Address") + " > checker registered successfully.", 1, "EQ",
								1, 1);
					} else {
						this.objBrowser.objTLM.addReport("ALB [Checker :: registerCheckerServers] : <"
								+ checkersMap.get(key).get("Address") + " > checker not registered successfully.", 1,
								"EQ", 0, 1);
					}
				} else {
					this.objBrowser.objTLM.addReport("ALB [Checker :: registerCheckerServers] : <"
							+ checkersMap.get(key).get("Address") + " > checker already registered.", 1);
				}
			}
		} else if (master.UI_REST == "UI") {

			this.objBrowser.objTLM.addReport("ALB [Checker :: registerCheckerServers] : This API register a checker.",
					1);
			System.out.println(checkersMap);
			int flag = 0;
			WebElement webelementpop = null;
			for (int key : checkersMap.keySet()) {
				if (!this.isCheckersServerExists(checkersMap.get(key).get("Address"))) {
					ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
					WebElement wb = elementparser.getElementObj();
					WebUtility.accessWebUtility().selectFormButton(null, "Register");
					Browser.getBrowserInstance().delay(2);
					webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
					List<WebElement> tableElem = webelementpop.findElements(By.tagName("table"));
					Table objTable = new Table(tableElem.get(0));
					int col_Address = objTable.getColIdxOfHeader("Address *");
					int col_Port = objTable.getColIdxOfHeader("Port *");
					for (WebElement elem : objTable.getElementObjListOfCell(1, col_Address)) {
						for (WebElement inputElem : elem.findElements(By.tagName("input"))) {
							if (inputElem.isDisplayed()
									&& inputElem.getAttribute("class").equals("dijitReset dijitInputInner")) {
								WebUtility.accessWebUtility().setElementText(inputElem,
										checkersMap.get(key).get("Address"));
								flag = 1;
								break;
							}
						}
						if (flag == 1) {
							break;
						}
					}
					for (WebElement elem : objTable.getElementObjListOfCell(1, col_Port)) {
						for (WebElement inputElem : elem.findElements(By.tagName("input"))) {
							if (inputElem.isDisplayed()
									&& inputElem.getAttribute("class").equals("dijitReset dijitInputInner")) {
								WebUtility.accessWebUtility().setElementText(inputElem,
										checkersMap.get(key).get("Port"));
								flag = 2;
								break;
							}
						}
						if (flag == 2) {
							break;
						}
					}
					WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "register");
					// TODO Check toaster Messages. for validation.
				}
			}
		}

	}

	/****************************************************************************************
	 * CHANGE CHECKER PRIORITY AS PRIMARY & SECONDARY
	 ****************************************************************************************/
	public void changesCheckerPriority(HashMap<String, String> CheckerwithPriorty) {
		/********************************************************************************************
		 * <This API change the priority of different checkers simultaneously.>
		 * 
		 * Parameters : HashMap<String, String> variable = new HashMap<String,
		 * String>(); val.put("192.168.5.112", "Primary"); val.put("192.168.4.166",
		 * "Secondary");
		 *
		 * Calling : Checkers.accessCheckers().changesCheckerPriority(variable);
		 *********************************************************************************************/

		if (master.UI_REST == "REST") {
			this.objBrowser.objTLM
					.addReport("ALB [Checker::changesCheckerPriority] : This API change the priority of checkers.", 1);

			for (Map.Entry<String, String> entry : CheckerwithPriorty.entrySet()) {
				JSONArray jsonArray = new JSONArray();
				Integer id = RestApiCaller.accessRestApiCaller().getIdOfChecker(entry.getKey(), null);
				jsonArray.put(id);
				RestApiCaller.accessRestApiCaller().make_Checker_Primary_Secondary(jsonArray, entry.getValue(), null);
			}
		} else if (master.UI_REST == "UI") {

			this.objBrowser.objTLM
					.addReport("ALB [Checker::changesCheckerPriority] : This API change the priority of checkers.", 1);
			/* Check Argument */
			if (CheckerwithPriorty instanceof HashMap) {
				this.objBrowser.objTLM.addReport(
						"[ REPORT | changesCheckerPriority ] : Correct type of argument is passed... ", 1, "EQ", 1, 1);
			} else {
				this.objBrowser.objTLM.addReport(
						"[ REPORT | changesCheckerPriority ] : Wrong type of argument is passed... ", 1, "EQ", 0, 1);
				return;
			}
			/* Goto Checker Server Page. */
			// this.gotoCheckerServerPage();
			// Browser.getBrowserInstance().delay(5);
			/* Click on required check box for primary */
			if (CheckerwithPriorty.containsValue("Primary")) {
				for (String key : CheckerwithPriorty.keySet()) {
					if (CheckerwithPriorty.get(key).equalsIgnoreCase("Primary")) {
						if (this.isCheckersServerExists(key)) {
							this.objBrowser.objTLM.addReport(
									"[ REPORT | changesCheckerPriority ] : Checker Server exists... ", 1, "EQ", 1, 1);
						} else {
							this.objBrowser.objTLM.addReport(
									"[ REPORT | changesCheckerPriority ] : Checker Server exists... ", 1, "EQ", 0, 1);
							continue;
						}
						int AllowCol, CheckerCol;
						AllowCol = CheckerCol = 0;
						for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
								ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
							Table objTable = new Table(elem);
							AllowCol = objTable.getColIdxOfHeader("Allocated Cores");
							if (AllowCol > 0) {
								CheckerCol = objTable.getColIdxOfHeader("Checker Server Address");
								break;
							}
						}
						/* Enter Value in Required Combo. */
						for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",

								ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
							try {
								Table objTable = new Table(elemObj);
								System.out.println(objTable.getCellInstance(0, CheckerCol).getText());
								if (objTable.getCellInstance(0, CheckerCol).getText().contains(key)) {

									objTable.getCellInstance(0, 0).click();
									break;
								}
							} catch (Exception e) {
							}
						}
					}

				}
				/* Click on change priority. */
				for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
						ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
					if (elem.getAttribute("class").equals("arrowicon")) {
						TLM.accessTLM().addReport(
								" [ REPORT | changesCheckerPriority ] : Clicked on [ Set priority as ] Button... ", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						for (WebElement ele : ElementParser.accessParser().getListOfElements("a",
								ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
							if (ele.getText().trim().equalsIgnoreCase("Primary")) {
								TLM.accessTLM().addReport(
										" [ REPORT | changesCheckerPriority ] : Clicked on " + ele.getText()
												+ " Button... ",
										1, "EQ", WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
								break;
							}
						}
					}
				}
				// TODO Check toaster Messages. for validation.
			}
			/* Click on required check box for Secondary */
			if (CheckerwithPriorty.containsValue("Secondary")) {
				for (String key : CheckerwithPriorty.keySet()) {
					if (CheckerwithPriorty.get(key).equalsIgnoreCase("Secondary")) {
						if (this.isCheckersServerExists(key)) {
							this.objBrowser.objTLM.addReport(
									"[ REPORT | changesCheckerPriority ] : Checker Server exists... ", 1, "EQ", 1, 1);
						} else {
							this.objBrowser.objTLM.addReport(
									"[ REPORT | changesCheckerPriority ] : Checker Server exists... ", 1, "EQ", 0, 1);
							continue;
						}
						ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
						WebElement wb = elementparser.getElementObj();
						// WebUtility.accessWebUtility().editFormElementForLabel(wb, key + "@9000",
						// "CheckBox", "ON","Backward");
						int AllowCol, CheckerCol;
						AllowCol = CheckerCol = 0;
						for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
								ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
							Table objTable = new Table(elem);
							AllowCol = objTable.getColIdxOfHeader("Allocated Cores");
							if (AllowCol > 0) {
								CheckerCol = objTable.getColIdxOfHeader("Checker Server Address");
								break;
							}
						}
						/* Enter Value in Required Combo. */
						for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
								ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {

							try {
								Table objTable = new Table(elemObj);
								System.out.println(objTable.getCellInstance(0, CheckerCol).getText());
								if (objTable.getCellInstance(0, CheckerCol).getText().contains(key)) {

									objTable.getCellInstance(0, 0).click();
									break;

								}
							} catch (Exception e) {
							}

						}
					}
				}
				/* Click on change priority. */
				for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
						ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
					if (elem.getAttribute("class").equals("arrowicon")) {
						TLM.accessTLM().addReport(
								" [ REPORT | changesCheckerPriority ] : Clicked on [ Set priority as ] Button... ", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						for (WebElement ele : ElementParser.accessParser().getListOfElements("a",
								ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
							if (ele.getText().trim().equalsIgnoreCase("Secondary")) {
								TLM.accessTLM().addReport(
										" [ REPORT | changesCheckerPriority ] : Clicked on " + ele.getText()
												+ " Button... ",
										1, "EQ", WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
								break;
							}
						}
					}
				}
				// TODO Check toaster Messages. for validation.
			}
		}
	}

	/******************************
	 * changesCheckerPriority API get finished
	 **********************************************/

	/****************************************************************************************
	 * DELETE CHECKERS SIMULTANEOUSLY *
	 ****************************************************************************************/
	public void deleteChecker(List<String> CheckerList, String option) {
		/********************************************************************************************
		 * <This API delete different checkers simultaneously.>
		 * 
		 * Parameters : List <String> checkerList = new ArrayList<String>(); option:
		 * Need to Pass "OK" or "Cancel" checkerList.add("192.168.5.112");
		 *
		 * Calling : Checkers.accessCheckers().deleteChecker(checkerList,"OK");
		 * 
		 *********************************************************************************************/
		if (master.UI_REST == "REST") {
			this.objBrowser.objTLM
					.addReport("ALB [Checker::deleteChecker] : This API delete different checkers simultaneously.", 1);
			for (String checker : CheckerList) {
				Integer id = RestApiCaller.accessRestApiCaller().getIdOfChecker(checker, null);
				RestApiCaller.accessRestApiCaller().deleteParticularChecker(Integer.toString(id), null);
			}
		} else if (master.UI_REST == "UI") {

			this.objBrowser.objTLM
					.addReport("ALB [Checker::deleteChecker] : This API delete different checkers simultaneously.", 1);
			/* Check Argument */
			if (CheckerList instanceof List) {
				this.objBrowser.objTLM.addReport("[ REPORT | deleteChecker ] : Correct type of argument is passed... ",
						1, "EQ", 1, 1);
			} else {
				this.objBrowser.objTLM.addReport("[ REPORT | deleteChecker ] : Wrong type of argument is passed... ", 1,
						"EQ", 0, 1);
				return;
			}
			int checkercount = 0;
			/* Click on required check box of checkers. */
			for (String checker : CheckerList) {
				if (!this.isCheckersServerExists(checker)) {
					this.objBrowser.objTLM.addReport("[ REPORT | deleteChecker ] : Checker Server not exists... ", 1);
					continue;
				} else {
					checkercount++;
					this.objBrowser.objTLM.addReport("[ REPORT | deleteChecker ] : Checker Server exists.", 1);
					int AllowCol, CheckerCol;
					AllowCol = CheckerCol = 0;
					for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
						Table objTable = new Table(elem);
						AllowCol = objTable.getColIdxOfHeader("Allocated Cores");
						if (AllowCol > 0) {
							CheckerCol = objTable.getColIdxOfHeader("Checker Server Address");
							break;
						}
					}
					/* Enter Value in Required Combo. */
					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
						try {
							Table objTable = new Table(elemObj);
							System.out.println(objTable.getCellInstance(0, CheckerCol).getText());
							if (objTable.getCellInstance(0, CheckerCol).getText().contains(checker)) {
								try {
									objTable.getCellInstance(0, 0).click();
									break;
								} catch (Exception e) {
								}
							}
						} catch (Exception e) {
						}
					}

				}
			}
			if (checkercount > 0) {
				Browser.getBrowserInstance().delay(2);
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wb = elementparser.getElementObj();
				/* Click on Delete Button. */
				TLM.accessTLM().addReport(" [ REPORT | deleteChecker ] : Click on Delete Button successfully... ", 1,
						"EQ", WebUtility.accessWebUtility().selectFormButton(null, "Delete") == 1 ? 1 : 0, 1);
				/* Click on delete ok and Cancel */
				WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
				if (option.equalsIgnoreCase("Ok")) {
					TLM.accessTLM().addReport(" [ REPORT | deleteChecker ] : Click on OK Button successfully... ", 1,
							"EQ", WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton") == 1 ? 1 : 0,
							1);
				} else {
					TLM.accessTLM().addReport(" [ REPORT | deleteChecker ] : Click on Cancel Button successfully... ",
							1, "EQ",
							WebUtility.accessWebUtility().selectPopupFormButton(popup, "cancelButton") == 1 ? 1 : 0, 1);
				}
			}
		}
		// TODO Check toaster Messages. for validation.
	}

	/**************************************
	 * deleteChecker API get finished
	 ****************************************************/

	/****************************************************************************************
	 * EDIT ALLOWED CORE AND CORE PER TAKS *
	 ****************************************************************************************/
	public void editCheckerCore(HashMap<String, HashMap<String, String>> checkerCoreMap) {
		/********************************************************************************************
		 * <This API edit the cores(Allowed or core per task) of different checkers
		 * simultaneously.>
		 * 
		 * Parameters : HashMap<String,HashMap<String , String>> checkerCoreMap = new
		 * HashMap<String,HashMap<String , String>>(); HashMap<String , String>
		 * checkerCore1 = new HashMap<String , String>(); HashMap<String,String>
		 * checkerCore2 = new HashMap<String , String>(); checkerCore1.put("Allocated
		 * Cores", "2"); checkerCore2.put("Cores per Task", "2");
		 * checkerCoreMap.put("192.168.5.112",checkerCore1 );
		 * checkerCoreMap.put("192.168.4.166",checkerCore2 );
		 *
		 * Calling : Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		 * 
		 *********************************************************************************************/
		if (master.UI_REST == "REST") {
			/** Update checkers core Using RestAPI **/
			this.objBrowser.objTLM.addReport("ALB [Checker::editCheckerCore] : This API Edit Cores of a checker.", 1);
			for (Map.Entry<String, HashMap<String, String>> outerEntry : checkerCoreMap.entrySet()) {
				String checker = outerEntry.getKey();
				Integer checkerID = RestApiCaller.accessRestApiCaller().getIdOfChecker(checker, null);
				HashMap<String, String> coresMap = outerEntry.getValue();
				if (coresMap != null) {
					String allocatedCores = coresMap.get("Allocated Cores");
					String corePerTask = coresMap.get("Cores per Task");
					RestApiCaller.accessRestApiCaller().updateCoresofGivenID(checkerID, Integer.valueOf(allocatedCores),
							Integer.valueOf(corePerTask), null);
					
				}				
			}
			  this.gotoCheckerServerPage();
		} else if (master.UI_REST == "UI") {

			this.objBrowser.objTLM.addReport("ALB [Checker::editCheckerCore] : This API Edit Cores of a checker.", 1);
			/* Goto Checker Server Page. */
			this.gotoCheckerServerPage();
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			/* Click on Edit Cores Button. */
			ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
			WebElement wb1 = buttonParser.getElementObj();
			TLM.accessTLM().addReport(" [ REPORT | editCheckerCore ] : Click on Edit Cores Button successfully... ", 1,
					"EQ", WebUtility.accessWebUtility().selectFormButton(null, "Edit Cores") == 1 ? 1 : 0, 1);
			String port = SuiteUtility.accessSuiteUtility().getCheckerport();
			/* Get Column number of Allowed Core And Core Per Task */
			int AllowCol = -1;
			int CoreCol = -1;
			int CheckerCol = -1;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
				Table objTable = new Table(elem);
				AllowCol = objTable.getColIdxOfHeader("Allocated Cores");
				CoreCol = objTable.getColIdxOfHeader("Cores per Task");
				CheckerCol = objTable.getColIdxOfHeader("Checker Server Address");
				if (AllowCol > 0 && CoreCol > 0 && CheckerCol > 0)
					break;
			}
			/* Enter Value in Required Combo. */
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
				Table objTable = new Table(elemObj);
				for (String key : checkerCoreMap.keySet()) {
					try {
						if (objTable.getCellInstance(0, CheckerCol).getText().contains(key + "@" + port)) {
							if (checkerCoreMap.get(key).containsKey("Allocated Cores")) {
								for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
										elemObj)) {
									try {
										if (elem.getAttribute("role").equals("option")) {
											elem.click();
											break;
										}
									} catch (Exception e) {
									}
								}
								ElementParser PopUpMenu = ElementParser.accessParser()
										.processElementAsForm("ALERT_MENU_POPUP");
								WebElement wb3 = PopUpMenu.getElementObj();
								for (WebElement tab : ElementParser.accessParser().getListOfElements("td", wb3)) {
									try {
										if (tab.getText().equals(checkerCoreMap.get(key).get("Allocated Cores"))) {
											TLM.accessTLM().addReport(" [ REPORT | editCheckerCore ] : Enter  ["
													+ checkerCoreMap.get(key).get("Allocated Cores")
													+ "] as value of Allocated Cores. ", 1, "EQ",
													WebUtility.accessWebUtility().clickElement(tab) == 1 ? 1 : 0, 1);
											break;
										}
									} catch (Exception e) {
									}

								}

							}
							if (checkerCoreMap.get(key).containsKey("Cores per Task")) {
								int flag = 0;
								for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
										elemObj)) {
									try {
										if (elem.getAttribute("role").equals("option")) {
											if (flag == 1) {
												elem.click();
												break;
											}
											flag++;

										}
									} catch (Exception e) {
									}
								}
								ElementParser PopUpMenu = ElementParser.accessParser()
										.processElementAsForm("ALERT_MENU_POPUP");
								WebElement wb3 = PopUpMenu.getElementObj();
								for (WebElement tab : ElementParser.accessParser().getListOfElements("td", wb3)) {
									try {
										if (tab.getText().equals(checkerCoreMap.get(key).get("Cores per Task"))) {
											TLM.accessTLM().addReport(" [ REPORT | editCheckerCore ] : Enter  ["
													+ checkerCoreMap.get(key).get("Cores per Task")
													+ "] as value of Allocated Cores. ", 1, "EQ",
													WebUtility.accessWebUtility().clickElement(tab) == 1 ? 1 : 0, 1);
											break;
										}
									} catch (Exception e) {
									}
								}
							}
						}
					} catch (Exception e) {
					}
				}
			}
			/* Click on Save Button. */
			Browser.getBrowserInstance().delay(5);
			TLM.accessTLM().addReport(" [ REPORT | editCheckerCore ] : Click on Save Button successfully... ", 1, "EQ",
					WebUtility.accessWebUtility().selectFormButton(null, "Save") == 1 ? 1 : 0, 1);
			// TODO Check toaster Messages. for validation.
		}
	}

	/**************************************
	 * editCheckerCore API get finished
	 ****************************************************/

	/****************************************************************************************
	 * EDIT ALLOWED CORE AND CORE PER TAKS *
	 ****************************************************************************************/
	public HashMap<String, String> getCheckerDetails(String checker) {
		/********************************************************************************************
		 * <This API edit the cores(Allowed or core per task) of different checkers
		 * simultaneously.>
		 * 
		 * Parameters :
		 *
		 * Calling : Checkers.accessCheckers().getCheckerDetails(checkerCoreMap);
		 * 
		 *********************************************************************************************/
		HashMap<String, String> CheckerData = new HashMap<String, String>();
		if (master.UI_REST == "REST") {
		    this.objBrowser.objTLM.addReport(
		        "ALB [Checker::getCheckerDetails] : This API delete different checkers simultaneously.", 1);

		 // directly get HashMap<String, String>
		    HashMap<String, String> restMap =
		        RestApiCaller.accessRestApiCaller().getCheckerDataOfGivenChecker(checker, null);

		    // Map into UI-style CheckerData
		    CheckerData.put("Status", String.valueOf(restMap.getOrDefault("status", "")));
		    CheckerData.put("Ready", String.valueOf(restMap.getOrDefault("ready", "")));
		    CheckerData.put("Type", String.valueOf(restMap.getOrDefault("checker_type", "")));
		    CheckerData.put("Tasks", String.valueOf(restMap.getOrDefault("tasks", "0")));
		    CheckerData.put("Version", String.valueOf(restMap.getOrDefault("version", "")));
		    CheckerData.put("Connected", String.valueOf(restMap.getOrDefault("connected", "")));

		    // Priority → Primary / Secondary
		    String primaryVal = String.valueOf(restMap.getOrDefault("primary", ""));
		    if ("true".equalsIgnoreCase(primaryVal) || "1".equals(primaryVal)) {
		        CheckerData.put("Priority", "Primary");
		    } else {
		        CheckerData.put("Priority", "Secondary");
		    }

		    CheckerData.put("Allocated Cores", String.valueOf(restMap.getOrDefault("allocated_cores", "0")));
		    CheckerData.put("Cores per Task", String.valueOf(restMap.getOrDefault("core_per_task", "0")));
		    CheckerData.put("Total Cores", String.valueOf(restMap.getOrDefault("total_cores", "0")));

		    // Checker Server Address → prefer 'title'
		    String title = String.valueOf(restMap.getOrDefault("title", ""));
		    if (!title.isEmpty()) {
		        CheckerData.put("Checker Server Address", title);
		    } else {
		        String host = String.valueOf(restMap.getOrDefault("host", ""));
		        String addr = String.valueOf(restMap.getOrDefault("address", ""));
		        String port = String.valueOf(restMap.getOrDefault("port", ""));
		        CheckerData.put("Checker Server Address", host + " (" + addr + "@" + port + ")");
		    }
		    this.gotoCheckerServerPage();
		}else if (master.UI_REST == "UI") {

			this.objBrowser.objTLM.addReport(
					"ALB [Checker::getCheckerDetails] : This API delete different checkers simultaneously.", 1);
			/* Goto Checker Server Page. */
			this.gotoCheckerServerPage();
			/* Get Column number of Allowed Core And Core Per Task */

			int AllowCol, CoreCol, Type, Connected, Version, Ready, Tasks, Status, Priority, TotalCores, CheckerCol;
			AllowCol = CoreCol = Type = Connected = Version = Ready = Tasks = Status = Priority = TotalCores = CheckerCol = 0;
			int flag = 0;

			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
				Table objTable = new Table(elem);
				AllowCol = objTable.getColIdxOfHeader("Allocated Cores");
				if (AllowCol > 0) {
					CoreCol = objTable.getColIdxOfHeader("Cores per Task");
					Type = objTable.getColIdxOfHeader("Type");
					Connected = objTable.getColIdxOfHeader("Connected");
					Version = objTable.getColIdxOfHeader("Version");
					Ready = objTable.getColIdxOfHeader("Ready");
					Tasks = objTable.getColIdxOfHeader("Tasks");
					Status = objTable.getColIdxOfHeader("Status");
					Priority = objTable.getColIdxOfHeader("Priority");
					TotalCores = objTable.getColIdxOfHeader("Total Cores");
					CheckerCol = objTable.getColIdxOfHeader("Checker Server Address");
					flag = 1;
				}
				if (flag == 1) {
					break;
				}
			}
			/* Enter Value in Required Combo. */
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
				try {
					Table objTable = new Table(elemObj);
					System.out.println(objTable.getCellInstance(0, CheckerCol).getText());
					if (objTable.getCellInstance(0, CheckerCol).getText()
							.contains(checker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport())) {
						try {
							CheckerData.put("Checker Server Address",
									objTable.getCellInstance(0, CheckerCol).getText());
							CheckerData.put("Type", objTable.getCellInstance(0, Type).getText());
							CheckerData.put("Version", objTable.getCellInstance(0, Version).getText());
							CheckerData.put("Tasks", objTable.getCellInstance(0, Tasks).getText());
							CheckerData.put("Status", objTable.getCellInstance(0, Status).getText());
							CheckerData.put("Priority", objTable.getCellInstance(0, Priority).getText());
							CheckerData.put("Total Cores", objTable.getCellInstance(0, TotalCores).getText());
							CheckerData.put("Allocated Cores", objTable.getCellInstance(0, AllowCol).getText());
							flag = 0;
							for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", elemObj)) {
								if (elem.getTagName().equals("td") && elem.getAttribute("role").equals("gridcell")
										&& elem.getAttribute("class").contains("13")) {
									if ((!elem.getText().equals(null)) || (!elem.getText().equals(""))) {
										CheckerData.put("Cores per Task", elem.getText());
										break;
									}
								}
							}
							List<WebElement> list3 = new ArrayList<WebElement>();
//						list3 = ElementParser.accessParser().getListOfElements("img",objTable.getCellInstance(0, Connected));
							list3 = ElementParser.accessParser().getListOfElements("div",
									objTable.getCellInstance(0, Connected));
							for (WebElement e : list3) {
//							CheckerData.put("Connected", e.getAttribute("src"));
								CheckerData.put("Connected", e.getAttribute("class"));
							}

							List<WebElement> list4 = new ArrayList<WebElement>();
							list4 = ElementParser.accessParser().getListOfElements("div",
									objTable.getCellInstance(0, Ready));
							for (WebElement e : list4) {
								CheckerData.put("Ready", e.getAttribute("class"));
							}

						} catch (Exception e) {
						}
					}
				} catch (Exception e) {

				}
			}

		}
		return CheckerData;
	}

	/***********************************************************
	 * Delete All Checkers.
	 ***********************************************************/
	public void deleteAllCheckers() {
		/***********************************************************************
		 * <This API delete all Checkers.> Parameter : No parameter Calling :
		 * Alerts.accessAlerts().deleteAllCheckers();
		 ***********************************************************************/

		if (master.UI_REST == "REST") {
			this.objBrowser.objTLM.addReport("ALB [Alerts::deleteAllCheckers] : This API delete all Checkers.", 1);
			RestApiCaller.accessRestApiCaller().deleteAllChecker(null);
		} else if (master.UI_REST == "UI") {

			this.objBrowser.objTLM.addReport("ALB [Alerts::deleteAllCheckers] : This API delete all Checkers.", 1);
			this.gotoCheckerServerPage();
			Browser.getBrowserInstance().delay(3);
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			WebUtility.accessWebUtility().editFormElementForLabel(wb, "#", "CheckBox", "ON", "Backward");
			WebElement wb1 = elementparser.getElementObj();
			TLM.accessTLM().addReport(" [ REPORT | deleteAllCheckers ] : Click on Delete Button successfully... ", 1,
					"EQ", WebUtility.accessWebUtility().selectFormButton(null, "Delete") == 1 ? 1 : 0, 1);
			WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
			TLM.accessTLM().addReport(" [ REPORT | deleteChecker ] : Click on OK Button successfully... ", 1, "EQ",
					WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton") == 1 ? 1 : 0, 1);
		}
	}

	/***********************************************************
	 * All Basic Setting Action can take place.
	 ***********************************************************/
	public void basicSettiingAction(String Checker, HashMap<String, String> Data, String Action) {
		/***********************************************************************
		 * <This API take care of all Basic Setting action.> Parameter : No parameter
		 * Calling : Alerts.accessAlerts().basicSettiingAction();
		 ***********************************************************************/
		this.objBrowser.objTLM
				.addReport("ALB [Alerts::basicSettiingAction] : This API take care of all Basic Setting action.", 1);
		this.gotoCheckerServerPage();
		Browser.getBrowserInstance().delay(3);
		// Click on Required Checker.

		Checkers.accessCheckers().clickonChecker(Checker);
//		int CheckerCol = 0;
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
//				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//			try{
//				Table objTable = new Table(elem);
//				CheckerCol = objTable.getColIdxOfHeader("Checker Server Address");
//				if(CheckerCol>0){
//					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
//							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//						Table TableObj = new Table(elemObj);
//						if(TableObj.getCellInstance(0, CheckerCol).getText().contains(Checker + "@9000")){
//							WebUtility.accessWebUtility().clickElement(TableObj.getCellInstance(0, CheckerCol));
//						}
//					}
//				}
//			}catch(Exception e){  }
//		}
		// Click on Basic setting
		int count, row, col, flag;
		count = row = col = flag = 0;
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("table", wb);
		while (count < elemList.size()) {
			Table objTable = new Table(elemList.get(count));
			row = objTable.getRowCount();
			col = objTable.getColCountOfRow(row - 1);
			for (int i = 0; i < row; i++) {
				for (int j = 0; j < col; j++) {
					if (objTable.getCellInstance(i, j).getText().trim().equals("Basic Settings")) {
						List<WebElement> list = new ArrayList<WebElement>();
						list = ElementParser.accessParser().getListOfElements("div", objTable.getCellInstance(i, j));
						for (WebElement e : list) {
							TLM.accessTLM().addReport(
									" [ REPORT | selectSpecifiedAlertPage ] : Clicking done on the "
											+ e.getAttribute("title").trim() + " .. ",
									1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
							flag = 1;
						}
					}
				}
			}
			if (flag == 1)
				break;
		}
		// Click on Drop Down
		Browser.getBrowserInstance().delay(3);
		for (WebElement element : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section",
						1);
			}
		}
		// Click on Edit Button
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement web = elementparser2.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		// Enter Values
		ElementParser parser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement objForm = parser.getElementObj();
		if (Data.containsKey("Allocated Core Limit"))
			WebUtility.accessWebUtility().editFormElementForLabel(objForm, "Allocated Core Limit", "Edit",
					Data.get("Allocated Core Limit"), "Forward");
		if (Data.containsKey("Cores per Task"))
			WebUtility.accessWebUtility().editFormElementForLabel(objForm, "Cores per Task", "Edit",
					Data.get("Cores per Task"), "Forward");
//		if(Data.containsKey("Copy files locally for verification"))
//			WebUtility.accessWebUtility().editFormElementForLabel(objForm, "Copy files locally for verification", "CheckBox", Data.get("Copy files locally for verification"), "Forward");
		if (Data.containsKey("Copy shared files for verification"))
			if (Data.get("Copy shared files for verification").contains("ON")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
						ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
					if (null != elem.getAttribute("name") && elem.getAttribute("name").contains("copyFiles")) {
						TLM.accessTLM().addReport("[Clicking on CheckBox]", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem), 1);
						Browser.getBrowserInstance().delay(3);
						break;
					}
				}
			} else {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
						ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
					if (null != elem.getAttribute("name") && elem.getAttribute("name").contains("copyFiles")) {
						TLM.accessTLM().addReport("[Clicking on CheckBox]", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem), 1);
						Browser.getBrowserInstance().delay(3);
						break;
					}
				}
			}
		// Click on Save or Discard Button
		if (Action.equalsIgnoreCase("Save"))
			WebUtility.accessWebUtility().selectFormButton(null, "Save");
		else if (Action.equalsIgnoreCase("Discard"))
			WebUtility.accessWebUtility().selectFormButton(null, "Discard");
		else
			this.objBrowser.objTLM.addReport("[MESS : basicSettiingAction ] Wrong argument pass as action.", 1, "EQ", 0,
					1);
		Browser.getBrowserInstance().delay(5);
	}

	/***********************************************************
	 * All Project Folder Action can take place.
	 ***********************************************************/
	public void projectFolderAction(String Checker, String Path, String Action, String option) {
		/***********************************************************************
		 * <This API take care of all project folder action.> Parameter : No parameter
		 * Calling : Checkers.accessCheckers().projectFolderAction("192.168.5.112",
		 * "D:\\", "Add", "Add");
		 * Checkers.accessCheckers().projectFolderAction("192.168.5.112", "d:\\", "Set
		 * As Current", "");
		 * Checkers.accessCheckers().projectFolderAction("192.168.5.112", "d:\\",
		 * "Delete", "OK");
		 ***********************************************************************/
		
		if (master.UI_REST == "REST") {
			this.objBrowser.objTLM
			.addReport("ALB [Alerts::projectFolderAction] : This API takecare of all project folder action.", 1);
			
			Integer checkerID = RestApiCaller.accessRestApiCaller().getIdOfChecker(Checker, null);
			RestApiCaller.accessRestApiCaller().actionsOnChecker(checkerID, Action, Path, null);
			
		} else if (master.UI_REST == "UI") {		
		this.objBrowser.objTLM
				.addReport("ALB [Alerts::projectFolderAction] : This API takecare of all project folder action.", 1);
		this.gotoCheckerServerPage();
		Browser.getBrowserInstance().delay(3);
		// Click on Required Checker.
		int CheckerCol = 0;
		int exit = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			try {
				Table objTable = new Table(elem);
				CheckerCol = objTable.getColIdxOfHeader("Checker Server Address");
				if (CheckerCol > 0) {
					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
						try {
							Table TableObj = new Table(elemObj);
							if (TableObj.getCellInstance(0, CheckerCol).getText().contains(Checker)) {
								WebElement e = TableObj.getCellInstance(0, CheckerCol);
								for (WebElement elem1 : ElementParser.accessParser().getListOfElements("ALL", e)) {
									if (elem1.getTagName().equals("a")) {
										if (elem1.getText().contains(Checker)) {
											TLM.accessTLM().addReport(
													" [ REPORT | enableDisableAlert ] : Clicked on required checker.",
													1, "EQ",
													WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
											break;
										}
									}
								}
								exit = 1;
								break;
							}
						} catch (Exception e) {
						}
					}
					if (exit == 1)
						break;
				}
			} catch (Exception e) {
			}
		}
		// Click on Project Folders
		int count, row, col, flag;
		count = row = col = flag = 0;
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("table", wb);
		while (count < elemList.size()) {
			Table objTable = new Table(elemList.get(count));
			row = objTable.getRowCount();
			col = objTable.getColCountOfRow(row - 1);
			for (int i = 0; i < row; i++) {
				for (int j = 0; j < col; j++) {
					if (objTable.getCellInstance(i, j).getText().trim().equals("Project Folders")) {
						List<WebElement> list = new ArrayList<WebElement>();
						list = ElementParser.accessParser().getListOfElements("div", objTable.getCellInstance(i, j));
						for (WebElement e : list) {
							TLM.accessTLM().addReport(
									" [ REPORT | selectSpecifiedAlertPage ] : Clicking done on the "
											+ e.getAttribute("title").trim() + " .. ",
									1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
							flag = 1;
						}
					}
				}
			}
			if (flag == 1) {
				break;
			} else {
				count += 1;
			}
			if (count == elemList.size()) {
				this.objBrowser.objTLM.addReport(
						"REPORT : CheckerProjectFOlder | Not able to find the Project folder tab", 1, "EQ", 0, 1);
				return;
			}
		}
		/*** Click on User Account button on right upper side ***/
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		// Browser.getBrowserInstance().delay(3);
		// for (WebElement element:ElementParser.accessParser().getListOfElements(
		// "div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
		// if(null !=element.getAttribute("data-dojo-attach-point") &&
		// element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
		// element.click();
		// this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down
		// button in header Section", 1);
		// }
		// }

		if (Action.equalsIgnoreCase("Add")) {
			// Click on Add Button
			ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement web = elementparser2.getElementObj();
			WebUtility.accessWebUtility().selectFormButton(null, "Add");
			// Create form of Pop up
			ElementParser parser2 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement popup = parser2.getElementObj();
			// Enter Value in edit box
			WebUtility.accessWebUtility().editFormElementForLabel(popup, "Specify folder path *", "Edit", Path,
					"Forward");
			// Click on add button
			if (option.equalsIgnoreCase("Add"))
				WebUtility.accessWebUtility().selectPopupFormButton(popup, "add");
			else if (option.equalsIgnoreCase("Close"))
				WebUtility.accessWebUtility().selectPopupFormButton(popup, "closeButtonNode");
			else
				this.objBrowser.objTLM.addReport("[MESS : basicSettiingAction ] Wrong argument pass as action.", 1,
						"EQ", 0, 1);
		}

		if (Action.equalsIgnoreCase("Set As Current") || Action.equalsIgnoreCase("Delete")) {
			// Select required address
			ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement web = elementparser2.getElementObj();
			WebUtility.accessWebUtility().editFormElementForLabel(web, Path, "CheckBox", "ON", "Backward");
			// Click on Delete button

			if (Action.equalsIgnoreCase("Delete")) {
				WebUtility.accessWebUtility().selectFormButton(null, "Delete");
				/* Click on delete ok and Cancel */
				WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
				if (option.equalsIgnoreCase("Ok")) {
					TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on OK Button successfully... ", 1,
							"EQ", WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton") == 1 ? 1 : 0,
							1);
				} else if (option.equalsIgnoreCase("Cancel")) {
					TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on Cancel Button successfully... ", 1,
							"EQ",
							WebUtility.accessWebUtility().selectPopupFormButton(popup, "cancelButton") == 1 ? 1 : 0, 1);
				} else if (option.equalsIgnoreCase("Popup")) {
					System.out.println("It work for default project pop up");
					// TODO It work for default project pop up
				} else {
					TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Wrong Argument is passed.", 1, "EQ", 0, 1);
				}
			}
			// Click on Set As Current
			if (Action.equalsIgnoreCase("Set As Current"))
				WebUtility.accessWebUtility().selectFormButton(null, "Set As Current");

		}
		}
	}

	/***********************************************************
	 * Edit Mapping Address.
	 ***********************************************************/
	public void POS_GUI_BG038LocationAction(String Checker, HashMap<String, String> Paths, String option) {
		/***********************************************************************
		 * <This API Edit Mapping Address.> Parameter : HashMap<String,String> data =
		 * new HashMap<String, String>();
		 * data.put("\\\\192.168.4.150\\data1\\teststreams", "required address");
		 * 
		 * Option : "Discard" or "Save" Checker : "192.168.5.112" Calling :
		 * Checkers.accessCheckers().mappedLocationAction("192.168.5.112", data,
		 * "Save");
		 ***********************************************************************/
		this.objBrowser.objTLM.addReport("ALB [Alerts::mappedLocationAction] : This API Edit Mapping Address.", 1);
		this.gotoCheckerServerPage();
		Browser.getBrowserInstance().delay(3);
		/** Click on Required Checker. */
		int CheckerCol = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			try {
				Table objTable = new Table(elem);
				CheckerCol = objTable.getColIdxOfHeader("Checker Server Address");
				if (CheckerCol > 0) {
					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
						Table TableObj = new Table(elemObj);
						if (TableObj.getCellInstance(0, CheckerCol).getText().contains(Checker + "@9000")) {
							WebUtility.accessWebUtility().clickElement(TableObj.getCellInstance(0, CheckerCol));
						}
					}
				}
			} catch (Exception e) {
			}
		}
		/** Click on mapped location */
		int count, row, col, flag;
		count = row = col = flag = 0;
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("table", wb);
		while (count < elemList.size()) {
			Table objTable = new Table(elemList.get(count));
			row = objTable.getRowCount();
			col = objTable.getColCountOfRow(row - 1);
			for (int i = 0; i < row; i++) {
				for (int j = 0; j < col; j++) {
					if (objTable.getCellInstance(i, j).getText().equals("Mapped Locations")) {
						List<WebElement> list = new ArrayList<WebElement>();
						list = ElementParser.accessParser().getListOfElements("div", objTable.getCellInstance(i, j));
						for (WebElement e : list) {
							TLM.accessTLM().addReport(
									" [ REPORT | selectSpecifiedAlertPage ] : Clicking done on the "
											+ e.getAttribute("title").trim() + " .. ",
									1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
							flag = 1;
						}
					}
				}
			}
			if (flag == 1)
				break;
		}
		/** Click on Drop Down */
		Browser.getBrowserInstance().delay(2);
		for (WebElement element : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section",
						1);
			}
		}
		/** Click on Edit button */
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement web = elementparser2.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/** Enter Value */
		for (String OldPath : Paths.keySet())
			WebUtility.accessWebUtility().editFormElementForLabel(web, OldPath, "Edit", Paths.get(OldPath), "Forward");
		/** Click on save or Discard button */
		if (option.equalsIgnoreCase("Save"))
			WebUtility.accessWebUtility().selectFormButton(null, "Save");
		else if (option.equalsIgnoreCase("Discard"))
			WebUtility.accessWebUtility().selectFormButton(null, "Discard");
		else
			this.objBrowser.objTLM.addReport("[MESS : basicSettiingAction ] Wrong argument pass as action.", 1, "EQ", 0,
					1);
	}

	public HashMap<String, String> getCheckercfgDetail(String Path) {
		HashMap<String, String> data = new HashMap<String, String>();
		BufferedReader br = null;
		try {
			String sCurrentLine;
			br = new BufferedReader(new FileReader(Path + "\\checker.cfg"));
			while ((sCurrentLine = br.readLine()) != null) {
				sCurrentLine = sCurrentLine.replace(" ", "");
				if (sCurrentLine.contains("=")) {
					try {
						data.put(sCurrentLine.split("=")[0], sCurrentLine.split("=")[1]);
					} catch (Exception e) {
						data.put(sCurrentLine.split("=")[0], "");
					}
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		return data;
	}

	/***********************************************************
	 * Used for mapping checkers.
	 ***********************************************************/
	public void checkerMapping(String checker, HashMap<String, ArrayList<String>> map, String button) {
		/***********************************************************************
		 * <This API is used for mapping checkers.> Parameter : HashMap<String,
		 * ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		 * map.put(source,ArrayList<>{destinations}
		 * 
		 * 
		 * Calling : Checkers.accessCheckers().checkerMapping("Content Location
		 * Mapping", map, "Save");
		 ***********************************************************************/
		this.objBrowser.objTLM.addReport("ALB [Checkers::checkerMapping] : This API used for mapping checkers.", 1);
		WebElement source = null;
		WebElement destination = null;

		this.gotoCheckerServerPage();
		this.selectMappingPage(checker);

		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form)) {
			if (null != elem.getAttribute("id") && elem.getAttribute("id").equals("checkerSource")) {
				for (WebElement spanElem : elem.findElements(By.tagName("span"))) {
					source = spanElem;
					break;
				}
			}
		}

		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("td", form)) {
			if (elm.getAttribute("class").contains("field-Preferred-Checkers")) {
				for (WebElement wb : ElementParser.accessParser().getListOfElements("div", elm)) {
					if (null != wb.getAttribute("style")) {
						destination = wb;
						break outer;
					}
				}
			}
		}
		String xto = Integer.toString(source.getLocation().x);
		String yto = Integer.toString(source.getLocation().y);
		((JavascriptExecutor) driver).executeScript(
				"function simulate(f,c,d,e){var b,a=null;for(b in eventMatchers)if(eventMatchers[b].test(c)){a=b;break}if(!a)return!1;document.createEvent?(b=document.createEvent(a),a==\"HTMLEvents\"?b.initEvent(c,!0,!0):b.initMouseEvent(c,!0,!0,document.defaultView,0,d,e,d,e,!1,!1,!1,!1,0,null),f.dispatchEvent(b)):(a=document.createEventObject(),a.detail=0,a.screenX=d,a.screenY=e,a.clientX=d,a.clientY=e,a.ctrlKey=!1,a.altKey=!1,a.shiftKey=!1,a.metaKey=!1,a.button=1,f.fireEvent(\"on\"+c,a));return!0} var eventMatchers={HTMLEvents:/^(?:load|unload|abort|error|select|change|submit|reset|focus|blur|resize|scroll)$/,MouseEvents:/^(?:click|dblclick|mouse(?:down|up|over|move|out))$/}; "
						+ "simulate(arguments[0],\"mousedown\",0,0); simulate(arguments[0],\"mousemove\",arguments[1],arguments[2]); simulate(arguments[0],\"mouseup\",arguments[1],arguments[2]); ",
				destination, xto, yto);

	}

	public void registerChecker_UsingAPI(String IP, String Port) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector Checker = new Vector();
		Checker.addElement(IP);
		Checker.addElement(new Integer(Port));
		try {
			AdminBaton.execute("Setup.Checkers.register", Checker);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void makecheckerSecondary(String Checkername) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null;
		Vector param = new Vector();
		param.add(Checkername);
		try {
			object = AdminBaton.execute("Setup.Checkers.makeSecondaryChecker", param);
			if (object.toString().equals("true")) {
				this.objBrowser.objTLM.addReport(
						" [ Report | Testcases ] : the checker " + Checkername + " has been changed to secondary", 1,
						"EQ", 1, 1);
			} else {
				this.objBrowser.objTLM.addReport(
						" [ Report | Testcases ] : the checker " + Checkername + " has been changed to secondary", 1,
						"EQ", 0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void makecheckerPrimary(String Checkername) {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null;
		Vector param = new Vector();
		param.add(Checkername);
		try {
			object = AdminBaton.execute("Setup.Checkers.makePrimaryChecker", param);
			if (object.toString().equals("true")) {
				this.objBrowser.objTLM.addReport(
						" [ Report | Testcases ] : the checker " + Checkername + " has been changed to primary", 1,
						"EQ", 1, 1);
			} else {
				this.objBrowser.objTLM.addReport(
						" [ Report | Testcases ] : the checker " + Checkername + " has been changed to primary", 1,
						"EQ", 0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void editCheckerCoreUsingAPI(HashMap<String, HashMap<String, String>> checkerCoreMap) {
		/********************************************************************************************
		 * <This API edit the cores(Allowed or core per task) of different checkers
		 * simultaneously.>
		 *
		 * Parameters : HashMap<String,HashMap<String , String>> checkerCoreMap = new
		 * HashMap<String,HashMap<String , String>>(); HashMap<String , String>
		 * checkerCore1 = new HashMap<String , String>(); HashMap<String,String>
		 * checkerCore2 = new HashMap<String , String>(); checkerCore1.put("Allocated
		 * Cores", "2"); checkerCore2.put("Cores per Task", "2");
		 * checkerCoreMap.put("192.168.5.112",checkerCore1 );
		 * checkerCoreMap.put("192.168.4.166",checkerCore2 );
		 *
		 * Calling : Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		 *
		 *********************************************************************************************/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String localChecker = SuiteUtility.accessSuiteUtility().localChecker();

	    if ("127.0.0.1".equals(localChecker) || "localhost".equalsIgnoreCase(localChecker)) {
	        localChecker = SuiteUtility.accessSuiteUtility().getSystemIP(); 
	        if (localChecker == null) {
	            System.out.println("Unable to resolve system IP. Aborting core update.");
	            return;
	        }
	    }
		int allocatedCore = Integer
				.parseInt(checkerCoreMap.get(SuiteUtility.accessSuiteUtility().localChecker()).get("Allocated Cores"));
		int perTaskCore = Integer
				.parseInt(checkerCoreMap.get(SuiteUtility.accessSuiteUtility().localChecker()).get("Cores per Task"));

		String que = "Select checker from lastconfig";

		// String checkerport =
		// UserData.fetchFirstValueFromQuery(que).toString().split(":");

		//
		Vector perTaskCoreData = new Vector();
		perTaskCoreData.addElement(perTaskCore);
		perTaskCoreData.addElement(localChecker + "@"
				+ SuiteUtility.accessSuiteUtility().getCheckerport());
		try {

			AdminBaton.execute("Setup.Checkers.setCorePerTask", perTaskCoreData);
		} catch (Exception error) {

		}

		Vector allocatedCoreData = new Vector();
		allocatedCoreData.addElement(allocatedCore);
		allocatedCoreData.addElement(localChecker + "@"
				+ SuiteUtility.accessSuiteUtility().getCheckerport());
		try {

			AdminBaton.execute("Setup.Checkers.setAllowedCoresLimit", allocatedCoreData);
		} catch (Exception error) {
		}

		perTaskCoreData = new Vector();
		perTaskCoreData.addElement(perTaskCore);
		perTaskCoreData.addElement(localChecker + "@"
				+ SuiteUtility.accessSuiteUtility().getCheckerport());
		try {
			AdminBaton.execute("Setup.Checkers.setCorePerTask", perTaskCoreData);
		} catch (Exception error) {
		}
	}

	/***
	 * This method i used to click on Given Checker on checker Page
	 * Checkers.accessCheckers().clickonChecker(192.168.4.137)
	 * 
	 * @param checkerIP
	 */
	public void clickonChecker(String checkerIP) {
		String machinename = null;
		String link = null;
		InetAddress inetAddress = null;
		try {
			inetAddress = InetAddress.getLocalHost();
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		machinename = RestApiCaller.accessRestApiCaller().getHostMachineName(null);
		String domainname = inetAddress.getCanonicalHostName();
		if (domainname.contains("noida.interrasystems.com")) {
			link = machinename + ".noida.interrasystems.com" + " (" + checkerIP + "@"
					+ SuiteUtility.accessSuiteUtility().getCheckerport() + ")";
		} else {
			link = domainname + " (" + checkerIP + "@" + SuiteUtility.accessSuiteUtility().getCheckerport() + ")";
		}
		TLM.accessTLM().addReport("Opening given checker ", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickOnLink(link), 1);
	}
}
