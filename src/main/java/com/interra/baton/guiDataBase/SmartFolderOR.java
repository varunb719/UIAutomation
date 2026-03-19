package com.interra.baton.guiDataBase;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;

public class SmartFolderOR {
	
	public static By locator1= null;
	/*************
	 * 
	 * @param logicalname the name of the elment which has to be worked upon 
	 * @return
	 */
	public static WebElement getElement(String xPathLogicalName){
		WebElement elem = null;
		
		switch(xPathLogicalName){
		
		case "INPUT_IMPORT_SF": locator1 = By.cssSelector("input[type='file']");
		break;
		case "FOLDERS": locator1 = By.xpath("//span[text()='FOLDERS']");
			break;
		case "BatonNavigationBar": locator1 = By.xpath("//div[@title='Click to explore registered locations']");
			break;
		case "INPUT_BatonNavigationBar": locator1 = By.xpath("//input[contains(@class,'newexploreinput')]");
			break;
		case "PAGE_LOADING": locator1 = By.xpath("//div[@class='loading']");
			break;
		case "INPUT_SmartFolderName": locator1 = By.xpath("//input[@data-dojo-attach-point='sfNameText']");
			break;
		case "INPUT_VirtualSmartFolderName": locator1 = By.xpath("//input[@data-dojo-attach-point='name']");
		break;
		case "INPUT_VirtualSmartFolderName_CLONE": locator1 = By.xpath("//input[@data-dojo-attach-point='sfCopyNameText']");
		break;
		case "INPUT_SmartFolderDescription": locator1 = By.xpath("//textarea[@data-dojo-attach-point='sfDescText']");
			break;
		case "INPUT_SmartFolderDescription_CLONE": locator1 = By.xpath("//textarea[@data-dojo-attach-point='sfCopyDescText']");
		break;
		case "INPUT_VirtualSmartFolderDescription": locator1 = By.xpath("//textarea[@data-dojo-attach-point='description']");
		break;
		case "CHECK_SmartFolderConfigureLater": locator1 = By.xpath("//label[text()='Configure later']");
			break;
		case "BTN_SmartFolderConinue": locator1 = By.xpath("//input[@data-dojo-attach-point='wizardsubmit']");
			break;
		case "VirtualSmartFolderCOPY": locator1 = By.xpath("//input[@data-dojo-attach-point='copywizardsubmit']");
		break;
		case "USERIMAGE": locator1 = By.xpath("//img[contains(@src,'UserProfile.png')]");
			break;
		case "TOOLTIP": locator1 = By.xpath("//div[contains(@class,'dijitTooltipContainer')]");
			break;
			
		case "CHECK_BEFORE_NAME_HEADER": locator1 = By.xpath("//th[contains(text(),'Name')]//preceding-sibling::th//input");
			break;
		case "BTN_DELETESMARTFOLDER": locator1 = By.xpath("//button[@data-dojo-attach-point='deleteSmartFolderButton']");
			break;
			
		//button next to verify button to expand option to profile test plan
		case "ARROW_FOR_PROFILE_BUTTON": locator1 = By.xpath("//span[@data-dojo-attach-point='arrowBtnDom']");
			break;
			
		//button to profile test plan
			
		case "PROFILE_FILE": locator1 = By.xpath("//li[@data-dojo-attach-point='profileBtnDom']");
			break;
		//button for profile generation on popup
		case "GENERATE": locator1 = By.xpath("//li[@data-dojo-attach-point='profileBtnDom']");
		break;
		case "COVENTIONTEXTFIELD": locator1 = By.cssSelector("input[name='convention']");
		break;
		case "RESUMEWATCHING": locator1 = By.cssSelector("button[name='resume']");
		break;
		case "VERIFY_EXISTING_FILE": locator1 = By.cssSelector("label[for='verifyExisting']");
		break;
		case "VERIFY_NEW_FILE": locator1 = By.cssSelector("label[for='verifyNew']");
		break;
		case "RESUME_BUTTON_ONPOPUP": locator1 = By.cssSelector("input[value='Resume']");
		break;
//		case "ADDFILTERBUTTON": locator1 = By.cssSelector("button[data-dojo-attach-point='addFilterButton']");
//		break;
//		case "DEFAULTACTIONBUTTON": locator1 = By.cssSelector("button[data-dojo-attach-point='addDefaultButton']");
//		break;
		case "PLUSICON_DEFAULTACTIONS": locator1 = By.cssSelector("div[data-dojo-attach-point='actionswidgetdom'] div[class='wbPlusIcon']");
		break;
		case "PLUSICON_CRITERIA_ADVANCEMODE": locator1 = By.cssSelector("div[data-dojo-attach-point='criteriawidgetdom'] div[class='wbPlusIcon']");
		break;
		case "PLUSICON_PERFORMTHESEACTION_ADVANCEMODE": locator1 = By.cssSelector("div[data-dojo-attach-point='actionswidgetdom'] div[class='wbPlusIcon']");
		break;
		case "SMARTFOLDER_EDIT_PERFORMACTION": locator1 = By.xpath("//div[@data-dojo-attach-point='actionswidgetdom']");
		break;
		case "SMARTFOLDER_EDIT_ACTION_WIDGETTABLE": locator1 = By.xpath("//div[@data-dojo-attach-point='actionswidgetdom']//table[@data-dojo-attach-point='widgetstable']");
		break;
		case "SMART_MENU": locator1 = By.xpath("//nav[@class='smart-menu']");
		break;
		case "SMART_MENU_SETTINGS": locator1 = By.xpath("//div[@data-dojo-attach-point='settingsBtn']");
		break;
		case "SMART_MENU_ACTIVITYLOGS": locator1 = By.xpath("//div[@data-dojo-attach-point='logsBtn']");
		break;
		case "SMART_MENU_EXPLORER": locator1 = By.xpath("//div[@data-dojo-attach-point='exploreBtn']");
		break;
		
		case "WITH_FILE_LABEL": locator1 = By.xpath("//label[@data-dojo-attach-point='withfilechecklabel']");
		break;
		
		case "OVERSELECT_CSS": locator1 = By.cssSelector("div[class='overSelect']");
		break;
		case "BROWSETESTPLAN_DEFAULTACTION": locator1 = By.cssSelector("input[data-dojo-attach-point='browseBtn']");
		break;
		case "MOVEPLACEHOLDER_DEFAULTACTION": locator1 = By.cssSelector("input[placeholder='Move file to...']");
		break;
		case "MOVEPLACEHOLDER_CHOOSE_DEFAULTACTION": locator1 = By.xpath("//input[@placeholder='Move file to...']//following::input[@value='Choose']");
		break;
		case "COPYPLACEHOLDER_DEFAULTACTION": locator1 = By.cssSelector("input[placeholder='Copy file to...']");
		break;
		case "COPYREPORTPLACEHOLDER_DEFAULTACTION": locator1 = By.xpath("//input[@placeholder='Copy file to...']//following::input[@value='Choose']");
		break;
		case "EXECUTIONTIMEOUT_EXECUTESCRIPT": locator1 = By.xpath("//input[@data-dojo-attach-point='executiontimeout']");
		break;
		case "EXECUTIONPATH_EXECUTESCRIPT": locator1 = By.xpath("//input[@data-dojo-attach-point='scriptpath']");
		break;
		case "SCRIPTARGUMENTS_EXECUTESCRIPT": locator1 = By.xpath("//input[@data-dojo-attach-point='scriptarguments']");
		break;
		case "CORRECT_DEFAULTACTION": locator1 = By.cssSelector("input[placeholder='Copy corrected content to..']");
		break;
		case "TOEMAILALERT": locator1 = By.cssSelector("input[data-dojo-attach-point='toemailaddresstext']");
		break;
		case "CCEMAILALERT": locator1 = By.cssSelector("input[data-dojo-attach-point='ccemailaddresstext']");
		break;
		case "TCPADDRESS": locator1 = By.cssSelector("input[data-dojo-attach-point='tcpaddresstext']");
		break;
		case "TCPPORT": locator1 = By.cssSelector("input[data-dojo-attach-point='tcpporttext']");
		break;
		case "UDPADDRESS": locator1 = By.cssSelector("input[data-dojo-attach-point='udpaddresstext']");
		break;
		case "UDPPORT": locator1 = By.cssSelector("input[data-dojo-attach-point='udpporttext']");
		break;
		case "HTTPADDRESS": locator1 = By.cssSelector("input[data-dojo-attach-point='httpaddresstext']");
		break;
		
		case "SAVEQUARANTINE": locator1 = By.cssSelector("label[for='savequarantine']");
		break;
		
		case "SAVEPLAYOUT": locator1 = By.cssSelector("label[for='saveplayout']");
		break;
		
		case "QURANTINEIPNUTBOX": locator1 = By.cssSelector("div[data-dojo-attach-point='editpostqcquarantine'] input[data-dojo-attach-point='inputBox']");
		break;
		
		case "QURANTINECHOOSE": locator1 = By.cssSelector("div[data-dojo-attach-point='editpostqcquarantine'] input[value='Choose']");
		break;
		
		case "PLAYOUTIPNUTBOX": locator1 = By.cssSelector("div[data-dojo-attach-point='editpostqcplayout'] input[data-dojo-attach-point='inputBox']");
		break;
		
		case "PLAYOUTCHOOSE": locator1 = By.cssSelector("div[data-dojo-attach-point='editpostqcplayout'] input[value='Choose']");
		break;
		
		case "PLUSICON_ALERTS_BASIC_SMARTFOLDER": locator1 = By.cssSelector("div[data-dojo-attach-point='editpostqcalerts'] div[class='wbPlusIcon']");
		break;
		case "VERIFY_BUTTON": locator1= By.xpath("//span[@data-dojo-attach-point='verifyBtnDom']");
			break;
		case "VIRTUALSMARTFOLDER_REGISTER": locator1= By.xpath("//input[@data-dojo-attach-point='registerVsf']");
		break;
		
		case "MediaContentCheckBox": locator1= By.xpath("//label[contains(text(), 'Media content')]");
		break;
		
		case "RelatedFiletextField": locator1= By.xpath("//input[@name = 'auxfiles']");
		break;
		
		case "ForFiletextField": locator1= By.xpath("//input[@name = 'file']");
		break;
		case "PlusIconRelatedSetting": locator1= By.xpath("//div[@class = 'auxFileSF']//span[contains(@class,'plusIcon')]");
		break;
		case "CriteriaSection": locator1= By.xpath("//table[@data-dojo-attach-point='widgetstable']//tr[1]//select[@data-dojo-attach-point='categorydom']");
		break;
		case "CriteriaSectionvideoTrack": locator1= By.xpath("//table[@data-dojo-attach-point='widgetstable']//tr[1]//select[@data-dojo-attach-point='subcategorydom']");
		break;
		
		
			
		
		default:
			locator1= null;
		}
		
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(locator1);
		return elem;
	}
	
	
	public static ArrayList<WebElement> getListOfElements(String xPathLogicalName){
		WebElement elem = null;
//		By locator1= null;
		
		switch(xPathLogicalName){
		
		case "OVERSELECT": locator1 = By.xpath("//div[@class='overSelect']");
			break;
			
		case "OVERSELECT_ActionWidget": locator1 = By.xpath("//div[@data-dojo-attach-point = 'actiontypewidget']//div[@class='overSelect']");
		break;
			
		case "OVERSELECT_CSS": locator1 = By.cssSelector("div[class='overSelect']");
		break;
		case "MULTIPLELABELS": locator1 = By.xpath("//div[@class='checkboxes']//label");
		break;
		case "FILENAMECONVENTIONBUTTON": locator1 = By.cssSelector("input[value='Choose']");
		break;
		case "OKBUTTON": locator1 = By.cssSelector("input[value='OK']");
		break;
		case "COVENTIONTEXTFIELD": locator1 = By.cssSelector("input[name='convention']");
		break;
		case "IGNORESUBFOLDER": locator1 = By.cssSelector("input[data-dojo-attach-point='editignoresubfolderlevel']");
		break;
		case "TOGGGLESWITCH": locator1 = By.cssSelector("div[title = 'Allowed']");
		break;
		case "AdvanceSettingFields": locator1 = By.xpath("//span[text()='Advanced Settings']//following::table//th");
		break;
		case "Eyeballqconfirmationpopup": locator1= By.xpath("//div[@class = 'dijitDialog dlgCommonVR dlgMsgBox']//div[@data-dojo-attach-point='containerNode']");
		break;
		
		default:
		}
		
		ArrayList<WebElement> elementslist = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(locator1);
		
		
		return elementslist;
	}
	
	public static WebElement getDisplayedElement(String xPathLogicalName){
		WebElement elem = null;
		
		for(WebElement elem1 : SmartFolderOR.getListOfElements(xPathLogicalName))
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
