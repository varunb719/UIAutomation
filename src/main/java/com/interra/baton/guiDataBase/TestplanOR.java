package com.interra.baton.guiDataBase;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;

public class TestplanOR {

	public static By locator1 = null;
	/*************
	 * 
	 * @param logicalname the name of the element which has to be worked upon 
	 * @return
	 */

	public static WebElement getElement(String xPathLogicalName){
		WebElement elem = null;

		switch(xPathLogicalName){
		
		case "ADVANCE_BUTTON":  locator1 = By.xpath("//span[@data-dojo-attach-point='advanceControl']");
		break;
		
		
		case "BTN_SCHEDULE_FILE": locator1 = By.xpath("//span[text()='Schedule File']");
		break;
		case "BTN_BATON_HEALTH": locator1 = By.xpath("//img[@data-dojo-attach-point='batonhealth']");
		break;
		case "BTN_GETTING_STARTED": locator1 = By.xpath("//span[@title='Getting Started']");
		break;	
		case "IMG_BATON_HELP": locator1 = By.xpath("//img[@title='Getting Started']");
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
		case "TOOLTIP1": locator1 = By.xpath("//div[contains(@class,'v-tooltip__content')]");
		break;
		case "ROWS_PER_PAGE": locator1 = By.cssSelector("select[aria-label='Number of rows per page']");
		break;
		case "200rowsperpage": locator1 = By.xpath("//select[@aria-label='Number of rows per page']//option[@value='200']");
		break;
		case "50rowsperpage": locator1 = By.xpath("//select[@aria-label='Number of rows per page']//option[@value='50']");
		break;
		case "TESTPLAN_LISTOFTABS": locator1 = By.xpath("//div[@id='groupTabs_tablist']");
		break;
		case "TESTPLAN_SECTION" : locator1 = By.xpath("//div[@data-dojo-attach-point='firstColumn']");
		break;
		case "CLICKONLABEL" : locator1 = By.xpath("//label[contains(text(),'Stay on Current Page')]");
		break;
		case "IMGTAGMANAGE" : locator1 = By.xpath("//div[@title='Manage Tags']");
		break;
		case "EDITCRITERIA" : locator1 = By.xpath("//div[@alt='edit']");
		break;

		//THIRD PABE ELEMENTS

		case "MULTI_SEVERITY_BOX": locator1= By.xpath("//div[@data-dojo-attach-point='thirdColumn']//div[@class='multipleSeverityBox']");
		break;

		//alternative add button
		case "ALT_ADD_BUTTON": locator1= By.xpath("//div[@data-dojo-attach-point='thirdColumn']//div[@title='Add']");
		break;
		case "RELATED_SETTINGS" : locator1 = By.xpath("//div[@data-dojo-attach-point='thirdColumn']//span[text()='Related Settings']");
		break;
		case "THIRD_PANE_CHECK_ROW": locator1= By.xpath("//div[@data-dojo-attach-point='thirdColumn']//tr");
		break;
		case "LOG_TAB": locator1 = By.xpath("//div[@data-dojo-attach-point='thirdColumn']//span[text()='Log']");
		break;
		case "CHECK_TAB": locator1 = By.xpath("//div[@data-dojo-attach-point='thirdColumn']//span[text()='Check']");
		break;
		case "SAVE_CHANGES_BUTTON" : locator1= By.xpath("//input[@data-dojo-attach-point='saveChangesButton']");
		break;
		case "COPY_FROM_BUTTON" : locator1 = By.xpath("//input[@value='Copy From']");
		break;
		case "SAVE_AS_BUTTON" : locator1 = By.xpath("//input[@value='Save As']");
		break;
		case "TABLE_COLUMN_LAST_ADDED": locator1 = By.xpath("//div[@data-dojo-attach-point='testplansList']//th[contains(@class,'lastUpdated')]");
		break;

		//IMPORT TEST PLAN POPUP OBJECTS	
		case "CHOOSE_FILES": locator1 = By.xpath("//input[@type='file' and contains(@name,'uploaded_files')]");	
		break;
		
		case "CHOOSE_FILES_9_0": locator1 = By.xpath("//input[@type='file' and contains(@name,'uploadedFiles')]");	
		break;
		
		//button for import on import test plan popup
		case "IMPORT_POPUP_BUTTON": locator1= By.xpath("//input[@data-dojo-attach-point='importButton']");
		break;

		//link for selecting languages in third column 
		case "SELECT_LANGUAGE": locator1= By.xpath("//span[@itemname='AudioLanguage' and @componentname='DetectedLanguage']");
		break;
		//button > stay on this page.. to stay on current page ater import profile etc
		case "STAYONTHISPAGE" : locator1 = By.xpath("//input[@value='Stay On This Page']");
		break;
		//label in the menu with other test plan segments
		case "TEST_PLAN_SETTINGS_LABEL": locator1 = By.xpath("//span[text()='Test Plan Settings']");
		break;

		//second pane for all checks
		case "SECOND_PANE": locator1 =  By.xpath("//div[@data-dojo-attach-point='secondColumn']");
		break;

		case "THIRD_PANE": locator1= By.xpath("//div[@data-dojo-attach-point='thirdColumn']");
		break;
		//testplan tab description values
		case "TESTPLAN_DESCRIPTION_SUMMARY": locator1 = By.xpath("//label[text()='Summary:']//following::input[not(@readonly)]");
		break;

		case "TESTPLAN_DESCRIPTION_COMMENTS": locator1 = By.xpath("//div[@id='dijitEditorBody']");
		break;

		case "SAMPLE_SECTION": locator1 = By.xpath("//a[text()='Sample Section']");
		break;

		//add button - on conformance check page
		case "ADD": locator1 = By.xpath("//span[text()='Add']");
		break;

		//Search Button on Conformance Page in left Pane
		case "Conformance_Search_Left": locator1 = By.xpath("//div[@data-dojo-attach-point='searchBtn']");
		break;
		
		//Search Button on Conformance Page at right side
//		case "Conformance_Search_Right": locator1 = By.xpath("//div[@class='setupBtn']//span[text()='Search']");
		case "Conformance_Search_Right": locator1 = By.xpath("//button[@class='testplanBtnEnabled']//div[text()='Search']");
		break;

		///////////////////////////////						EYEBALL QC CHECK ADD POPUP OBJECTS

		case "EYEBALL_QC_TYPE":locator1 = By.xpath("//td[text()='Type *']//following::span[@role='option']");
		break;
		case "EYEBALL_QC_NAME":locator1 = By.xpath("//td[text()='Name *']//following::input[not(@readonly)]");
		break;
		case "EYEBALL_QC_LABEL":locator1 = By.xpath("//td[text()='Label *']//following::input[not(@readonly)]");
		break;
		case "EYEBALL_QC_DESCRIPTION":locator1 = By.xpath("//td[text()='Description']//following::textarea");
		break;
		case "BUTTON_ADD": locator1 = By.xpath("//a[@data-dojo-attach-point='add']");
		break;


		case "ALERT_MENU_POPUP": locator1 = By.xpath("//div[@class='dijitPopup dijitMenuPopup']");
		break;
		//Flat view objects of test plan... 
		case "FLAT_VIEW": locator1 = By.xpath("//div[@data-dojo-attach-point='flatViewNode']");
		break;

		case "EXPAND_ALL": locator1= By.xpath("//span[@title='Expand All']");
		break;
		case "COLLAPSE_ALL": locator1 = By.xpath("//span[@title='Collapse All']");
		break;

		case "TESTPLAN_VERSION_COMMENT": locator1 = By.xpath("//input[@data-dojo-attach-point='commentBox']"); 
		break;
		case "TESTPLAN_SAVE_NEW_VERSION": locator1 = By.xpath("//input[@value='Save new version']");
		break;

		case "ALL_AUDIT_LOGS": locator1 = By.xpath("//div[contains(@class,'dgrid_testplanAuditLogs')]");
		break;


		case "CONFORMANCE_CHECK_ID": locator1 = By.xpath("//*[text()='Check ID']//following::input[not(@readonly)]");
		break;	

		case "TEST_IMAGES_LOGOIMAGES": locator1 = By.xpath("//table[@data-dojo-attach-point='imagesTable']//div[text()='Logo Images']");
		break;

		//VAST
		case "CHOOSEFILES_VENDORFILES": locator1 = By.xpath("//input[@type='file' and contains(@name,'vendorFile')]");
		break;

		case "OK_BUTTON": locator1 = By.xpath("//input[@data-dojo-attach-point='okButton']");
		break;

		case "CANCEL_BUTTON": locator1 = By.xpath("//input[@data-dojo-attach-point='cancelButton']");
		break;

		case "SELECT_ALLVENDORS": locator1 = By.xpath("//th[text()='Vendor Name']//preceding::input[1]");
		break;

		case "CREATENEWCRITERA": locator1 = By.xpath("//input[@value='Create New Criteria']");
		break;

		//CRITERIA

		case "CRITERIA_BITRATE" : locator1= By.xpath("//input[@name='m3u8bitrate']");
		break;

		case "IMPORT_OVERWRITE_TP_CHECK": locator1 = By.xpath("//input[@name='ImportTestPlanForm.overwriteFiles']");
		break;

		//WORDLIST

		case "DELIMITER" : locator1 = By.xpath("//select[@data-dojo-attach-point='delimiter']");
		break;

		case "WORDS_TO_UPLOAD" : locator1 = By.xpath("//input[@data-dojo-attach-point='wordText']");
		break;

		case "FILE_TO_UPLOAD" : locator1 = By.xpath("//input[@name='file' and @data-dojo-attach-point='wordFile']");
		break;

		case "TP_SETTING_CREATEREPORT": locator1 = By.xpath("//span[text()='Create separate Report for each group of audio tracks']");
		break;


		case "BUILT_IN_BUTTON" :  locator1 =  By.xpath("//div[@data-dojo-attach-point='builtInButton']"); 
		break;
		case "TESTPLAN_LEVEL_DROPDOWN": locator1 = By.xpath("//div[@data-dojo-attach-point='tplevel']//following::span[@role='option']");	
		break;
		
		case "FROM_SCRATCH_BUTTON" :  locator1 =  By.xpath("//div[@data-dojo-attach-point='scratchButton']"); 
		break;
		case "NEXT_BUTTON" : locator1 = By.xpath("//input[@data-dojo-attach-point='nextButton']");
		break;
		
		case "MULTISELECT" : locator1 = By.xpath("//div[@class='overSelectPlanner']");
		break;
		
		case "MULTISELECTCONTENTS" : locator1 = By.xpath("//div[@data-dojo-attach-point='multiselectchecks']");
		break;
		
		case "MULTISELECTDROPDOWN" : locator1 = By.xpath("//select[@data-dojo-attach-point='multiselectinput']");
		break;
		
		case "INSTALL_MY_OWN_TESTPLANS" : locator1 = By.xpath("//div[@data-dojo-attach-point='externalButton']");
		break;
		
		case "ADVANCED_SETTING_BUTTON" : locator1 = By.xpath("//div[@title='Advance Settings']");
		break;
		
		case "OVERRIDE_AUDIO_LEVEL_CHKBOX" : locator1 = By.xpath("//input[@data-dojo-attach-point='OverrideAudio']");
		break;
		
		case "AUDIO_QUALITY_LEVEL_DROPDOWN" : locator1 = By.xpath("//select[@data-dojo-attach-point='audioQualitySelect']");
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
		case "ADVANCE_BUTTON":  locator1 = By.xpath("//span[@data-dojo-attach-point='advanceControl']");
		break;
		

		case "BTN_SCHEDULE_FILE": locator1 = By.xpath("//span[text()='Schedule File']");
		break;
		case "BTN_BATON_HEALTH": locator1 = By.xpath("//img[@data-dojo-attach-point='batonhealth']");
		break;
		case "BTN_GETTING_STARTED": locator1 = By.xpath("//span[@title='Getting Started']");
		break;	
		case "IMG_BATON_HELP": locator1 = By.xpath("//img[@title='Getting Started']");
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
		case "ROWS_PER_PAGE": locator1 = By.cssSelector("select[aria-label='Number of rows per page']");
		break;
		case "200rowsperpage": locator1 = By.xpath("//select[@aria-label='Number of rows per page']//option[@value='200']");
		break;
		case "TESTPLAN_LISTOFTABS": locator1 = By.xpath("//div[@id='groupTabs_tablist']");
		break;
		case "TESTPLAN_SECTION" : locator1 = By.xpath("//div[@data-dojo-attach-point='firstColumn']");
		break;
		case "RELATED_SETTINGS" : locator1 = By.xpath("//div[@data-dojo-attach-point='thirdColumn']//span[text()='Related Settings']");
		break;
		case "SAVE_CHANGES_BUTTON" : locator1= By.xpath("//input[@data-dojo-attach-point='saveChangesButton']");
		break;
		case "THIRD_PANE_CHECK_ROW": locator1= By.xpath("//div[@data-dojo-attach-point='thirdColumn']//tr");
		break;
		case "LAST_UPDATED_VALUES": locator1 = By.xpath("//div[@data-dojo-attach-point='testplansList']//td[contains(@class,'lastUpdated')]");
		break;
		//button to save the changes in test plan section template
		case "SAVE_CHANGES_SECTION": locator1 = By.xpath("//input[@value='Save Changes']"); 
		break;
		case "TAGLIST" : locator1 = By.xpath("//span[@class='tagName']");
		break;
		//log checks objects

		case "FEATURE_LOGS": locator1 = By.xpath("//div[contains(@class,'logbox')]//input");
		break;

		case "FEATURE_CHECKS": locator1 = By.xpath("//div[contains(@class,'checkbox')]//input");
		break;

		case "SECOND_PANE": locator1 =  By.xpath("//div[@data-dojo-attach-point='secondColumn']");
		break;

		case "THIRD_PANE": 	locator1 = By.xpath("//div[@data-dojo-attach-point='thirdColumn']");
		break;

		case "MULTI_SEVERITY_BOX": locator1= By.xpath("//div[@data-dojo-attach-point='thirdColumn']//div[@class='multipleSeverityBox']");
		break;


		case "ALERT_MENU_POPUP": locator1 = By.xpath("//div[@class='dijitPopup dijitMenuPopup']");
		break;
		//test element 
		case "BETWEEN_DROPDOWN_ELEMENT": locator1 = By.xpath("//td[text()='between']");
		break;

		case "CHOOSE_FILES": locator1 = By.xpath("//input[@type='file' and contains(@name,'uploaded_files')]");	
		break;
		case "CHOOSE_FILES_9_0": locator1 = By.xpath("//input[@type='file' and contains(@name,'uploadedFiles')]");	
		break;

		case "POPUP_COPY_FIELD": locator1 = By.xpath("//div[@role='dialog']//span[text()='Name']//following::input[not(@readonly)]");
		break;

		case "ADD": locator1 = By.xpath("//span[text()='Add']");
		break;

		case "ADD_LAYOUT": locator1 =  By.xpath("//span[@title='Add Layout']");
		break;
		
		case "EXPORT_LOGS": locator1 =  By.xpath("(//a[contains(@href,'JavaScript: testplan.exportLogs(\"Alllogandcheckenabledwithrestriction_5.4\")')])/..");
		break;
		
		case "EXPORT_TESTPLAN": locator1 =  By.xpath("(//span[@class='exportimg']");
		break;
		
		case "Luma_Bit_Depth": locator1 = By.xpath("//span[contains(text(),'Luma Bit Depth')]");
		break;
		
		case "Chroma_Bit_Depth": locator1 = By.xpath("//span[contains(text(),'Chroma Bit Depth')]");
		break;
		
		case "EXPAND_ALL": locator1= By.xpath("//span[@title='Expand All']");
		break;
		case "COLLAPSE_ALL": locator1 = By.xpath("//span[@title='Collapse All']");
		break;

		default:
		}

		ArrayList<WebElement> elementslist = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(locator1);


		return elementslist;
	}

	public static WebElement getDisplayedElement(String xPathLogicalName){
		WebElement elem = null;

		for(WebElement elem1 : TestplanOR.getListOfElements(xPathLogicalName))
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
