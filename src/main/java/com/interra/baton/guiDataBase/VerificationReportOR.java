package com.interra.baton.guiDataBase;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class VerificationReportOR {
	public static By locator1 = null;
	/*************
	 * 
	 * @param logicalname the name of the element which has to be worked upon 
	 * @return
	 */

	public static WebElement getElement(String xPathLogicalName){
		WebElement elem = null;

		switch(xPathLogicalName){

		case "NEXT_ICON": locator1 = By.xpath("//img[contains(@data-dojo-attach-point,'nextImg')]");
		break;
		
		case "TEXT": locator1 = By.xpath("//div[@data-dojo-attach-point='thumbnailPane']//div[@data-dojo-attach-point='text']");
		break;
		
		case "TASK_ACTION": locator1 = By.xpath("//div[@title='Task Actions Detail']");
		break;
		
		case "Error_Tab": locator1 = By.xpath("//div[@title='"+SuiteUtility.accessSuiteUtility().getValue("\"Errors\"")+"']");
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

		case "ERROR_DESCRIPTION": locator1 = By.xpath("//img[contains(@src,'thumbnail')]//following::span[1]");
		break;
		
		case "ERROR_THUMBNAIL": locator1 = By.xpath("//img[contains(@src,'thumbnail')]");
		break;
		
		case "CANCEL" : locator1 = By.xpath("//span[@title='Cancel']");
		break;
		
		case "EXECUTE_POST_QC" : locator1 = By.xpath("//span[text()='Execute Post QC Actions']");
		break;

		case "COMMENT_DELETE" : locator1 = By.xpath("//span[contains(text(),'Delete')]");
		break;
		
		default:
		}

		ArrayList<WebElement> elementslist = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(locator1);


		return elementslist;
	}

	public static WebElement getDisplayedElement(String xPathLogicalName){
		WebElement elem = null;

		for(WebElement elem1 : VerificationReportOR.getListOfElements(xPathLogicalName))
		{
			if(elem1.isDisplayed())
			{	
				//System.out.println("The Elem"+elem1.getTagName() +elem1.getAttribute("class"));
				elem = elem1;
				break;
			}
		}

		return elem;	
	}
}
