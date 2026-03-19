package com.interra.baton.library.appSpecificLib;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.UUID;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.json.JSONArray;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.controller.master;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.RestCall;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.PureRest;
import com.interra.baton.library.sustainableLib.Table;

import io.restassured.response.Response;

public class ContentLoc {
	// Local Variables Declaration
	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private static ContentLoc objContentLoc = null;
	private XmlRpcClient AdminBaton;

	// Class constructor declared here
	private ContentLoc() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
	}

	public static ContentLoc accessContentLoc() {
		if (objContentLoc == null) {
			synchronized (ContentLoc.class) {
				if (objContentLoc == null) {
					objContentLoc = new ContentLoc();
				}
			}
		}
		return objContentLoc;
	}

	// go to Content Location Page
	public void gotoContentLocationPage() {
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(10);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Content Locations"))) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
	}

	// Click on register button of content Locations Tab
	public void select_Content_Location(String Location) {
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Register");
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		for (WebElement web : List1) {
			if (web.getText().equalsIgnoreCase(Location)) {
				WebUtility.accessWebUtility().clickElement(web);
				break;
			}
		}
	}

	// Check for content location is exists or not
	public boolean isContentLocationExists(String ContentLocName, int tab) {
		/*
		 * #
		 * ---------------------------------------------------------------------
		 * # This function is used for checking weather content location is
		 * exists or not #
		 * ---------------------------------------------------------------------
		 * #
		 */
		if(master.UI_REST == "UI") { 
		this.gotoContentLocationPage();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
			if(ContentLocName.startsWith("\\\\")){
				ContentLocName=ContentLocName.replace("/", "\\");
				System.out.println("The content location name is  "+ContentLocName);
			}else if (ContentLocName.contains(":")){
				ContentLocName = ContentLocName;
			}
			else{
				ContentLocName="ftp://btngui@" + ContentLocName;
				System.out.println("The contain location in ftp is   "+ContentLocName);
			}
		}
		
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
			System.out.println("The Value of the element get text is  "+elem.getText());
			if(elem.getText().contains(ContentLocName) || elem.getText().equalsIgnoreCase("ftp://btngui@" + ContentLocName) ){
				return true;
				}
			}
		
		}
		else if(master.UI_REST == "REST") {
			String id = RestApiCaller.accessRestApiCaller().getContentLocationIdOfGivenPath(ContentLocName, null);
			System.out.println("ID == " +id);
			if(id != null) {
				return true;
				
			}
			
		}
		return false;
	}

	// Register Content Locations
	public void registerContentLoaction(String clType, TreeMap<String, String> contentLoc, int tab) {
		/*
		 * #
		 * ---------------------------------------------------------------------
		 * # # This function will register a content location with user given
		 * data # CLType =
		 * "Register Local Folder/Shared Folder/FTP Server/AMP Server" #
		 * TreeMap<String,String> map = new TreeMap<String, String>(); map.put(
		 * "Location *","\\\\192.168.4.150\\Data1"); map.put("Login *","nasrd");
		 * map.put("Password *","CMmzG^t6HUhw");
		 * 
		 * ContentLoc.accessContentLoc().registerContentLoaction(
		 * "Shared Location" , map,1);
		 * 
		 * Usage: ContentLoc.accessContentLoc().registerContentLoaction(
		 * "Shared Location" , map,1); #
		 * ---------------------------------------------------------------------
		 * #
		 */
		if(master.UI_REST== "UI") {
			String ContentLocName = null;
			this.gotoContentLocationPage();
			if (contentLoc.containsKey("Location *")) {
				ContentLocName = contentLoc.get("Location *");
			} else if (contentLoc.containsKey("Address *")) {
				ContentLocName = contentLoc.get("Address *");
			} else if (contentLoc.containsKey("Access Key Id *")) {
				ContentLocName = contentLoc.get("Access Key Id *");
			} else if (contentLoc.containsKey("Interplay Server *")) {
				ContentLocName = contentLoc.get("Interplay Server *");
			} else if (contentLoc.containsKey("Project Id *")) {
				ContentLocName = contentLoc.get("Project Id *");
			} else if (contentLoc.containsKey("Account Name *")) {
				ContentLocName = contentLoc.get("Account Name *");
			} else {
				this.objBrowser.objTLM.addReport("MESS : Content Location could not be found from user given param table.",
						tab);
			}
	
			if (!this.isContentLocationExists(ContentLocName, tab)) {
				this.select_Content_Location(clType);
				WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				if (contentLoc.containsKey("Private key *")) {
					WebElement elm = Browser.getBrowserInstance().getDriverInstance()
							.findElement(By.xpath("//input[@name = 'pkey' and @type = 'file']"));
					elm.sendKeys(contentLoc.get("Private key *"));
					contentLoc.remove("Private key *");
					// WebElement webelementpop7 =
					// SuiteUtility.accessSuiteUtility().getBatonPopupNew();
					// for (WebElement elm :
					// ElementParser.accessParser().getListOfElements("input",
					// webelementpop7)) {
					// if (null != elm.getAttribute("type") &&
					// elm.getAttribute("type").equals("file")
					// && elm.getAttribute("name").equals("pkey")) {
					// elm.sendKeys(contentLoc.get("Private key *"));
					// Browser.getBrowserInstance().delay(1);
					// contentLoc.remove("Private key *");
					// break;
					// }
					// }
				}
				if (contentLoc.containsKey("Certificate")) {
					// WebElement webelementpop7 =
					// SuiteUtility.accessSuiteUtility().getBatonPopup();
					// for (WebElement elm :
					// ElementParser.accessParser().getListOfElements("input",
					// webelementpop7)) {
					// if (null != elm.getAttribute("type") &&
					// elm.getAttribute("type").equals("file")
					// && elm.getAttribute("name").equals("pkey")) {
					WebElement elm = Browser.getBrowserInstance().getDriverInstance()
							.findElement(By.xpath("//input[@name = 'certificate' and @type = 'file']"));
					elm.sendKeys(contentLoc.get("Certificate"));
					Browser.getBrowserInstance().delay(1);
					contentLoc.remove("Certificate");
					// }
					// }
				}
				for (String key : contentLoc.keySet()) {
					if ((key.equals("Server Type *") || key.equals("Transfer Type *") || key.equals("Drive Letter *")
							|| key.equals("Account Type *"))) {
						this.dropdownInRegisterContentLocation(key, contentLoc.get(key));
					} 
					else {
						WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, key, "Edit", contentLoc.get(key), "Forward");
					}
				}
				Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(
						"//div[@role = 'dialog']/descendant-or-self::*[@value='Register' or @data-dojo-attach-point='Register' or text()='Register']")).click();
	
				SuiteUtility.accessSuiteUtility().waitForPageLoading();
				
				// WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"Register");
			}
		}
		else if(master.UI_REST == "REST") {
			
			if(clType == "UNC/CIFS/Samba") {
				clType="UNC";
			}			
			if(contentLoc.get("Name *") == null) {
				String testcaseID = "TC001"; // or you can dynamically fetch it
			    String randomKey = UUID.randomUUID().toString().substring(0, 8); // random 8-character key
			    contentLoc.put("Name *", testcaseID + "_" + randomKey);
			}
			RestApiCaller.accessRestApiCaller().registerContentLocation(clType, contentLoc, null);
			Navigator.navigateTo("Content Locations");
		}
	}
	/* Register local location through api */
	public void registerlocalContentLoactionAPI() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		 String path = System.getProperty("user.dir");
 		String[] str = path.split("\\\\");
         String joinedString = String.join("\\", str[0],str[1]);
         if (ContentLoc.accessContentLoc().isContentLocationExists(joinedString, 1)) {
 			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
 		} else {
 		JSONObject obj = new JSONObject();
 		obj.put("locName", "LocalTestStreams");
 		obj.put("location", joinedString);
 		Vector SharedStream = new Vector();
 		SharedStream.addElement("local");
 		SharedStream.addElement(obj.toJSONString());
		try{
				AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream);
			
		}catch(Exception e){
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
 		}
	}

	
	public void dropdownInRegisterContentLocation(String label, String value) {
		WebElement webelementpop = null;

		webelementpop = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();

		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", webelementpop)) {
			System.out.println(elm.getText());
			if (elm.getText().contains(label)) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("td", elm)) {
					if (elem.getAttribute("class").contains("dijitButtonContents")) {
						elem.click();
						break outer;
					}
				}
			}
		}
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if (elm.getText().contains(value)) {
				elm.click();
				break;
			}
		}
	}
	
	public void dropdownInRegisterContentLocation(String label, String value , int tab) {
		WebElement webelementpop = null;

		webelementpop = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", webelementpop)) {
			System.out.println(elm.getText());
			if (elm.getText().contains(label)) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("td", elm)) {
					if (elem.getAttribute("class").contains("dijitButtonContents")) {
						elem.click();
						break outer;
					}
				}
			}
		}
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if (elm.getText().contains(value)) {
				elm.click();
				break;
			}
		}
	}

	// Disable the content Location
	public void disableConLocation(String[] contentLocArr, int tab) {

		/*
		 * This API disable content location by clicking on Disable button in
		 * content location page
		 * 
		 * Parameters: contentLocArr : array of content location list which you
		 * selects for applying the action |
		 * <[r"c:\gui_teststreams",r"\\192.168.4.53\guiautomation\src\apps"]>
		 * Returns: None Usage: ContentLoc.disableConLocation(contentLocArr,1)
		 */
		this.objBrowser.objTLM.addReport("ALB [ContentLoc::disableConLocation] : Disable content location in content location page.",tab);
		Navigator.navigateTo("Content Locations");

		if(master.UI_REST=="UI") {
			for (String contentLocationName : contentLocArr) {
				 WebElement elm = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[text()='"+contentLocationName+"']//preceding::input[1]"));
				 elm.click();
			}
			WebElement drop = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@class ='arrowicon']"));
			if (WebUtility.accessWebUtility().clickElement(drop) == 1) {
				this.objBrowser.objTLM.addReport("ALB [ContentLoc::disable ConLocation] : Click on Drop Down.", tab);
			}
			
			Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//ul[@class ='locationmenu buttonmenu'  and @data-dojo-attach-point = 'disableBtnDom']//a")).click();
		}
		else if(master.UI_REST == "REST" ) {
			String actionType = "disable";
			ArrayList<String> contentLocList = new ArrayList<>(Arrays.asList(contentLocArr));
			RestApiCaller.accessRestApiCaller().actionOnContentLocation(actionType, contentLocList, null);
			Navigator.navigateTo("Content Locations");
		}
	}

	// Delete content Location
	public void deleteConLocation(String[] contentLocArr, int tab) {
		
		/*
		 * This API delete content location by clicking on delete button in
		 * content location page
		 * 
		 * Parameters: contentLocArr : array of content location list which you
		 * selects for applying the action |
		 * <[r"c:\gui_teststreams",r"\\192.168.4.53\guiautomation\src\apps"]>
		 * Returns: None Usage: ContentLoc.deleteConLocation(contentLocArr,1)
		 */
		if(master.UI_REST=="UI") {
			this.objBrowser.objTLM.addReport(
					"ALB [ContentLoc::DeleteConLocation] : Delete content location in content location page ..", tab);
			ArrayList<String> listsmart = new ArrayList<String>();
			for (String s : contentLocArr) {
	
				if (s.startsWith("ftp://btngui@") || s.startsWith("azure://") || s.startsWith("http://")) {
					listsmart.add(s);
				} else {
					if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
						s = s.replaceAll("/", "\\\\");
						listsmart.add(s);
					} else {
						listsmart.add(s);
						System.out.println("Code is running in Mac");
					}
	
				}
			}
			this.gotoContentLocationPage();
			for (String contentLocationName : listsmart) {
				WebElement elm = Browser.getBrowserInstance().getDriverInstance()
						.findElement(By.xpath("//a[text()='" + contentLocationName + "']//preceding::input[1]"));
				elm.click();
			}
	
	//		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class = 'deleteBtnEnabled']")).click();
			WebUtility.accessWebUtility().selectFormButton(null, "Delete");
			Browser.getBrowserInstance().delay(7);
			Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@role = 'dialog']/descendant-or-self::*[@value='OK' or @data-dojo-attach-point='okButton']")).click();
		}
		else if(master.UI_REST == "REST") {
			
		//	ArrayList<String> locPath = new ArrayList<String>();
			
			
			ArrayList<String> locPath = new ArrayList<>(Arrays.asList(contentLocArr));
			
			String str = RestApiCaller.accessRestApiCaller().deleteMultipleContentLocation(locPath, null);
			System.out.println(str);
		}
	}

	/*
	 * This Method is used to Edit the the Register Content Location
	 * Parameters.........
	 */
	public void editContentLocationDetails(	TreeMap<String, TreeMap<String, String>> map) {
		/*
		 * This API is used to Edit the name,Password etc Parameters of the
		 * Register Content Location
		 * 
		 * Parameters: map: It contains a key i.e the Location which user want
		 * to Edit Inner Map : It contains parameter name as key and the value
		 * to be assigned for the corresponding parameter name Treemap<String
		 * ,TreeMap<String,String>> outermap=new TreeMap<String
		 * ,TreeMap<String,String>>(); TreeMap<String,String> innermap=new
		 * TreeMap<String,String>(); outermap(contentLocation,innermap);
		 * 
		 * 
		 * 
		 * 
		 * Returns: None Usage: ContentLoc.editContentLocationDetails(outermap);
		 */

		this.objBrowser.objTLM
				.addReport(
						"ALB [ContentLoc::editContentLocationDetails] : Edit Content location in Content Location page ..",
						1);
		this.gotoContentLocationPage();
		if(master.UI_REST == "UI") {
			for (String location : map.keySet()) {
				Browser.getBrowserInstance().delay(5);
				int a = this.clickLocationName(location);
				TLM.accessTLM()
						.addReport(
								" [ ContentLocation | EditContentlocationdetail  ] : Clicking done on the location hyperLink "
										+ location + " .. ", 1, "EQ", a, 1);
				Browser.getBrowserInstance().delay(5);
				SuiteUtility.accessSuiteUtility().waitForPageLoading();
				this.editValuesContentlocation(map.get(location));
			}
		}
		else if(master.UI_REST == "REST" ) {
			//String locationPath, String locationType, TreeMap<String, String> contentLoc, String token){
			
			String locID = null;
			String locationPath = null;
			System.out.println(map);
			for (String location : map.keySet()) {
				locationPath = location;
				locID = RestApiCaller.accessRestApiCaller().getContentLocationIdOfGivenPath(location, null);
			}
			
			
			HashMap<String, String> ResponseList = RestApiCaller.accessRestApiCaller().getListOfContentLocation(null);
			
			String CLDetail = RestApiCaller.accessRestApiCaller().getContentLocationDetailofGivenId( locID , null );
			
			
		//	String loc_type = getLocationTypeById(CLDetail , locID);
			String loc_type = Parser.getKeyValueFromJson(CLDetail, "location_type");
			System.out.println(loc_type);
			
			
			 
			RestApiCaller.accessRestApiCaller().updateContentLocationOfGivenLocation(locationPath,  loc_type, map.get(locationPath), null);
		}
		
		
	}

	
	 public static String getLocationTypeById(String jsonResponse, String searchId) {
	        // Parse the JSON response into a JsonObject
	        JsonObject jsonObject = JsonParser.parseString(jsonResponse).getAsJsonObject();	        
	        // Check if the id matches and return the location_type
	        String id = jsonObject.get("id").getAsString();
	        if (id.equals(searchId)) {
	            return jsonObject.get("location_type").getAsString();  // Return location_type
	        }
	        
	        // If no match found, return a message or handle accordingly
	        return "ID not found";
	    }
	// This method is used for Edit the values in The Registered Content
	// location

	public void editValuesContentlocation(TreeMap<String, String> map) {
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		// Click on Edit button
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(2);
		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		String labelName = null;
		for (String s : map.keySet()) {
			if(s.equals("Server Type *")) {
				labelName = s;
				this.dropdownInRegisterContentLocation(labelName, map.get(labelName) , 1);
			} else if(s.equals("Description")) {
				labelName = s;
				WebUtility.accessWebUtility().editFormElementForLabel(wb,labelName, "Textarea", map.get(labelName), "Forward");
			} else if(s.equals("Drive Letter *")) {
				labelName = s;
				this.dropdownInRegisterContentLocation(labelName, map.get(labelName) , 1 );
			} else {
				labelName = s;
				WebUtility.accessWebUtility().editFormElementForLabel(wb,labelName, "Edit", map.get(labelName), "Forward");
			}
		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		//Browser.getBrowserInstance().delay(5);
		
		if(this.objBrowser.isAPIStepMarkPresent(1)) {
            return;
        } 
		
		// Clicking on Content Location page
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM")
						.getElementObj())) {
			if (elem.getText().trim().equals("Content Locations")) {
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

	// This method is used to click on the hyperlink on the content Location
	public int clickLocationName_old(String LoactionClick) {
		ElementParser elementparser = ElementParser.accessParser()
				.processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> tableElement = wb.findElements(By.tagName("table"));
		Table objTable1 = new Table(tableElement.get(0));
		int column = objTable1.getColIdxOfHeader("Path");
		int coumn_click = objTable1.getColIdxOfHeader("Name");

		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("table", wb);
		for (WebElement tableElem : ElementParser.accessParser()
				.getListOfElements("table", wb)) {

			Table objTable = new Table(tableElem);
			System.out.println(objTable.getCellInstance(0, column).getText());
			// Checking for content Location is shared or not
			if (LoactionClick.contains("\\\\") || LoactionClick.contains("\\")) {
				if (objTable.getCellInstance(0, column).getText().toLowerCase()
						.contains(LoactionClick.toLowerCase())) {
					list = new ArrayList<WebElement>();
					list = objTable.getElementObjListOfCell(0, column);
					for (WebElement element : list) {
						if (null != element.getAttribute("href")
								&& element.getAttribute("href").contains(
										"#Setup/ContentLocations")) {
							WebUtility.accessWebUtility().clickElement(element);
							return 1;
						}
					}
				}

			} else {

				if (objTable.getCellInstance(0, column).getText()
						.contains(LoactionClick)
						&& objTable.getCellInstance(0, column).getText()
								.contains("@")) {
					list = new ArrayList<WebElement>();
					list = objTable.getElementObjListOfCell(0, column);
					for (WebElement element : list) {
						System.out.println(element.getAttribute("href"));
						if (null != element.getAttribute("href")
								&& element.getAttribute("href").contains(
										"#Setup/ContentLocations")) {
							WebUtility.accessWebUtility().clickElement(element);
							return 1;
						}
					}
				}
			}
		}
		return 0;
	}
	
	
	/**
	 * ########################################################################################################
	 * #########################################################################################################
	 */
	// Disable the content Location
		public void EnableConLocation(String[] contentLocArr, int tab) {

			/*
			 * This API Enable content location by clicking on Enable button in
			 * content location page
			 * 
			 * Parameters: contentLocArr : array of content location list which you
			 * selects for applying the action |
			 * <[r"c:\gui_teststreams",r"\\192.168.4.53\guiautomation\src\apps"]>
			 * Returns: None Usage: ContentLoc.disableConLocation(contentLocArr,1)
			 */
			this.objBrowser.objTLM.addReport("ALB [ContentLoc::disableConLocation] : Enable content location in content location page.",tab);
			if(master.UI_REST == "UI") {
				this.gotoContentLocationPage();
				for (String contentLocationName : contentLocArr) {
					WebElement elm = Browser.getBrowserInstance().getDriverInstance()
							.findElement(By.xpath("//a[text()='" + contentLocationName + "']//preceding::input[1]"));
					elm.click();
				}
				Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@class = 'locationBtn' or @data-dojo-attach-point = 'enableBtnDom' ]")).click();
			}
			else if(master.UI_REST == "REST" ) {
				String actionType = "enable";
				ArrayList<String> contentLocList = new ArrayList<>(Arrays.asList(contentLocArr));
				RestApiCaller.accessRestApiCaller().actionOnContentLocation(actionType, contentLocList, null);
				Navigator.navigateTo("Content Locations");
			}
		}
		
		
		public int clickLocationName(String LoactionClick ){

			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			WebElement wb = elementparser.getElementObj();
			List<WebElement> list = wb.findElements(By.tagName("a"));
			
			for(WebElement elem : list){
				if(elem.getText().toLowerCase().contains(LoactionClick) || elem.getText().contains(LoactionClick) || elem.getText().contains(LoactionClick.toLowerCase())){
					elem.click();
					SuiteUtility.accessSuiteUtility().waitForPageLoading();
					return 1;
				}
			}
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			return 0;
		}
		
}
