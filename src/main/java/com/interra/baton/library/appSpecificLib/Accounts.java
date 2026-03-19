package com.interra.baton.library.appSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.openqa.selenium.Keys;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class Accounts {

	// Local Variables Declaration
		private Browser objBrowser;
		private WebDriver driver;
		private WebUtility objWebUtility;
		private static Accounts objAccounts = null;
		

		// Class constructor declared here
		private Accounts() {
			this.objBrowser = Browser.getBrowserInstance();
			this.driver = this.objBrowser.getDriverInstance();
		}

		public static Accounts accessAccounts() {
			if (objAccounts == null) {
				synchronized (Accounts.class) {
					if (objAccounts == null) {
						objAccounts = new Accounts();
					}
				}
			}
			return objAccounts;
		}
	
	
		/*
		 * this Method is used to go to Account Page
		 */
		public void gotoAccountsPage() {
			this.objBrowser.objTLM
			.addReport("ALB [Checker::gotoAccountsPage] : This API takes user to Accounts Page.", 1);
			SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
			for (WebElement elem : ElementParser.accessParser().getListOfElements(
					"a",
					ElementParser.accessParser().processElementAsForm("MENU_FORM")
							.getElementObj())) {
				if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Accounts"))) {
					TLM.accessTLM()
							.addReport(
									" [ REPORT | Testcase ] : Clicking done on the "
											+ elem.getText().trim() + " .. ",
									1,
									"EQ",
									WebUtility.accessWebUtility()
											.clickElement(elem) == 1 ? 1 : 0, 1);
					break;
				}
			}
		}
		
		
		// Check for is Account Exist
		public boolean isAccountsExists(String Account, int tab) {
			/*
			 * #
			 * ---------------------------------------------------------------------
			 * # This function is used for checking whether Account is
			 * exists or not #
			 * ---------------------------------------------------------------------
			 * #
			 */
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
				if(elem.getText().equals(Account)){
					return true;
					}
				}
			return false;
		}
		
		
		// Register users
		public void registerUser(TreeMap<String,String> map, int tab) {
			/**
			 * #
			 * ---------------------------------------------------------------------
			 * # # This function will register a user with user given
			 *  @Parameter:
			 *   	TreeMap<String,String>
			 * 		map = new TreeMap<String, String>(); 
			 * 		map.put("Name *","Viewer");
			 *  	map.put("Login ID *","Viewer");
			 *		map.put("Password *","Viewer");
			 * 		map.put("Confirm Password *","Viewer");
			 * Others.accessOthers().registerUser(map);
			 * 
			 * 
			 * Usage: Accounts.accessAccounts().registerUser(map,1);
			 * 			 *  #
			 * ---------------------------------------------------------------------
			 * #
			 */
			if(master.UI_REST == "UI") {
				XmlRpcClient AdminBaton;
				try{
					AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
					Object BatonEdition = null;
					try {
						BatonEdition = AdminBaton.execute("edition", new Vector());
					} catch (Exception e) {
						e.printStackTrace();
					}
					System.out.println("The baton edition is   " + BatonEdition.toString());
					if (!BatonEdition.toString().trim().equals("Enterprise Edition")) {
						System.out.println("API not required as it not Enterprise Edition");
						return;
					}
				}catch(Exception outere)
				{
					TLM.accessTLM().addReport("Exception occurred" + outere.getMessage(), 1);
				}
				
				
				this.objBrowser.objTLM.addReport("ALB [Checker::registerUser] : This API is used for Register User in Accounts Section.....", 1);
	//			this.gotoAccountsPage();
	//			for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
	//					ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
	//				if (elem.getText().trim().equals("Accounts")) {
	//					WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
	//					break;
	//				}
	//			}
	//			this.selectoptionfromAccountsDropDown("Setup/Accounts/Users");
				
				// Change user to accounts -  reason : Random failure and maximum time failure 
				Navigator.navigateTo("Accounts");
				Browser.getBrowserInstance().delay(5);
				if (!this.isAccountsExists(map.get("Name *"), tab)){
					ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
					WebElement wb = elementparser.getElementObj();
					WebUtility.accessWebUtility().selectFormButton(null, "Add User");
					
					Browser.getBrowserInstance().delay(5);
					WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
					if(map.keySet().contains("Name *")){
						CommonUtility.getElement("ADD_USER_TITLE").sendKeys(map.get("Name *"));
	//					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Name *", "Edit", map.get("Name *"),"Forward");
					}
					if(map.keySet().contains("Login ID *")){
						CommonUtility.getElement("ADD_USER_LOGIN").sendKeys(map.get("Login ID *"));
	//					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Login ID *", "Edit", map.get("Login ID *"),"Forward");
					}
					if(map.keySet().contains("Password *")){
						CommonUtility.getElement("ADD_USER_PASSWORD").sendKeys(map.get("Password *"));
	//					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Password *", "Edit", map.get("Password *"),"Forward");
					}
					if(map.keySet().contains("Confirm Password *")){
						CommonUtility.getElement("ADD_USER_CONFIR").sendKeys(map.get("Confirm Password *"));
	//					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Confirm Password *", "Edit", map.get("Confirm Password *"),"Forward");
					}
					if(map.keySet().contains("Email")){
						CommonUtility.getElement("ADD_USER_EMAIL").sendKeys(map.get("Email"));
	//					WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Email", "Edit", map.get("Email"),"Forward");
					}
					WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "registerUser");
					}
			}
			else if(master.UI_REST == "REST") {
				RestApiCaller.accessRestApiCaller().addUserAccount(map, null);
				Navigator.navigateTo("Accounts");
				
			}
			}

		
		
		// Delete Accounts Settings 
		public void deleteAccounts(String[] accountname, String accountType,int tab) {
			/*
			 * This API delete accountname by clicking on delete button in
			 * Account location page
			 * 
			 * Parameters: accountname : array of accountslist which you
			 * #accountType: Users,Groups
			 * selects for applying the action |
			 * 
			 * <[r"user1",r"user2"]>
			 * Returns: None Usage: Accounts.accessAccounts().deleteAccounts(contentLocArr,user,1)
			 */
			if(master.UI_REST == "UI") {
				
				String menuitem=null;
				this.objBrowser.objTLM.addReport("ALB [Accounts::deleteAccounts] : Delete Accounts .. ..",tab);
				this.gotoAccountsPage();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
						ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
					if (elem.getText().trim().equals("Accounts")) {
						WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
						break;
					}
				}
				if(accountType.equals("Users")){
					menuitem="Setup/Accounts/Users";
					//Navigator.navigateTo("Users");
					}
				if(accountType.equals("Groups")){
					//menuitem="Setup/Accounts/Groups";
					Navigator.navigateTo("Groups");
				}
				else {
					this.selectoptionfromAccountsDropDown(menuitem);
				}
	            Browser.getBrowserInstance().delay(5);			
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wb = elementparser.getElementObj();
				for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)) {
					for (String accountName : accountname) {
						Table objTable = new Table(tableElem);
						if (objTable.getElementRow(accountName, null) != -1) {
							objTable.getCellInstance(0, 0).click();
							break;
						}
					}
				}
				SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Delete");
			//	WebUtility.accessWebUtility().selectFormButton(null, "Delete");
				//Added in New build
				WebElement webelementpop = SuiteUtility.accessSuiteUtility()
						.getBatonPopup();
				WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "okButton");
			}
			else if(master.UI_REST == "REST") {
				try {
		            JSONObject payload = new JSONObject();
		            JSONArray nameArray = new JSONArray();

		            for (String name : accountname) {
		                nameArray.put(name);
		            }

		            if ("Users".equalsIgnoreCase(accountType)) {
		                payload.put("usernames", nameArray);
		            } else if ("Groups".equalsIgnoreCase(accountType)) {
		                payload.put("ids", nameArray);
		            } else {
		                this.objBrowser.objTLM.addReport("Invalid accountType: " + accountType, tab);
		                return;
		            }

		            String result = RestApiCaller.accessRestApiCaller().deleteUserGroups(payload, null, accountType); // Shared method handling both types

		            if (result != null) {
		                this.objBrowser.objTLM.addReport("Deletion via REST successful: " + result, tab);
		            } else {
		                this.objBrowser.objTLM.addReport("Deletion via REST failed or returned null.", tab);
		            }
		        } catch (Exception e) {
		            e.printStackTrace();
		            this.objBrowser.objTLM.addReport("Exception during REST deletion: " + e.getMessage(), tab);
		        }
		    } 
		    else {
		        this.objBrowser.objTLM.addReport("Invalid master.UI_REST value: " + master.UI_REST, tab);
		    }
		}
				
			
		
		
		
		
		/*
		 * This Method is used to select the value from dropdown of Accounts
		 * Inside other method This method has to be called and passing a parameter in it menu items
		 */
		public void selectoptionfromAccountsDropDown(String menuitem){
			Browser.getBrowserInstance().delay(5);
			outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
					ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
				if (elem.getText().trim().equals("Accounts")) {
					WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
					Browser.getBrowserInstance().delay(3);
					ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
					WebElement wb = elementparser.getElementObj();
					List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
					for (WebElement element : elemList) {
						if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
							Browser.getBrowserInstance().delay(1);
							TLM.accessTLM().addReport(" [ REPORT | BatonSystemSettings ] : Clicking done on the "+ element.getAttribute("menuitem")
							.trim() + " .. ",1,	"EQ",WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
							try{
								element.click();
								}catch(Exception e){
									}
							
							break outer;
							}
						}
					}
				}
			Browser.getBrowserInstance().delay(2);
			}
		
		/*
		 * This method is Used for Editing the Account Policy of Baton Under Account Section under Setup
		 */
		public void editAccountPolicy(TreeMap<String,ArrayList<String>>map , int tab){
			/*
			 * This Method is used to Edit The Values of Account policy.
			 * Parameter: A TreeMap of String and ArrayList is passed 
			 * 	List<String> list=new ArrayList<String>();
			 *	list.add("CheckBox");
			 *	list.add("ON");
			 *	List<String> list1=new ArrayList<String>();
			 *	list1.add("Edit");
			 *	list1.add("500");
			 *	List<String> list2=new ArrayList<String>();
			 *	list2.add("Edit");
			 *	list2.add("50");
			 *	Map<String,ArrayList<String>> map=new TreeMap<String, ArrayList<String>>();
			 *	map.put("Enable Account Policy", (ArrayList<String>) list);
			 *	map.put("Lockout Period (mins)", (ArrayList<String>) list1);
         	 *  map.put("Maximum Length", (ArrayList<String>) list2);
			 *
			 *  
			 *  Usage:Accounts.accessAccounts().editAccountPolicy((TreeMap<String, ArrayList<String>>) map, 1);
			 * 
			 * 
			 * 
			 */
			
			this.objBrowser.objTLM.addReport("ALB [Accounts::Edit Accounts Policies] : Editing Account Policies.....",tab);			
			this.gotoAccountsPage();
			this.selectoptionfromAccountsDropDown("Setup/Accounts/AccountPolicy");
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
			WebElement wb = elementparser.getElementObj();
			// Click on Edit button
			WebUtility.accessWebUtility().selectFormButton(null, "Edit");
			Browser.getBrowserInstance().delay(5);
			elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			wb = elementparser.getElementObj();
			for(String value:map.keySet()){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, value, map.get(value).get(0),map.get(value).get(1) ,"Forward");
			}
			WebUtility.accessWebUtility().selectFormButton(null, "Save");
		}
		
		// Register Groups
		public void registerGroup(TreeMap<String,String> map, int tab) {
			/*
			 * ---------------------------------------------------------------------
			 * This function will register a Group with user given
			 * data  # TreeMap<String,String>
			 * map = new TreeMap<String, String>(); map.put("Name *","Interra");
			 * map.put("Description *","Interra Group");
			 * Others.accessOthers().registerGroup(map);
			 * Usage: Others.accessOthers().registerGroup(map);
			 * ---------------------------------------------------------------------
			 * */
			if(master.UI_REST == "UI") {
				this.objBrowser.objTLM.addReport("ALB [Checker::registerUser] : This API is used for Register Group in Accounts Section.", tab);
				this.gotoAccountsPage();
				Browser.getBrowserInstance().delay(5);
				for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
						ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
					if (elem.getText().trim().equals("Accounts")) {
						WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
						break;
					}
				}
				this.selectoptionfromAccountsDropDown("Setup/Accounts/Groups");
				/** Click on Home drop down button */
				Browser.getBrowserInstance().delay(3);
				for (WebElement element:ElementParser.accessParser().getListOfElements(
						"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
					if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
						element.click();
						this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
					}
				}
				Browser.getBrowserInstance().delay(2);
				if (!this.isAccountsExists(map.get("Name *"), tab)){
					ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
					WebElement wb = elementparser.getElementObj();
					WebUtility.accessWebUtility().selectFormButton(null, "Add Group");
					Browser.getBrowserInstance().delay(5);
					WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
					for (String key : map.keySet()) {
						WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, key, "Edit", map.get(key),	"Forward");
						WebElement InputElement  = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Name *");
						WebUtility.accessWebUtility().setElementText(InputElement, map.get(key));
						}
					TLM.accessTLM().addReport(" [ REPORT | Add Group ] : Click on Add Button in the Baton Pop Up.",	1,
									"EQ",WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,	"registerGroup") == 1 ? 1 : 0, 1);
					} else{
						TLM.accessTLM().addReport(" [ REPORT | Add Group ] : Already exist...",	1);
					}
			}	
			else if(master.UI_REST == "REST") {
				HashMap<String, String> groupPayload = new HashMap<>();
		        groupPayload.put("name", map.get("Name *"));
		        groupPayload.put("description", map.get("Description *"));

		        RestApiCaller.accessRestApiCaller().addGroupAccount(groupPayload, null);
		        Navigator.navigateTo("Groups");
			}
		
			}
		
		/** This API edit the properties of an User.*/
		public void editUserAccount(HashMap <String, HashMap <String, String>> data , String option){
			/***************************************************************************************************
			 * < This API edit the properties of an User. >
			 * Parameter :	HashMap <String, String> LoginID = new HashMap <String, String>();
							HashMap <String, String> Name = new HashMap <String, String>();
							HashMap <String, String> Email = new HashMap <String, String>();
							HashMap <String, String> Roles = new HashMap <String, String>();
							HashMap <String, String> TestPlans = new HashMap <String, String>();
							HashMap <String, String> ContentLocations = new HashMap <String, String>();
							HashMap <String, String> WatchFolders = new HashMap <String, String>();
							HashMap <String, String> SmartFolders = new HashMap <String, String>();
							HashMap <String, String> ReportTemplates = new HashMap <String, String>();
							HashMap <String, String> EmailTemplates = new HashMap <String, String>();
							LoginID.put("Login ID", "planner");
							Name.put("Name", "TestPlanManager");
							Email.put("E-mail", "abc@gmail.com");
							Roles.put("Baton Viewer", "yes");
							TestPlans.put("Audio Test Plan", "yes");
							ContentLocations.put("\\\\192.168.4.150\\Data2\\LargeStreams", "yes");
							WatchFolders.put("Watch Folders", "yes");
							SmartFolders.put("Smart Folders", "yes");
							ReportTemplates.put("Detailed Report", "yes");
							EmailTemplates.put("Detailed Alert E-mail", "yes");
							HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
							data.put("Login ID", LoginID);
							data.put("Name", Name);
							data.put("E-mail", Email);
							data.put("Roles", Roles);
							data.put("Test Plans", TestPlans);
							data.put("Content Locations", ContentLocations);
							data.put("Watch Folders",WatchFolders);
							data.put("Smart Folders", SmartFolders);
							data.put("Report Templates", ReportTemplates);
							data.put("E-mail Alert Templates", EmailTemplates);
			 *****************************************************************************************************************/
			this.objBrowser.objTLM.addReport("ALB [Accounts :: editUserAccount] : This API edit the properties of an User.", 1);
			this.gotoAccountsPage();
			try {
			/** Click on HOme drop down button */
			Browser.getBrowserInstance().delay(3);
			for (WebElement element: ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
				if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
					element.click();
					this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
				}
			}
			Browser.getBrowserInstance().delay(2);
			/** Click on required. */
			System.out.println(data.get("Login ID").get("Login ID"));
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb5 = elementparser.getElementObj();
			for(WebElement ele : ElementParser.accessParser().getListOfElements("a" , wb5)){
				if(ele.getText().equals(data.get("Login ID").get("Login ID"))){
					WebUtility.accessWebUtility().clickElement(ele);
					break;
				}
			}
			/** Click on Edit Button. */
			Browser.getBrowserInstance().delay(3);
			ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
			WebElement wb1 = buttonParser.getElementObj();
			WebUtility.accessWebUtility().selectFormButton(null, "Edit");
			ElementParser elementparser5 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser5.getElementObj();
			/**  Edit name. */
			if(data.containsKey("Name")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name *", "Edit", data.get("Name").get("Name"), "Forward");
			}
			/**  Edit Email. */
			if(data.containsKey("E-mail")){
				for(WebElement elem : ElementParser.accessParser().getListOfElements("input" , wb)){
					try{
						if(elem.getAttribute("name").equals("email")){
							WebUtility.accessWebUtility().setElementText(elem, data.get("E-mail").get("E-mail"));   
							break;
							}
						} catch(Exception e){}
					}
				}
			/**  Edit Role. */
			if(data.containsKey("Roles")){
				System.out.println(data.get("Roles"));
				for(WebElement elem : ElementParser.accessParser().getListOfElements("input" , wb)){
					try{
						if(elem.getAttribute("value").equals("baton.Viewer")){
							if(data.get("Roles").containsKey("Baton Viewer")){
								if(elem.isSelected() == false){
									if(data.get("Roles").get("Baton Viewer").equalsIgnoreCase("yes"))
										elem.click();
								} else if(elem.isSelected() == true){
									if(data.get("Roles").get("Baton Viewer").equalsIgnoreCase("no"))
										elem.click();
									}
								}
							}
						else if(elem.getAttribute("value").equals("baton.Admin")){
							if(data.get("Roles").containsKey("System Administrator")){
								if(elem.isSelected() == false){
									if(data.get("Roles").get("System Administrator").equalsIgnoreCase("yes"))
										elem.click();
								} else if(elem.isSelected() == true){
									if(data.get("Roles").get("System Administrator").equalsIgnoreCase("no"))
										elem.click();
									}
								}
							}
						else if(elem.getAttribute("value").equals("baton.Planner")){
							if(data.get("Roles").containsKey("Test Plans Manager")){
								if(elem.isSelected() == false){
									if(data.get("Roles").get("Test Plans Manager").equalsIgnoreCase("yes"))
										elem.click();
								} else if(elem.isSelected() == true){
									if(data.get("Roles").get("Test Plans Manager").equalsIgnoreCase("no"))
										elem.click();
									}
								}
							}
						else if(elem.getAttribute("value").equals("baton.User")){
							if(data.get("Roles").containsKey("User")){
								if(elem.isSelected() == false){
									if(data.get("Roles").get("User").equalsIgnoreCase("yes"))
										elem.click();
								} else if(elem.isSelected() == true){
									if(data.get("Roles").get("User").equalsIgnoreCase("no"))
										elem.click();
									}
								}
							}
					} catch(Exception e){}
				}
			}
			if(data.containsKey("AddGroup")){
				ElementParser deleteUserparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement userwb = deleteUserparser.getElementObj();
				for(WebElement ele : ElementParser.accessParser().getListOfElements("div" , userwb)){
					if(ele.getAttribute("title").equals("Add Group")){
						WebUtility.accessWebUtility().clickElement(ele);
						break;
					}
				}
				Browser.getBrowserInstance().delay(5);
				ElementParser parser = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
				WebElement addwb = parser.getElementObj();
				for(String str : data.get("AddGroup").values()){
					this.clickonCheckedButtonTestPlan(addwb, str);
				}
				WebUtility.accessWebUtility().selectPopupFormButton(addwb, "addBtn");
			}
			
			//tO CLICK ON THE SAVE VUTTON.
			WebElement popup = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
			if(option.equalsIgnoreCase("Save") ){
				TLM.accessTLM().addReport(" [ REPORT | editUserAccount ] : Click on OK Button successfully... ", 1, "EQ",
					WebUtility.accessWebUtility().selectFormButton(null, "Save") == 1 ? 1 : 0, 1);
			}else if(option.equalsIgnoreCase("Discard")){
			TLM.accessTLM().addReport(" [ REPORT | editUserAccount ] : Click on Cancel Button successfully... ", 1, "EQ",
					WebUtility.accessWebUtility().selectFormButton(null, "Discard") == 1 ? 1 : 0, 1);
			}else{
				TLM.accessTLM().addReport(" [ REPORT | editUserAccount ] : Wrong Argument is passed.", 1, "EQ",0, 1);
			}
			
			/** Click on nav tab to open hide bar. **/
		if (data.containsKey("Test Plans") || data.containsKey("Content Locations") || data.containsKey("Watch Folders")
				|| data.containsKey("Smart Folders") || data.containsKey("Report Templates")
				|| data.containsKey("E-mail Alert Templates")) {
			for (WebElement element : ElementParser.accessParser().getListOfElements("nav",
					ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
				this.objBrowser.objTLM.addReport("ALB [Accounts :: editUserAccount] : Click on nav tag.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}

			// To click on the permissions button.
			WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
			for (WebElement elm : ElementParser.accessParser().getListOfElements("span", form)) {
				if (elm.getText().trim().equals("Permissions")) {
					this.objBrowser.objTLM.addReport("ALB [Accounts :: editUserAccount] : Click on permission. ", 1,
							"EQ", WebUtility.accessWebUtility().clickElement(elm) == 1 ? 1 : 0, 1);
					break;
				}
			}
			// To click on the Edit button.
			WebUtility.accessWebUtility().selectFormButton(
					ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj(), "Edit");

			/** Edit Test Plans. */
			if (data.containsKey("Test Plans")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb)) {
					if (elem.getText().equals("Test Plans") && elem.getAttribute("role").equals("tab")) {
						WebUtility.accessWebUtility().clickElement(elem);
						break;
					}
				}
				ElementParser userParser = ElementParser.accessParser().processElementAsForm("USERPERMISSION");
				WebElement userobj = userParser.getElementObj();
				for (String str : data.get("Test Plans").keySet()) {
					this.clickonCheckedButton(userobj, str, data.get("Test Plans").get(str));
				}
			}
			/** Edit Content Locations. */
			if (data.containsKey("Content Locations")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb)) {
					if (elem.getText().equals("Content Locations") && elem.getAttribute("role").equals("tab")) {
						WebUtility.accessWebUtility().clickElement(elem);
						break;
					}
				}
				ElementParser userParser = ElementParser.accessParser().processElementAsForm("USERPERMISSION");
				WebElement userobj = userParser.getElementObj();
				for (String str : data.get("Content Locations").keySet()) {
					this.clickonCheckedButton(userobj, str, data.get("Content Locations").get(str));
				}
			}
			/** Edit Watch Folders. */
			if (data.containsKey("Watch Folders")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb)) {
					if (elem.getText().equals("Watch Folders") && elem.getAttribute("role").equals("tab")) {
						WebUtility.accessWebUtility().clickElement(elem);
						break;
					}
				}
				ElementParser userParser = ElementParser.accessParser().processElementAsForm("USERPERMISSION");
				WebElement userobj = userParser.getElementObj();
				for (String str : data.get("Watch Folders").keySet()) {
					this.clickonCheckedButton(userobj, str, data.get("Watch Folders").get(str));
				}
			}
			/** Edit Smart Folders. */
			if (data.containsKey("Smart Folders")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb)) {
					if (elem.getText().equals("Smart Folders") && elem.getAttribute("role").equals("tab")) {
						WebUtility.accessWebUtility().clickElement(elem);
						break;
					}
				}
				ElementParser userParser = ElementParser.accessParser().processElementAsForm("USERPERMISSION");
				WebElement userobj = userParser.getElementObj();
				for (String str : data.get("Smart Folders").keySet()) {
					this.clickonCheckedButton(userobj, str, data.get("Smart Folders").get(str));
				}
			}
			/** Edit Report Templates. */
			if (data.containsKey("Report Templates")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb)) {
					if (elem.getText().equals("Report Templates") && elem.getAttribute("role").equals("tab")) {
						WebUtility.accessWebUtility().clickElement(elem);
						Browser.getBrowserInstance().delay(2);
						WebUtility.accessWebUtility().clickElement(elem);
						break;
					}
				}
				ElementParser userParser = ElementParser.accessParser().processElementAsForm("USERPERMISSION");
				WebElement userobj = userParser.getElementObj();
				for (String str : data.get("Report Templates").keySet()) {
					this.clickonCheckedButton(userobj, str, data.get("Report Templates").get(str));
				}
			}
			/** Edit E-mail Alert Templates. */
			if (data.containsKey("E-mail Alert Templates")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb)) {
					if (elem.getText().equals("E-mail Alert Templates") && elem.getAttribute("role").equals("tab")) {
						WebUtility.accessWebUtility().clickElement(elem);
						Browser.getBrowserInstance().delay(2);
						WebUtility.accessWebUtility().clickElement(elem);
						break;
					}
				}
				ElementParser userParser = ElementParser.accessParser().processElementAsForm("USERPERMISSION");
				WebElement userobj = userParser.getElementObj();
				for (String str : data.get("E-mail Alert Templates").keySet()) {
					this.clickonCheckedButton(userobj, str, data.get("E-mail Alert Templates").get(str));
				}
			}
			/** Click on delete ok and Cancel */
			popup = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
			if (option.equalsIgnoreCase("Save")) {
				TLM.accessTLM().addReport(" [ REPORT | editUserAccount ] : Click on OK Button successfully... ", 1,
						"EQ", WebUtility.accessWebUtility().selectFormButton(null, "Save") == 1 ? 1 : 0, 1);
			} else if (option.equalsIgnoreCase("Discard")) {
				TLM.accessTLM().addReport(" [ REPORT | editUserAccount ] : Click on Cancel Button successfully... ", 1,
						"EQ", WebUtility.accessWebUtility().selectFormButton(null, "Discard") == 1 ? 1 : 0, 1);
			} else {
				TLM.accessTLM().addReport(" [ REPORT | editUserAccount ] : Wrong Argument is passed.", 1, "EQ", 0, 1);
			}
		}

			} catch(Exception e){
				System.out.println(e.getMessage());
			}
		}
		private void clickonCheckedButton(WebElement wbObj , String key, String value){
			int flag = 0;
	        for(WebElement tab : ElementParser.accessParser().getListOfElements("table",wbObj )){
	            Table objTable = new Table(tab);
	            try{
	            	int row = objTable.getRowCount();
	            	for(int i =0; i<row;i++){
	            		for(WebElement elem1 : objTable.getElementObjListOfCell(i,1)){
	            			if(	elem1.getText().contains(key)){
	            				for(WebElement elem : objTable.getElementObjListOfCell(i,0)){
	            					try{
	            						if(elem.getTagName().equals("div")&& elem.getAttribute("class").contains("sliderbuttonPerm_sf")){
	            							if(elem.isSelected() == false){
	            								if(value.equalsIgnoreCase("yes")){
	            									TLM.accessTLM().addReport(" [ Accounts | Click on checkbox Button",1,"EQ",
	            											WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
	            									}
	            								} else if(elem.isSelected() == true){
	            									if(value.equalsIgnoreCase("no")){
	            										TLM.accessTLM().addReport(" [ Accounts | Click on checkbox Button",1,"EQ",
	            												WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
	            										}
	            									}
	            							flag = 1;
	            							break;
	            							}
	            						}catch(Exception e){}
	            					}
	            				}
	            			}
	            		}
	            	}catch(Exception e){}
	            if(flag == 1 )
	            	break;
	            }
	        }
		
		public void editGroup(HashMap <String, HashMap <String, String>> data , String option){
			/**
			 * 
			 *              HashMap <String, String> LoginID = new HashMap <String, String>();
							HashMap <String, String> Name = new HashMap <String, String>();
							HashMap <String, String> Email = new HashMap <String, String>();
							HashMap <String, String> Roles = new HashMap <String, String>();
							HashMap <String, String> TestPlans = new HashMap <String, String>();
							HashMap <String, String> ContentLocations = new HashMap <String, String>();
							HashMap <String, String> WatchFolders = new HashMap <String, String>();
							HashMap <String, String> SmartFolders = new HashMap <String, String>();
							HashMap <String, String> ReportTemplates = new HashMap <String, String>();
							HashMap <String, String> EmailTemplates = new HashMap <String, String>();
							Group.put("Login ID", "planner");
							Description.put("Name", "TestPlanManager");
							AddUsers.put("E-mail", "abc@gmail.com");
							DeletUsers.put("Baton Viewer", "yes");
							TestPlans.put("Audio Test Plan", "yes");
							ContentLocations.put("\\\\192.168.4.150\\Data2\\LargeStreams", "yes");
							WatchFolders.put("Watch Folders", "yes");
							SmartFolders.put("Smart Folders", "yes");
							ReportTemplates.put("Detailed Report", "yes");
							EmailTemplates.put("Detailed Alert E-mail", "yes");
							HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
							data.put("Group", Group);
							data.put("Description", Description);
							data.put("AddUsers", AddUsers);
							data.put("DeletUsers", DeletUsers);
							data.put("Test Plans", TestPlans);
							data.put("Content Locations", ContentLocations);
							data.put("Watch Folders",WatchFolders);
							data.put("Smart Folders", SmartFolders);
							data.put("Report Templates", ReportTemplates);
							data.put("E-mail Alert Templates", EmailTemplates);
			 *****************************************************************************************************************/
				this.objBrowser.objTLM.addReport("ALB [Accounts :: editUserAccount] : This API edit the properties of an User.", 1);
				this.gotoAccountsPage();
				this.selectoptionfromAccountsDropDown("Setup/Accounts/Groups");
				Browser.getBrowserInstance().delay(5);
				/** Click on HOme drop down button */
				Browser.getBrowserInstance().delay(3);
				for (WebElement element:ElementParser.accessParser().getListOfElements(
						"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
					if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
						element.click();
						this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
						break;
					}
				}
				Browser.getBrowserInstance().delay(2);
				/** Click on required. */
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wb = elementparser.getElementObj();
				for(WebElement ele : ElementParser.accessParser().getListOfElements("a" , wb)){
					if(ele.getText().contains(data.get("Group").get("Group"))){
						WebUtility.accessWebUtility().clickElement(ele);
						break;
					}
				}
				/** Click on Edit Button. */
				Browser.getBrowserInstance().delay(3);
				ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
				WebElement wb1 = buttonParser.getElementObj();
				WebUtility.accessWebUtility().selectFormButton(null, "Edit");
				/**  Edit name. */
				if(data.containsKey("Description")){
					ElementParser Describtionparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
					WebElement valuewb = Describtionparser.getElementObj();
					for(WebElement ele : ElementParser.accessParser().getListOfElements("input" , valuewb)){
						try{
							if(ele.getAttribute("data-dojo-attach-point").equals("description")){
								WebUtility.accessWebUtility().setElementText(ele,data.get("Description").get("Description") );
								break;
							}
						}catch(Exception e){
							
						}
					}
				}
				/** */
				if(data.containsKey("AddUsers")){
					ElementParser deleteUserparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
					WebElement userwb = deleteUserparser.getElementObj();
					for(WebElement ele : ElementParser.accessParser().getListOfElements("div" , userwb)){
						if(ele.getAttribute("title") != null && ele.getAttribute("title").equals("Add User")){
							WebUtility.accessWebUtility().clickElement(ele);
							break;
						}
					}
					Browser.getBrowserInstance().delay(5);
					ElementParser parser = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
					WebElement addwb = parser.getElementObj();
					for(String str : data.get("AddUsers").keySet()){
						this.clickonCheckedButtonTestPlan(addwb, str);
					}
					WebUtility.accessWebUtility().selectPopupFormButton(addwb, "addBtn");
				}
				if(data.containsKey("DeletUsers")){
					ElementParser deleteUserparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
					WebElement userwb = deleteUserparser.getElementObj();
					for(String user : data.get("DeletUsers").keySet()){						
						for(WebElement ele : ElementParser.accessParser().getListOfElements("span" , userwb)){
							try{
								if(ele.getAttribute("user").equals(user) && ele.getAttribute("class").equals("boxSpanInner")){
									ele.click();
									break;
								}
							}catch(Exception e){}
						}
					}
				}
				/**  Edit Test Plans. */
				if(data.containsKey("Test Plans")){
					for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL" , wb)){
						if(elem.getText().equals("Test Plans") &&  elem.getAttribute("role").equals("tab")){
							WebUtility.accessWebUtility().clickElement(elem);
							break;
						}
					}
					ElementParser userParser = ElementParser.accessParser().processElementAsForm("USERPERMISSION");
					WebElement userobj = userParser.getElementObj();
					for(String str : data.get("Test Plans").keySet()){
						this.clickonCheckedButton(userobj , str , data.get("Test Plans").get(str));
					}
				}
				/**  Edit Content Locations. */
				if(data.containsKey("Content Locations")){
					for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL" , wb)){
						if(elem.getText().equals("Content Locations") &&  elem.getAttribute("role").equals("tab")){
							WebUtility.accessWebUtility().clickElement(elem);
							break;
						}
					}
					ElementParser userParser = ElementParser.accessParser().processElementAsForm("USERPERMISSION");
					WebElement userobj = userParser.getElementObj();
					for(String str : data.get("Content Locations").keySet()){
						this.clickonCheckedButton(userobj , str , data.get("Content Locations").get(str));
					}
				}
				/**  Edit Watch Folders. */
				if(data.containsKey("Watch Folders")){
					for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL" , wb)){
						if(elem.getText().equals("Watch Folders") &&  elem.getAttribute("role").equals("tab")){
							WebUtility.accessWebUtility().clickElement(elem);
							break;
						}
					}
					ElementParser userParser = ElementParser.accessParser().processElementAsForm("USERPERMISSION");
					WebElement userobj = userParser.getElementObj();
					for(String str : data.get("Watch Folders").keySet()){
						this.clickonCheckedButton(userobj , str , data.get("Watch Folders").get(str));
					}
				}
				/**  Edit Smart Folders. */
				if(data.containsKey("Smart Folders")){
					for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL" , wb)){
						if(elem.getText().equals("Smart Folders") &&  elem.getAttribute("role").equals("tab")){
							WebUtility.accessWebUtility().clickElement(elem);
							break;
						}
					}
					ElementParser userParser = ElementParser.accessParser().processElementAsForm("USERPERMISSION");
					WebElement userobj = userParser.getElementObj();
					for(String str : data.get("Smart Folders").keySet()){
						this.clickonCheckedButton(userobj , str , data.get("Smart Folders").get(str));
					}
				}
				/**  Edit Report Templates. */
				if(data.containsKey("Report Templates")){
					for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL" , wb)){
						if(elem.getText().equals("Report Templates") &&  elem.getAttribute("role").equals("tab")){
							WebUtility.accessWebUtility().clickElement(elem);
							break;
						}
					}
					ElementParser userParser = ElementParser.accessParser().processElementAsForm("USERPERMISSION");
					WebElement userobj = userParser.getElementObj();
					for(String str : data.get("Report Templates").keySet()){
						this.clickonCheckedButton(userobj , str , data.get("Report Templates").get(str));
					}
				}
				/**  Edit E-mail Alert Templates. */
				if(data.containsKey("E-mail Alert Templates")){
					for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL" , wb)){
						if(elem.getText().equals("E-mail Alert Templates") &&  elem.getAttribute("role").equals("tab")){
							WebUtility.accessWebUtility().clickElement(elem);
							break;
						}
					}
					ElementParser userParser = ElementParser.accessParser().processElementAsForm("USERPERMISSION");
					WebElement userobj = userParser.getElementObj();
					for(String str : data.get("E-mail Alert Templates").keySet()){
						this.clickonCheckedButton(userobj , str , data.get("E-mail Alert Templates").get(str));
					}
				}
				/** Click on delete ok and Cancel  */
				WebElement popup = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
				if(option.equalsIgnoreCase("save") ){
					TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on OK Button successfully... ", 1, "EQ",
						WebUtility.accessWebUtility().selectFormButton(null, "Save") == 1 ? 1 : 0, 1);
				}else if(option.equalsIgnoreCase("Discard")){
				TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Click on Cancel Button successfully... ", 1, "EQ",
						WebUtility.accessWebUtility().selectFormButton(null, "Discard") == 1 ? 1 : 0, 1);
				}else{
					TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Wrong Argument is passed.", 1, "EQ",0, 1);
				}
			
		}
		
		private void clickonCheckedButtonTestPlan(WebElement wbObj , String value){
	        for(WebElement tab : ElementParser.accessParser().getListOfElements("table",wbObj )){
	            Table objTable = new Table(tab);
	        	for(WebElement ele : objTable.getElementObjListOfCell(0, 1) ){
	                if(ele.getText().equalsIgnoreCase(value)){
	                    try{
	                        int row = objTable.getRowCount();
	                        int col = objTable.getColCountOfRow(row-1);
	                        for(int i =0; i<row;i++){
	                            for(int j=0; j<col; j++){
	                            	for(WebElement elem1 : objTable.getElementObjListOfCell(i,j) ){
	                            		if(elem1.getTagName().equals("input") && elem1.getAttribute("type").equals("checkbox")){
                                			TLM.accessTLM().addReport(" [ Folders | Click on checkbox Button ] : "
                                					+ "Clicking done on the "+ elem1.getAttribute("type") + " .. ",	1,"EQ",
                                					WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
                                			return ;
                                			}
	                            		}
	                            	}
	                            }
	                        }catch(Exception e){}
	                    }
	                }
	        	}
	        }
		
		public String restPassword(String Login){
			/************************************************************
			* This API is use to reset the password.
			* Usage : Accounts.accessAccounts().restPassword("planner");
			************************************************************/
			this.objBrowser.objTLM.addReport("ALB [Accounts :: restPassword] : This API use to reset the password.", 1);
			String password = null;
			this.gotoAccountsPage();
			/** Click on Home drop down button */
			Browser.getBrowserInstance().delay(3);
			for (WebElement element:ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
				if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
					element.click();
					this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
				}
			}
			Browser.getBrowserInstance().delay(2);
			/** Click on required. */
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb5 = elementparser.getElementObj();
			for(WebElement ele : ElementParser.accessParser().getListOfElements("a" , wb5)){
				if(ele.getText().equals(Login)){
					TLM.accessTLM().addReport(" [ REPORT | restPassword ] : Click on selected user.", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
					break;
				}
			}
			/** Click on Reset Password Button. */
			Browser.getBrowserInstance().delay(3);
			ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
			WebElement wb1 = buttonParser.getElementObj();
			for(WebElement ele : ElementParser.accessParser().getListOfElements("span" , wb1)){
				if(ele.getText().equals("Reset Password")){
					TLM.accessTLM().addReport(" [ REPORT | restPassword ] : Click on Rest Password Button successfully.", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
					break;
				}
			}
			Pattern pattern = Pattern.compile("(.*)The new password is: (.*)");
			WebElement SuiteBatonPopUp = SuiteUtility.accessSuiteUtility().getBatonPopup();
			for(WebElement ele : ElementParser.accessParser().getListOfElements("ALL" , SuiteBatonPopUp)){
				try{
					Matcher matcher = pattern.matcher(ele.getText());
					if(matcher.matches()){
				    	password = matcher.group(2).toString();
				    	break;
				    	}
					} catch(Exception e){
						}
			}
			WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
			TLM.accessTLM().addReport(" [ REPORT | restPassword ] : Click on OK Button successfully.", 1, "EQ",
					WebUtility.accessWebUtility().selectPopupFormButton(popup, "doNothingButton") == 1 ? 1 : 0, 1);
			return password;
		}
		
		public void changePassword(String Login, String oldPassword, String newPassword){
			/************************************************************
			* This API is use to reset the password.
			* Usage : Accounts.accessAccounts().changePassword("Login","oldepassword","newpassword");
			************************************************************/
			this.objBrowser.objTLM.addReport("ALB [Accounts :: changePassword] : This API use to reset the password.", 1);
			/** Log out. **/
			Home.accessHome().batonLogout(1);
			
			/** Login with new user. **/
			Home.accessHome().batonLogin("admin","admin", 1);
			this.gotoAccountsPage();
			
			/** Click on Home drop down button */
			Browser.getBrowserInstance().delay(2);
			/** Click on required. */
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb5 = elementparser.getElementObj();
			for(WebElement ele : ElementParser.accessParser().getListOfElements("a" , wb5)){
				if(ele.getText().contains(Login)){
					TLM.accessTLM().addReport(" [ REPORT | changePassword ] : Click on selected user.", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
					break;
				}
			}
			/** Click on Edit Button. */
			if(Login.equals("admin")){
				Browser.getBrowserInstance().delay(3);
				ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
				WebElement wb1 = buttonParser.getElementObj();
				for(WebElement ele : ElementParser.accessParser().getListOfElements("span" , wb1)){
					if(ele.getText().equals("Edit")){
						TLM.accessTLM().addReport(" [ REPORT | changePassword ] : Click on Edit Button successfully.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
						break;
					}
				}
			}
			/** Click on Change Button.  **/
			ElementParser ChangeParser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wbc = ChangeParser.getElementObj();
			for(WebElement ele : ElementParser.accessParser().getListOfElements("a" , wbc)){
				if(ele.getAttribute("data-dojo-attach-point")!= null && 
						ele.getAttribute("data-dojo-attach-point").equals("changePassword")){
					TLM.accessTLM().addReport(" [ REPORT | changePassword ] : Click on Change Button successfully.", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
					break;
				}
				
			}
			/** Enter Password.  **/
			WebElement batonPopup=SuiteUtility.accessSuiteUtility().getBatonPopup();
			WebUtility.accessWebUtility().editFormElementForLabel(batonPopup,"Old Password","Edit",oldPassword,"Forward");
			WebUtility.accessWebUtility().editFormElementForLabel(batonPopup,"New Password","Edit",newPassword,"Forward");
			WebUtility.accessWebUtility().editFormElementForLabel(batonPopup,"Confirm New Password","Edit",newPassword,"Forward");
			WebUtility.accessWebUtility().selectPopupFormButton(batonPopup, "save");
			/** Login user with new password. **/
			Home.accessHome().batonLogin(Login,newPassword, 1);
		}

		

		/*********************************************************************************************
		 * This API is used to go to the LDAP Server page.
		 * 
		 *********************************************************************************************/
		public void gotoLDAPServerPage(){
			this.objBrowser.objTLM.addReport("ALB [Accounts :: gotoLDAPServerPage] : This API takes to LADP Server Page..", 1);
			/** Click on Setup Page. **/
			SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
			Browser.getBrowserInstance().delay(3);
			outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
					ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
				if (elem.getText().trim().equals("Accounts")) {
					WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
					Browser.getBrowserInstance().delay(3);
					ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
					WebElement wb = elementparser.getElementObj();
					List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
					for (WebElement element : elemList) {
						if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals("Setup/Accounts/LDAP")) {
							TLM.accessTLM().addReport(" [ REPORT | BatonSystemSettings ] : Clicking done on the "+ element.getAttribute("menuitem")
							.trim() + " .. ",1,	"EQ",WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
							break outer;
						}
					}
				}
			}
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			// Click on Drop Down
			/*Browser.getBrowserInstance().delay(3);
			for (WebElement element : ElementParser.accessParser().getListOfElements("div",
					ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
				if (null != element.getAttribute("data-dojo-attach-point")
						&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
					element.click();
					this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section",
							1);
				}
			}*/
		}

		
		public void registerLDAPServer(HashMap<String,String> data){
			/***********************************************************
			 * <This API is used for Register LDAP Server.>
			 * 
			 * Parameters  : 
			 * HashMap<String,String> data = new  HashMap<String,String> ();
			 * data.put("Port", "389");
			 * data.put("Use SSL", "OFF");
			 * data.put("Bind DN", "CN=Administrator,CN=Users,DC=Btnqa,DC=Ent,DC=com");
			 * data.put("Bind password", "xp2$kal1");
			 * 
			 * Usage : Accounts.accessAccounts().registerLDAPServer(data);
			 ************************************************************/
			this.objBrowser.objTLM.addReport("ALB [Accounts :: registerLDAPServer] : This API is used for Register LDAP Server.", 1);
			/** Goto LDAP Server Page.  **/
		
			this.gotoLDAPServerPage();
			/** Click on register button. **/
//			for (WebElement element:ElementParser.accessParser().getListOfElements(
//					"span",ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())){
//				if(null != element.getAttribute("role") && element.getAttribute("role").equals("button")){
//					if(element.getText().equals(null) || element.getText().equals("")){
//						TLM.accessTLM().addReport(" [ REPORT | registerLDAPServer ] : LDAP Server Already registered.", 1);
//						return;
//					}else{
//						WebUtility.accessWebUtility().clickElement(element);
//						break;
//					}
//					
//					}
//				}
			
			SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("register");
			/** Enter Value.  **/
			
			ElementParser PopUpParser = ElementParser.accessParser().processElementAsForm("BATON_POP_UP");
			WebElement wb2 = PopUpParser.getElementObj();
		
			if(data.containsKey("Host")){
				Browser.getBrowserInstance().delay(5);
				WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Host *", "Edit", data.get("Host"), "Forward");
				}
			/** Port  **/
			if(data.containsKey("Port")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Port *", "Edit", data.get("Port"), "Forward");
				}
			/** Use SSL  **/
			if(data.containsKey("Use SSL")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Use SSL", "CheckBox", data.get("Use SSL"), "Forward");
				}
			/** Bind DN  **/
			if(data.containsKey("Bind DN")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Bind Distinguish Name*", "Edit", data.get("Bind DN"), "Forward");
				}
			/** Bind password  **/
			if(data.containsKey("Bind password")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Bind password", "Edit", data.get("Bind password"), "Forward");
				}
			/** Login Attribute  **/
			if(data.containsKey("Login Attribute")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Login Attribute *", "Edit", data.get("Login Attribute"), "Forward");
				}
			/** Role Attribute  **/
			if(data.containsKey("Role Attribute")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Role Attribute", "Edit", data.get("Role Attribute"), "Forward");
				}
			/** Click on register button.  **/
			for (WebElement element:ElementParser.accessParser().getListOfElements(
					"div",ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj())){
//				if(null != element.getAttribute("class") && element.getAttribute("class").equals("setupformButton")){
					if(null != element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("register")){
					
					TLM.accessTLM().addReport(" [ REPORT | registerLDAPServer ] : Clicked on Register Button sucessfully",1,"EQ",
							WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
					break;
					}
				}
			System.out.println("hello");
		}
		
		

		public void editRegisterLDAPServer(HashMap<String,String> LDAPServer, HashMap<String,String> MoreSetting, String Action ){
			/***********************************************************
			 * <This API is used for Edit Registered LDAP Server.>
			 * 
			 * Parameters  : 
			 * 
			 * HashMap<String,String> data = new  HashMap<String,String> ();
			 * data.put("Port", "389");
			 * data.put("SSL", "OFF");
			 * data.put("Bind DN", "CN=Administrator,CN=Users,DC=Btnqa,DC=Ent,DC=com");
			 * data.put("Bind password", "xp2$kal1");
			 * 
			 * HashMap<String,String> MoreSetting = new  HashMap<String,String> ();
			 * MoreSetting.put("Search base", "CN=Users,DC=Btnqa,DC=Ent,DC=com");
			 * MoreSetting.put("Search scope", "sub");
			 * MoreSetting.put("Login attribute", "cn");
			 * MoreSetting.put("Principal ID prefix", "ldap.");
			 * MoreSetting.put("ID attribute", "cn");
			 * MoreSetting.put("Title attribute", "cn");
			 * MoreSetting.put("Group search base", "CN=Users,DC=Btnqa,DC=Ent,DC=com");
			 * MoreSetting.put("Group search scope", "sub");
			 * MoreSetting.put("Group ID attribute", "cn");
			 * MoreSetting.put("Group title attribute", "cn");
			 * MoreSetting.put("Group members DN", "distinguishedName");
			 * MoreSetting.put("Baton role attribute", "title");
			 * MoreSetting.put("Group attribute for baton role", "description");
			 * 
			 * "Save"  , "Test" , "Discard"
			 * 
			 * Usage : * Accounts.accessAccounts().editRegisterLDAPServer(data, MoreSetting, "Save");
			 * 
			 * Usage : Accounts.accessAccounts().registerLDAPServer(data);
			 ************************************************************/
			this.objBrowser.objTLM.addReport("ALB [Accounts :: editRegisterLDAPServer] : This API is used for Edit Registered LDAP Server.", 1);
			/** Goto LDAP Server Page.  **/
			this.gotoLDAPServerPage();
			/** Click on register button. **/
			for (WebElement element:ElementParser.accessParser().getListOfElements(
					"span",ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())){
				if(element.getText().equals("Edit")){
					TLM.accessTLM().addReport(" [ REPORT | editRegisterLDAPServer ] : Click on Edit button.", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
					break;
					}
				}
			/** Edit LDAP Server. **/
			ElementParser PopUpParser = ElementParser.accessParser().processElementAsForm("LDAP_CONTAINER");
			WebElement wb2 = PopUpParser.getElementObj();
			if(LDAPServer.containsKey("Host")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Host *", "Edit", LDAPServer.get("Host"), "Forward");
				}
			if(LDAPServer.containsKey("Port")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Port *", "Edit", LDAPServer.get("Port"), "Forward");
				}
			if(LDAPServer.containsKey("SSL")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb2, "SSL", "CheckBox", LDAPServer.get("SSL"), "Forward");
				}
			if(LDAPServer.containsKey("Bind DN")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Bind DN", "Edit", LDAPServer.get("Bind DN"), "Forward");
				}
			if(LDAPServer.containsKey("Bind password")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb2, "Bind password", "Edit", LDAPServer.get("Bind password"), "Forward");
				}
			/** Edit More Setting. **/
			ElementParser PopUpParser2 = ElementParser.accessParser().processElementAsForm("MORE_SETTING");
			WebElement wb = PopUpParser2.getElementObj();
			if(MoreSetting.containsKey("Search base")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Search base *", "Edit", MoreSetting.get("Search base"), "Forward");
				}
			if(MoreSetting.containsKey("Search scope")){
				for(WebElement elem:ElementParser.accessParser().getListOfElements("ALL", wb)){
					if(elem.getAttribute("role")!=null && elem.getAttribute("role").equals("listbox")){
						TLM.accessTLM().addReport(" [ REPORT | editRegisterLDAPServer ] : Click on dropdown button.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						break;
					}
				}
				ElementParser PopUpMenu = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				WebElement wb3 = PopUpMenu.getElementObj();
				for(WebElement tab : ElementParser.accessParser().getListOfElements("ALL",wb3 )){
					if(tab.getText().equals(MoreSetting.get("Search scope"))){
						TLM.accessTLM().addReport(" [ REPORT | editRegisterLDAPServer ] : Selected the required Search scope.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(tab) == 1 ? 1 : 0, 1);
						break;
						}
				}
			}
			if(MoreSetting.containsKey("Login attribute")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Login attribute *", "Edit", MoreSetting.get("Login attribute"), "Forward");
				}
			if(MoreSetting.containsKey("Principal ID prefix")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Principal ID prefix *", "Edit", MoreSetting.get("Principal ID prefix"), "Forward");
				}
			if(MoreSetting.containsKey("ID attribute")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "ID attribute *", "Edit", MoreSetting.get("ID attribute"), "Forward");
				}
			if(MoreSetting.containsKey("Title attribute")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Title attribute *", "Edit", MoreSetting.get("Title attribute"), "Forward");
				}
			if(MoreSetting.containsKey("Email attribute")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Email attribute", "Edit", MoreSetting.get("Email attribute"), "Forward");
				}
			if(MoreSetting.containsKey("Group search base")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Group search base", "Edit", MoreSetting.get("Group search base"), "Forward");
				}
			if(MoreSetting.containsKey("Group search scope")){
				int count = 0;
				for(WebElement elem:ElementParser.accessParser().getListOfElements("ALL", wb)){
					System.out.println(elem.getTagName());
					if(elem.getAttribute("role")!=null && elem.getAttribute("role").equals("listbox")){
						count += 1 ;
						if(count == 2){
							TLM.accessTLM().addReport(" [ REPORT | editRegisterLDAPServer ] : Click on Dropdown.", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
							break;
							}
					}
				}
				ElementParser PopUpMenu2 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				WebElement wb6 = PopUpMenu2.getElementObj();
				for(WebElement tab : ElementParser.accessParser().getListOfElements("ALL",wb6 )){
					if(tab.getText().equals(MoreSetting.get("Group search scope"))){
						TLM.accessTLM().addReport(" [ REPORT | editRegisterLDAPServer ] : Selected the required Group Search scope.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(tab) == 1 ? 1 : 0, 1);
						break;
						}
					}
				}
			if(MoreSetting.containsKey("Group ID attribute")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Group ID attribute", "Edit", MoreSetting.get("Group ID attribute"), "Forward");
				}
			if(MoreSetting.containsKey("Group title attribute")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Group title attribute", "Edit", MoreSetting.get("Group title attribute"), "Forward");
				}
			if(MoreSetting.containsKey("Group Email attribute")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Group Email attribute", "Edit", MoreSetting.get("Group Email attribute"), "Forward");
				}
			if(MoreSetting.containsKey("Group members DN")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Group members DN", "Edit", MoreSetting.get("Group members DN"), "Forward");
				}
			if(MoreSetting.containsKey("Baton role attribute")){
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Baton role attribute *", "Edit", MoreSetting.get("Baton role attribute"), "Forward");
				}
			if (MoreSetting.containsKey("Group attribute for baton role")) {
				WebUtility.accessWebUtility().editFormElementForLabel(wb, "Group attribute for baton role", "Edit",
						MoreSetting.get("Group attribute for baton role"), "Forward");
				}
			if (Action.equals("Discard")) {
				ElementParser elementparser3 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
				WebElement wb3 = elementparser3.getElementObj();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb3)) {
					if (elem.getText().equals("Discard")) {
						TLM.accessTLM().addReport(" [ REPORT | editRegisterLDAPServer ] : Click on Discard Button.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						break;
						}
					}
				} else if (Action.equals("Save")) {
					ElementParser elementparser3 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
					WebElement wb3 = elementparser3.getElementObj();
					for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb3)) {
						if (elem.getText().equals("Save")) {
							TLM.accessTLM().addReport(" [ REPORT | editRegisterLDAPServer ] : Click on Save Button.", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
							break;
							}
						}
					} else if (Action.equals("Test")) {
						ElementParser elementparser3 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
						WebElement wb3 = elementparser3.getElementObj();
						for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb3)) {
							if (elem.getText().equals("Test")) {
								TLM.accessTLM().addReport(" [ REPORT | editRegisterLDAPServer ] : Click on Test Button.", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
								break;
								}
							}
						}
			}
		
		
		public void actionLDAPServer(String Action){
			/***********************************************************
			 * <This API is used for Action Button of LDAP Server.>
			 * 
			 * Parameters  : 
			 * 
			 * HashMap<String,String> data = new  HashMap<String,String> ();
			 * data.put("Port", "389");
			 * data.put("SSL", "OFF");
			 * data.put("Bind DN", "CN=Administrator,CN=Users,DC=Btnqa,DC=Ent,DC=com");
			 * data.put("Bind password", "xp2$kal1");
			 * 
			 * HashMap<String,String> MoreSetting = new  HashMap<String,String> ();
			 * MoreSetting.put("Search base", "CN=Users,DC=Btnqa,DC=Ent,DC=com");
			 * MoreSetting.put("Search scope", "sub");
			 * MoreSetting.put("Login attribute", "cn");
			 * MoreSetting.put("Principal ID prefix", "ldap.");
			 * MoreSetting.put("ID attribute", "cn");
			 * MoreSetting.put("Title attribute", "cn");
			 * MoreSetting.put("Group search base", "CN=Users,DC=Btnqa,DC=Ent,DC=com");
			 * MoreSetting.put("Group search scope", "sub");
			 * MoreSetting.put("Group ID attribute", "cn");
			 * MoreSetting.put("Group title attribute", "cn");
			 * MoreSetting.put("Group members DN", "distinguishedName");
			 * MoreSetting.put("Baton role attribute", "title");
			 * MoreSetting.put("Group attribute for baton role", "description");
			 * 
			 * "Save"  , "Test" , "Discard"
			 * 
			 * Usage : * Accounts.accessAccounts().editRegisterLDAPServer(data, MoreSetting, "Save");
			 * 
			 * Usage : Accounts.accessAccounts().registerLDAPServer(data);
			 ************************************************************/
			this.objBrowser.objTLM.addReport("ALB [Accounts :: actionLDAPServer] : This API is used for Action Button of LDAP Server.", 1);
			
			
			/** Goto LDAP Server Page.  **/
			this.gotoLDAPServerPage();
			/** Click on Selected action.**/
			outerloop:
			if (Action.equals("Delete")) {
				ElementParser elementparser3 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
				WebElement wb3 = elementparser3.getElementObj();
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb3)) {
					if (elem.getText().equals("Delete")) {
						TLM.accessTLM().addReport(" [ REPORT | actionLDAPServer ] : Click on Delete Button.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
						TLM.accessTLM().addReport(" [ REPORT | actionLDAPServer ] : Click on OK button on confirmation dialog.", 1, "EQ",
								WebUtility.accessWebUtility().selectPopupFormButton(SuiteUtility.accessSuiteUtility().getBatonPopup(), "okButton"), 1);
						break outerloop;
						}
					}
				} else if (Action.equals("Edit")) {
					ElementParser elementparser3 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
					WebElement wb3 = elementparser3.getElementObj();
					for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb3)) {
						if (elem.getText().equals("Edit")) {
							TLM.accessTLM().addReport(" [ REPORT | actionLDAPServer ] : Click on Edit Button.", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
							break;
							}
						}
					} else if (Action.equals("Test")) {
						ElementParser elementparser3 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
						WebElement wb3 = elementparser3.getElementObj();
						for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb3)) {
							if (elem.getText().equals("Test")) {
								TLM.accessTLM().addReport(" [ REPORT | actionLDAPServer ] : Click on Test Button.", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
								break;
								}
							}
						}
			
		}
		
		/*******************************************************************
	 * This API is used to go to the specified user or group of the Ldap
	 * 
	 * @param page
	 *            : LdapGroups or LdapUsers 
	 *            user : name of the user on which we
	 *            have to click
	 * 
	 *******************************************************************/
	public void searchLDAPUserOrGroup(String page, String user) {

		this.objBrowser.objTLM.addReport(
				"ALB [Accounts :: searchLDAPUserOrGroup] : API used to go to the specified user or group ....", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		Browser.getBrowserInstance().delay(3);
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Accounts")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
				WebElement wb = elementparser.getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem")
							&& element.getAttribute("menuitem").equals("Setup/Accounts/" + page)) {
						TLM.accessTLM().addReport(
								" [ REPORT | BatonSystemSettings ] : Clicking done on the "
										+ element.getAttribute("menuitem").trim() + " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getText().contains(user)) {
				elem.click();
				TLM.accessTLM().addReport("[REPORT | ALB ] : successfully clicked on the user", 1);
				break;
			}
		}
	}

		public void openAccount(String titleName) {
			
			String xpath = "//a[@title='"+titleName+"']";
			WebElement userName = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			TLM.accessTLM().addReport(
					" [ REPORT | BatonSystemSettings ] : Clicking done on the "
							+ titleName + " user. ",
					1, "EQ", WebUtility.accessWebUtility().clickElement(userName) == 1 ? 1 : 0, 1);
			
			
			
		}
		
		
		public void NavigateToPermissionsinAccountSection() {
			
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			
			String xpath = "//nav[@class='user-menu']";
			WebElement navMenu = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
			actions.moveToElement(navMenu).build().perform();
			
			
			xpath = "//div[@data-dojo-attach-point='permissionInfoBtn']";
			WebElement permissionButton = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			
			TLM.accessTLM().addReport(
					" [ REPORT | BatonSystemSettings ] : Clicking done on the permission button",
					1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(permissionButton) == 1 ? 1 : 0, 1);
			
		}
		
		public void SetSearchBaseForLDAPUserorGroupSettings(String LDAPSetting, String text, int position){
			try{
				WebElement elm = Browser.getBrowserInstance().getDriverInstance().findElement(By.
						xpath("//table[@data-dojo-attach-point='"+LDAPSetting+"']//*[normalize-space(text())='Search Base *']//following::"
								+ "input[not(@readonly) and not(@aria-disabled='true') and not(@type='hidden')]["+position+"]"));
				WebUtilityNew.accessWebUtilityNew().setElementText(elm, text);
				TLM.accessTLM().addReport(" REPORT | TestCases ] : "+LDAPSetting+" Search Base Set to " + text, 1, "EQ",
						1, 1);

			}catch (Exception e) {
				TLM.accessTLM().addReport(" REPORT | TestCases ] : Unable To set Search base ", 1, "EQ",
						1, 0);
			}
		}

		/***
		 * This function is used for click on login ID
		 * @param loginID
		 * user = 'user'
		 * viewer = 'viewer'
		 * title of the link
		 * Author:Garima
		 */
		public void clickOnUserLoginID(String loginID) {
			String xPath = "//a[@title='"+loginID+"']";
			WebElement loginAccount = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
			try {
				loginAccount.click();
				TLM.accessTLM().addReport("[ACCOUNT | LOGINID] :  Click on Login ID ", 1, "EQ",1, 1);
			}catch(Exception e) {

				TLM.accessTLM().addReport("[ACCOUNT | LOGINID] :  Click on Login ID ", 1, "EQ",1, 0);
			}
		}
		

		/***
		 * This function is used for checking button exist on page
		 * @param buttonID
		 * data-dojo-attach-point  of button
		 * Author:Garima
		 */
		public WebElement checkButtonExist(String buttonID) {
			
			String xPath = "//div[@data-dojo-attach-point='"+buttonID+"']";
			WebElement buttonExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
			if(buttonExist.isDisplayed() ) {
				return 	buttonExist;			
			}
			else {
				return null;
			}
		}

		
		/***
		 * This function is used for clicking on button exist 
		 * @param buttonID
		 * data-dojo-attach-point  of button
		 * Author:Garima
		 */
		public void clickOnButton(String buttonID) {
			String xPath = "//div[@data-dojo-attach-point='"+buttonID+"']";
			WebElement buttonExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
			if(buttonExist.isDisplayed() ) {
				buttonExist.click();
				TLM.accessTLM().addReport("[Testcase |  Report] : CLICKED ON BOTTOM BUTTON", 1, "EQ", 1, 1);
				
			}
			else {
				TLM.accessTLM().addReport("[Testcase |  Report] : CLICKED ON BOTTOM BUTTON", 1, "EQ", 0, 1);			
			}
		}
		
		/***
		 * This function is used for remove group from user 
		 * @param groupName
		 * group attribute
		 * Author:Garima
		 */
		public void removeGroupFromUser(String groupName) {
			String xPath = "//span[@group='" + groupName+ "']//span";
			WebElement buttonExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
			if(buttonExist.isDisplayed() ) {
				buttonExist.click();
				TLM.accessTLM().addReport("[Testcase |  Report] : REMOVE GROUP", 1, "EQ", 1, 1);
				
			}
			else {
				TLM.accessTLM().addReport("[Testcase |  Report] : REMOVE GROUP", 1, "EQ", 0, 1);			
			}
		}
		
		/***
		 * This function is used for check comments on VR
		 * @param classname,  data
		 * Author:Garima
		 */
		public WebElement checkCommentSectionOnVR(String className ) {
			String xPath;
			if(className.equals("comment")) {
				xPath = "//td[contains(@class,'"+className+"')]/div";
			}
			else {
				xPath = "//td[contains(@class,'"+className+"')]";
			}
			WebElement DataExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
			if(DataExist.isDisplayed() ) {
				TLM.accessTLM().addReport("[UserGroup  |  Testcase] :  CHECK COMMENT  ", 1, "EQ", 1, 1);
				
				return DataExist;
				
			}
			else {
				TLM.accessTLM().addReport("[UserGroup |  Testcase] :  CHECK COMMENT ", 1, "EQ", 0, 1);			
			}
			return DataExist;
		}
		
		/***
		 * This function is used for check User Detail
		 * @param text
		 * Author:Garima
		 */
		public WebElement checkUserDetail(String text, int pos ) {
			String xPath;
			xPath = "//td[text()='"+text+"']//following::input["+pos+"]";
			WebElement DataExist = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
			if(DataExist.isDisplayed() ) {
				TLM.accessTLM().addReport("[UserGroup  |  Testcase] :  USER DETAIL EXIST ", 1, "EQ", 1, 1);				
				return DataExist;				
			}
			else {
				TLM.accessTLM().addReport("[UserGroup |  Testcase] :  USER DETAIL EXIST  ", 1, "EQ", 0, 1);	
				return null;
			}
			
		}

		/***
		 * This function is used for check Group Exist
		 * 		 * @param text
		 * Author:Garima
		 * 0 returns if group does not exist and 1 return if exists
		 */
		public int checkGroupExist(String text ) {
			String xPath;
			int groupFlg=0;
			xPath = "//td[contains(@class,'field-name')]/a";
			List<WebElement> GroupExist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));
			
			for(WebElement group : GroupExist) {
				if(group.getText().contains(text)) {			
					groupFlg++;					
				}				
			}
			return  groupFlg;
		}
		

		/***
		 * This function is used for check User Detail
		 * @param text
		 * Author:Garima
		 * 
		 */
		public WebElement getRoles(String text, int pos ) {
			String xPath;
			int groupFlg=0;
			xPath = "//a[text()='"+text+"']//following::td["+pos+"]";
			WebElement getRoles = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));			
			return  getRoles;
		}

		
		/***
		 * This function is used for get UserList
		 * 		 * @param text
		 * Author:Garima
		 * 0 returns if group does not exist and 1 return if exists
		 */
		public List<WebElement> getUserList() {
			String xPath;
			xPath = "//td[contains(@class,'loginId')]//a";
			try{
				List<WebElement> userList = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));	
				return  userList;
			}catch(Exception e)
			{
				return  null;
			}
		}
		
		/*****
		 * @Usage //td[normalize-space(text())='Enable group setting']//following::td//div[@class='sliderbutton_sf round']
		 * Accounts.accessAccounts().EnableDisableSliderButton("Enable group setting'", "Enable");
		 * 
		 * @text : Enable group setting  or  Assign Viewer role as default role 
		 * 
		 * @Status : Enable or Disable
		 * ****/
		public void EnableDisableSliderButton(String text, String status){
			String xpath = "//td[normalize-space(text())='"+text+"']//following::td//div[@class='sliderbutton_sf round']";
			WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			String color = elem.getCssValue("background-color");

			String[] numbers = color.replace("rgba(", "").replace(")", "").split(",");
			int r = Integer.parseInt(numbers[0].trim());
			int g = Integer.parseInt(numbers[1].trim());
			int b = Integer.parseInt(numbers[2].trim());
			String hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);
		
			if (hex.equalsIgnoreCase("#4caf50") && status.contains("Disable")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on "+text+" to Disable.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
			}
			else if (!hex.equalsIgnoreCase("#4caf50") && status.contains("Enable")){
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on "+text+" to Enable.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
			}
			else{
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : "+text+" is already "+status, 1, "EQ",
						1, 1);
			}
		}
		public void EnableDisableSliderButtonToggle(String text, String status){
			String xpath = "//td[normalize-space(text())='"+text+"']//following::td//div[@class='sliderbuttonPerm_sf unsetState round']";
			WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			String color = elem.getCssValue("background-color");

			String[] numbers = color.replace("rgba(", "").replace(")", "").split(",");
			int r = Integer.parseInt(numbers[0].trim());
			int g = Integer.parseInt(numbers[1].trim());
			int b = Integer.parseInt(numbers[2].trim());
			String hex = "#" + Integer.toHexString(r) + Integer.toHexString(g) + Integer.toHexString(b);
		
			if (hex.equalsIgnoreCase("#4caf50") && status.contains("Disable")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on "+text+" to Disable.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
			}
			else if (!hex.equalsIgnoreCase("#4caf50") && status.contains("Enable")){
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on "+text+" to Enable.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
			}
			else{
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : "+text+" is already "+status, 1, "EQ",
						1, 1);
			}
		}
				
	
		public void createUserInGroup(String user, String roles) {
			
			/* Register user  */
			String userName = user;
			TreeMap<String, String> map = new TreeMap<String, String>();
			map.put("Name *", userName);
			map.put("Login ID *", userName);
			map.put("Password *", userName);		
			map.put("Confirm Password *",userName);		
			Accounts.accessAccounts().registerUser(map, 1);
					
			/* Give Admin rights to assign all roles */
			Accounts.accessAccounts().clickOnUserLoginID(userName);
			HashMap <String, String> Name = new HashMap <String, String>();
			HashMap <String, String> LoginID = new HashMap <String, String>();
			LoginID.put("Login ID", userName);		
			HashMap <String, String> Email = new HashMap <String, String>();
			Email.put("E-mail", "abc@abc.com");
			Name.put("Name", userName);		
			
			HashMap <String, String> Role = new HashMap <String, String>();
			Role.put("User", "yes");
			Role.put("Baton Viewer", "yes");
			if(roles.contains("admin_rights")) {
				Role.put("Test Plans Manager", "yes");
				Role.put("System Administrator", "yes");
			}else if (roles.contains("TestPlan_rights")){
				Role.put("Test Plans Manager", "yes");				
			}
			
			HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
			data.put("Name", Name);
			data.put("E-mail", Email);
			data.put("Login ID", LoginID);
			data.put("Roles", Role);				
			Accounts.accessAccounts().editUserAccount(data, "Save");	
		}
		
		
		/***
		 * This function is used for click on Left Bar under Resource Ownership
		 * @param  leftBarIcon : VSF , SF | action : VirtualFolderBtn, SmartFolderBtn
		 * Author:Garima
		 */
		public int ClickonLeftBar(String leftBarIcon , String action) {
			Browser.getBrowserInstance().delay(4);
			
			WebElement navToggleButton = (AccountsOR.getElement("LEFT_BAR"));
	        navToggleButton.click();
	        WebElement spanElement = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@data-dojo-attach-point='"+leftBarIcon+"']//div[@data-dojo-attach-point='"+action+"']//span"));
	        int ret = WebUtility.accessWebUtility().clickElement( spanElement);
	        return ret;
		}
		
		
		
		
		
		public void deleteApiTokenIfExists() {
			try {
			        WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
				WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");
				WebElement  deleteTokenIcon = SuiteUtility.accessSuiteUtility().getDivElement("deleteApiToken");
		        if (deleteTokenIcon != null && deleteTokenIcon.isDisplayed()) {
		            TLM.accessTLM().addReport("API Token delete button found. Clicking to delete...", 1, "EQ", 1, 1);
		            deleteTokenIcon.click();
		            Browser.getBrowserInstance().delay(1);

//		            WebElement okBtn = getInputByDojoAttachPoint("okButton");
		            WebElement okBtn = SuiteUtility.accessSuiteUtility().getInputTag("okButton");
		            if (okBtn != null && okBtn.isDisplayed()) {
		                okBtn.click();
		                Browser.getBrowserInstance().delay(2);
			            WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save");
		                TLM.accessTLM().addReport("Existing API Token deleted successfully.", 1, "EQ", 1, 1);
		              
		            } else {
		                TLM.accessTLM().addReport("OK button not found after delete click.", 1, "EQ", 0, 1);
		            }
		        } else {
		        	WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Save");
		            TLM.accessTLM().addReport("Delete API Token button not found or not visible.", 1, "EQ", 1, 1);
		        }
		    } catch (org.openqa.selenium.NoSuchElementException e) {
		    	TLM.accessTLM().addReport("Delete button not present — nothing to delete. [Info: " + e.getMessage() + "]", 1, "EQ", 1, 1);
		    } 	
}
	public int genAPITokenWithExpiry(String expiryValue) {
		try {
		 WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
	        Browser.getBrowserInstance().delay(5); 
			WebElement generateBtn = SuiteUtility.accessSuiteUtility().getAnchorTag("apiToken");
		        generateBtn.click();
		        TLM.accessTLM().addReport("Clicked on 'Generate API Token' button", 1);
			WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopup();
			if(popup1 == null) {
				 TLM.accessTLM().addReport("Popup not found after clicking 'Generate API Token' button", 1, "EQ", 0, 1);
	        } else {
	            TLM.accessTLM().addReport("Popup appeared successfully after clicking 'Generate API Token' button", 1, "EQ", 1, 1);
	        }
			SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Create API Token with an expiry date");
			 WebElement expiryInput = getExpiryInput();
			 expiryInput.clear();
		     expiryInput.sendKeys(expiryValue); 
		     TLM.accessTLM().addReport("Entered expiry value '" + expiryValue + "'", 1);
		     Browser.getBrowserInstance().delay(10);
		    SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Generate");	
		    String str = SuiteUtility.accessSuiteUtility().getToasterMessage();
			if(str.contains("API Token generated successfully")) {
				TLM.accessTLM().addReport("Toaster Message Showing )", 1, "EQ", 1, 1);
				 return 1;
			}
			else {
				TLM.accessTLM().addReport("Toaster Message Showing )", 1, "EQ", 1, 0);
				return 0;
			}
	  } catch (Exception e) {
	        TLM.accessTLM().addReport("Error generating API Token: " + e.getMessage(), 1, "EQ", 0, 1);
	        return 0;
	    }
}
	
		public void copyApiToken() {
		    try {
		    	WebElement copyBtn = SuiteUtility.accessSuiteUtility().getDivElement("copyApiToken");
		        copyBtn.click();
		        TLM.accessTLM().addReport("Clicked on 'Copy API Token' button.", 1, "EQ", 1, 1);
		        Browser.getBrowserInstance().delay(2);
		    } catch (Exception e) {
		        TLM.accessTLM().addReport("Failed to click 'Copy API Token' button: " + e.getMessage(), 1, "EQ", 0, 1);
		    }
		}
		
		
		
//		public WebElement getInputByDojoAttachPoint(String attachPoint) {
//		    String xPath = "//input[@data-dojo-attach-point='" + attachPoint + "']";
//		    System.out.println("Generated XPath: " + xPath);
//
//		    return Browser.getBrowserInstance()
//		                  .getDriverInstance()
//		                  .findElement(By.xpath(xPath));
//		}
		
		
		public WebElement getExpiryInput() {
		    try {
		        String xPath = "//input[@name='tokenValidity' and @type='number']";
		        WebElement e = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xPath));
		        return e;
		    } catch (Exception ex) {
		        System.out.println("Expiry input not found: " + ex.getMessage());
		        return null;
		    }
		}		
}
		
		
		

