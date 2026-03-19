package com.interra.baton.library.appSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class NetworkServices {
	// Local Variables Declaration
	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private static NetworkServices objNetworkSer = null;

	// Class constructor declared here
	private NetworkServices() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
	}

	public static NetworkServices accessNetworkSer() {
		if (objNetworkSer == null) {
			synchronized (NetworkServices.class) {
				if (objNetworkSer == null) {
					objNetworkSer = new NetworkServices();
				}
			}
		}
		return objNetworkSer;
	}

	/*********************************
	 * Go to NetworkServices
	 *********************************/
	public void GotoNetworkServices() {
		this.objBrowser.objTLM.addReport(" [ MESS | SETUP ] : Clicking on Setup Button................. ", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Network Services")) {
				TLM.accessTLM().addReport(
						"[API | GotoNetworkServices ] : Clicking done on the " + elem.getText().trim() + "..... ", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
	}

	/****************************************************************************************************************
	 * SNMP MANAGERS SECTION
	 *********************************************************************************************************************/
	public boolean IsSNMPManagerExists(String IP_Address) {
		/*
		 * # --------------------------------------------------------------------- #
		 * This function is used for checking weather SNMPManager is exists or not #
		 * --------------------------------------------------------------------- #
		 */
		boolean index = false;
		if (master.UI_REST == "REST") {

			HashMap<String, Integer> response = RestApiCaller.accessRestApiCaller().getListOfAllSNMP(null);
			if (response.containsKey(IP_Address)) {
				index = true;
			}

		} else if (master.UI_REST == "UI") {
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();

			for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
				Table objTable = new Table(tableElem);
				if (objTable.getElementRow(IP_Address, null) != -1) {
					this.objBrowser.objTLM.addReport("MESS : IP_Address already exists ..", 1);
					return true;
				}
			}
		}

		return index;
	}

	public void RegisterSNMPmanagers(TreeMap<String, String> RegisterMap) {
		/*
		 ***************************************************************************
		 * Function for registering a SNMP MANAGER TreeMap<String,String> RegisterMap =
		 * new TreeMap<String, String>();
		 * RegisterMap.put("SNMP Manager IP *","192.168.4.166");
		 * RegisterMap.put("Community *","public"); RegisterMap.put("Port *","162");
		 * Usage: NetworkServices.accessNetworkSer().RegisterSNMPmanagers(RegisterMap);
		 *****************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | SNMP Managers ] : Register SNMP MANAGER API................ ", 1);

		if (master.UI_REST == "REST") {

			String response = RestApiCaller.accessRestApiCaller().registerSNMP(RegisterMap.get("SNMP Manager IP *"),
					RegisterMap.get("Community *"), Integer.valueOf(RegisterMap.get("Port *")), null);
			if (response.equals("SNMP registered.")) {
				this.objBrowser.objTLM.addReport(" [ API | SNMP Managers ] : SNMP registered successfully.  ", 1, "EQ",
						1, 1);
			} else {
				this.objBrowser.objTLM.addReport(" [ API | SNMP Managers ] : SNMP registered successfully. ", 1, "EQ",
						1, 0);
			}

		} else if (master.UI_REST == "UI") {

			TLM.accessTLM()
					.addReport("[ API | RegisterSNMPmanagers  ] :Selecting the Mail Server or SNMP Managers from "
							+ "Network Services DropDown.... ", 1);
			this.selectoptionfromDropDown("Setup/NetworkServices/SNMPManagers");

			Browser.getBrowserInstance().delay(5);
			if (!this.IsSNMPManagerExists(RegisterMap.get("SNMP Manager IP *"))) {
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wb = elementparser.getElementObj();
				WebUtility.accessWebUtility().selectFormButton(null, "Register");
				Browser.getBrowserInstance().delay(5);
				WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "SNMP Manager IP *", "Edit",
						RegisterMap.get("SNMP Manager IP *"), "Forward");
				RegisterMap.remove("SNMP Manager IP *");
				for (String key : RegisterMap.keySet()) {
					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, key, "Edit",
							RegisterMap.get(key), "Forward");
				}
				this.objBrowser.objTLM
						.addReport(" [ API | SNMP Managers ] : Going to Click on register Button................ ", 1);
				WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "register");
			}
		}

	}

	/******************************************************************************************************************************************
	 * MAIL SERVER SECTION
	 ******************************************************************************************************************************************/
	public void SetSMTPServerSettings(TreeMap<String, String> SMTP_ServerMAP) {
		/*
		 ***************************************************************************
		 * Function for Editing Mail Server Settings TreeMap<String,String>
		 * SMTP_ServerMAP = new TreeMap<String, String>();
		 * SMTP_ServerMAP.put("Baton Email Id","btnreg4@nda.interrasystems.com");
		 * SMTP_ServerMAP.put("SMTP Server","192.168.4.181");
		 * SMTP_ServerMAP.put("Port","25"); SMTP_ServerMAP.put("SMTP Account","");
		 * SMTP_ServerMAP.put("Password","abcd");
		 * SMTP_ServerMAP.put("Security *","none"); Usage:
		 * NetworkServices.accessNetworkSer().SetSMTPServerSettings(SMTP_ServerMAP);
		 *****************************************************************************/

		this.objBrowser.objTLM.addReport(" [ API | MAIL SERVER ] : SET_Mail_Server_Settings API ................ ", 1);

		if (master.UI_REST == "REST") {

			HashMap<String, Object> hashMap = new HashMap<>();

			for (Map.Entry<String, String> entry : SMTP_ServerMAP.entrySet()) {
				hashMap.put(entry.getKey(), entry.getValue());
			}
			RestApiCaller.accessRestApiCaller().updateSMTPSettings(hashMap, null);

		} else if (master.UI_REST == "UI") {

			TLM.accessTLM().addReport(
					"[ API | SetSMTPServerSettings  ] :Selecting the Mail Server or SNMP Managers from Network Services "
							+ "DropDown.... ",
					1);
			this.selectoptionfromDropDown("Setup/NetworkServices/MailServer");
			Browser.getBrowserInstance().delay(5);
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			WebUtility.accessWebUtility().selectFormButton(null, "Edit");
			Browser.getBrowserInstance().delay(5);
			elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			for (String key : SMTP_ServerMAP.keySet()) {
				if (SMTP_ServerMAP.get(key) == "null") {
					SMTP_ServerMAP.put(key, "");
				}
				if (!key.equals("Security *")) {
					WebUtility.accessWebUtility().editFormElementForLabel(wb, key, "Edit", SMTP_ServerMAP.get(key),
							"Forward");
				} else {
					List<WebElement> list = ElementParser.accessParser().getListOfElements("td", wb);
					for (WebElement elem : list) {
						System.out.println(elem.getText());
						if (elem.getAttribute("class") != null
								&& elem.getAttribute("class").equals("dijitReset dijitStretch dijitButtonContents")) {
							WebUtility.accessWebUtility().clickElement(elem);
							break;
						}
					}
					ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
					List<WebElement> list1 = new ArrayList<WebElement>();
					list1 = ElementParser.accessParser().getListOfElements("ALL", DropDown.getElementObj());
					for (WebElement elem1 : list1) {
						if (elem1.getAttribute("role") != null && elem1.getAttribute("role").equals("presentation")
								&& SMTP_ServerMAP.get(key).equals(elem1.getText())) {
							WebUtility.accessWebUtility().clickElement(elem1);
							break;
						}
					}
				}
			}

			WebUtility.accessWebUtility().selectFormButton(null, "Save");
		}
	}

	public TreeMap<String, String> GetSMTPServerSettings(int tab) {
		/*
		 ***************************************************************************
		 * Function for fetching data present in Mail Server Settings int tab values 0 :
		 * for without password length or 1 : with password length Usage:
		 * NetworkServices.accessNetworkSer().GetSMTPServerSettings(); Return:
		 * 
		 *****************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | MAIL SERVER ] : GetSMTPServerSettings API ................ ", 1);

		TreeMap<String, String> ValueMap = new TreeMap<String, String>();

		if (master.UI_REST == "REST") {

			 Map<String, Object> rawMap = (Map<String, Object>) RestApiCaller.accessRestApiCaller().getSMTPSettings(null);

		        Map<String, String> keyMapping = new HashMap<>();
		        keyMapping.put("email_id", "Baton Email Id");
		        keyMapping.put("username", "SMTP Account");
		        keyMapping.put("host", "SMTP Server");
		        keyMapping.put("port", "Port");
		        keyMapping.put("security", "Security");
		        keyMapping.put("setting_enabled", "Setting Enabled"); // optional if you need this

		        for (Map.Entry<String, Object> entry : rawMap.entrySet()) {
		            String restKey = entry.getKey();
		            Object val = entry.getValue();

		            String uiKey = keyMapping.get(restKey);
		            if (uiKey == null) continue; 

		            if ("Password".equalsIgnoreCase(uiKey)) {
		                
		                if (tab == 1) {
		                    int length = (val == null) ? 0 : String.valueOf(val).trim().length();
		                    ValueMap.put("Password", String.valueOf(length));
		                }
		            } else {
		                if (val == null || String.valueOf(val).isEmpty()) {
		                    ValueMap.put(uiKey, "null");
		                } else {
		                    ValueMap.put(uiKey, String.valueOf(val));
		                }
		            }
		        }

		        // UI branch always includes Password → add consistent entry
		        if (tab == 1) {
		            ValueMap.put("Password", "0");
		        }

		} else if (master.UI_REST == "UI") {

			this.selectoptionfromDropDown("Setup/NetworkServices/MailServer");
			Browser.getBrowserInstance().delay(5);
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");

			List<WebElement> list = ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj());
			for (WebElement element : list) {
				Table objTable = new Table(element);
				int row = objTable.getRowCount();
				for (int i = 1; i < row; i++) {
					if (!objTable.getCellInstance(i, 0).getText().trim().equals("Password")) {
						if (objTable.getCellInstance(i, 1).getText().isEmpty()) {
							String value = "null";
							ValueMap.put(objTable.getCellInstance(i, 0).getText(), value);
						} else {
							ValueMap.put(objTable.getCellInstance(i, 0).getText(),
									objTable.getCellInstance(i, 1).getText());
						}
					} else {
						if (tab == 1) {
							String length1 = objTable.getCellInstance(i, 1).getText().trim().length() + "";
							ValueMap.put(objTable.getCellInstance(i, 0).getText(), length1);
						}
					}
				}
			}
		}
		return ValueMap;
	}

	/*******************************
	 * Clear E-Mail Queue
	 *******************************/
	public void ClearEMailQueue() {
		/*
		 ***************************************************************************
		 * Function for Clearing E Mail Queue Usage:
		 * NetworkServices.accessNetworkSer().ClearEMailQueue();
		 *****************************************************************************/
		this.objBrowser.objTLM.addReport(" [ API | MAIL SERVER ] : Clear E-Mail Queue  API ................ ", 1);

		if (master.UI_REST == "REST") {

			RestApiCaller.accessRestApiCaller().clear_queueOfSMTPServer(null);

		} else if (master.UI_REST == "UI") {
			SuiteUtility.accessSuiteUtility().freeTCPUDPHTTPPorts();

			TLM.accessTLM().addReport("[ API | SetSMTPServerSettings  ] :Selecting the Mail Server or "
					+ "SNMP Managers from Network Services DropDown.... ", 1);

			Navigator.navigateTo("Mail Server");
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			Browser.getBrowserInstance().delay(3);
			String xpath = "//button[@data-dojo-attach-point='clearQueue']";
			WebUtilityNew.accessWebUtilityNew()
					.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
			try {
				WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on OK Button successfully... ", 1, "EQ",
						WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton") == 1 ? 1 : 0, 1);
			} catch (Exception e) {
			}
			Browser.getBrowserInstance().delay(5);
		}
	}

	/*********************************
	 * ValuesDropDown
	 *********************************/
	public int valuesDropDown(String value) {
		this.GotoNetworkServices();
		Browser.getBrowserInstance().delay(10);
		this.objBrowser.objTLM.addReport(" [ MESS | SETUP ] : Clicking on DropDown   " + value + "................. ",
				1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().equalsIgnoreCase(value)) {
				WebUtility.accessWebUtility().clickElement(elem);
				return 1;
			}
		}
		return 0;
	}

	/*************************************************************************************
	 * This API is used to delete the SNMP
	 * 
	 * @param values : SNMP name to be deleted
	 *************************************************************************************/

	public void deleteSNMP(String[] values) {
		TLM.accessTLM().addReport("[ API | SetSMTPServerSettings  ] :Selecting the Mail Server or SNMP Managers from "
				+ "Network Services DropDown.... ", 1);
		this.selectoptionfromDropDown("Setup/NetworkServices/SNMPManagers");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		if (values.equals("ALL")) {
			for (WebElement elm : ElementParser.accessParser().getListOfElements("th", wb)) {
				if (elm.getAttribute("class").contains("dgrid-selector")) {
					elm.findElement(By.tagName("input")).click();
					TLM.accessTLM().addReport("[ALB | REPORT] : Successfully clicked on the ALL checkbox", 1);
					break;
				}
			}
		} else {
			for (String str : values) {
				for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", wb)) {
					if (elm.getText().contains(str)) {
						for (WebElement elem : ElementParser.accessParser().getListOfElements("td", elm))
							if (null != elem.getAttribute("class")
									&& elem.getAttribute("class").contains("dgrid-selector")) {
								elem.findElement(By.tagName("input")).click();
								TLM.accessTLM().addReport(
										"[ALB | REPORT] : Successfully clicked on the " + str + " checkbox", 1);
								break;
							}
					}
				}
			}

		}
		WebUtility.accessWebUtility().selectFormButton(null, "Delete");
		WebUtility.accessWebUtility().selectPopupFormButton(SuiteUtility.accessSuiteUtility().getBatonPopup(), "input",
				"okButton");
	}

	/********************************************************************************************
	 * This API is used to edit the snmp settings.
	 * 
	 * @param EditMap
	 ********************************************************************************************/

	public int editSNMPsetting(TreeMap<String, String> EditMap) {
		TLM.accessTLM().addReport("[ API | SetSMTPServerSettings  ] :Selecting the Mail Server or SNMP Managers "
				+ "from Network Services DropDown.... ", 1);
		this.selectoptionfromDropDown("Setup/NetworkServices/SNMPManagers");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  FORM");
		WebElement wb = elementparser.getElementObj();

		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
			if (elem.getText().contains(EditMap.get("SNMP Manager IP *"))) {
				elem.click();
				TLM.accessTLM().addReport("[ALB | Report ] : Successfully clicked on the snmp to be edited", 1);
				break;
			}
		}
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		for (String key : EditMap.keySet()) {
			if (key != "SNMP Manager IP *") {
				WebUtility.accessWebUtility().editFormElementForLabel(wb, key, "Edit", EditMap.get(key), "Forward");
			}
		}
		int i = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		return i;
	}

	public void selectoptionfromDropDown(String menuitem) {
		/*************************************************************
		 * Click on drop down and select the required option on alert drop down
		 * Parameter : "Planner/Test Plan Settings/Conformance Checks" Uasge :
		 * this.selectoptionfromDropDown("Planner/Test Plan Settings/Conformance
		 * Checks");
		 *************************************************************/
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		Browser.getBrowserInstance().delay(5);
		if (menuitem.contains("NetworkServices")) {
			outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
					ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
				if (elem.getText().trim().equals("Network Services")) {
					WebUtility.accessWebUtility().clickElement(elem);
//						Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
//				        actions.moveToElement(elem).build().perform();
					ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
					WebElement wb = elementparser.getElementObj();
					List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
					for (WebElement element : elemList) {
						if (null != element.getAttribute("menuitem")
								&& element.getAttribute("menuitem").equals(menuitem)) {
							TLM.accessTLM().addReport(
									" [ REPORT | BatonSystemSettings ] : Clicking done on the "
											+ element.getAttribute("menuitem").trim() + " .. ",
									1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
							break outer;
						}
					}
				}
			}
		}
	}

	public void ClearEMailQueueRESTAPI() {

		HashMap<String, String> map = new HashMap<String, String>();
		map.put("command", "clearQueue");
		String response = SuiteUtility.accessSuiteUtility().postWithArgs("Setup/Settings/MailSettings/actions", map);

		String rescode = Parser.getResponseCode(response);
		TLM.accessTLM().addReport(
				" [ API | MAIL SERVER ] : Clear E-Mail Queue  API ................  " + response.toString(), 1, "EQ",
				rescode.contains("200 OK") ? 1 : 0, 1);
	}
}
