package com.interra.baton.guiDataBase;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class AccountsOR {
	/*************
	 * 
	 * @param logicalname the name of the elment which has to be worked upon 
	 * @return
	 */
	public static WebElement getElement(String xPathLogicalName){
		WebElement elem = null;
		By locator1= null;
		
		switch(xPathLogicalName){
			
		case "VIEWERROLESLIDDERBUTTON": locator1 = By.xpath("//td[text()='Assign Viewer role as default role ']//following::td//div[@class='sliderbutton_sf round']");
		break;
		
		case "ENABLEGROUPSETTING": locator1 = By.xpath("//td[text()='Enable group setting']//following::td//div[@class='sliderbutton_sf round']");
		break;
		
		case "INPUT_SEARCH_BAR": locator1 = By.xpath("//input[@placeholder='Search']");
		break;
		
		case"ACTIVATE_BUTTON" : locator1 = By.xpath("//button[contains(text(),'Activate')]");
		break;
		
		case "LEFT_BAR" : locator1 = By.xpath("//nav[@data-dojo-attach-point='leftBar']");
		break;
				
		
		default:
		}
		
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(locator1);
		return elem;
	}
	
	
	public static ArrayList<WebElement> getListOfElements(String xPathLogicalName){
		WebElement elem = null;
		By locator1= null;
		
		switch(xPathLogicalName){
		
		case "USERORGROUPNAMES": locator1 = By.xpath("//div[@data-dojo-attach-point='content']//a");
			break;
			
		case "USERADDICON": locator1 = By.xpath("//table[@data-dojo-attach-point='ldapUserSettings']//td[text()='Search Base *']//following-sibling::td//div[@class='wbPlusIcon']");
		break;
		
		case "GROUPADDICON": locator1 = By.xpath("//table[@data-dojo-attach-point='ldapGroupSettings']//td[text()='Search Base *']//following-sibling::td//div[@class='wbPlusIcon']");
		break;
		
		case "USERMINUSICON": locator1 = By.xpath("//table[@data-dojo-attach-point='ldapUserSettings']//td[text()='Search Base *']//following-sibling::td//div[@class='wbMinusIcon']");
		break;
		
		case "GROUPMINUSICON": locator1 = By.xpath("//table[@data-dojo-attach-point='ldapGroupSettings']//td[text()='Search Base *']//following-sibling::td//div[@class='wbMinusIcon']");
		break;
		
		
		case "USER_HEADER" : locator1 = By.xpath("//div[@data-dojo-attach-point='content']//th");
        break;
		
		case "GROUP_MESSAGE" : locator1 = By.xpath("//div[contains(text(),'No group registered')]");
        break;
        
		case "LDAP_MESSAGE" : locator1 = By.xpath("//div[contains(text(),'There is no LDAP Server registered')]");
        break;
        
		case "ADD_GROUP" : locator1 = By.xpath("//input[@data-dojo-attach-point='addBtn']");
        break;
        
		case "ClickOnMasterToggleBar": locator1 = By.xpath("//div[@class='sliderbuttonPerm_sf unsetState round']");
		break;
		
		case "ToggleBarState": locator1 = By.xpath("//div[@class='sliderbuttonPerm_sf unsetState round']");
		break;
        
		case "AllToggleBar" : locator1 = By.xpath("//div[@class='sliderbuttonPerm_sf round']");
		break;
		
		case "MasterToggle" : locator1 = By.xpath("//div[@aria-labelledby='userPermissionContainer_tablist_dijit_layout_ContentPane_0']//div[@class='sliderbuttonPerm_sf round']");
		break;
		
		case "SingleToggleBar": locator1 = By.xpath("//td[@class='checkfield']//div[@class='sliderbuttonPerm_sf round' and @title='Denied']");
		break;
		
		case "OWNER_COLUMN": locator1 = By.xpath("//div[@data-dojo-attach-point='contentPage']//following::table[@role='presentation']//td[3]']");
		break;
		
		case "OWNER_LIST": locator1 = By.xpath("//tr[@data-dojo-attach-point='focusNode']//td[2]");
		break;
		
		case "ResourceOwnerShip_VSF": locator1 = By.xpath("//nav[@data-dojo-attach-point='leftBar']//tr[@data-dojo-attach-point='VSfRow']//div[@data-dojo-attach-point='VirtualFolderBtn']");
		break;
		
		case "ResourceOwnerShip_SF": locator1 = By.xpath("//nav[@data-dojo-attach-point='leftBar']//tr[@data-dojo-attach-point='SfRow']//div[@data-dojo-attach-point='SmartFolderBtn']");
		break;
		
		default:
		}
		ArrayList<WebElement> elementslist = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(locator1);
		
		
		return elementslist;
	}
	
	public static WebElement getDisplayedElement(String xPathLogicalName){
		WebElement elem = null;
		
		for(WebElement elem1 : AccountsOR.getListOfElements(xPathLogicalName))
		{
			if(elem1.isDisplayed())
			{	
				//System.out.println("The Elem"+elem1.getTagName() +elem1.getAttribute("class"));
				elem=elem1;
				break;
			}
		}

		return elem;	
	}

}
