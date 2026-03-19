package com.interra.baton.guiDataBase;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.sustainableLib.Browser;

public class HomeOR {
	/*************
	 * 
	 * @param logicalname the name of the elment which has to be worked upon 
	 * @return
	 */
	public static WebElement getElement(String xPathLogicalName){
		WebElement elem = null;
		By locator1= null;
		
		switch(xPathLogicalName){
		
		case "": locator1 = By.xpath("");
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
		
		case "MYPREFRENCES": locator1 = By.xpath("//span[@data-dojo-attach-point='mypreftext']");
		break;
		
		case "DROPDOWN": locator1 = By.xpath("//div[@data-dojo-attach-point='dropDownButton']");
		break;
		
		default:
		}
		
		ArrayList<WebElement> elementslist = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(locator1);
		
		
		return elementslist;
	}
	
	public static WebElement getDisplayedElement(String xPathLogicalName){
		WebElement elem = null;
		
		for(WebElement elem1 : HomeOR.getListOfElements(xPathLogicalName))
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
