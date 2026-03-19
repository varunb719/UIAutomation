package com.interra.baton.guiDataBase;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;

public class TestplanSettingsOR {
	/*************
	 * 
	 * @param logicalname the name of the elment which has to be worked upon 
	 * @return
	 */
	public static WebElement getElement(String xPathLogicalName){
		WebElement elem = null;
		By locator1= null;
		
		switch(xPathLogicalName){
		
		//TESTPLANSETTINGS FOR SINGLE TEST PLAN
		case "RADIO_PARTIALVERIFICATION": locator1 = By.id("partialVerification");
			break;
		case "RADIO_SPOTCHECKING": locator1 = By.id("spotChecking");
			break;
		case "RADIO_PARTIALQUALITYANALYSIS": locator1 = By.id("selectiveQualityAnalysis");
			break;
		case "RADIO_PARTIALQUALITYANALYSIS_DIV": locator1 = By.xpath("//div[@widgetid='selectiveQualityAnalysis']");
			break;
		case "DESCRIPTION_SUMMARY" : locator1= By.xpath("//td[text()='Summary']//following::input[not(@readonly)]");
			break;
		
		//AUDIT LOGS
		case "ADVANCED_SEARCH_EXPAND": locator1= By.xpath("//div[./span[text()='Advanced Search']]");
			break;
		case "ADVANCED_SEARCH_FEATURENAME" : locator1= By.xpath("//input[@placeholder='Enter Item Name']");
			break;
		case "ADVANCED_SEARCHBUTTON" : locator1 = By.xpath("//a[text()='Search']");
			break;
		case "ADVANCED_SEARCH_COMPONENTNAME" : locator1= By.xpath("//input[@placeholder='Enter Component Name']");
			break;
		case "ADVANCED_SEARCH_SECTIONNAME" : locator1= By.xpath("//input[@placeholder='Enter Section Name']");
			break;
			
			
		//SUPPORTEDFORMATS
		case "MXF_FORMAT_CHECK" : locator1= By.xpath("//input[@essencename='QuickTimeVideo' and @container_fmt_name='MXF']");
			break;
			//button
		case "SAVE_SUPPORTEDFORMATS": locator1= By.xpath("//input[@value='Save Supported Formats']");
			break;
		case "SAVE_SUPPORTEDFORMATS_New": locator1= By.xpath("//input[@value='Save Changes']");
		break;
		case "VIDEO_FORMATS_TAB": locator1 = By.xpath("//span[text()='Elementary Video Formats']");
			break;
		case "MPEG2FormatVideo": locator1 = By.name("MPEG2Video");
			break;
		//conformance checks
			
		case "CONFORMANCE_CHECKS_CHECK": locator1 = By.xpath("//td[@id='ConformanceChecks']//input");
			break;
			
		case "OverrideConformanceChecks": locator1 = By.xpath("//tr[@nameofnode='OverrideConformanceChecks']");
			break;
			
		case "OverRideConformanceChecks_Format_Dropdown" : locator1 = By.xpath("//select[@name='format']");
			break;
			
		case "OverrideConformanceChecks_ExpandChecks":locator1=By.xpath("//select[@name='format']//following::div[contains(@class,'dijitDownArrowButton')]");
			break;
			
		case "CommonSettings_Header": locator1 = By.xpath("//span[text()='Common settings']");
			break;
		
		case "HDRVideoSettings_TransferCharacteristics": locator1 = By.xpath("//span[text()='HLG' or text()='SMPTE-2084(PQ)' or text()='As encoded']//ancestor::table[1]");
			break;
			
		case "TestPlanSummary" : locator1 = By.xpath("//input[@name='testPlanSummary']");
			break;
			
		case "TestPlanDetails" : locator1 = By.xpath("//div[@contenteditable='true']");
			break;
			
		case "AllFormatTestPlanDotsThree" : locator1 = By.xpath("//a[text()='AllFormatTestPlan']/../../..//img[contains(@src,'dots-three')]");
			break;
			
		case "TestPlanDescription" : locator1 = By.xpath("//span[text()='See Description']");
			break;
			
		case "SeeDescriptionPopUp" : locator1 = By.xpath("//div[@class='dijitDialogPaneContent']");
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
		By locator1= null;
		
		switch(xPathLogicalName){
		
		case "BTN_SCHEDULE_FILE": locator1 = By.xpath("//span[text()='Schedule File']");
			break;
		case "MXF_FORMAT_CHECK" : locator1= By.xpath("//input[@essencename='QuickTimeVideo' and @container_fmt_name='MXF']");
			break;
		
		default:
		}
		
		ArrayList<WebElement> elementslist = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(locator1);
		
		
		return elementslist;
	}
	
	public static WebElement getDisplayedElement(String xPathLogicalName){
		WebElement elem = null;
		
		for(WebElement elem1 : TestplanSettingsOR.getListOfElements(xPathLogicalName))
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
