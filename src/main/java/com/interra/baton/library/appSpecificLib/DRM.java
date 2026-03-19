package com.interra.baton.library.appSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class DRM {

	private Browser objBrowser;
	private WebDriver driver;
	private WebUtility objWebUtility;
	private static DRM accessDRM = null;

	// Class constructor declared here
	private DRM() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();
	}

	public static DRM accessDRM() {
		if (accessDRM == null) {
			synchronized (DRM.class) {
				if (accessDRM == null) {
					accessDRM = new DRM();
				}
			}
		}
		return accessDRM;
	}

	/** Select options in DRM Dropdown. **/
	public void selectoptionfromDRMDropDown(String menuitem){
		this.objBrowser.objTLM.addReport(" ALB [ DRM :: selectoptionfromDRMDropDown ] : Select Dropdown of DRM",1);
		Browser.getBrowserInstance().delay(5);
		outer:for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("DRM")) {
				WebUtility.accessWebUtility().SelectElement_MouseOver(elem);
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("MENU_FORM");
				WebElement wb = elementparser.getElementObj();
				List<WebElement> elemList = ElementParser.accessParser().getListOfElements("a", wb);
				for (WebElement element : elemList) {
					if (null != element.getAttribute("menuitem") && element.getAttribute("menuitem").equals(menuitem)) {
						TLM.accessTLM().addReport(" [ REPORT | BatonSystemSettings ] : Clicking done on the " 
					+ element.getAttribute("menuitem").trim() + " .. ",1,"EQ",
					WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						break outer;
						}
					}
				}
			}
		}
	
	/** Goto DRM Page. **/
	public void goto_DRM_Page() {
		this.objBrowser.objTLM.addReport(" ALB [ DRM :: goto_DRM_Page ] : Go to DRM page.",1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("SETUP", 1);
		Browser.getBrowserInstance().delay(2);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("DRM")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim(), 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
	}
	
	public void upload_CSV_File(String filepath,String EType){
		/*****************************************************************************************
		 * This API is used to upload CSV files.
		 * Arguments : filePath -> Location of file.
		 * Usage : DRM.accessDRM().upload_CSV_File(filepath,EType);
		 *****************************************************************************************/
		this.objBrowser.objTLM.addReport(" ALB [ DRM :: upload_CSV_File ] : Upload CSV files.",1);
		this.goto_DRM_Page();
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Upload CSV File");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Upload CSV File");
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem :List1){
//			if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").equals("drmFile")){
			if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file") && Elem.getAttribute("name").equals("locationFormTextBox")){
				Elem.sendKeys(filepath); // WebUtility SetText function not work properly here.
				Browser.getBrowserInstance().delay(1);
				break;
				}
			}
		
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("td", webelementpop)){
			if(null!=Elem.getAttribute("class")&& Elem.getAttribute("class").trim().equals("dijitReset dijitStretch dijitButtonContents") ){
				Elem.click();
				WebElement Type = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
				if( Type == null){
					Elem.click();
					}
				Browser.getBrowserInstance().delay(3); 
				break;
				}
			} 
		
		WebElement Type = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		for(WebElement e:ElementParser.accessParser().getListOfElements("td",Type)){
			if(e.getText().equals(EType)){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking on the Encryption Type : ",
						1,"EQ",	WebUtility.accessWebUtility().clickElement(e) == 1 ? 1: 0,1);
				break;
				}
			}
		
		for(WebElement elem :webelementpop.findElements(By.tagName("a"))){
			if(elem.getText().equals("Upload")){
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Upload Button : " , 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				Browser.getBrowserInstance().delay(1);
				break;
			}	
		}  
	}
	
	public HashMap<String,HashMap<String,String>> getDRMinfo(){
		/*****************************************************************************************
		 * This API is used to get data of DRM page.
		 * Arguments : no arguments need.
		 * Usage : DRM.accessDRM().getDRMinfo();
		 * Return : HashMap<String,HashMap<String,String>> type data
		 *****************************************************************************************/
		this.objBrowser.objTLM.addReport(" ALB [ DRM :: getDRMinfo ] : get data of DRM page.",1);
		HashMap<String,HashMap<String,String>> data = new HashMap<String,HashMap<String,String>>();
		this.goto_DRM_Page();
		Browser.getBrowserInstance().delay(2);
		int KeyId,Type,Serial;
		KeyId=Type=Serial=0;
		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			Table objTable = new Table(elem);
			KeyId = objTable.getColIdxOfHeader("KeyId");
			if(KeyId>0){
				KeyId = objTable.getColIdxOfHeader("KeyId");
				Type = objTable.getColIdxOfHeader("Type");
				Serial = objTable.getColIdxOfHeader("#");
				flag = 1;
				break;
			}
		}
		
		if(flag == 1){
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
				HashMap<String,String> innerdata = new HashMap<String,String>();
				try{
					Table objTable = new Table(elemObj);
					innerdata.put("KeyId", objTable.getCellInstance(0, KeyId).getText());
					innerdata.put("Type", objTable.getCellInstance(0, Type).getText());
					data.put(objTable.getCellInstance(0, Serial).getText(), innerdata);
				}catch(Exception e ){
					System.out.println(e.toString());
				}
			}
		}
		data.remove("#");
		return data;
	}

	
	
	public void deleteAllKeys() {
		/***********************************************************************
		 * <This API delete all keys.>
		 *  Parameter : No parameter
		 *  Calling : DRM.accessDRM().deleteAllKeys();
		 ***********************************************************************/
		this.objBrowser.objTLM.addReport("ALB [Alerts::deleteAllKeys] : This API delete all Checkers.", 1);
		this.goto_DRM_Page();
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "#", "CheckBox", "ON","Backward");
		WebElement wb1 = elementparser.getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | deleteAllKeys ] : Click on Delete Button successfully... ", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Delete") == 1 ? 1 : 0, 1);
		WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(1)){
			TLM.accessTLM().addReport(" [ REPORT | deleteAllKeys ] : Click on Cancel Button successfully... ", 1, "EQ",
					WebUtility.accessWebUtility().selectPopupFormButton(popup, "cancelButton") == 1 ? 1 : 0, 1);
			return;
		}
		TLM.accessTLM().addReport(" [ REPORT | deleteAllKeys ] : Click on OK Button successfully... ", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton") == 1 ? 1 : 0, 1);
	}
	
	
	public void deleteKeys(List<String> KeysList, String option) {
		/***********************************************************************
		 * <This API delete selected keys.>
		 *  Parameter : List<String> KeysList, String option
		 *  Calling : DRM.accessDRM().deleteKeys();
		 ***********************************************************************/
		this.objBrowser.objTLM.addReport("ALB [Alerts::deleteAllKeys] : This API delete selected Checkers.", 1);
		this.goto_DRM_Page();
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (String key : KeysList) {
			WebUtility.accessWebUtility().editFormElementForLabel(wb, key, "CheckBox", "ON","Backward");
		}
		Browser.getBrowserInstance().delay(2);
		WebElement wb1 = elementparser.getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | deleteAllKeys ] : Click on Delete Button successfully... ", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Delete") == 1 ? 1 : 0, 1);
		WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		if(option.equalsIgnoreCase("Ok") ){
			TLM.accessTLM().addReport(" [ REPORT | deleteAllKeys ] : Click on OK Button successfully... ", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(popup, "okButton") == 1 ? 1 : 0, 1);
		}else{
		TLM.accessTLM().addReport(" [ REPORT | deleteAllKeys ] : Click on Cancel Button successfully... ", 1, "EQ",
				WebUtility.accessWebUtility().selectPopupFormButton(popup, "cancelButton") == 1 ? 1 : 0, 1);
		}
		
	}
	
	
	/***************************************************************************
	 * Register WideVine Server.
	 * Arguments : 
	 *  HashMap<String , String > Data = new HashMap < String,String>();
	 *	Data.put("License Server URL", "https://license.uat.widevine.com");
	 *	Data.put("Provider Name", "widevine_test");
	 *	Data.put("Signing Key", "1ae8ccd0e7985cc0b6203a55855a1034afc252980e970ca90e5202689f947ab9");
	 *	Data.put("Signing IV", "d58ce954203b7c9a9a9d467f59839249");
	 *	
	 * Calling : 
	 * 	DRM.accessDRM().registerWidevine(Data);
	 ***************************************************************************/
	public void registerWidevine( HashMap<String ,String> Data){
		TLM.accessTLM().addReport("ALB [ DRM :: registerWidevine ] : This API register widevine server.", 1);
		/** Goto DRM Page. **/
		DRM.accessDRM().goto_DRM_Page();
		/** Click on WideVine Tab. **/
		Browser.getBrowserInstance().delay(2);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())){
			try{
				if(elem.getAttribute("title").contains("Widevine")){
					TLM.accessTLM().addReport(" [ REPORT | registerWidevine ] : Clicking done on the Widevine",1,
							"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				}
			}catch(Exception e){}
		}
		/** Click on Edit Button. **/
		Browser.getBrowserInstance().delay(2);
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport("[ REPORT | registerWidevine ] : Clicked on Edit Button.", 1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"),1);
		Browser.getBrowserInstance().delay(2);
		/** Enter License Server URL * Text**/
		String Input = ""; 
		for(String key : Data.keySet()){
			if(key.equals("License Server URL")){
				Input = "License Server URL *";
			}else if(key.equals("Provider Name")){
				Input = "Provider Name *";
			}else if(key.equals("Signing Key")){
				Input = "Signing Key *";
			}else if(key.equals("Signing IV")){
				Input = "Signing IV *";
			}
			String xpath = "//td[text() = \""+ Input + "\"]//..//input[@class = \"dijitReset dijitInputInner\"]";
			WebElement element = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			TLM.accessTLM().addReport("[ REPORT | registerWidevine ] : Click on [" +Input+ "] Value.", 1,"EQ",
					WebUtility.accessWebUtility().setElementText(element, Data.get(key)),1);
		}
		/** Click on Save Button. **/
		Browser.getBrowserInstance().delay(2);
		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport("[ REPORT | registerWidevine ] : Clicked on save Button.", 1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"),1);
	}
	
	
	/***************************************************************************
	 * Register PlayReady Server.
	 * Arguments : 
	 *  String Seed = new String("");
	 *  
	 * Calling : 
	 * 	DRM.accessDRM().registerPlayReady(Seed);
	 ***************************************************************************/
	public void registerPlayReady(String Seed){
		TLM.accessTLM().addReport("ALB [ DRM :: registerPlayReady ] : This API register PlayReady server.", 1);
		/** Goto DRM Page. **/
		DRM.accessDRM().goto_DRM_Page();
		/** Click on WideVine Tab. **/
		Browser.getBrowserInstance().delay(2);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())){
			try{
				if(elem.getAttribute("title").contains("PlayReady")){
					TLM.accessTLM().addReport(" [ REPORT | registerPlayReady ] : Clicking done on the Widevine",1,
							"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
					}
				}catch(Exception e){}
			}
		/** Click on Edit Button. **/
		Browser.getBrowserInstance().delay(2);
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport("[ REPORT | registerPlayReady ] : Clicked on Edit Button.", 1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"),1);
		/** Enter Key Seed value. **/
		String xpath = "//td[text() = \"Key Seed *\"]//..//input[@class = \"dijitReset dijitInputInner\"]";
		WebElement element = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		TLM.accessTLM().addReport("[ REPORT | registerPlayReady ] : Enter [Key Seed] Value.", 1,"EQ",
				WebUtility.accessWebUtility().setElementText(element, Seed),1);
		/** Click on Save Button. **/
		Browser.getBrowserInstance().delay(2);
		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport("[ REPORT | registerPlayReady ] : Clicked on save Button.", 1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"),1);
	}
	
	public void EnableDisableDRMSlidder() {
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").contains("sliderbutton")) {
				TLM.accessTLM().addReport(
						"[REPORT | executeTestcase] : Clicked on the slider element to disable the setting.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
	}	
	
	
}
