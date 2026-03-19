package com.interra.baton.guiDataBase;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class CommonUtility {
	public static By locator1= null;
	/*************
	 * 
	 * @param logicalname the name of the element which has to be worked upon 
	 * @return
	 */
	public static WebElement getElement(String xPathLogicalName){
		WebElement elem = null;
//		By locator1 = null;
		
		switch(xPathLogicalName){
		case "TOAST_CONTENTS": locator1 = By.xpath("//div[@id='growlerDijit']//div");
			break;
		case "BATON_POPUP": locator1 = By.xpath("//div[@role='dialog']");
			break;
		case "HEADER_MENU": locator1 = By.xpath("//ul[@data-dojo-attach-point='headers']");
			break;
		case "HEADER": locator1 = By.xpath("//div[@id='header']");
			break;
		case "CENTER_FORM": locator1 = By.xpath("//div[@data-dojo-attach-point='content']");
			break;
			
		case "NAVIGATION_BAR": locator1 = By.xpath("//div[@title='Click to explore registered locations']");
			break;
		case "PAGE_LOADING": locator1 = By.xpath("//div[@class='loading']");
			break;
		case "INPUT_SEARCH_BAR": locator1 = By.xpath("//input[@placeholder='"+ SuiteUtility.accessSuiteUtility().getValue("search") + "']");
			break;
		case "BTN_RECENTLY_VIEWED_BUTTON": locator1 = By.xpath("//span[@data-dojo-attach-point='recentlyViewedButton']");
			break;
		case "MENU_POPUP": locator1 = By.xpath("//div[@class='dijitPopup dijitMenuPopup']");
			break;
		case "TOOLTIP": locator1 = By.xpath("//div[contains(@class,'dijitTooltipContainer')]");
			break;
		case "USER_ACCOUNT_IMAGE": locator1 = By.xpath("//div[@data-dojo-attach-point='dropDownButton']");
			break;
		case "SCROLLER": locator1 = By.xpath("//div[@class = 'dgrid-scroller']");
		    break;
		case "Add_Template": locator1 = By.xpath("//*[contains(text(),'Template Name *')]//following::input[@aria-required='true'][1]");
		     break;
		case "SyncWithLDAP_Server": locator1 = By.xpath("//button[normalize-space(text())='Sync With LDAP Server']");
	     break;
		
		//input for the folders navigtation bar location display input	
			
		case "INPUT_BATONNAVIGATIONBAR": locator1 =	By.xpath("//input[@placeholder='Enter full file path']");
			break;
		//BUTTONS
			
		case "POPUP_CLOSE_BUTTON": locator1 = By.xpath("//span[@data-dojo-attach-point='closeButtonNode']");
			break;
		
		//baton logo which is visible on every page
			
			
		case "BATON_LOGO" : locator1 = By.xpath("//span[contains(@class,'batonimg')]");
			break;			
		case "SCHEDULE_FILE_BUTTON": locator1 = By.xpath("//span[text()='Schedule File']");
			break;
			
		//baton health button	
		case "BATON_HEALTH": locator1 = By.xpath("//span[@data-dojo-attach-point='batonhealth']");
			break;
		//system alerts section in baton health
			
		case "SYSTEM_ALERTS_BATON_HEALTH": locator1 =  By.xpath("//div[@data-dojo-attach-point='System Alerts']");
			break;
		case "LOGOUT_BUTTON": locator1 = By.xpath("//span[text()='Logout']");
			break;
		case "AUTOMATIC_START_MEDIA_DETECTION": locator1 = By.xpath("//tr[@nameofnode = 'SOMDetection']//input[@type='checkbox']");
			break;
			//Add user
		case "ADD_USER_TITLE": locator1 = By.xpath("//div[@role='dialog' and contains(.,'Add a User')]//input[@name = 'title']"); 
		    break;
		case "ADD_USER_LOGIN": locator1 = By.xpath("//div[@role='dialog' and contains(.,'Add a User')]//input[@name = 'login']"); 
		    break;
		case "ADD_USER_PASSWORD": locator1 = By.xpath("//div[@role='dialog' and contains(.,'Add a User')]//input[@name = 'password']"); 
		    break;
		case "ADD_USER_CONFIR": locator1 = By.xpath("//div[@role='dialog' and contains(.,'Add a User')]//input[@name = 'confirmPwd']"); 
		    break;
		case "ADD_USER_EMAIL": locator1 = By.xpath("//div[@role='dialog' and contains(.,'Add a User')]//input[@name = 'email']"); 
		    break;
		    		
		case "CREATED_BY_HEADER": locator1 = By.xpath("//tr/th[contains(text(),'Created By')]"); 
	    break;
	
		    //Open Format Independent
		case "EXPAND_FORMAT_IND": locator1 = By.xpath("//div[contains(.,'Format Independent') and @data-dojo-attach-point= 'rowNode']//span[@data-dojo-attach-point = 'expandoNode']"); 
	        break;
		case "VIDEO_DES_CREATE_BUTTON" : locator1 = By.xpath("//button[@data-dojo-attach-point='createSectionButton']");
		    break;
		    /**
		     * Click Arrow and Reschedule task with another Test plan
		     */
		case "RESCHEDULE_ARROW": locator1 = By.xpath("//div[@class='buttonpanel']//span[@class='arrowicon' and @name = 'Reschedule']");
			break;
		case "RESCHEDULE_WITH": locator1 = By.xpath("//div[@data-dojo-attach-point='reschedulebtn']//a[text()='"+SuiteUtility.accessSuiteUtility().getValue("Reschedule With")+"']");
			break;
		case "RESCHEDULE" : locator1 = By.xpath("//div[@class='buttonpanel']//span[text()='"+SuiteUtility.accessSuiteUtility().getValue("Reschedule")+"']");
			break;
		case "INSTALL_TEST_PLANS" : locator1 = By.xpath("//div[text()='Add Test Plans*'][1]");
		    break; 
		case "REFRESH_BUTTON" : locator1 = By.xpath("//button[@data-dojo-attach-point='refreshGridButton']");
			break; 
		case "CONFIGICON" : locator1 = By.xpath("//img[contains(@src,'configicon.png')]");
	    	break; 
//		case "MANAGE" : locator1 = By.xpath("//input[@name = 'addDCPSetting']");
		case "MANAGE" : locator1 = By.xpath("//button[contains(text(), 'Manage')]");
            break;
	    case "RELATIVE_WBPLUSICON" : locator1 = By.xpath("//label[text()='Relative container path']//following::div[@class='wbPlusIcon']");
            break;
            
	    case "USER_EMAIL" :locator1 = By.xpath("//div[@class='user_section static']/div");
	    	break;
	    case "COMMENT_DELETE" : locator1 = By.xpath("//span[contains(text(),'Delete')]");
		break;
		
	    case "SAVE" : locator1 = By.xpath("//input[@value='Save']");
        break;
        
	    case"MORE_OPTIONS" : locator1 = By.xpath("//img[contains(@src,'dots-three-vertical.png')]");
		break;
	    case"WHAT_NEW" : locator1 = By.xpath("//area[contains(@href,\"assets/Project/WhatisNew/WhatisNew.htm\")]");
		break;
		
	    case"LICENSE INFO" : locator1 = By.xpath("//div[@data-dojo-attach-point='locationPage']");
		break;
		
	    case"LICENSE link" : locator1 = By.xpath("//div[@data-dojo-attach-event='onClick:openDetails']");
		break;
		
	    case"KEY_FORMAT" : locator1 = By.xpath("//a[contains(text(),\".key Format\")]");
		break;
		
	    case"WARNING_TASK" : locator1 = By.xpath("//td[normalize-space(text())=\"Number of warning tasks to retain\"]//preceding-sibling::*//input[@role='checkbox']");
		break;
	    case"FAILED_TASK" : locator1 = By.xpath("//td[normalize-space(text())=\"Number of failed tasks to retain\"]//preceding-sibling::*//input[@role='checkbox']");
		break;
	    case"LOCAL_DOWNLOAD_INPUT" : locator1 = By.xpath("//th[text()='Retain downloaded files']//following::td//div//input[@autocomplete='off'][1]");
	    break;
	    case"EDIT_BUTTON" : locator1 = By.xpath("//button[contains(text(),'Edit')]");
		break;
	    case"AUTO_QC_RESULT" : locator1 = By.xpath("//img[@class='task_result']");
		break;
	    case"LEFT_Arrow" : locator1 = By.xpath("//div[@class='move_left']");
	  		break;
	    case"WARNING_SYMBOL" : locator1 = By.xpath("//th[text()='Retain downloaded files']//following::input[@class='dijitReset dijitInputField dijitValidationIcon dijitValidationInner'][2]");
  		break;
		
		default:
		}
		
		try{
			elem = Browser.getBrowserInstance().getDriverInstance().findElement(locator1);
			}catch(Exception e)
			{
				TLM.accessTLM().addReport("[REPORT | REPOSITORY] : EXCEPTION IN FINDING OBJECT ! LOCATOR : "+ locator1 + e.getStackTrace(), 1);
			}
		return elem;
	}
	
	
	public static ArrayList<WebElement> getListOfElements(String xPathLogicalName){
		WebElement elem = null;
		
		
		switch(xPathLogicalName){
		case "BATON_POPUP": locator1 = By.xpath("//div[@role='dialog']");
			break;
		case "HEADER_MENU": locator1 = By.xpath("//ul[@data-dojo-attach-point='headers']");
			break;
		case "HEADER": locator1 = By.xpath("//div[@id='header']");
			break;
		case "NAVIGATION_BAR": locator1 = By.xpath("//div[@title='Click to explore registered locations']");
			break;
		case "PAGE_LOADING": locator1 = By.xpath("//div[@class='loading']");
			break;
		case "INPUT_SEARCH_BAR": locator1 = By.xpath("//input[@class='searchinput']");
			break;
		case "BTN_RECENTLY_VIEWED_BUTTON": locator1 = By.xpath("//span[@data-dojo-attach-point='recentlyViewedButton']");
			break;
		case "MENU_POPUP": locator1 = By.xpath("//div[@class='dijitPopup dijitMenuPopup']");
			break;
		case "TOOLTIP": locator1 = By.xpath("//div[contains(@class,'dijitTooltipContainer')]");
			break;
		case "USER_ACCOUNT_IMAGE": locator1 = By.xpath("//div[@data-dojo-attach-point='dropDownButton']");
			break;
		case "POPUP_TESTPLAN_LIST" : locator1 = By.xpath("//div[@data-dojo-attach-point = 'tplisting']//table//div");
			break;
			
			
		//BUTTONS
			
		case "POPUP_CLOSE_BUTTON": locator1 = By.xpath("//span[@data-dojo-attach-point='closeButtonNode']");
			break;
		case "POPUP_TITLE_BAR": locator1 = By.xpath("//div[contains(@class,'dijitDialogTitleBar')]");
			break;
		
		case "POPUP_OK_BUTTON": locator1 = By.xpath("//div[@role='dialog']//*[text()='OK']");
			break;
		/********** Profiler *************************************/
		case "PROFILE_GENERATE_TESTPLAN": locator1 = By.xpath("//a[text()='"+SuiteUtility.accessSuiteUtility().getValue("Generate Test Plan")+"' and @class='compactBtn testplanBtnEnabled']");
			break;
		case "PROFILE_DELETE_BUTTON": locator1 = By.xpath("//a[text()='"+SuiteUtility.accessSuiteUtility().getValue("Delete")+"' and @class='compactBtn testplanBtnEnabled']");
			break;
		case "PROFILE_POPUP_GENERATE_BUTTON": locator1 = By.xpath("//div[@role='dialog' and contains(.,'"+SuiteUtility.accessSuiteUtility().getValue("Generate Test Plan")+"')]//div[text()='"+SuiteUtility.accessSuiteUtility().getValue("Generate")+"' and @data-dojo-attach-point = 'generateTpButton']");
			break;
		case "PROFILE_POPUP_DELETE_BUTTON": locator1 = By.xpath("//div[@role='dialog' and contains(.,'"+SuiteUtility.accessSuiteUtility().getValue("Confirm")+"')]//input[@value='"+SuiteUtility.accessSuiteUtility().getValue("OK")+"' and @data-dojo-attach-point = 'okButton']");
			System.out.println(locator1);
			break;
		case "TESTPLAN_STAY_ON_THIS_PAGE": locator1 = By.xpath("//div[@role='dialog' and contains(.,'"+SuiteUtility.accessSuiteUtility().getValue("Confirm")+"')]//input[@value=\""+SuiteUtility.accessSuiteUtility().getValue("Stay On This Page")+"\" and @data-dojo-attach-point = 'cancelButton']");
			break;
		case "REPORT_ADD_BUTTON": locator1 = By.xpath("//span[@class='dijitReset dijitInline dijitButtonText' and text() = 'Add']");
			break;
		case "REPORT_NAME_TEXT": locator1 = By.xpath("//div[@role='dialog' and contains(.,'Add a new Report Template')]//input[@class='dijitReset dijitInputInner' and @type = 'text' and @value != 'Χ ']");
			break;
		case "REPORT_POPUP_ADD_BUTTON": locator1 = By.xpath("//div[@role='dialog' and contains(.,'Add a new Report Template')]//a[@class='setupformButton' and text() = 'Add']");
			break;
		case "BUTTON_NEXT": locator1 = By.xpath("//a[@data-dojo-attach-point='next']");
			break;
		case "VR_CONFIGURE_BUTTON": locator1 = By.xpath("//div[@title=\""+SuiteUtility.accessSuiteUtility().getValue("Other Actions")+"\" and @data-dojo-attach-point = 'otherConfigurationsBtn']");
			break;
		case "VR_GENERATE_TESTPLAN": locator1 = By.xpath("//span[ text()='"+SuiteUtility.accessSuiteUtility().getValue("Generate Test Plan")+"' and @data-dojo-attach-point = 'aGenerateTp']");
			break;
		case "VR_ENTER_TESTPLAN_POPUP": locator1 = By.xpath("//div[@role='dialog' and contains(.,'"+SuiteUtility.accessSuiteUtility().getValue("Generate Test Plan")+"')]//input[@class='dijitReset dijitInputInner' and @name = 'testplanname']");
			break;
		case "VR_GENERATE_POPUP_BUTTON": locator1 = By.xpath("//div[@role='dialog' and contains(.,'"+SuiteUtility.accessSuiteUtility().getValue("Generate Test Plan")+"')]//div[@data-dojo-attach-point = 'generateTpButton' and text() = '"+SuiteUtility.accessSuiteUtility().getValue("Generate")+"']");
			break;
		case "REFRESH_BUTTON": locator1 = By.xpath("//div[@class='sliderbutton round']");
			break;
		case "IGNORE_PATTERN_EDIT": locator1 = By.xpath("//button[@class='editBtnEnabled testplanBtnEnabled' and text() = 'Edit']");
			break;
		case "VR_IGNORE_ACTION": locator1 = By.xpath("//li[@data-dojo-attach-point='ignoreErrorOptions']//i[@class = 'fa fa-caret-down']"); 
			break;
		case "VR_RESTORE_ACTION": locator1 = By.xpath("//li[@data-dojo-attach-point='restoreErrorOptions']//i[@class = 'fa fa-caret-down']"); 
			break;
		case "GOTO_NEXT_PAGE_ICON": locator1 = By.cssSelector("span[aria-label='Go to next page']"); 
		    break;
		case "GOTO_PREVIOUS_PAGE_ICON": locator1 = By.cssSelector("span[aria-label='Go to previous page']");
			break;
		case "HEALTH_SMART_FOLDER" : locator1 = By.xpath("//table[@data-dojo-attach-point='Smart Folder']");
		    break;
		case "ADD_BUTTON": locator1 = By.xpath("//span[text()='Add']");
			break;
		case "ACTION_DETAILS" : locator1 = By.xpath("//table[@class='actionTable']");
	        break;
		case "Alert_TOOLTIP" : locator1 = By.xpath("//div[@data-dojo-attach-point='emailalerterrors']");
		    break;
			
		case "MINUSICON" : locator1 = By.xpath("//div[@class='wbMinusIcon']");
            break;		
		
		case "CURRENT_USER" : locator1 = By.xpath("//div[@class='currentUser']");
        break;
        
		case"MORE_OPTIONS" : locator1 = By.xpath("//img[contains(@src,'dots-three-vertical.png')]");
		break;
        
		case"BUTTON" : locator1 = By.xpath("//span[@class='dijitReset dijitInline dijitButtonNode']");
		break;
      
		default:
		}
		
		ArrayList<WebElement> elementslist = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(locator1);
		
		
		return elementslist;
	}
	
	
	public static WebElement getDisplayedElement(String xPathLogicalName){
		WebElement elem = null;
		
		for(WebElement elem1 : CommonUtility.getListOfElements(xPathLogicalName))
		{
			if(elem1.isDisplayed())
			{	
				//System.CURRENT_USERout.println("The Elem"+elem1.getTagName() +elem1.getAttribute("class"));
				elem=elem1;
				break;
			}
		}

		return elem;	
	}
}
