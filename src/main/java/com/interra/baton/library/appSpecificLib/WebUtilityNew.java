package com.interra.baton.library.appSpecificLib;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.interra.baton.library.sustainableLib.Table;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class WebUtilityNew {
	private Browser objBrowser;
	private static volatile WebUtilityNew objWebUtilityNew = null;
	private WebDriverWait wait = new WebDriverWait((WebDriver) objBrowser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(40));
	private WebDriverWait miniwait = new WebDriverWait((WebDriver) objBrowser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(2));
	private JavascriptExecutor jexec= (JavascriptExecutor)Browser.getBrowserInstance().getDriverInstance(); 
	
	private WebUtilityNew() {
	}

	public static WebUtilityNew accessWebUtilityNew() {
		if (null == objWebUtilityNew) {
			synchronized (WebUtilityNew.class) {
				if (null == objWebUtilityNew) {
					objWebUtilityNew = new WebUtilityNew();
				}
			}
		}
		return objWebUtilityNew;
	}

	// Navigation using URLs
	public void navigateToPage(String page, int tab) {

		TLM.accessTLM()
				.addReport(
						" __ Application Specific Library : SuiteUtility | navigateToPage __",
						tab + 1);

		String url = Browser.getBrowserInstance().getBrowserURL() + "/" + page;
		TLM.accessTLM().addReport(
				" [ RUNTIME INFO | Application Specific Library ] :  Navigating to ["
						+ page + "] through " + url + " ..... ", tab + 1);
		Browser.getBrowserInstance().getDriverInstance().navigate().to(url);
		TLM.accessTLM().addReport(
				" [ RUNTIME INFO | Application Specific Library ] :  Successfully moved to ["
						+ page + "] through URL navigation ..... ", tab + 1);

	}

	public final void refreshBrowser() {
		TLM.accessTLM().addReport(" Baton will be refreshed within a few moments ..... Refreshing " + Browser.getBrowserInstance().getBrowserName() + " ..... ",1);
		if(Browser.getBrowserInstance().getBrowserName().equalsIgnoreCase("Firefox"))
		{
			Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
//			Actions objAction = new Actions(Browser.getBrowserInstance().getDriverInstance());
//			objAction.keyDown(Keys.CONTROL).sendKeys(Keys.F5).perform();
		}
		else if(Browser.getBrowserInstance().getBrowserName().equalsIgnoreCase("chrome"))
		{
			Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
		}
		
		
		
	/*	this.objBrowser.objTLM.addReport(" Orion will be refreshed within a few moments ..... Refreshing " + this.objBrowser.getBrowserName() + " ..... ",1);
		if (this.objBrowser.getBrowserName().equals("firefox")) {
			Actions objAction = new Actions(Browser.getBrowserInstance().getDriverInstance());
			objAction.keyDown(Keys.CONTROL).sendKeys(Keys.F5).perform();
		}
		else if (this.objBrowser.getBrowserName().equals("chrome")) {
			this.objBrowser.getDriverInstance().navigate().refresh();
		}
		//this.objBrowser.getDriverInstance().manage().deleteAllCookies();
		this.objBrowser.delay(2);*/
	}

	public void navigateToDashboardByURL() {
		this.navigateToPage("#DashBoard", 1);
	}

	public void navigateToTasksByURL() {
		this.navigateToPage("#Tasks", 1);
	}

	public void navigateToPlannerByURL() {
		this.navigateToPage("#Planner", 1);
	}

	public void navigateToFoldersByURL() {
		this.navigateToPage("#Folders", 1);
	}

	// public void navigateToSetUPByURL() {
	// this.navigateToPage("Baton/@@home.html#Setup", 1);
	// Browser.getBrowserInstance().delay(30);
	// }

	// public void gotoContentLocation(){
	// for (WebElement elem :
	// ElementParser.accessParser().getListOfElements("a",
	// ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj()))
	// {
	// if(elem.getText().trim().equals("Content Locations")) {
	// TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "
	// +elem.getText().trim() + " .. ",
	// 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elem) == 1 ? 1 : 0,
	// 1);
	// break;
	// }
	//
	// }
	// }

	public final void SelectElement_MouseOver(WebElement elem) {
		try{
		wait.until(ExpectedConditions.invisibilityOf(CommonUtility.getElement("PAGE_LOADING")));
		wait.until(ExpectedConditions.elementToBeClickable(elem));	
		
        Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
        actions.moveToElement(elem).build().perform();
        // actions.clickAndHold(elem).build().perform();
		} catch (Exception e) {
			System.out.println(e.getMessage());
			TLM.accessTLM().addReport(
				" [ REPORT | Application Specific Library ] :  Exception in Mouse Over action" + e.getMessage(),
				1, "EQ", 0, 1);
		}
    } 
	
	/**
	 * For Smart Folder 
	 */
	public final void SelectElement_MouseOverSmartFolder(WebElement elem) {
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
//		actions.moveToElement(elem).click().build().perform();
		actions.moveToElement(elem).build().perform();
		Browser.getBrowserInstance().delay(7);

	}
	// public void RegisterContent_Location(String Location){
	// // navigateToSetUPByURL();
	// // gotoContentLocation();
	// ElementParser
	// elementparser=ElementParser.accessParser().processElementAsForm("TEST_FORM");
	// WebElement wb=elementparser.getElementObj();
	// this.objWebUtilityNew.selectFormButton(wb, "Register");
	// Browser.getBrowserInstance().delay(5);
	// WebElement webelementpop=getBatonPopup();
	// // ElementParser.accessParser().processElementAsForm(webelementpop);
	// List<WebElement>
	// List1=ElementParser.accessParser().getListOfElements("ALL",webelementpop
	// );
	// for(WebElement web:List1){
	// // System.out.println("The Value of inside pop up is "+web.getText());
	// if (web.getText().equalsIgnoreCase(Location)){
	// clickElement(web);
	// break;
	// }
	// }
	//
	//
	// }
	
	/**
	 * This method is used for Double click on pop up because of Ui stability we are using it 
	 */
	public final int SelectPopupFormButton(WebElement popupElem,String buttonName) {
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("ALL", popupElem);
		for (WebElement wb : List1) {
			if ((null != wb.getAttribute("data-dojo-attach-point") && wb.getAttribute("data-dojo-attach-point").equals(buttonName))||wb.getText().equalsIgnoreCase(buttonName)) {
				System.out.println("The element present or not  "+ wb.isDisplayed());
				Browser.getBrowserInstance().delay(5);
				clickElement(wb);
				return clickElement(wb);
			}
		}
		return this.selectFormButton(popupElem, buttonName);
	}
	

	public final int selectPopupFormButton(WebElement popupElem,String buttonName) {
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("ALL", popupElem);
		try{
		for (WebElement wb : List1) {
			try{
				
				if ((null != wb.getAttribute("data-dojo-attach-point") && wb.getAttribute("data-dojo-attach-point").equals(buttonName))
						||wb.getText().equalsIgnoreCase(buttonName) || 
						(null != wb.getAttribute("value") && wb.getAttribute("value").equals(buttonName)) ) {
					System.out.println("The element present or not  "+ wb.isDisplayed());
					Browser.getBrowserInstance().delay(2);
					return clickElement(wb);
					}
				}catch(Exception e){
					}
			}
		}catch(Exception e){
			System.out.println(e.getMessage());
		}
		return this.selectFormButton(popupElem, buttonName);
	}
	
	public final int selectPopupFormButton(WebElement popupElem, String tagname, String buttonName) {
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements(tagname, popupElem);
		try{
		for (WebElement wb : List1) {
			try{
				
				if ((null != wb.getAttribute("data-dojo-attach-point") && wb.getAttribute("data-dojo-attach-point").equals(buttonName))||wb.getText().equalsIgnoreCase(buttonName)) {
					System.out.println("The element present or not  "+ wb.isDisplayed());
					Browser.getBrowserInstance().delay(5);
					return clickElement(wb);
					}
				}catch(Exception e){
					}
			}
		}catch(Exception e){
			System.out.println(e.getMessage());
		}
		return this.selectFormButton(popupElem, buttonName);
	}

	// public void registerSharedContentLoaction(TreeMap<String,String>
	// contentLoc){
	// navigateToSetUPByURL();
	// gotoContentLocation();
	// RegisterContent_Location(contentLoc.get("location_tobeDone"));
	// WebElement webelementpop=getBatonPopup();
	// List<WebElement>
	// List1=ElementParser.accessParser().getListOfElements("ALL",webelementpop
	// );
	// for(WebElement web:List1){
	// System.out.println("The Value of inside pop up is "+web.getText()+"Attribute and tag name"+web.getTagName());
	// // if (web.getText().equalsIgnoreCase(Location)){
	// // clickElement(web);
	// // break;
	// }
	// editFormElementForLabel(webelementpop,"Location *","Edit",contentLoc.get("Location"),"Forward");
	// Browser.getBrowserInstance().delay(5);
	// webelementpop=getBatonPopup();
	// editFormElementForLabel(webelementpop,"Login *","Edit",contentLoc.get("Login"),"Forward");
	// editFormElementForLabel(webelementpop,"Password *","Edit",contentLoc.get("Password"),"Forward");
	// selectPopupFormButton(webelementpop,"register");
	// System.out.println("The vAlue under java");
	// }

	/*
	 * Select a particular Button present inside a given Form object
	 */
	public final int selectFormButton(WebElement formObj, String buttonName) {
		TLM.accessTLM().addReport(" __ Application Specific Library : WebUtilityNew | selectFormButton __",1);
		int retVal = 0;
		for (WebElement objSpan : formObj.findElements(By.tagName("span"))) {
			System.out.println(objSpan.getText());
			if (objSpan.getAttribute("class").equals("dijitReset dijitInline dijitButtonText")
					&& (objSpan.getText() != null && objSpan.getText().trim().equals(buttonName))) { 
				retVal = this.clickElement(objSpan);
				TLM.accessTLM().addReport("[ REPORT | Application Specific Library ] :  "
						+ "Clicked on the ["+ buttonName + "] button successfully ..... ",1, "EQ", retVal, 1);
				return retVal;
				}
			}
		return retVal;
		}
	

	public final int clickElement(WebElement tabObj ) {
		try {
			//wait.until(ExpectedConditions.invisibilityOfElementLocated(Repository.PAGE_LOADING()));
		
			try{miniwait.until(ExpectedConditions.visibilityOf(CommonUtility.getElement("PAGE_LOADING")));}catch(Exception e){}
			try{wait.until(ExpectedConditions.invisibilityOf(CommonUtility.getElement("PAGE_LOADING")));}catch(Exception ex){TLM.accessTLM().addReport("THE PAGE IS TAKING TOO MUCH TIME TO LOAD. TIME TAKEN: 50+ SECONDS !!! MESSAGE : " + ex.getMessage(), 1, "EQ", 1,0);}
			try{miniwait.until(ExpectedConditions.elementToBeClickable(tabObj));}catch(Exception ex){TLM.accessTLM().addReport("THE ELEMENT IS NOT CLICKABLE FROM 30+ SECONDS !!! MESSAGE : " + ex.getMessage(), 1);}
			
			tabObj.click();	
			Browser.getBrowserInstance().delay(4);
			return 1;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			TLM.accessTLM()
					.addReport(
							" [ REPORT | Application Specific Library ] :  Exception occurred while clicking on element." + e.getMessage(),
							1, "EQ", 1, 1);
			return 0;
		}
	}



	public void editFormElementForLabel(WebElement objForm, String LabelName,String ElemObjType, String ElemValue, String Action) {
		TLM.accessTLM().addReport("__ Application Specific Library : WebUtilityNew | editFormElementForLabel __ ",1);
		int assrtFlag = 0;
		int actionFlag = 1;
		int idx = 0;

		List<WebElement> listElem = ElementParser.accessParser().getListOfElements("ALL", objForm);
		while (idx < listElem.size() && idx != -1) {
			WebElement objElem = listElem.get(idx);
			if (assrtFlag == 1 	&& this.getHTMLObjType(objElem).equals(ElemObjType)) {
				assrtFlag = 2;
				if (ElemValue.equals("NOP")) {
					break;
				}
				
				
                if(ElemObjType.equals("ToggleArrowButton")){
                	clickElement(objElem);
                }
				if (ElemObjType.equals("TextBox")) {
					TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Set value <"+ ElemValue +
							"> for <" + LabelName + "> ..", 1, "EQ",this.setElementText(objElem, ElemValue), 1);
					break;
				}
				if (ElemObjType.equals("Edit")||ElemObjType.equals("SmartFolder_Select")) {
					TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Set value <"
									+ ElemValue + "> for <" + LabelName	+ "> ..", 1, "EQ",this.setElementText(objElem, ElemValue), 1);
					break;
				} else if (ElemObjType.equals("Link") || ElemObjType.equals("Image")) {
					TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Select ["
									+ ElemObjType + "] for " + LabelName + " ..", 1, "EQ",this.clickElement(objElem), 1);
					break;
				} else if (ElemObjType.equals("Combo")||ElemObjType.equals("SetOption")) {
					TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Select combo option  for "
									+ LabelName + " ..", 1, "EQ",this.setElementOption(objElem, ElemValue), 1);
					break;
				} else if (ElemObjType.equals("Textarea")) {
					TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Select Text option  for "
									+ LabelName + " ..", 1, "EQ",this.setElementText(objElem, ElemValue), 1);
					break;
				} else if (ElemObjType.equals("CheckBox") || ElemObjType.equals("RadioButton")) {
					if (objElem.isSelected()) {
						if (ElemValue.equals("ON")) {
							TLM.accessTLM().addReport(" [REPORT | Application Specific Library ] : Button already checked for"
						+ LabelName + " ..", 1);
						} else {
							TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Unchecked button for "
											+ LabelName + " ..", 1, "EQ",this.clickElement(objElem), 1);
						}
					} else {
						if (ElemValue.equals("ON")) {
							TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Checked button for "
											+ LabelName + " ..", 1, "EQ",this.clickElement(objElem), 1);
						} else {
							TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Button already unchecked for "
											+ LabelName + " ..", 1);
							}
					}
					break;
				} else if (ElemObjType.equals("DropDownMenuForm")) {
					this.setValueForDropDownMenuForm(ElementParser.accessParser().getParentElement(objElem),ElemValue, "DropDownMenuForm");
					break;
				} else if (ElemObjType.equals("ValidationComboBox")) {
					this.setValueForDropDownMenuForm(objElem, ElemValue,"ValidationComboForm");
					break;
				}
			}
			// String Var = objElem.getText();
			try{
			if (objElem.getText().trim().equals(LabelName)) {
				TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Label "+ LabelName + " found from page  ..", 1);
				assrtFlag = 1;
				if (Action == "Backward") {
					actionFlag = 2;
				}
				if (ElemObjType.toString().equals("NONE")) {
					TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Select "+ LabelName + " ..", 1, "EQ",
							this.clickElement(objElem), 1);
					assrtFlag = 2;
					break;
				}
			}
			}catch(Exception e){}
			if (actionFlag == 2) {
				idx = idx - 1;
			}
			if (actionFlag == 1) {
				idx = idx + 1;
			}
		}
		if (assrtFlag != 2) {
			if (assrtFlag == 0) {
				TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Label "+ LabelName 
						+ " not found from page  ..", 1,"EQ", 0, 1);
			} else {
				TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Failed to find "
								+ ElemObjType + " object for Label "+ LabelName + " ..", 1, "EQ", 0, 1);
			}
		}
		return;
	}

	public void setValueForDropDownMenuForm(WebElement elem, String value,
			String type) {

		TLM.accessTLM()
				.addReport(
						" __ Application Specific Library : WebUtilityNew | setValueForDropDownMenuForm __ ",
						1);

		// Here elem is upper node which contains the inner drop down icon
		if (type.equals("ValidationComboForm")) {
			TLM.accessTLM()
					.addReport(
							" [ REPORT | Application Specific Library ] : Value has been set correctly in the ValidationComboForm .. ",
							1, "EQ",
							this.actionOnDropDownMenuForm(value, type), 1);
		} else {
			for (WebElement curObj : ElementParser.accessParser()
					.getListOfElements("input", elem)) {
				if (this.getHTMLObjType(curObj).equals("DropDownArrowButton")
						&& curObj.isDisplayed()) {
					TLM.accessTLM().addReport(
							"Clicked on the drop down icon successfully .. ",
							1, "EQ", this.clickElement(curObj), 1);
					if (this.actionOnDropDownMenuForm(value, type) == 1) {
						break;
					}
				}
			}
		}

	}

	public final int actionOnDropDownMenuForm(String value, String type) {
		TLM.accessTLM()
				.addReport(
						" __ Application Specific Library : WebUtilityNew | actionOnDropDownMenuForm __ ",
						1);
		int retFlag = 0;
		WebElement dropDownMenuObj = null;
		Browser.getBrowserInstance().delay(2);
		if (type.equals("DropDownMenuForm")) {
			for (WebElement elem : Browser.getBrowserInstance()
					.getDriverInstance().findElements(By.tagName("table"))) {
				if (elem.getAttribute("class").equals(
						"dijitReset dijitMenuTable")
						&& elem.isDisplayed()) {
					dropDownMenuObj = elem;
					break;
				}
			}
		} else if (type.equals("ValidationComboForm")) {
			// for (WebElement elem :
			// this.driver.findElements(By.tagName("div"))) {
			// if (elem.getAttribute("class").equals(
			// "dijitReset dijitMenu dijitComboBoxMenu")
			// && elem.isDisplayed()) {
			// dropDownMenuObj = elem;
			// break;
			// }
			// }
			// for (WebElement elem :
			// this.driver.findElements(By.tagName("div"))) {
			for (WebElement elem : Browser.getBrowserInstance()
					.getDriverInstance()
					.findElements(By.xpath("//div[@role='combobox']"))) {

				if (elem.isDisplayed()
						&& this.getHTMLObjType(elem).equals(
								"ValidationComboBox")) {
					for (WebElement inputElem : elem.findElements(By
							.tagName("input"))) {
						if (inputElem.isDisplayed()
								&& this.getHTMLObjType(inputElem)
										.equals("Edit")) {
							TLM.accessTLM()
									.addReport(
											"Set value as : <"
													+ value
													+ "> in edit box of ValidationComboForm correctly .....  ",
											1,
											"EQ",
											this.setElementText(inputElem,
													value), 1);
							return 1;
						}

					}
				}
			}
			return 0;
		}
		TLM.accessTLM().addReport(
				"Drop down form populated successfully ..... ", 1, "EQ",
				((dropDownMenuObj != null) ? 1 : 0), 1);
		for (WebElement curElem : ElementParser.accessParser()
				.getListOfElements("ALL", dropDownMenuObj)) {
			if (curElem.getText().equals(value) && curElem.isDisplayed()) {
				TLM.accessTLM().addReport(
						"Set value as : <" + value
								+ "> in drop down form correctly .....  ", 1,
						"EQ", this.clickElement(curElem), 1);
				retFlag = 1;
				break;
			}
		}
		return retFlag;
	}

	public final int setElementText(WebElement obj, String optName) {
		TLM.accessTLM().addReport(	"Application Specific Library : WebUtilityNew | setElementText. Value set "+ optName ,1);
		if (1 == this.clickElement(obj)) {
			//obj = wait.until(ExpectedConditions.elementToBeClickable(obj));
			obj.click();
			obj.clear();
			obj.sendKeys(optName);
			obj.click();
			return 1;
		}
		return 0;
	}
	
	
	
	public final int setDropDownElement(WebElement obj, String optName) {
		Browser.getBrowserInstance().delay(2);
		this.clickElement(obj);
		Browser.getBrowserInstance().delay(2);
		ElementParser regionParser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_DROPDOWN");
		WebElement wb1 = regionParser.getElementObj();
		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",wb1)){
			try{
				if(elem.getText().trim().equals(optName))
				{
					elem.click();
					flag = 1;
					return 1;
				}
			}catch(Exception e)
			{return 0;}
		}
		if(flag == 0 ){
			for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb1)){
				try{
					if(elem.getText().trim().equals(optName))
					{
						elem.click();
						return 1;
					}
				}catch(Exception e)
				{return 0;}
			}
			
		}
		return 0;
	}
	
	
	public final int setElementOption(WebElement obj, String optName) {
		/**  This API is used for option tag which have "Value" attribute.**/
		try {
			Select dropdown = new Select(obj);
			dropdown.selectByVisibleText(optName);
//			dropdown.selectByValue(optName);
		} catch (Exception e) {
			return 0;
		}
		return 1;
	}
	
	
	public final int setMultiElementOption(WebElement obj, String[] optName) {
		/**  This API is used for option tag which have "Value" attribute.**/
		int flag = 0;
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		Select dropdown = new Select(obj);
		for(String Value : optName){
			try {
				action.keyDown(Keys.CONTROL);
				dropdown.selectByVisibleText(Value);
				action.keyUp(Keys.CONTROL);	
				flag += 1;
				} catch (Exception e) {
					return 0;
					}
			}
		if(flag == optName.length){
			return 1;
		} else{
			return 0;
		}
	}
	
	
	/*
	 * The Above Api is same as the below APi only difference is between Selecting the value from Drop Down
	 * We have to introduce this method as of now for Checking that all Combo are working Fine .
	 * If any where issue exist then we will be introducing the Second method as well as and where we need to use  in "editElementlabel Api"
	 */
	
	public final int selectOption(WebElement obj, String optName) {
		/**  This API is used for option tag which don't have "Value" attribute.**/
		try {
			Browser.getBrowserInstance().delay(2);
			Select dropdown = new Select(obj);
//			dropdown.selectByVisibleText(optName);
			dropdown.selectByValue(optName);
		} catch (Exception e) {
			return 0;
		}
		return 1;
	}

	public final String getHTMLObjType(WebElement obj) {
		String objType = "null";
		switch (HTMLObjTypeList.valueOf(obj.getTagName())) {
		case input:
			if (obj.getAttribute("type").equals("checkbox"))objType = "CheckBox";
			else if (obj.getAttribute("type").equals("radio"))
				objType = "RadioButton";
			else if(obj.getAttribute("type").equals("text") || obj.getAttribute("type").equals("password")){
				if (obj.isDisplayed()){
					if(obj.getAttribute("value") != null){
						if(obj.getAttribute("value").trim().equals("��")){
							objType = "null";
							}else{
								objType = "Edit";
							}
			    		   }else{
			    			   objType = "Edit";
			    			   }
			    	   }
			}
			else if (obj.isDisplayed()
					&& obj.getAttribute("class").equals("basicselect"))
				objType = "DropDownArrowButton";
			else if (obj.getAttribute("class").equals("textareabox")
					|| obj.getAttribute("class")
							.equals("dijitTextBox dijitTextArea dijitExpandingTextArea"))
				objType = "Textarea";
			break;
		case a:
			objType = "Hyperlink";
			break;
		case p:
			objType = "Paragraph";
			break;
		case SmartFolder_Select:
			if (null != obj.getAttribute("data-dojo-attach-point")
					&& obj.getAttribute("data-dojo-attach-point").equals(
							"preqccriteria"))
				objType = "SmartFolder_Select";
			break;
		case table:
			if (null != obj.getAttribute("data-dojo-attach-point")) {
				if (obj.getAttribute("class").equals("basicselect")
						|| obj.getAttribute("data-dojo-attach-point").equals(
								"_buttonNode,tableNode,focusNode") 
						|| obj.getAttribute("data-dojo-attach-point").equals(
								"_buttonNode,tableNode,focusNode,_popupStateNode") 
						|| obj.getAttribute("data-dojo-attach-point").equals(
								"qctestplan"))

					objType = "DropDownMenuForm";
			} else
				objType = "Table";
			break;
		case tbody:
			objType = "Table_Body";
			break;
		case tr:
			objType = "Table_Row";
			break;
		case th:
			objType = "Table_Header";
			break;
		case td:
			objType = "Table_Col";
			break;
		case img:
			if (obj.getAttribute("class").equals("dijitArrowNode"))
				objType = "ExpandImage";
			else
				objType = "Image";
			break;
		case span:
			
				if (obj.getAttribute("class").equals(
					"dijitReset dijitInline dijitButtonText"))
				objType = "Button";
			else
				objType = "Span";
			break;
		case textarea:
			if (obj.getAttribute("class").equals("textareabox")||obj.getAttribute("class").equals("bigbox textarea") || obj.getAttribute("class").equals("bigbox textarea taskId")
					|| obj.getAttribute("data-dojo-attach-point").equals("tpSummary"))
				objType = "Textarea";
			else
				objType = "Textarea";
			break;
		case textbox:
			if (null != obj.getAttribute("data-dojo-attach-point")
					&& obj.getAttribute("data-dojo-attach-point").equals(
							"systemName"))
				objType = "TextBox";
			break;
		case div:
			if (obj.getAttribute("role") != null) {
				if (obj.getAttribute("role").equals("tree"))
					objType = "Tree";
				else if (obj.getAttribute("role").equals("combobox"))
					objType = "ValidationComboBox";
				else if(null != obj.getAttribute("class")
					&& obj.getAttribute("role").trim().equals("presentation")
					&& obj.getAttribute("class").trim()
							.equals("dijitReset dijitArrowButtonInner"))
					objType = "ToggleArrowButton";
			} else if (obj.getAttribute("data-dojo-attach-point") != null
					&& obj.getAttribute("data-dojo-attach-point").equals(
							"rightClickIcon") && obj.isDisplayed())
				objType = "RightClickIcon";
//			 if (null != obj.getAttribute("role")
//					&& null != obj.getAttribute("class")
//					&& obj.getAttribute("role").trim().equals("presentation")
//					&& obj.getAttribute("class").trim()
//							.equals("dijitReset dijitArrowButtonInner")) {
//				objType = "ToggleArrowButton";
//			}
			// dojoxGridColCaption
			// dojoxGridSortNode
			else if (null != obj.getAttribute("class")
					&& obj.getAttribute("class").trim()
							.equals("dojoxGridSortNode")) {
				objType = "FormattedSortNodeCell";
			} else if (null != obj.getAttribute("class")
					&& obj.getAttribute("class").trim()
							.equals("dojoxGridColCaption")) {
				objType = "FormattedColCaptionCell";
			} else
				objType = "Div";
			break;
		case ul:
			objType = "Unordered_List";
			break;
		case ol:
			objType = "Ordered_List";
			break;
		case li:
			objType = "List";
			break;
		case iframe:
			objType = "Iframe";
			break;
		case form:
			objType = "Form";
			break;
		case select:
			if ((obj.getAttribute("multiple") != null && obj.getAttribute("multiple").equals("true"))) {
				objType = "Multiple_Selection";
				break;
			}else if (null!=obj.getAttribute("class") && (obj.getAttribute("class").equals("multiselectdd templateSelect"))){
				objType = "SetOption";
				break;
				}else {
					objType = "Combo";
					break;
					}
		default:
			objType = "null";
			break;
		}
		return objType;
	}

	public enum HTMLObjTypeList {
		form, a, p, img, div, span, iframe, table, th, tr, td, li, ul, ol, h2, colgroup, col, tbody, input, select,
		// no action
		br, b, option, link, meta, SmartFolder_Select, script, textarea, fieldset, legend, textbox,label,hr,i,h1,style;
	}

	/*
	 * in this method we need to change the Class path
	 */

	private boolean isElementEditable(WebElement objElem) {
		boolean isEditable = false;
		try {
			if (objElem.getAttribute("class").equals(
					"dijitReset dijitInputInner")) {
				isEditable = true;
			}
		} catch (Exception e) {
		}
		return isEditable;
	}

	public final Table refreshTable(WebElement elem) {
		return (new Table(elem));
	}

//	public void breadCrumTraverse(String locationValue) {
//		List<WebElement> list = new ArrayList<WebElement>();
//		list = ElementParser.accessParser().getListOfElements(
//				"a",
//				ElementParser.accessParser().processElementAsForm("BREADCRUM")
//						.getElementObj());
//		for (WebElement web : list) {
//			if (web.getText().equalsIgnoreCase(locationValue)) {
//				WebUtilityNew.accessWebUtilityNew().clickElement(web);
//				Browser.getBrowserInstance().delay(5);
//				break;
//			}
//		}
//
//	}
	
	public int selectMultipelValues(WebElement obj,ArrayList<String> multipleVals){
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		//Note:  class name might be changed 
		WebElement select = Browser.getBrowserInstance().getDriverInstance().findElement(By.className("templateMultiSelect"));
	    List<WebElement> options = select.findElements(By.tagName("input"));
	    if(multipleVals.get(0).equalsIgnoreCase("ALL")){
	    	for(WebElement elem : options){
	    		elem.click();
	    	}
	    	
	    }
	    else{
	     for (String valueToBeSelected : multipleVals) {
	    	 
	    	 WebUtilityNew.accessWebUtilityNew().editFormElementForLabel(obj, valueToBeSelected.trim(), "CheckBox", "ON","Forward");
	    	 
	    	 
//	    		 try{
//			    	    for (WebElement option : options) {
//			    	    	if(valueToBeSelected!="ALL" && valueToBeSelected.equals(option.getText())){
//			    	        	  option.click();
//				    	          //action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
//			    	        }    
//			    	    else{
//			    	    	option.getAttribute("type");
//			    	    	
//			    	    	option.click();
//			    	       // action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
//			    	    }
//			    	}
//	    		 }
//			    	catch (Exception e) {
//						return 0;
//					}	 
	    	 }
	    }
	    	return 1;
		}
	
	
//	public int editFormElementForLabelForTestplan(WebElement objForm, String LabelName,String ElemObjType, String ElemValue, String Action, int term) {
//		TLM.accessTLM().addReport("LIB | edirFormForElement ",1);
//		int assrtFlag = 0;
//		int actionFlag = 1;
//		int idx = 0;
//		int limit = 0;
//		int DropDown = 1;
//		int EditDropdown = 1;
//		int Edit = 1;
//		int MultipleCombo = 1;
//		int CheckBox = 1;
//		int ValidationComboBox = 1;
//		
//		List<WebElement> listElem = ElementParser.accessParser().getListOfElements("ALL", objForm);
//		while (idx < listElem.size() && idx != -1) {
//			WebElement objElem = listElem.get(idx);
//			if (assrtFlag == 1 	&& this.getHTMLObjTypeT(objElem).equals(ElemObjType)) {
//				assrtFlag = 2;
//				if (ElemValue.equals("NOP")) {
//					break;
//				}
//				if(ElemObjType.equals("DropDown")) {
//					System.out.println("DropDown");
//					if(DropDown == term){
//						TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Set value <"+ ElemValue +
//								"> for <" + LabelName + "> ..", 1, "EQ",this.setDropDownElement(objElem, ElemValue), 1);
//						break;
//					}else {
//						DropDown ++;
//						assrtFlag = 1;
//					}
//				
//				} else if(ElemObjType.equals("EditDropdown")) {
//					System.out.println("EditDropdown");
//					if(EditDropdown == term ){
//						TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Set value <"+ ElemValue +
//								"> for <" + LabelName + "> ..", 1, "EQ",this.setElementText(objElem, ElemValue), 1);
//						break;
//					} else {
//						EditDropdown ++ ;
//						assrtFlag = 1;
//					}
//				
//				} else if (ElemObjType.equals("Edit")) {
//					System.out.println("Edit");
//					if(Edit == term ){
//						TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Set value <"
//								+ ElemValue + "> for <" + LabelName	+ "> ..", 1, "EQ",this.setElementText(objElem, ElemValue), 1);
//						break;
//					}else{
//						Edit ++ ;
//						assrtFlag = 1;
//					}
//				}  else if (ElemObjType.equals("MultipleCombo")) {
//					System.out.println("MultipleCombo");
//					if(MultipleCombo == term ){
//						String[] Value = new String[]{};
//						Value = ElemValue.split(",");
//						TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Select combo option  for "
//								+ LabelName + " ..", 1, "EQ",this.setMultiElementOption(objElem, Value), 1);
//						break;
//					} else{
//						MultipleCombo ++;
//						assrtFlag = 1;
//					}
//				}else if (ElemObjType.equals("CheckBox") || ElemObjType.equals("RadioButton")) {
//					System.out.println("Checkbox and Radiobutton");
//					if(CheckBox == term){
//						if (objElem.isSelected()) {
//							if (ElemValue.equals("ON")) {
//								TLM.accessTLM().addReport(" [REPORT | Application Specific Library ] : Button already checked for"
//							+ LabelName + " ..", 1);
//							} else {
//								TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Unchecked button for "
//												+ LabelName + " ..", 1, "EQ",this.clickElement(objElem), 1);
//							}
//						} else {
//							if (ElemValue.equals("ON")) {
//								TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Checked button for "
//												+ LabelName + " ..", 1, "EQ",this.clickElement(objElem), 1);
//							} else {
//								TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Button already unchecked for "
//												+ LabelName + " ..", 1);
//								}
//						}
//						break;
//					} else{
//						CheckBox ++ ;
//						assrtFlag = 1;
//					}
//				}else if (ElemObjType.equals("ValidationComboBox")) {
//					if(ValidationComboBox == term ){	
//				
//					this.setValueForDropDownMenuForm(objElem, ElemValue,"ValidationComboForm");
//					break;
//					}else{
//						ValidationComboBox ++ ;
//						assrtFlag = 1;
//					}
//			}
//			}
//			if(assrtFlag < 1){
//				// String Var = objElem.getText();
//				try{
//					System.out.println(objElem.getText());
//					if (objElem.getText().trim().equals(LabelName)) {
//						TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Label "+ LabelName + " found from page  ..", 1);
//						assrtFlag = 1;
//						if (Action == "Backward") {
//							actionFlag = 2;
//							}
//						if (ElemObjType.toString().equals("NONE")) {
//							TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Select "+ LabelName + " ..", 1, "EQ",
//									this.clickElement(objElem), 1);
//							assrtFlag = 2;
//							break;
//							}
//						}
//					}catch(Exception e){}
//				}
//			
//			if (actionFlag == 2) {
//				idx = idx - 1;
//				limit ++;
//				if(limit == 5){
//					break;
//				}
//			}
//			if (actionFlag == 1) {
//				idx = idx + 1;
//			}
//		}
//		if (assrtFlag != 2) {
//			if (assrtFlag == 0) {
//				TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Label "+ LabelName 
//						+ " not found from page  ..", 1,"EQ", 0, 1);
//			} else {
//				TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Failed to find ",1);
//				return 0;
//			}
//		}
//		return 1;
//	}
//	
//	
	
	public final String getHTMLObjTypeT (WebElement obj) {
		String objType = "null";
		System.out.println(obj.getTagName());   System.out.println(obj.getAttribute("class"));
		switch (HTMLObjTypeList.valueOf(obj.getTagName())) {
		case input : if(obj.getAttribute("type") != null ){
			            if(obj.getAttribute("role") != null && obj.getAttribute("role").equalsIgnoreCase("textbox")
			            		&& obj.getAttribute("type").equalsIgnoreCase("text") && obj.isDisplayed()){
			            	objType = "EditDropdown" ;
			            } else if (obj.getAttribute("type").equals("checkbox")){
			            	objType = "CheckBox";
			            }  else if (obj.getAttribute("type").equals("radio") && obj.isDisplayed()){
			            	objType = "RadioButton";
			            }  else if (obj.getAttribute("type").equals("text") && obj.isDisplayed()){
			            	if(obj.getAttribute("value") != null &&(obj.getAttribute("value").trim().equals("X"))){ 
			            		objType = "null";
			            		}else{
			            			objType = "Edit";
			            			}
			            	}
			            break;
			            }
		case span : if(obj.getAttribute("role") != null && obj.getAttribute("role").equals("option") && obj.isDisplayed())
						objType = "DropDown";
		                break;
		case select : if (obj.getAttribute("multiple") != null && obj.isDisplayed()) {
			                objType = "MultipleCombo";
			                }
		              break;
		case div : if (obj.getAttribute("role") !=null && obj.getAttribute("role").equals("combobox") && obj.isDisplayed())
						objType = "ValidationComboBox";
						break;
		default : objType = "null";
		          break;
		}
		return objType;
	}

	public enum HTMLObjTypeListT {
		form, a, p, img, div, span, iframe, table, th, tr, td, li, ul, ol, h2, colgroup, col, tbody, input, select,
		// no action
		br, b, option, link, meta, SmartFolder_Select, script, textarea, fieldset, legend, textbox,label,style;
	}
	
	public String getValueHTMLType (WebElement objForm, String LabelName) {
		int assrtFlag = 0;
		int actionFlag = 0;
		int idx = 0;
		ArrayList<String> list = new ArrayList<String>();
		list.add("more than");
		list.add("less than");
		list.add("between");
		list.add("not between");
		list.add("is");
		list.add("is not");
		List<WebElement> listElem = ElementParser.accessParser().getListOfElements("ALL", objForm);
		while (idx < listElem.size() && idx != -1) {
			WebElement objElem = listElem.get(idx);
			if(assrtFlag == 1 ){
				if(actionFlag == 0){
//					if(list.contains(objElem.getText())){
//						actionFlag ++ ; 
//					}
					if(this.getHTMLObjTypeT(objElem).equals("DropDown")){
						actionFlag ++ ;
					}
				} else {
					if(actionFlag > 0){
						String str = this.getHTMLObjTypeT(objElem); 
						if(! str.equals("null"))
							return str;
					}
				}
			} else{
				// String Var = objElem.getText();
				try{
					if (objElem.getText().trim().equals(LabelName)) {
						TLM.accessTLM().addReport(" [ REPORT | Application Specific Library ] :  Label "
								+ LabelName + " found from page  ..", 1);
						assrtFlag = 1;
						}
					}catch(Exception e){}
				}
			idx = idx + 1;
			}
		return "NULL" ;
	}
	
	
	public void waitForPageToLoad()
	/********************************************************** 
	 * Can be used to wait for baton to be available..
	 *  waits for processing till the baton logo is clickable
	 ***********************************************************/
	{
		WebDriverWait wait = new WebDriverWait((WebDriver) objBrowser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(30));
		try{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[@class='loading']")));		
		
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("[ DYNAMIC WAIT ] || EXCEPTION " + e.getMessage(), 1, "EQ", 1,0);
		}
	}
	
	
	
	/********************************************************** 
	 * Can be used to wait for baton to be available..
	 *  waits for processing till the baton logo is clickable
	 *  actions:
	 *  ok
	 *  cancel
	 *  verify
	 *  
	 *  param 1: string to be verified.
	 ***********************************************************/
	public void batonPopup_Action(String toBeVerified, String action){
		//TODO :  
//		int result;
//		WebElement popup = null;
//		int flag = 0;
//		
//		
//		String content = SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText();
//		System.out.println("popup content>" + content);
//		
//		if(content.contains(toBeVerified))
//			flag=1;
//			
//		
//		TLM.accessTLM().addReport("[ BATON POP UP HANDLER ] || Text verified in popup:" + toBeVerified , 1, "EQ", flag,1);
//		
//		
//		if(action.equalsIgnoreCase("OK"))
//		{
//			TLM.accessTLM().addReport("Clicking on OK button of POPUP", 1, "EQ", this.clickElement(Repository.POPUP_OK_BUTTON()), 1);
//			
//		}else if(action.equalsIgnoreCase("cancel"))
//		{
//			TLM.accessTLM().addReport("Clicking on OK button of POPUP", 1, "EQ", this.clickElement(Repository.POPUP_CANCEL_BUTTON()), 1);
//			
//		}else if(action.equalsIgnoreCase("verify"))
//		{
//			TLM.accessTLM().addReport("Verification done", 1);
//		}else
//			TLM.accessTLM().addReport("[ BATON POP UP HANDLER ] || Action not specified propery:" ,1);
//			
	}
	
	public void clearElementValue(WebElement tabObj ) {
		try {
			//wait.until(ExpectedConditions.invisibilityOfElementLocated(Repository.PAGE_LOADING()));
			wait.until(ExpectedConditions.invisibilityOf(CommonUtility.getElement("PAGE_LOADING")));
			wait.until(ExpectedConditions.elementToBeClickable(tabObj));		
			tabObj.click();
			tabObj.clear();
			TLM.accessTLM()
			.addReport(
					" [ REPORT | Application Specific Library ] :  Cleared value" ,
					1, "EQ", 1, 1);
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
			TLM.accessTLM()
					.addReport(
							" [ REPORT | Application Specific Library ] :  Exception occurred while clearing value" + e.getMessage(),
							1, "EQ", 0, 1);
			
		}
	}

	
	public int clickOnLink(String linktext ) 
	{	String xpath = "//a[normalize-space(text())='"+linktext+"']";
		try{
		
		System.out.println(">>>XP>>>" + xpath);
		return this.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
	}catch(Exception e)
	{
		System.out.println("Exception" + e.getMessage() + e.getStackTrace());
	}
		return 0;
	}
	
	
//	///////////////			UNDER DEVELOPMENT
//	public void setValueUsingLabel(String label, String type, String value, int index, int direction)
//	{
//		ArrayList<WebElement> elem = objBrowser.getDriverInstance().findElement(By.xpath(""))
//	}
	
//	public int editFormElementForLabelForTestplan(WebElement objForm, String LabelName,String ElemObjType, String ElemValue, String Action, int term) {
//		term--;
//		
//		if(ElemObjtype='sdf')
//			
//	
//		
//		return term;
//	}
	
	public int clickUsingJavascript(WebElement elem)
	{
		try{miniwait.until(ExpectedConditions.visibilityOf(CommonUtility.getElement("PAGE_LOADING")));}catch(Exception e){}
		try{wait.until(ExpectedConditions.invisibilityOf(CommonUtility.getElement("PAGE_LOADING")));}catch(Exception ex){TLM.accessTLM().addReport("THE PAGE IS TAKING TOO MUCH TIME TO LOAD. TIME TAKEN: 50+ SECONDS !!! MESSAGE : " + ex.getMessage(), 1, "EQ", 1,0);}
		try{wait.until(ExpectedConditions.elementToBeClickable(elem));}catch(Exception ex){TLM.accessTLM().addReport("THE ELEMENT IS NOT CLICKABLE FROM 30+ SECONDS !!! MESSAGE : " + ex.getMessage(), 1);}
		
		try{
		jexec.executeScript("arguments[0].click();", elem);
			return 1;
		}catch(Exception e)
		{	
			System.out.println(e.getMessage());
			TLM.accessTLM()
					.addReport(
							" [ REPORT | WebUtility ] :  Exception occurred while clicking on element using javascript" + e.getMessage(),
							1, "EQ", 1, 1);
			return 0;
		}
	}
	
 public void setCheckBoxUsingJavaScript(WebElement elem, JavascriptExecutor executor, int state)
	{
		try{
		if((!elem.isSelected() && state==1) || (elem.isSelected() && state==0))
		{	executor.executeScript("arguments[0].click();", elem);
			TLM.accessTLM().addReport("Check box set.", 1, "EQ", 1, 1);
		}
		else
		{	
			executor.executeScript("arguments[0].click();", elem);
			executor.executeScript("arguments[0].click();", elem);
			TLM.accessTLM().addReport("Double clicked. Check box set", 1, "EQ", 1, 1);
		}
		}catch(Exception e)
		{	
		    TLM.accessTLM().addReport("Exception while checking box"+e.getMessage(), 1, "EQ", 1, 0);
		}
	}

	
	// Added by rohit on 18 Jan 2019
	public final int scrollIntoViewAndClickElement(WebElement tabObj ) {
		try {
			//wait.until(ExpectedConditions.invisibilityOfElementLocated(Repository.PAGE_LOADING()));
		
			try{miniwait.until(ExpectedConditions.visibilityOf(CommonUtility.getElement("PAGE_LOADING")));}catch(Exception e){}
			try{wait.until(ExpectedConditions.invisibilityOf(CommonUtility.getElement("PAGE_LOADING")));}catch(Exception ex){TLM.accessTLM().addReport("THE PAGE IS TAKING TOO MUCH TIME TO LOAD. TIME TAKEN: 50+ SECONDS !!! MESSAGE : " + ex.getMessage(), 1, "EQ", 1,0);}
			try{wait.until(ExpectedConditions.elementToBeClickable(tabObj));}catch(Exception ex){TLM.accessTLM().addReport("THE ELEMENT IS NOT CLICKABLE FROM 30+ SECONDS !!! MESSAGE : " + ex.getMessage(), 1);}
			
			jexec.executeScript("arguments[0].scrollIntoView(true);", tabObj);		
			
			Browser.getBrowserInstance().delay(1);
			tabObj.click();	
			return 1;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			TLM.accessTLM()
					.addReport(
							" [ REPORT | Application Specific Library ] :  Exception occurred while clicking on element." + e.getMessage(),
							1, "EQ", 1, 1);
			return 0;
		}
	}
	
}
