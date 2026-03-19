package com.interra.baton.guiDataBase;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class MonitorTaskOR {

	public static By locator1 = null;
	/*************
	 * 
	 * @param logicalname the name of the element which has to be worked upon 
	 * @return
	 */

	public static WebElement getElement(String xPathLogicalName){
		WebElement elem = null;

		switch(xPathLogicalName){
		
		//case"CONFIG_ICON" : locator1 = By.xpath("//img[contains(@src,'configicon.png')]");
			//break;
		
		case"CONFIG_ICON" : locator1 = By.xpath("//span[contains(@data-dojo-attach-point,'configColumns')]");
		break;
			
		case"MORE_OPTIONS" : locator1 = By.xpath("//div[contains(@class,'dots-three-vertical')]");
		break;
		
		case"CAPTIONS/SUBTITLES_DATA" : locator1 = By.xpath("//span[text()='"+SuiteUtility.accessSuiteUtility().getValue("Captions/Subtitles Data")+"']");
		break;
		
		case"ADMIN_ACTION" : locator1 = By.xpath("//span[@title='Administrative Actions']");
		break;
		
		case"OK_BUTTON" : locator1 = By.xpath("//input[@value='OK']");
		break;
		
		case"SEARCH_BUTTON" : locator1 = By.xpath("//div[@data-dojo-attach-point='buttons']//a[text()='"+SuiteUtility.accessSuiteUtility().getValue("Search")+"']");
		break;
		
		case "MONITOR_PLUSICON": locator1 = By.cssSelector("div[data-dojo-attach-point='widgetsbox'] div[class='wbPlusIcon']");
		break;
		case "PROGRESS_IMAGE": locator1 = By.xpath("//img[contains(@src,'progress')]");
		break;
		
		case "ACTION_DETAILS_NEW" : locator1 = By.xpath("//div[@class='actions']");
		break;
		case "TASK_STATUS" : locator1 = By.xpath("//img[@class='task_status']");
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
		
//		case "MOVETOCURRENTCOLS_BUTTON" : locator1 = By.xpath("//img[contains(@src,'next_orange.png')]");
//			break;
		case "MOVETOCURRENTCOLS_BUTTON" : locator1 = By.xpath("//div[contains(@class,'task_right_move')]");
		break;
//		case "MOVETOAVAILABLECOLS_BUTTON" : locator1 = By.xpath("//img[contains(@src,'prev_orange.png')]");
//			break;
		case "MOVETOAVAILABLECOLS_BUTTON" : locator1 = By.xpath("//div[contains(@class,'task_left_move')]");
		break;
			
		case "CANCEL_ALL_TASKS" : locator1 = By.xpath("//span[text()='Cancel All Tasks In Queue']");
		break;
		
		case "RESCHEDULE_ALL_CANCELLED_TASKS" : locator1 = By.xpath("//span[text()='Reschedule All Cancelled Tasks']");
		break;
		
		case "ACTION_DETAILS" : locator1 = By.xpath("//span[text()='Action Details']");
		break;
		
		case "EXECUTE_POST_QC" : locator1 = By.xpath("//span[text()='Execute Post QC Actions']");
		break;
		
		case "CANCEL" : locator1 = By.xpath("//span[@title='Cancel']");
		break;
		
		case "ACTION_DETAILS_NEW" : locator1 = By.xpath("//div[@class='actions']");
		break;
		
		default:
		}

		ArrayList<WebElement> elementslist = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(locator1);


		return elementslist;
	}

	public static WebElement getDisplayedElement(String xPathLogicalName){
		WebElement elem = null;

		for(WebElement elem1 : MonitorTaskOR.getListOfElements(xPathLogicalName))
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
