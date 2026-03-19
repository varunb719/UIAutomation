package com.interra.baton.library.appSpecificLib;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.interra.baton.library.sustainableLib.Table;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.WebUtility;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.controller.master;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.HomeOR;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import org.openqa.selenium.JavascriptExecutor;

public class Home {
	// Local Variables Declaration
	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private static Home objHome = null;
	private XmlRpcClient AdminBaton;

	// Class constructor declared here
	private  Home() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
		this.objWebUtility = WebUtility.accessWebUtility();
	}

	public static Home accessHome() {
		if (objHome == null) {
			synchronized (Home.class) {
				if (objHome == null) {
					objHome = new Home();
				}
			}
		}
		return objHome;
	}

	/*
	 * This method is used to login in Baton
	 */

	public void batonLogin(String userName, String Password, int tab) {

		
		/*
		 * 
		 * Parameters: userName : name of user which you gives | <"admin">
		 * Password : password which you gives after the giving user name |
		 * <"admin"> Returns: None Usage:
		 * Home.accessHome().batonLogin("userName", "Password",1)
		 * 
		 * 
		 * 
		 */
		try{
			this.batonLogout(1);
		}catch(Exception e){
			
		}
		try{
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object BatonEdition = null;
		try {
			BatonEdition = AdminBaton.execute("edition", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
//		System.out.println("The baton edition is   " + BatonEdition.toString());
//		if (!BatonEdition.toString().trim().equals("Enterprise Edition")) {
//			System.out.println("Login is not required as it not Enterprise Edition");
//			return;
//		}
		
		
		//////////////////////////////////////////
		WebDriver driver =Browser.getBrowserInstance().getDriverInstance(); 
		if(driver.findElement(By.id("login")).isDisplayed())
		{	
			try{
				Browser.getBrowserInstance().delay(3);
			TLM.accessTLM().addReport("enter login ", 1);
			driver.findElement(By.id("login")).sendKeys(userName);

			Browser.getBrowserInstance().delay(3);
			TLM.accessTLM().addReport("enter login " + userName, 1);
			driver.findElement(By.id("password")).sendKeys(Password);

			Browser.getBrowserInstance().delay(3);
			TLM.accessTLM().addReport("enter login " + Password, 1);
			driver.findElement(By.className("login-button")).click();

			Browser.getBrowserInstance().delay(3);
			TLM.accessTLM().addReport("enter login  -click " , 1);
			TLM.accessTLM().addReport("LOGGED IN!!!",1);
			}catch(Exception e)
			{
				TLM.accessTLM().addReport("EXCEPTION IN LOGGING IN", 1);
			}
		}else

			Browser.getBrowserInstance().delay(3);
			TLM.accessTLM().addReport("already  login ", 1);
			System.out.println("Already Login");
		
		Browser.getBrowserInstance().delay(3);
		}catch(Exception outere)
		{
			TLM.accessTLM().addReport("Exception in login " + outere.getMessage(), 1);
		}
		finally {
			TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID(userName,Password);
			
		}
		/////////////////////////////////////////

//		int count = 0;
//		int homepage = 0;
//		this.objBrowser.objTLM.addReport("MESS : Home | loginToHomePage __", tab + 1);
//		try {
//			if (Browser.getBrowserInstance().getDriverInstance().findElement(By.id("login")).isDisplayed()) {
//				homepage = 1;
//				this.objBrowser.objTLM.addReport("MESS : Home | login is visible __", tab + 1);
//			}
//		} catch (Exception e) {
//			homepage = 0;
//		}
//		System.out.println(homepage);
//		if (homepage == 1) {
//			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("LOGIN_FORM");
//
//			WebElement wb = elementparser.getElementObj();
//			for (WebElement elem : ElementParser.accessParser().getListOfElements("input", wb)) {
//				if (elem.isDisplayed()) {
//					if (elem.getAttribute("id").equals("login")) {
//						this.objWebUtility.setElementText(elem, userName);
//						this.objBrowser.objTLM.addReport("MESS : Home | Enter the user name", tab + 1);
//						count++;
//
//					} else if (elem.getAttribute("id").equals("password")) {
//						this.objWebUtility.setElementText(elem, Password);
//						this.objBrowser.objTLM.addReport("MESS : Home | Enter the password", tab + 1);
//						count++;
//						for (WebElement element : ElementParser.accessParser().getListOfElements("img", wb)) {
//							if (element.getAttribute("src") != null && element.getAttribute("src")
//									.contains("/@@/batonimage/new_image/logo-login-baton.png")) {
//								element.click();
//								break;
//							}
//						}
//					}
//					if (count == 2 && elem.getAttribute("class").equals("login-button")) {
//						this.objWebUtility.clickElement(elem);
//						this.objBrowser.objTLM.addReport("MESS : Home | Click on Submit Button", tab + 1);
//						this.objBrowser.delay(10);
//						break;
//					}
//
//				}
//			}
//		} else {
//			System.out.println("Already Login");
//		}
	}

	/*
	 * This method is used to Logout from baton
	 */

	public void batonLogout(int tab) {

		/*
		 * 
		 * 
		 * Returns: None Usage: Home.batonLogout(1)
		 * 
		 * 
		 * 
		 */
		this.objBrowser.objTLM.addReport("MESS : Home | The Process of LogOut", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object BatonEdition = null;
		try {
			BatonEdition = AdminBaton.execute("edition", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
//		System.out.println("The baton edition is   " + BatonEdition.toString());
//		if (!BatonEdition.toString().trim().equals("Enterprise Edition")) {
//			System.out.println("Logout is not required as it not Enterprise Edition");
//			return;
//		}
		try{
			WebDriver driver =Browser.getBrowserInstance().getDriverInstance(); 
			WebElement elem = driver.findElement(By.id("login"));
			System.out.println("User is already logout.");
			return ;
		}catch(Exception e){
			System.out.println("Logout the User.");
		}

		try{
			WebElement elem = CommonUtility.getElement("USER_ACCOUNT_IMAGE");
			WebUtilityNew.accessWebUtilityNew().clickElement(elem);
			int i = WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("LOGOUT_BUTTON"));
			if(i==0)
			{
				TLM.accessTLM().addReport("Couldnt click on logout button. Forcing logout.", 1);
				WebDriver driver =Browser.getBrowserInstance().getDriverInstance(); 
				JavascriptExecutor je = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
				((JavascriptExecutor)(driver)).executeScript( String.format(
		                "window.localStorage.removeItem('%s');", "access_token"
		        ));
				Browser.getBrowserInstance().delay(2);
				String url = Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().toString();
				Browser.getBrowserInstance().getDriverInstance().navigate().to(url.split("#")[0].toString()+"login.html?camefrom="+url);
				Browser.getBrowserInstance().delay(5);
//				if(!Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().contains("login.html"))
//				{	String url = Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().toString();
//					Browser.getBrowserInstance().getDriverInstance().navigate().to(url.split("#")[0].toString()+"login.html?camefrom="+url);
//				}
			}
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception while logging out. Forcing logout.", 1);
			if(!Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().contains("login.html"))
			{	String url = Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().toString();
				Browser.getBrowserInstance().getDriverInstance().navigate().to(url.split("#")[0].toString()+"login.html?camefrom="+url);
			}
		}
		finally {

			TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin","admin");
		}
		//span[text()='Logout']
		
		//clickDropdown("Logout");
		// WebElement alertpopup=WebUtility.accessWebUtility().getAlertPopup();
		// List<WebElement>
		// alertelement=ElementParser.accessParser().getListOfElements("ALL",alertpopup);
		// for(WebElement element:alertelement){
		// if(element.getText().equals()){
		// element.click();
		// this.objBrowser.objTLM.addReport("MESS : Home | Logout from Batton",
		// tab+1);
		// break;
		// }
		// }
	}

	/*
	 * This Method is used to change the Password of the Baton
	 */
	public void changePassword(String oldPassword, String newPassword) {

		/*
		 * 
		 * Parameters: oldPassword : Old Password of Baton | <"admin">
		 * newPassword : New Password which user want to give for Baton |
		 * <"admin"> Returns: None Usage:
		 * Home.changePassword("oldPassword","newPassword")
		 * 
		 */

		if(master.UI_REST=="UI") {
			this.objBrowser.objTLM.addReport("MESS : Home | The Process of change Password Start", 1);
			clickDropdown("Change Password");
			WebElement batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
			WebUtility.accessWebUtility().editFormElementForLabel(batonPopup, "Old Password", "Edit", oldPassword,
					"Forward");
			WebUtility.accessWebUtility().editFormElementForLabel(batonPopup, "New Password", "Edit", newPassword,
					"Forward");
			WebUtility.accessWebUtility().editFormElementForLabel(batonPopup, "Confirm New Password", "Edit", newPassword,
					"Forward");
			WebUtility.accessWebUtility().selectPopupFormButton(batonPopup, "save");
			Browser.getBrowserInstance().delay(3);
			try {
				Home.accessHome().batonLogin("admin", newPassword, 1);
			} catch (Exception e) {
				System.out.println("Baton is login state");
			}
		}
		else if(master.UI_REST=="REST"){
		
			System.out.println("Final Token = " + TRM.BatonToken);
			RestApiCaller.accessRestApiCaller().changePassword(oldPassword,newPassword, TRM.BatonToken);
			
		}
	}

	/*
	 * This Method is used to get information of Baton
	 */

	public Map<String, String> getBatonInfo() {
		/*
		 * Parameters: No Parameter is Required Returns:Map containing
		 * information of baton(Total No. of Checker Servers,Total No. of
		 * cores,Name of the system,License)
		 * 
		 * Usage: Home.getBatonInfo()
		 */

		this.objBrowser.objTLM.addReport("MESS : Home |Abstracting the Information from Baton", 1);
		Map<String, String> map = new TreeMap<String, String>();
		clickDropdown("About");
		WebElement batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> list = ElementParser.accessParser().getListOfElements("table", batonPopup);
		for (WebElement element : list) {
			Table objTable = new Table(element);
			int row = objTable.getRowCount();

			for (int i = 0; i < row; i++) {
				map.put(objTable.getCellInstance(i, 0).getText(), objTable.getCellInstance(i, 1).getText());
			}
			break;
		}

		return map;

	}

	/*
	 * This Method is used for Report naming Convention when user provides
	 * multiple Report Namings in Box
	 */

	private void ReportNameConnvention(List<WebElement> l, List<String> list) {

		TreeMap<String, String> imap = new TreeMap<String, String>();
		imap.put("Resolution", "Insert resolution");
		imap.put("Warnings", "Insert # warnings");
		imap.put("Result", "Insert result");
		imap.put("Extension", "Insert file extension");
		imap.put("FileName", "Insert file name");
		imap.put("Errors", "Insert # errors");
		imap.put("Date", "Insert date");
		imap.put("Underscore", "Insert underscore");

		for (String c : list) {

			for (String a : imap.keySet()) {

				if (c.equals(a)) {
					for (WebElement e : l) {
						if (null != e.getAttribute("title") && e.getAttribute("title").equals(imap.get(c))) {
							e.click();
							break;
						}
					}
				}
			}
		}

	}

	//
	// /*
	// * This method is used for Editing the User Preferances
	// */
	// public void editUserPreferancesSettings(TreeMap<String,String> map){
	// /**
	// * Parameters: Map is passed containing all the Setting name need to be
	// changed as key and the value to be set as a value in map
	// * Way to give of map:
	// * TreeMap<String ,String> map= new TreeMap<String ,String>();
	// * map.put("Rows per page","200");
	// * map.put("Display getting started screen on Dashboard","ON");
	// * Returns:Nothing
	// *
	// * Usage:
	// * Home.editUserPreferancesSettings(map)
	// */
	//
	//
	//
	// this.objBrowser.objTLM.addReport("| MESS : Home | Editing the value of
	// PreferncesSettings", 1);
	// clickDropdown("My Preferences");
	//
	// String LabelName=null;
	// WebElement batonPopup=SuiteUtility.accessSuiteUtility().getBatonPopup();
	// List <WebElement>
	// list1=ElementParser.accessParser().getListOfElements("a", batonPopup);
	// for(WebElement wb:list1){
	// if(wb.getText().equals("Edit")){
	// TLM.accessTLM()
	// .addReport(
	// " [ REPORT | Testcase ] : Clicking done on the "
	// + wb.getText().trim() + " .. ",
	// 1,
	// "EQ",
	// WebUtility.accessWebUtility()
	// .clickElement(wb) == 1 ? 1 : 0, 1);
	// Browser.getBrowserInstance().delay(2);
	// WebUtility.accessWebUtility().clickElement(wb);
	// break;
	// }
	// }
	// batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
	// List <WebElement> list =
	// ElementParser.accessParser().getListOfElements("ALL", batonPopup);
	// for(String s:map.keySet()){
	//
	// if (s.equals("Number of Tasks per page")|| s.equals("Number of Tasks to
	// be dumped in PDF")){
	// LabelName=s;
	// WebUtility.accessWebUtility().editFormElementForLabel(batonPopup,
	// LabelName, "Edit",map.get(LabelName), "Forward");
	//
	// }
	//
	//
	//
	// if (s.equals("Rows per page")){
	// LabelName=s;
	// WebUtility.accessWebUtility().editFormElementForLabel(batonPopup,
	// LabelName, "Edit",map.get(LabelName), "Forward");
	//
	// }
	// if(s.equals("Display getting started screen on
	// Dashboard")||s.equals("Show EBU Codes")||s.equals("Show Elementary
	// Formats")||s.equals("Auto Refresh on Task Monitor Pages
	// ")||s.equals("Include Thumbnails in PDF Reports")){
	// LabelName=s;
	// WebUtility.accessWebUtility().editFormElementForLabel(batonPopup,
	// LabelName, "CheckBox",map.get(LabelName), "Forward");
	// }
	// if(s.equals("Report Language")){
	// LabelName=s;
	// int flag = 0;
	// for(WebElement elem :
	// ElementParser.accessParser().getListOfElements("ALL", batonPopup)){
	// if(flag == 1){
	// if(null != elem.getAttribute("role") &&
	// elem.getAttribute("role").equals("listbox")){
	// elem.click();
	// Browser.getBrowserInstance().delay(2);
	// WebElement elementparser =
	// ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
	// for(WebElement innerelem :
	// ElementParser.accessParser().getListOfElements("ALL", elementparser)){
	// if(innerelem.getText().trim().equals(map.get(LabelName))){
	// innerelem.click();
	// flag = 2;
	// this.objBrowser.objTLM.addReport("MESS : Home |Clicked On the " +
	// map.get(LabelName) +"..... ", 1);
	// break;
	// }
	// }
	// }
	// if(flag == 2){
	//
	// break;
	// }
	// }else{
	//
	// if(elem.getText().equals("Report Language"))
	// flag = 1;
	// }
	// }
	//
	// }
	//
	//
	// if(s.equals("Report Template")){
	// LabelName=s;
	// int flag = 0;
	// for(WebElement elem :
	// ElementParser.accessParser().getListOfElements("ALL", batonPopup)){
	// if(flag == 1){
	// if(null != elem.getAttribute("role") &&
	// elem.getAttribute("role").equals("listbox")){
	// elem.click();
	// Browser.getBrowserInstance().delay(2);
	// WebElement elementparser =
	// ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
	// for(WebElement innerelem :
	// ElementParser.accessParser().getListOfElements("ALL", elementparser)){
	// if(innerelem.getText().trim().equals(map.get(LabelName))){
	// innerelem.click();
	// flag = 2;
	// this.objBrowser.objTLM.addReport("Clicked On "+ map.get(LabelName)+
	// "...", 1, "EQ", 1, 1);
	// break;
	// }
	// }
	// }
	// if(flag == 2){
	// break;
	// }
	// }else{
	//
	// if(elem.getText().equals("Report Template"))
	// flag = 1;
	// }
	// }
	//
	// }
	// if(s.equals("Filter Tasks")||s.equals("Default view of Test Plan")){
	// LabelName=s;
	// String value=null;
	// value=map.get(s);
	// WebUtility.accessWebUtility().editFormElementForLabel(batonPopup, value,
	// "RadioButton","ON", "Backward");
	// }
	//
	// if(s.equals("PDF/XML/BVR/XLS File Naming Convention")){
	// /*
	// * Resolution stands : Insert resolution
	// * Result stands : Insert result
	// * FileName stands : Insert file name
	// * Extension stands : Insert file extension
	// * Warning stands : Insert # warnings
	// * Errors stands : Insert # errors
	// * Date stands : Insert date
	// * Underscore stands : Insert underscore
	// */
	//
	// String value=null;
	// value=map.get(s);
	// for(WebElement e:list){
	// if(null!=e.getAttribute("title") &&
	// e.getAttribute("title").equals("Clear")){
	// this.objBrowser.objTLM.addReport("MESS : Home |Clearing the name
	// Convention field..... ", 1);
	// e.click();
	// break;
	// }
	// }
	// List<String> items = Arrays.asList(value.split(","));
	// this.ReportNameConnvention(list,items);
	// }
	// }
	//
	// WebUtility.accessWebUtility().selectPopupFormButton(batonPopup, "save");
	//
	//
	// }

	public void editUserPreferancesSettings(TreeMap<String, String[]> map) {
		/**
		 * Parameters: Map is passed containing all the Setting name need to be
		 * changed as key and the value to be set as a value in map Way to give
		 * of map: TreeMap<String ,String> map= new TreeMap<String ,String>();
		 * map.put("Rows per page","200"); map.put(
		 * "Display getting started screen on Dashboard","ON"); Returns:Nothing
		 * 
		 * Usage: Home.editUserPreferancesSettings(map)
		 */

		this.objBrowser.objTLM.addReport("| MESS : Home | Editing the value of PreferncesSettings", 1);

//		clickDropdown("My Preferences");
		this.clickonpreferences();

		String LabelName = null;
		WebElement batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> list1 = ElementParser.accessParser().getListOfElements("a", batonPopup);
		for (WebElement wb : list1) {
			if (null != wb.getAttribute("class") && wb.getAttribute("class").equals("testplanBtnEnabled") && wb.getText().equals("Edit")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Edit Button",1,"EQ",
						WebUtility.accessWebUtility().clickElement(wb),1);
				try{
					wb.click();
					}catch(Exception e){
					}
				Browser.getBrowserInstance().delay(2);
				break;
			}

		}

		List<WebElement> listW = null;
		for (String s : map.keySet()) {
			if (map.get(s)[1].equals("DropDownMenuForm")) {
				List<WebElement> list3 = new ArrayList<WebElement>();
				list3 = ElementParser.accessParser().getListOfElements("td", batonPopup);
				outer: for (WebElement e : list3) {
					if (e.getText().equals(s)) {
						list3.clear();
						list3 = ElementParser.accessParser().getListOfFollowingSiblingElements(e);
						list3.size();

						for (WebElement sibling : list3) {
							if (sibling.getText().equals(s)) {

							} else {
								list3.clear();
								list3 = ElementParser.accessParser().getListOfDescendantElements(sibling);
								for (WebElement child : list3) {
									if (child.getAttribute("class") != null && child.getAttribute("class")
											.equals("dijitReset dijitStretch dijitButtonContents")) {
										child.click();
										break outer;
									}
								}

							}
						}
					}
				}
				ElementParser Elempar1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				WebElement elem3 = Elempar1.getElementObj();
				List<WebElement> list4 = new ArrayList<WebElement>();
				list4 = ElementParser.accessParser().getListOfElements("td", elem3);

				for (WebElement elem1 : list4) {
					System.out.println(elem1.getText());
					if (elem1.getText() != null
							&& elem1.getText().contains(map.get(s)[0])) {
						TLM.accessTLM().addReport(
								" [ REPORT | TC_TP_0493] :Clicking on Drop Down Value"
										+ elem1.getText(),
								1, "EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
						break;
					}
				}
			}
			if (!map.get(s)[1].equals("RadioButton") && !map.get(s)[1].equals("DropDownMenuForm")&& !map.get(s)[1].equals("Div")) {
				LabelName = s;
				WebUtility.accessWebUtility().editFormElementForLabel(batonPopup, LabelName, map.get(LabelName)[1],
						map.get(LabelName)[0], "Forward");
			}
			if(map.get(s)[1].equals("Div") ){
				LabelName = s;
				WebUtility.accessWebUtility().editFormElementForLabel(batonPopup, LabelName, map.get(LabelName)[1],
						map.get(LabelName)[0], "Forward");
			}
			if (map.get(s)[1].equals("RadioButton")) {
				outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", batonPopup)) {
					if (elem.getText().contains(s)) {
						for (WebElement wb : ElementParser.accessParser().getListOfElements("span", elem)) {
							if (wb.getText().contains(map.get(s)[0])) {
								listW = ElementParser.accessParser().getListOfPrecedingSiblingElements(wb);
								break outer;

							}
						}
					}
				}
				for (WebElement elm : ElementParser.accessParser().getListOfElements("input",
						listW.get(listW.size() - 1))) {
					System.out.println("ARIA CHECKED IS ::: " + elm.getAttribute("aria-checked"));
					if (null != elm.getAttribute("aria-checked") && elm.getAttribute("aria-checked").equals("false")) {
						elm.click();
						System.out.println("SUCCESSFULLY CLICKED ON THE RADIO BUTTON");
					}
				}
			}
		}
		batonPopup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		list1 = ElementParser.accessParser().getListOfElements("a", batonPopup);
		for (WebElement wb : list1) {
			if (null != wb.getAttribute("class") && wb.getAttribute("class").equals("testplanBtnEnabled") && wb.getText().equals("Save")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Save Button",1,"EQ",
						WebUtility.accessWebUtility().clickElement(wb),1);
				try{
					wb.click();
					}catch(Exception e){
					}
				Browser.getBrowserInstance().delay(2);
				break;
			}

		}
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
	}

	public Map<String, String> getUserPreferancesSettings() {
		return null;

	}
	/*
	 * This is a private method used for clicking on Drop down button on right
	 * side of the header section
	 */

	public void clickDropdown(String dropDownElement) {
		/*
		 * Require:DropDown Element Parameter(logout,Change Password)
		 * 
		 * This function is used to go on Drop down button Present on right side
		 * of the Header Section
		 *
		 */
		try {
			for (WebElement element : ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
				if (null != element.getAttribute("data-dojo-attach-point")
						&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
					element.click();
					this.objBrowser.objTLM
							.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
				}
			}
			WebElement alertpopup = SuiteUtility.accessSuiteUtility().getAlertPopup();
			List<WebElement> alertelement = ElementParser.accessParser().getListOfElements("ALL", alertpopup);
			for (WebElement element : alertelement) {
				if (element.getText().equals(SuiteUtility.accessSuiteUtility().getValue(dropDownElement))) {
					element.click();
					this.objBrowser.objTLM.addReport("MESS : Home | Clicked on " + dropDownElement + " from Drop Down",
							1);
					break;
				}
			}
		} catch (Exception e) {
			System.out.println("ALREADY LOGOUT !!!!!! ");
		}

	}

	/**
	 * #########################################################################
	 */
	public void getFinished() {
		this.objBrowser.objTLM.addReport(
				"MESS : Home |This APi is used to click on the finished button opened at the time of new installed baton",
				1);

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement wb = elementparser.getElementObj();
		// WebUtility.accessWebUtility().editFormElementForLabel(wb, "Template",
		// "CheckBox", "ON", "Backward");
		for (WebElement element : ElementParser.accessParser().getListOfElements("th", wb)) {
			if (null != element.getAttribute("role") && null != element.getAttribute("tabindex")
					&& element.getAttribute("role").equals("columnheader")
					&& element.getAttribute("tabindex").equals("0")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the Checkbox of the Templates " + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "nextButton");
		Browser.getBrowserInstance().delay(90);

	}


	/*******************************************************************************
	 * This API is used to get the checker server detail from the License page.
	 *
	 *******************************************************************************/
	public HashMap<String, String> getCheckerServerDetail() {

		this.objBrowser.objTLM.addReport(
				"[ REPORT | Home ] : This API is used to get the checker server details from the License page. .... ",
				1);

		HashMap<String, String> map = new HashMap<String, String>();
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("License"))) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Table table = null;
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("table", form)) {
			if (elm.getAttribute("class").contains("licenseTable") && null != elm.getAttribute("checkername")) {
				table = new Table(elm);
				break;
			}
		}
		int row = table.getRowCount();
		for (int i = 0; i < row; i++) {
			map.put(table.getCellInstance(i, 0).getText(), table.getCellInstance(i, 1).getText());
		}
		return map;
	}

	public void ClickOnLogOutDropDown() {
		for (WebElement element : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section",
						1);
				break;
			}
		}
	}

	
	public WebElement getSpanMessageOnLoginPage() {
		String xPath;
		xPath = "//div[@id='content-login']//following::span";
		WebElement getMessage = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));			
		return  getMessage;
	}
	

	
	public void clickonpreferences() {
		/*
		 * 
		 * 
		 * This function is used to go on Drop down button Present on right side
		 * of the Header Section
		 *
		 */
		try {
			Browser.getBrowserInstance().delay(5);
			WebElement element = HomeOR.getDisplayedElement("DROPDOWN");

			Browser.getBrowserInstance().delay(5);
			element.click();
			this.objBrowser.objTLM
							.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
				
			WebElement pref = HomeOR.getDisplayedElement("MYPREFRENCES");
			pref.click();
			this.objBrowser.objTLM.addReport("MESS : Home | Clicked on " + pref.getText() + " from Drop Down",
							1);
		} catch (Exception e) {
			System.out.println("ALREADY LOGOUT !!!!!! ");
		}

	}


}
