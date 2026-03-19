package com.interra.baton.guiDataBase;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;

public class FolderOR {
	
	/*************
	 * 
	 * @param logicalname the name of the elment which has to be worked upon 
	 * @return
	 */
	public static WebElement getElement(String xPathLogicalName){
		WebElement elem = null;
		By locator1= null;
		
		switch(xPathLogicalName){
		
		
//		case "EXPLORE_LOCATION_FIELD": locator1 = By.cssSelector("div[title='Click to explore registered locations']");
//			break;
			
		case "NEW_EXPLORE_LOCATION_FIELD": locator1 = By.cssSelector("input[class='newexploreinput']");
		break;
		case "BTN_RegisterAsSmartFolder": locator1 = By.xpath("//div[@data-dojo-attach-point='RegisterBtn']");
		break;
		case "BTN_DeRegisterAsSmartFolder": locator1 = By.xpath("//div[@data-dojo-attach-point='DeRegisterBtn']");
		break;
		case "BatonNavigationBar": locator1 = By.xpath("//div[@title='Click to explore registered locations']");
		break;
		case "INPUT_BatonNavigationBar": locator1 = By.xpath("//input[contains(@class,'newexploreinput')]");
		break;
		case "IGNOREDFILE_LABELS": locator1 = By.xpath("//lable");
		break;
		case "NO_FILES_FOUND": locator1= By.xpath("//div[text()='No files found.']");
		break;
		case "ADD_ASSET": locator1 = By.xpath("//span[text()='Add Asset']");
		break;
		case "ARROW_ICON": locator1 = By.xpath("//span[@class ='arrowicon']");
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
		
		case "OVERSELECT": locator1 = By.xpath("//div[@class='overSelect']");
			break;
		default:
		}
		
		ArrayList<WebElement> elementslist = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(locator1);
		
		
		return elementslist;
	}
	
	public static WebElement getDisplayedElement(String xPathLogicalName){
		WebElement elem = null;
		
		for(WebElement elem1 : FolderOR.getListOfElements(xPathLogicalName))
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
