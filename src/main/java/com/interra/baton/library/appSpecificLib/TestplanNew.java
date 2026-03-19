package com.interra.baton.library.appSpecificLib;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.codec.binary.Hex;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

//import jdk.nashorn.internal.runtime.regexp.joni.constants.Arguments;

/**
 * @author anuragn
 *
 */
public class TestplanNew {
	private Browser objBrowser;
	private WebDriver driver;
	private Archive objArchive = null;
	private WebUtility objWebUtility;
	private static TestplanNew objTestplan = null;
	private XmlRpcClient AdminBaton;
	private static WebDriverWait wait = new WebDriverWait((WebDriver) Browser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(40));

    private final ArrayList<String> Data = new ArrayList<String>(){
        {
     
        }
    };
    
    private final ArrayList<String> Image = new ArrayList<String>(){
        {
        	
        }
    };
    
    private final ArrayList<String> Combinations = new ArrayList<String>(){
        {
        	add("Combination of Quality Checks");
        }
    };
    
    private final ArrayList<String> EyeballQC = new ArrayList<String>(){ // EyeballQC replace manual
        {
        	add("Audio");
            add("Video");
        }
    };
	
//	private final HashMap<String, ArrayList<String>> testplanMapTable = new HashMap<String, ArrayList<String>>(){
//        {
//        	put("Container", Container);
//        	put("Video", Video);
//        	put("Audio", Audio);
//        	put("Data", Data);
//        	put("Image", Image);
//        	put("Combinations", Combinations);
//        	put("Eyeball QC", EyeballQC);
//        }
//    };

    private static final HashMap<String, String> testplanMapTable = new HashMap<String, String>(){

        {        	
        	put("Container Description", "Container");
        	put("ASF", "Container");
        	put("AVI", "Container");
        	put("GXF", "Container");
        	put("LXF", "Container");
        	put("MP4", "Container");
        	put("MPEG-2 Program", "Container");
        	put("MPEG-2 Transport", "Container");
        	put("MXF", "Container");
        	put("Playlist", "Container");
        	put("VAST", "Container");
            
        	
        	put("Video Quality", "Video");
        	put("Video Classification", "Video");
        	put("Video Description", "Video");
        	put("DNxHD Video", "Video");
        	put("DPX Video", "Video");
        	put("DV Video", "Video");
        	put("FFV1 Video", "Video");
        	put("H.264 Video", "Video");
        	put("HEVC Video", "Video");
        	put("MPEG-2 Video", "Video");
        	put("MPEG-4 Part-2 Video", "Video");
        	put("Motion JPEG2000 Video", "Video");
        	put("QuickTime Video", "Video");
        	put("UnCompressed RGB Video", "Video");
        	put("VC1 Video", "Video");
        	put("3DVideo Quality", "Video");
        	
        	put("Audio Quality", "Audio");
        	put("Audio Description", "Audio");
        	put("Audio Classification", "Audio");
        	put("AAC Audio", "Audio");
        	put("AC3 Audio", "Audio");
        	put("BWF Audio", "Audio");
        	put("DolbyE Audio", "Audio");
        	put("LPCM Audio", "Audio");
        	put("MPEG Audio", "Audio");
        	put("WMA Audio", "Audio");
            
        	put("Burnt In Text", "Data");
        	put("Closed Caption", "Data");
        	put("DPI", "Data");
        	put("Subtitle", "Data");
        	put("Dolby Vision Metadata", "Data");
            
        	put("Image Quality", "Image");
        	put("Image Description", "Image");
        	
        	put("Combination of Quality Checks", "Combinations");
        	
        	put("Video", "Eyeball QC");
        	put("Audio", "Eyeball QC");	
        	
        }
    };
	
	
    HashMap<String,String> twot = new HashMap<String,String>();
    private String strone = "hellow";
    
    
	
	private TestplanNew() {
		this.objBrowser = Browser.getBrowserInstance();
		this.driver = this.objBrowser.getDriverInstance();		 				
	}
	
	public static TestplanNew accessTestplanNew() {
		if(objTestplan == null){
			synchronized (TestplanNew.class) {
				if(objTestplan == null){
					objTestplan = new TestplanNew();
				}
			}			
		}
		return objTestplan;
	}
	
	
	/********
	 * Generic Xpath API
	 * @param testplanname
	 * @param action
	 * @return
	 */
	public WebElement getTestPlanActionElement(String testplanname, String action)
	{	int status =0;
		WebElement elem = null;
		String xpath ="";
		xpath = "//a[text()='"+ testplanname +"']//ancestor::td//following-sibling::td//span[(@class='"+action.toLowerCase()+"')]";
		
		try{
			elem =Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			Browser.getBrowserInstance().delay(2);
			status=1;
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("[ REPORT | TestPlan ] Exception in fetching action for test plan :" + testplanname, 1);
			status = 0;
		}
		
		  
		return elem;
	}
	
	
	/**********
	 * used to get text in a toolltip
	 * @return the text disaplayed in the tooltip shown
	 */
	public String getToolTipMessage()
	{	String tip = "";
		
		try{
			wait.until(ExpectedConditions.visibilityOf(TestplanOR.getElement("TOOLTIP")));
			tip = TestplanOR.getElement("TOOLTIP").getText();
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception in fetching toolip text! :", 1);
		}
		return tip;
	}

	/********
	 * Generic Xpath API
	 * @param name attribute of the feature to be logged
	 * @param action
	 * @return
	 */
	public int setLogForFeature(String feature)
	{
		String xpath = "//div[contains(@class,'logbox')]//input[@name='"+feature+"']";
		int flag = 0;
		WebElement logbox = null;
		try{
		logbox =Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		
		if(!logbox.isSelected())
		{
			logbox.click();
			flag=1;
			
		}else
		{
			logbox.click();
			logbox.click();
			flag =1;
		}
		
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception in seting log! :", 1);
		}
		return flag;
		
	}
	
	/********
	 * Generic Xpath API
	 * @param name ATTRIBUTE OF THE FEATURE TO BE CHECKED
	 * @param action
	 * @return
	 * 
	 * API click dynamic wait was posing some isisues so direct click has been used : Negi
	 */
	public int setCheckForFeature(String feature){
		/***********************************************
		 *
		 ************************************************/
		String xpath = "//div[contains(@class,'checkbox')]//input[@name='"+feature+"']";
		int flag = 0;
		WebElement checkbox = null;
		try{
			checkbox = SuiteUtility.accessSuiteUtility().waitForElementsToBe(xpath, 1);
			
		if(!checkbox.isSelected()){
			checkbox.click();
			flag=1;
			} else {
				checkbox.click();
				checkbox.click();
				flag =1;
				}
		}catch(Exception e){
			TLM.accessTLM().addReport("Exception in setting check for feature " + e.getMessage() + e.getStackTrace(), 1, "EQ", 1, 0);
			}
		return flag;
		}
	
	public void openTestplan(String TestplanName){
		
		Navigator.navigateTo("Test Plans");
		System.out.println("Navigated to test plan");
		SuiteUtility.accessSuiteUtility().set200RowsPerPage();
		System.out.println("200 rows set");
		Browser.getBrowserInstance().delay(4);

		String xpath ="//a[text()='"+ TestplanName +"']";
		Browser.getBrowserInstance().delay(4);

		try{
			WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));			
			TLM.accessTLM().addReport("Opening test plan: " + TestplanName, 1, "EQ", 1, 
			WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)))		);
			Browser.getBrowserInstance().delay(5);

		}catch(Exception e){
			TLM.accessTLM().addReport("Exception in opening test plan! :" + e.getMessage() + e.getStackTrace(), 1,"EQ", 1,0);
		}
		try{
		if(Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().contains(TestplanName.trim().replace(" ", "%20")) || Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().contains(TestplanName.trim()) 
				|| (Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().length() <= 100 && Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().length() > 90))
			TLM.accessTLM().addReport("Verified the opened test plan :" +  TestplanName, 1,"EQ", 1,1);
		else
//			TLM.accessTLM().addReport("Opening test plan: " + TestplanName, 1, "EQ", 1, 
					Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)).click();
//					);
	
		}catch(Exception e){
			TLM.accessTLM().addReport("Exception in opening test plan again! :" + e.getMessage() + e.getStackTrace(), 1,"EQ", 1,1);
		}
		
		//waiting for tp to open up
		try{
			wait.until(ExpectedConditions.elementToBeClickable(TestplanOR.getElement("TEST_PLAN_SETTINGS_LABEL")));
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("exception occured while waiting for save changes button to be clickable", 1);
		}
		
		Browser.getBrowserInstance().delay(5);
		
	}
	
	
	public void openRelatedSettings(){
		TLM.accessTLM().addReport("Opening related settings. ", 1, "EQ", 1, 
				WebUtility.accessWebUtility().clickElement(TestplanOR.getDisplayedElement("RELATED_SETTINGS"))
				);
		
	}
	
	public void selectTestplanSection(String section){
    	/***************************************************************************
    	 * <This API is used to select section of a testplan.>
    	 * Parameter :  String section = "Video Quality";
    	 * Calling : Testplan.accessTestplan().selectTestplanSection("Video Quality");
    	 **************************************************************************/
    	Browser.getBrowserInstance().objTLM.addReport("ALB [Testplan::selectTestplanSection] : used to select section of a testplan.", 1);
    	/**  Select Test Plan Tab. */

    	try{
    	String sectionParent = testplanMapTable.get(section);
    	
    	WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("TESTPLAN_LISTOFTABS").findElement(By.xpath("//span[contains(text(),'"+ sectionParent+"')]")));
    	Browser.getBrowserInstance().delay(1);
    	//click on the section
    	TLM.accessTLM().addReport("Click on section: " + section, 1, "EQ", 1, 
    	WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("TESTPLAN_SECTION").findElement(By.xpath("//td[contains(text(),'"+ section+"')]")))
    	);
    	
    	}catch(Exception e)
    	{
    		TLM.accessTLM().addReport("Exception caught in SELECT TESTPLAN SECTON" + e.getMessage() + e.getStackTrace(), 1, "EQ", 1, 0);
    	}
    }
	
	public void setRelatedSettingValue(String settingname, String value){
		String xpath = "//span[contains(text(),'"+settingname+"')]//parent::td//following-sibling::td//input[contains(@class,'dijitInputInner')]";
		//String xpath = "//td[@componentname='"+settingname+"']//input[contains(@class,'dijitInputInner')]";
		try{   	
			WebUtilityNew.accessWebUtilityNew().setElementText(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)), value);
	    	}catch(Exception e)
	    	{
	    	TLM.accessTLM().addReport("Exception caught in setting Related Setting Value" + e.getMessage() + e.getStackTrace(), 1, "EQ", 1, 0);
	    	}
		
	}
	/****
	 * Clicks on the save changes button in test plan.
	 * 
	 */
	public void clickOnSaveChanges(){
		try{ WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE")); }catch(Exception e){}
		TLM.accessTLM().addReport("Clicking on save changes ", 1, "EQ", 1, WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("SAVE_CHANGES_BUTTON")));
	}

	public void verifyRelatedSettingValue(String settingname, String value){
		int flag =0;
		String xpath = "//span[contains(text(),'"+settingname+"')]//parent::td//following-sibling::td//input[contains(@class,'dijitInputInner')]";
		//String xpath = "//td[@componentname='"+settingname+"']//input[contains(@class,'dijitInputInner')]";
		String actualval ="";
		try{   	
			actualval = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)).getAttribute("value");			
		}catch(Exception e)
	    	{
	    	TLM.accessTLM().addReport("Exception caught in setting Related Setting Value" + e.getMessage() + e.getStackTrace(), 1, "EQ", 1, 0);
	    	}
		
		if(actualval.equals(value))
			flag =1;
		
		TLM.accessTLM().addReport("[ REPORT | VERIFYVALUE ] VERIFICATION OF RELATED SETTING > " + settingname + "ACTUAL VALUE >" + actualval , 1, "EQ", flag, 1);
		
	}

	/*******
	 * 
	 * @param string the name of the feature whose log state is to be fetched. THe name can be checked in name attribute of the checkbox
	 * @return 1 - checked
	 * 			0 - not checked.
	 */
	public int getLogState(String feature) {
		// TODO Auto-generated method stub

		/***********************************************
		 *
		 ************************************************/
		String xpath = "//div[contains(@class,'logbox')]//input[@name='"+feature+"']";
		int flag = 0;
		WebElement checkbox = null;
		try{
			checkbox =Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			
		if(checkbox.isSelected()){
			flag =1;
			} else {
				flag=0;
				}
		}catch(Exception e){
			TLM.accessTLM().addReport("Exception in fetching log for feature " + e.getMessage() + e.getStackTrace(), 1, "EQ", 1, 0);
			}
		return flag;
	}
	
	
	/*******
	 * 
	 * @param string the name of the feature whose check state is to be fetched. THe name can be checked in name attribute of the checkbox
	 * @return 1 - checked
	 * 			0 - not checked.
	 */
	public int getCheckState(String feature) {
		// TODO Auto-generated method stub

		/***********************************************
		 *
		 ************************************************/
		String xpath = "//div[contains(@class,'checkbox')]//input[@name='"+feature+"']";
		int flag = 0;
		WebElement checkbox = null;
		try{
			checkbox =Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		if(checkbox.isSelected()){
			flag =1;
			} else {
				flag=0;
				}
		}catch(Exception e){
			TLM.accessTLM().addReport("Exception in fetching check for feature " + e.getMessage() + e.getStackTrace(), 1, "EQ", 1, 0);
			}
		return flag;
		
	}
	
	/******************
	 * 
	 * @param checkname name of the check whose value is to be set. this is also the name attribute of the field
	 * @param value the value to be set in the field
	 * @return
	 */
	public int setTestPlanCheckValue(String checkname, String value)
	{	int flag =0;
	
		try{
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='thirdColumn']//input[@name='"+ checkname +"']"));
		WebUtility.accessWebUtility().clickElement(elem);
		elem.clear();
		elem.sendKeys(value);
		flag =1;
		}catch(Exception e)
		{
			flag =0;
		}
		
		return flag;
	
	}
	
	/*************
	 * Clicks on the add button using class plusIcon
	 * @param rowtext the text in any element. make sure its unique
	 */
	public void clickOnAddButtonAfterText(String searchtext)
	{
		//*[contains(text(),'M and N')]//following::span[contains(@class,'plusIcon')][1]
		
		String xpath = "//*[contains(text(),'"+searchtext+"')]//following::span[contains(@class,'plusIcon') or contains(@class,'plusDijitButton')][1]";
		System.out.println(xpath);
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		
		TLM.accessTLM().addReport("[TESTPLAN | CLICK ON ADD BUTTON] Add button click ", 1, "EQ",WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);		
		
	}
	
	
	public WebElement getRestrictionElementByName(String name, int i)
    {    WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");

        WebElement elem = null;
        try{
        elem = thirdpane.findElements(By.cssSelector("input[name='"+name+"']")).get(i);

        System.out.println(elem.getText());
        }catch(Exception e)
        {
            TLM.accessTLM().addReport("Exception occured while findling element by name in restriction pane for name =" + name, 1,"EQ", 1,0);
        }
        elem.click();
        return elem;
    } 
	
	
	
	public void clickOnAddButtonAfterTextV1(String searchtext)
	{
		//*[contains(text(),'M and N')]//following::span[contains(@class,'plusIcon')][1]
		
		String xpath = "(//*[contains(text(),'"+searchtext+"')]//following::span[contains(@class,'plusIcon') or contains(@class,'plusDijitButton')])[1]";
		System.out.println(xpath);
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		
		TLM.accessTLM().addReport("[TESTPLAN | CLICK ON ADD BUTTON] Add button click ", 1, "EQ",WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);		
		
	}
	
	/******************
	 * 
	 * @param checkname name of the check which is to be fetched. it is also the name attribute of the field
	 * @param 
	 * @return
	 */
	public ArrayList<WebElement> getTestPlanCheckFields(String checkname)
	{	
		ArrayList<WebElement> elem = null;
		elem = (ArrayList<WebElement>) Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[@data-dojo-attach-point='thirdColumn']//input[@name='"+ checkname +"']"));
		return elem;
	}
	
	
	/**
	 * @param filepath the name of the file to be imported
	 *
	 */
	public void importTestplan(String filepath){
		String PathafterQuadPathForTestPlan = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathafterQuadPathForTestPlan = "batonDump\\Testplan\\";
		}
		else{
			PathafterQuadPathForTestPlan = "batonDump/Testplan/";
		}
		//TODO : backend 
		//	ArrayList<String> array
		// All basic testplan.
		String TestplanName = null;
		String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+PathafterQuadPathForTestPlan+filepath;
		System.out.println("The File Path is   "+FilePath);
		
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			FilePath=FilePath.replace("/","\\");
		}
		System.out.println("The Value after the Replacing of the Slash "+FilePath);
		
		Navigator.navigateTo("Test Plans");
		
		this.clickOnButtonWithText("Import");
		
		WebElement chooseFilesElem = TestplanOR.getElement("CHOOSE_FILES_9_0");
		chooseFilesElem.sendKeys(FilePath);

		System.out.println("stop");
		
		WebElement pop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		Browser.getBrowserInstance().delay(1);
		
		TLM.accessTLM().addReport("Clicking on button to import test plan! ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(pop.findElement(By.cssSelector("input[data-dojo-attach-point='importButton']"))),1);
		
		if(this.objBrowser.isAPIStepMarkPresent(1)) {
            return;
        } 
		
		//wait.until(ExpectedConditions.elementToBeClickable(CommonUtility.getElement("POPUP_CLOSE_BUTTON")));
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
	}
	
	/********
	 * 
	 * @param buttonText the text on the button to be clicked
	 */
	public void clickOnButtonWithText(String buttonText){
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//button[text()='"+ buttonText +"']"));
		WebUtilityNew.accessWebUtilityNew().clickElement(elem);
	}
	
	/**********
	 * To click on link
	 */
	public void clickOnLink(String linkText){
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[normalize-space(text())='"+linkText +"']"));
		WebUtilityNew.accessWebUtilityNew().clickElement(elem);
	}
	
	/** This API is used to Create Test Plan from Profiled file */
	public void generateProfiledTestPlan(ArrayList<String> list, String testPlanName){
		/**
		* This Api is used to Generate the Test Plan from the Profiled Files
		* Parameters :Array list is passed which contains the file name for which user want to create testplan
		*             testPlanName:The user need to pass the name which he want to give to test plan
		* 
		* @Usage:
		*      ArrayList<String> list= new ArrayList<String>();
		      	list.add("Err_Omkara.mp3");
	 			list.add("Main Hoon Don.mp3");
	
				Profiler.accessProfiler().generateProfiledTestPlan(list,"Rakshit");
		 */
		String xpath ="";
		WebElement elem = null;
		this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : This API is used to generate test plan from Profile.", 1);
		//wait.until(ExpectedConditions.elementToBeClickable(CommonUtility.getElement("BATON_LOGO")));
		Navigator.navigateTo("Profiles");
		
		//selecting all profiled for generating test plan
		for(String element:list){
			//a[text()='18384831.mxf']//preceding::input[1]
			xpath = "//a[text()='"+ element +"']//preceding::input[1]";
			elem = objBrowser.getDriverInstance().findElement(By.xpath(xpath));
			WebUtility.accessWebUtility().clickElement(elem);
		}
		
		this.clickOnLink("Generate Test Plan");
		
		//enter the name in popup for the new test plan createdom
		
		
		elem = SuiteUtility.accessSuiteUtility().getBatonPopupNew().findElement(By.xpath("//input[@name='testplanname']"));
		WebUtilityNew.accessWebUtilityNew().setElementText(elem, testPlanName);
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getBatonPopupNew().findElement(By.xpath("//span[text()='Test Plan Name']")));
		
		elem = SuiteUtility.accessSuiteUtility().getBatonPopupNew().findElement(By.xpath("//div[text()='Generate']"));
		WebUtilityNew.accessWebUtilityNew().clickElement(elem);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		//stay on the current page button being clicked
		
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("STAYONTHISPAGE"));
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		System.out.println("Done in profiled test plan generation! ");
		
	}
	
	
	public void profileTask(String folderPath,String []fileName ){
		/**
		 * This Api is used to Schedule(Profile) a file or folder in baton With testPlan
		 
		 *Parameters:
		 *   folderPath := The path of the folder which contains file(s) to be profile
		 *   fileName := The Name of the file to be profile or the if whole folder need to be profile then just pass "ALL"
		 *   Usage
		 *      For Files :
		 *           Folders.accessFolders().profileTask("\\192.168.4.150\Data1\TestStreams\MXFStreams",new String []{"10 minutes.mxf","test_Omneon+OP47.mxf"});     
		 */
		
		WebElement element1 = null;
		this.objBrowser.objTLM.addReport("ALB [Folders::profileTask] : This API schedule File/Folder for profile.......", 1);
		Navigator.navigateTo("FOLDERS");
		
		TLM.accessTLM().addReport("Clicking on navigation bar", 1 , "EQ" , 
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("NAVIGATION_BAR")),1);
		
		Browser.getBrowserInstance().delay(1);
		CommonUtility.getElement("INPUT_BATONNAVIGATIONBAR").sendKeys(folderPath);
		System.out.println("sent keys");
		CommonUtility.getElement("INPUT_BATONNAVIGATIONBAR").click();
		System.out.println("clicked finally");
		
		
		CommonUtility.getElement("INPUT_BATONNAVIGATIONBAR").sendKeys(Keys.ENTER);
	
		
		for(String element:fileName){
			String xp = "//div[text()='"+element+"']//preceding::input[1]";
			element1 = objBrowser.getDriverInstance().findElement(By.xpath(xp));
			WebUtility.accessWebUtility().clickElement(element1);
		}
		
		WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("ARROW_FOR_PROFILE_BUTTON"));
		WebUtilityNew.accessWebUtilityNew().clickElement(SmartFolderOR.getElement("PROFILE_FILE"));
	}
	
	public void testplanSettingsSection(String Testplaname,String TabName,int flag1){
		/*
		 ***************************************************************************
			                Function for testplanSettingsSection
			 This API is used for changing the tab inside  the testplan settings
		  Usage :
		  	Testplan.accessTestplan().testplanSettingsSection("abc","Supported Formats",1);
		 ***************************************************************************************/
		wait.until(ExpectedConditions.elementToBeClickable(CommonUtility.getElement("BATON_LOGO")));
		
		if(flag1==1){
			this.openTestplan(Testplaname);	
		}
		TLM.accessTLM().addReport("Opening test plan settings ", 1,"EQ",
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("TEST_PLAN_SETTINGS_LABEL")),1);
		
		this.openTestPlanTab(TabName);
	}
	
	/****************
	 * 
	 * @param tabname 
	 * @return
	 */
	public void openTestPlanTab(String tabname)
	{	String xpathadd = "//span[text()='"+ tabname +"']";
		TLM.accessTLM().addReport("Opening test plan tab "+ tabname, 1,"EQ",
		WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpathadd))),1);	
	}
	
	
	/***************************
	 * 
	 * @param description the label whose value we want to fetch other than DETAILS.
	 * @return the value of the description label passed to the function
	 */
	public String getTestPlanDescriptionValue(String description)
	{	
		String xpath = "//td[text()='"+ description + "']//following-sibling::td";
		description = objBrowser.getDriverInstance().findElement(By.xpath(xpath)).getText();
		
		return description;
		//TODO can add handling for the details part where text area is involved.
	}
	
	
	/************
	 * PLANNER > TESTPLAN > SECTIONS to be used to open sections not from testplan.
	 * Section name should be visible ... expandSection can be used for that
	 * 
	 * @param section
	 */
	public int openSectionTemplate(String section)
	{
		String xpath = "//span[text()='"+section+"']";
		return WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));				
	}
	
	
	/******
	 * to be used to click on + icon to expand a test plan section
	 * @param section the name of the section to be expanded
	 */
	public int expandSectionTemplate(String section)
	{	String xpath = "//span[text()='"+section+"']//preceding::span[@data-dojo-attach-point='expandoNode'][1]";
		return WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
	}
	
	/********
	 * Generic Xpath API
	 * @param name attribute of the feature to be logged
	 *    VALUE: 1 if to be checked 0 if to be unchecked
	 * @return
	 */
	public int setCheckboxWithName(String name, int value)
	{
		String xpath = "//input[@name='"+name+"']";
		int flag = 0;
		WebElement logbox = null;
		try{
		logbox =Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		
		if(value==1)
		{	if(!logbox.isSelected())
			{
				flag = WebUtility.accessWebUtility().clickElement(logbox);
				
			}else
			{
				WebUtility.accessWebUtility().clickElement(logbox);
				WebUtility.accessWebUtility().clickElement(logbox);
				flag =1;
			}
		}
		if(value == 0)
		{
			if(logbox.isSelected())
			{
				flag = WebUtility.accessWebUtility().clickElement(logbox);
				
			}else
			{
				WebUtility.accessWebUtility().clickElement(logbox);
				WebUtility.accessWebUtility().clickElement(logbox);
				flag =1;
			}
		}
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception in seting log! :", 1);
		}
		return flag;
	}
	
//	/**********
//	 * IN PROGRESS
//	 * @param newTestPlanName
//	 * @param builtInTestPlanName
//	 * @param value
//	 * @return
//	 */
//	public void createTestPlanFromBuiltInTestPlans(String newTestPlanName, String builtInTestPlanName, int value)
//	{
//		this.accessTestplanNew().clickOnButtonWithText("Create");
//		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getBatonPopupNew().findElement(By.xpath("//div[@data-dojo-attach-point='builtInButton']")));
//		String xpath = "//td[text()='"+ builtInTestPlanName +"']//preceding-sibling::td//input";
//		WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
//		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getBatonPopupNew().findElement(By.xpath("//input[@value='Next']")));
//		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getBatonPopupNew().findElement(By.xpath("//input[@value='Next']")));
//		
//		//can be changed later to be dynamic in case we accept checks in params
//		String check = "Containers";
//		xpath ="//span[contains(text(),'"+check+"')]//preceding-sibling::div//input";
//		WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
//		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getBatonPopupNew().findElement(By.xpath("//input[@value='Next']")));
//		
//		WebElement tpname = SuiteUtility.accessSuiteUtility().getBatonPopupNew().findElement(By.xpath("//input[@data-dojo-attach-point='tpName']"));
//		WebUtilityNew.accessWebUtilityNew().setElementText(tpname, newTestPlanName);
//		
//		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getBatonPopupNew().findElement(By.xpath("//input[@value='Finish']")));
//		
//		
//	}
	
	
	/******************
	 * IN PROGRESS
	 * to be used to create eyeball ec checks 
	 * @param map the map containing details for check creation
	 */
	public void CreateEyeBallQCChecks(TreeMap<String, String> map) {
		
		//Click On Add Button
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("ADD"));

		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanOR.getElement("EYEBALL_QC_DESCRIPTION"), map.get("Description"));
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanOR.getElement("EYEBALL_QC_LABEL"), map.get("Label *"));
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanOR.getElement("EYEBALL_QC_NAME"), map.get("Name *"));
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("EYEBALL_QC_TYPE"));
		
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup(map.get("Type *"));				
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("BUTTON_ADD"));
		
	}
	
	
	
	/*******
	 * returns the dropdown object for the severity of the elmeent passed which is a label.
	 * @param label the label whose dropdown we want to get.
	 */
	public WebElement getSeverityDropdownForConformanceCheck(String label)
	{
		String xpath = "//td[.//span[text()='"+label+"']]//following-sibling::td//span[@role='option']";
		
		return (Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
	}
	
	public void OpenSettingInTestPlanSetting(String SettingsName) {
		
		String xpath = "//span[text()='Test Plan Settings']";
		
		TLM.accessTLM().addReport("Clicking on test plan settings ", 1,"EQ",
		WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath))),1);
		
		xpath = "//span[text()='Common settings']";
		WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath)));
		
		xpath ="//span[text()='"+ SettingsName +"']";
		TLM.accessTLM().addReport("Clicking on " + SettingsName, 1,"EQ",
		WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath))),1);
		Browser.getBrowserInstance().delay(2);

	}
	
	
	public void OpenSettingInTestPlanSettingWithoutCommon(String SettingsName) {
			
			String xpath = "//span[text()='Test Plan Settings']";
			
			TLM.accessTLM().addReport("Clicking on test plan settings ", 1,"EQ",
			WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath))),1);
			
			xpath ="//span[text()='"+ SettingsName +"']";
			TLM.accessTLM().addReport("Clicking on " + SettingsName, 1,"EQ",
			WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath))),1);
	
		}
	
	public void selectTestplanAction(String testPlanName ,ArrayList<String> array,int flag0) {
		/*
		 ***************************************************************************
			                Function for Actions in testplan setting tab
	      ArrayList<String> array = new ArrayList<String>();
		  array.add("Enable log for all features");
		  array.add("Disable log for all features");
		  array.add("Enable check for all features");
		  array.add("Disable check for all features");
		  array.add("Send Test Plan PDF");  
	     Testplan.accessTestplan().selectTestplanAction();
		
		Usage : 
	 		ArrayList<String> array = new ArrayList<String>();
			array.add("Enable log for all features");
			Testplan.accessTestplan().selectTestplanAction(array);
		 ***************************************************************************************/
		TestplanNew.accessTestplanNew().testplanSettingsSection(testPlanName,"Actions",flag0);
		this.objBrowser.objTLM.addReport(" [ API | selectTestplanAction ] : selectTestplanAction API is called sucessfully............ ",1);
		String xpath ="";
		for (String element : array){
			xpath = "//a[normalize-space(text())='"+element+"']";
			Browser.getBrowserInstance().delay(2);
			TLM.accessTLM().addReport("Clicking on link for the action " + element, 1, "EQ",
			WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath))),1);
			
			xpath = "//div[@role='dialog']//input[@data-dojo-attach-point='okButton']";
			
			TLM.accessTLM().addReport("Clicking on Ok for performing action " + element, 1, "EQ",
			WebUtilityNew.accessWebUtilityNew().clickElement(objBrowser.getDriverInstance().findElement(By.xpath(xpath))),1);
			
		}
	}

	public WebElement getRestrictionElementByName(String name)
	{	WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");
		
		WebElement elem = null; 
		try{
		elem = thirdpane.findElement(By.cssSelector("input[name='"+name+"']"));
		
		System.out.println(elem.getText());
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception occured while findling element by name in restriction pane for name =" + name, 1,"EQ", 1,0);
		}
		elem.click();
		return elem;
	}

	/**********
	 * 
	 * @param id id of the check which yo uwant to operate on
	 * @param state 1 for setting the checkbox as selected 0 for unchecking
	 */
	public void setCheckForTestPlanSettingWithID(String id, int state)
	{
		String xpath = "//td[@id='"+id+"']//child::input";
		try{
		WebElement elem =driver.findElement(By.xpath(xpath));
		
		if(state ==1 && !elem.isSelected())
		{
			WebUtility.accessWebUtility().clickElement(elem);
		}
		
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception in setting check for test plan settings", 1, "EQ", 1,0);
		}
	}

	public void setTestPlanLevel(String value) {
		int flag =0;
//		
//		String xpath ="//input[@value='"+value+"']";
//	
//		try{
//			flag = WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
//		}catch(Exception e)
//		{
//			flag =0;
//			TLM.accessTLM().addReport("Exception in setting test plan level", 1);
//		}
//		TLM.accessTLM().addReport("Setting test plan level as " + value, 1, "EQ", flag,1);
//	
		TLM.accessTLM().addReport("Expanding dropdown ", 1, "EQ", 1,SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Test Plan Level:"));
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup(value);
	}
	
	public void setSupportedFormatInsideTestplan(TreeMap<String,TreeMap<String,ArrayList<String>>> FormatTable){
		/*
		 ***************************************************************************
			                Function for testplanSettingsSection
	This API selects essence formats for given essence table by clicking on Supported Formats tab under selected testplan name in testplan page
     Usage:
		  ArrayList<String> list = new ArrayList<String>();
		  list.add("VC1 Video");
		  list.add("H.264 Video ");
		  TreeMap<String, TreeMap<String, ArrayList<String>>> FormatTable = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		  TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		  innermap.put("ASF", list); 
		  map.put("Containers", innermap);
         Testplan.accessTestplan().setSupportedFormatInsideTestplan(FormatTable);

		 ***************************************************************************************/
	this.objBrowser.objTLM.addReport(" [ API | setSupportedFormatInsideTestplan ] : setSupportedFormatInsideTestplan API is called sucessfully............ ",1);
	/** Close all nodes. **/

		for (String Format : FormatTable.keySet()) {
			ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats");
			WebElement wb = elementparser.getElementObj();
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div",wb)) {
				if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTitlePaneTitleFocus")
						&& elem.getAttribute("aria-pressed").equals("false") && elem.getText().equals(Format)) {
					elem.click();
					break;
				}
			}
			
			for (String Key : FormatTable.get(Format).keySet()) {
				if (FormatTable.get(Format).get(Key).isEmpty()) {
					WebUtility.accessWebUtility().editFormElementForLabel(wb, Key, "CheckBox", "ON", "Forward");
				} else {
					for (WebElement Elem : ElementParser.accessParser().getListOfElements("input", wb)) {
						if (Elem.getAttribute("id") != null
								&& Elem.getAttribute("id").equals(FormatTable.get(Format).get(Key).get(1))) {
							if (FormatTable.get(Format).get(Key).get(0) == "OFF" && Elem.isSelected()) {
								Elem.click();
								break;
							} else if (FormatTable.get(Format).get(Key).get(0) == "ON" && !Elem.isSelected()) {
								Elem.click();
								break;
							}
						}
					}
				}
			}
		}

		

		

	
	}
	
	
	public WebElement getRestrictionSelectElementByName(String name)
	{	//WebElement thirdpane = TestplanOR.getElement("THIRD_PANE");
		WebElement elem = null; 
		try{
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.cssSelector("select[name='"+name+"']"));
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception occured while findling element by name in restriction pane for name =" + name, 1,"EQ", 1,0);
		}
		
		return elem;
	}

	/********
	 * 
	 * @param number the number of the conformance check
	 * @param format the format of the check
	 * @param state enabled/disabled
	 * @param name of the conformance check.
	 * @return 1 - pass , 0 - fail
	 */
	public void verifyConformanceCheck(String number, String format, String state, String name){
		int flag =0;
		
		// SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Quick Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Quick Edit");
		
		
		TLM.accessTLM().addReport("setting check number in the quick edit box ", 1, "EQ", 
				WebUtilityNew.accessWebUtilityNew().setElementText(TestplanOR.getElement("CONFORMANCE_CHECK_ID"), number),1);
		Browser.getBrowserInstance().delay(2);
		Browser.getBrowserInstance().delay(2);
		
		TLM.accessTLM().addReport("Clicking on next button in popup ", 1, "EQ", 
				WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("BUTTON_NEXT")), 1);
		Browser.getBrowserInstance().delay(5);
		String actualformat =this.getConformanceCheckProperty("Format");
		String value = this.getConformanceCheckProperty("Enabled");
		String actualname = this.getConformanceCheckProperty("Name");
		
		flag =0;
		if(actualformat.equals(format))
			flag =1;
		TLM.accessTLM().addReport(" Value of format for check " + number + ". Actual" + actualformat + " Expected " + format, 1, "EQ", flag,1);
		
		flag =0;
		if(value.equals(state))
			flag =1;
		TLM.accessTLM().addReport(" Value of Enabled for check " + number + ". Actual" + value + " Expected " + state, 1, "EQ", flag,1);
		
		flag =0;
		if(actualname.trim().equals(name))
			flag =1;
		TLM.accessTLM().addReport(" Value of Enabled for check " + number + ". Actual" + actualname + " Expected " + name, 1, "EQ", flag,1);
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		Browser.getBrowserInstance().delay(1);
	}
	
	public String getConformanceCheckProperty(String property)
	{	String value = null;
		if(property.equalsIgnoreCase("Enabled"))
		{	if(driver.findElement(By.xpath("//div[@role='dialog' and not(contains(@style,'display: none'))]//td[text()='Enabled']//following::input[1]")).isSelected())
				value = "enabled";
		else if(!driver.findElement(By.xpath("//div[@role='dialog' and not(contains(@style,'display: none'))]//td[text()='Enabled']//following::input[1]")).isSelected())
				value = "disabled";
			
		}
		else{
			for(WebElement el : driver.findElements(By.xpath("//td[text()='"+property+"']//following::div[1]")))
			{ if(el.isDisplayed())
				value = el.getText();
			}
			
		}
		
	return value;
	}
	
	public int selectNodeforConformanceChecks(String Page){
		/********************************************************************************************
		 * <This API takes user to All,Container,Audio,Video and Data in Conformance page. 
		 * 
		 * Parameters : "All","Container","Audio","Video" and "Data"
		 * Calling :  Testplan.accessTestplan().selectLeftPaneNode("All");
		 *********************************************************************************************/
		this.objBrowser.objTLM.addReport("ALB [Conformancepage] : This API takes user to specified Conformance Page.", 1);
		int count = 0;
		int row = 0 ;
		int col = 0;
		Navigator.navigateTo("Conformance Checks");
		Browser.getBrowserInstance().delay(1);
	
		String xpath ="//span[contains(text(),'"+Page+"')]";
		
		return WebUtilityNew.accessWebUtilityNew().clickElement(driver.findElement(By.xpath(xpath)));
		
	}

	public void overrideConformanceChecksMode(String mode)
	{
		String xpath = "//label[text()='Custom']//preceding::input[1]";
		SuiteUtility.accessSuiteUtility().setCheckBox(objBrowser.getDriverInstance().findElement(By.xpath(xpath)),1);
		
		
	}
	
	public void selectCheckboxBeforeText(String section)
	{
		String xpath = "//td[text()='"+ section +"']//preceding::input[1]";
		SuiteUtility.accessSuiteUtility().setCheckBox(driver.findElement(By.xpath(xpath)), 1);
	}
	
	
	//"Container", "Format Specific", "MXF", "호뮻호", "Add Section"
	 public void addSection (String Node, String Option ,String SectionType , String SectionName , String Action){
	    	/**********************************************************
	    	 * 							DESCRIPTION
	    	 * This api is used for create a new section.
	    	 * Node :
	    	 * Option :
	    	 * SectionType:
	    	 * SectionName:
	    	 * Action:
	    	 * Usage : 
	    	 * 		
	    	 ***********************************************************/
	    	/**  Select Test Plan Tab. */
		 	WebElement temp = objBrowser.getDriverInstance().findElement(By.xpath("//span[@class='tabLabel' and text()='"+Node+"']"));
		 	WebUtilityNew.accessWebUtilityNew().clickElement(temp);
		 
	    	Browser.getBrowserInstance().delay(1);
	    	
	    	for(WebElement el : objBrowser.getDriverInstance().findElements(By.xpath("//span[@category='"+Option+"' and @title='Add section']")))
	    	{
	    		if(el.isDisplayed())
	    		{	TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the Add section",1,"EQ",
							WebUtility.accessWebUtility().clickElement(el) == 1 ? 1 : 0, 1);
	    		break;
	    		}
	    	}
	    	
	    	temp = objBrowser.getDriverInstance().findElement(By.xpath("//select[@data-dojo-attach-point='sectionTypeSelected']"));
	    	Select sel = new Select(temp);
	    	sel.selectByVisibleText(SectionType);
	    	Browser.getBrowserInstance().delay(0.5);
	    	
	    	temp = objBrowser.getDriverInstance().findElement(By.id("sectionname"));
	    	WebUtilityNew.accessWebUtilityNew().setElementText(temp, SectionName);
	    	Browser.getBrowserInstance().delay(0.5);
	    	
	    	temp = objBrowser.getDriverInstance().findElement(By.xpath("//input[@value='"+Action+"']"));
	    	WebUtilityNew.accessWebUtilityNew().clickElement(temp);
 	
	    	
	    }

	 /******
	  * closes all other windows available
	  */
	public void closeOtherTabs() {
		// TODO Auto-generated method stub
		String previous =  Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
    	
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		Browser.getBrowserInstance().delay(2);
		for (String winHandle :  Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			if(!winHandle.equals(previous))
			{	Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
				Browser.getBrowserInstance().getDriverInstance().close();
			}
		}
		
		Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
	}

	public void importVendorCSV(String name)
	{	int flag =0;
		
		String PathafterQuadPathForTestPlan;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathafterQuadPathForTestPlan = "batonDump\\VendorDetails\\";
		}
		else{
			PathafterQuadPathForTestPlan = "batonDump/VendorDetails/";
		}
		
		String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+PathafterQuadPathForTestPlan+name;
		
		Navigator.navigateTo("Vendor Database");
	//	TLM.accessTLM().addReport("Clicking on the button to import the csv", 1, "EQ",
	//			SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Upload CSV File"),1);
		TLM.accessTLM().addReport("Clicking on the button to import the csv", 1, "EQ",
				SuiteUtility.accessSuiteUtility().clickOnDivWithText("Upload CSV File"),1);
	
		Browser.getBrowserInstance().delay(1);
		TestplanOR.getElement("CHOOSEFILES_VENDORFILES").sendKeys(FilePath);
		
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport("Clicking on the button to import the csv", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickOnLink("Upload"),1);
		Browser.getBrowserInstance().delay(1);
	}

	public void clearVendorList()
	{ 	int flag = 0;
		try{
		Navigator.navigateTo("Vendor Database");
		SuiteUtility.accessSuiteUtility().setCheckBox(TestplanOR.getElement("SELECT_ALLVENDORS"), 1);
		SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Delete");
		Browser.getBrowserInstance().delay(2);
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@role='dialog']//input[@data-dojo-attach-point='okButton']")));
		//SuiteUtility.accessSuiteUtility().verifyToastContent("Vendors deleted successfully.");
		}catch(Exception e)
		{}
	}
/****
 * 
 * @param vname vendor name as shown on screen
 * @param vurl vendor url as shown on screen
 * @param vstatus status i.e. true or false
 */
	public void verifyVendorDetails(String vname, String vurl, String vstatus)
	{	int flag =0;
		String xpath = "//td[text()='"+vurl+"']//preceding::td[1]";
		if(vname.equals(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)).getText()))
			flag =1;
		
		TLM.accessTLM().addReport("NAME MATCHED FOR URL > " + vurl, 1, "EQ", flag,1);
		flag =0;
		xpath = "//td[text()='"+vurl+"']//following::img[1]";
		if(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)).getAttribute("src").contains(vstatus))
			flag =1;
		
		TLM.accessTLM().addReport("IMAGE STATE ENABLED/DISABLED MATCHED FOR URL > " + vurl, 1, "EQ", flag,1);
	}

	/**********
	 * opens up the the criteria creation and descriptionscreen by clicking on settings iucon
	 * 
	 */
	public void editDescriptionAndMap(String section){
		
		TestplanNew.accessTestplanNew().selectTestplanSection(section);
		String xpath = "//td[normalize-space(text())='"+section+"']";
		WebUtilityNew.accessWebUtilityNew().SelectElement_MouseOver(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
		Browser.getBrowserInstance().delay(1);
		
		xpath = "//div[@name='"+section+"' and @title='Edit description and map']";
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
				
	}

	public void setCheckboxBeforeTestplan(String tpname)
	{	
		String xpath ="//a[text()='"+tpname+"']//preceding::input[@type='checkbox'][1]";
		SuiteUtility.accessSuiteUtility().waitForElementsToBe(xpath, 1);
		SuiteUtility.accessSuiteUtility().setCheckBox(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)),1);
	}
	/***
	 * created for scenarios where the checkbox was not clickable before the test plan name
	 * @param tpname
	 */
	public void clickOnColumnBeforeTestplan(String tpname)
	{	try{
		String xpath ="//a[text()='"+tpname+"']//preceding::td[1]";
		SuiteUtility.accessSuiteUtility().waitForElementsToBe(xpath, 1);
		SuiteUtility.accessSuiteUtility().setCheckBox(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)),1);
	}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception in clicking on column befor test plan name "  + tpname, 1, "EQ", 1,0);
		}
	}
	
	public void OpenSettingInGlobalTestPlanSetting(String SettingsName) {
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanSettingsOR.getElement("CommonSettings_Header"));
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='"+SettingsName+"']")));		
	}
	
	public void copyTestplan(String TestplanName,String copyTestplanName,String Action){
		/*
		 ***************************************************************************
			                Function for Copying testplan
			TestplanName : testplan name which you want to copy
         	copyTestplanName : name of copied testplan
         	Action : OK or Cancel
         	 Usage as :
         	   Testplan.accessTestplan().copyTestplan(" AVC-I 100 in MXF -  1080i50","abc","OK");
		 ***************************************************************************************/
		
		Navigator.navigateTo("PLANNER");
		String xpath = "//a[text()='"+TestplanName+"']";
		JavascriptExecutor je = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
		je.executeScript("arguments[0].scrollIntoView();", Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
		//WebElement copybutton = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[text()='"+TestplanName+"']//following::img[contains(@src,'copy')][1]"));
		// Change xpath for clicking on copy image : 8.0 (replace image to span)
		WebElement copybutton = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[text()='"+TestplanName+"']//following::span[contains(@class,'copyimg')][1]"));
		
		TLM.accessTLM().addReport("Clicking on the copy button", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(copybutton),1);
		try{
			je.executeScript("arguments[0].scrollIntoView();", copybutton);
		}catch(Exception e)
		{
			
		}
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopupNew();	
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanOR.getDisplayedElement("POPUP_COPY_FIELD"), copyTestplanName);
		
		this.objBrowser.objTLM.addReport(" [ API | copyTestplan ] : Going to Click on "+ Action +" button............. ",1);
		
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("OK_BUTTON"));
	
		Browser.getBrowserInstance().delay(5);
	}
	
	/**
	 * The function returns the dropdown in the item name element.
	 * @param itemname
	 * @param index the index fo fdropdown to be returned
	 * @return
	 */
	public WebElement getDropdownForItemName(String itemname, int index)
	{
		String xpath = "//*[@itemname='"+itemname+"']//span["+index+"]";
		
		return Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
	}

	//dismisses the warning popup by closing the popup
	public void dismissWarningPopup() {
		WebElement popup = null;
		
		int flag =0;
		try{
			popup = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@role='dialog']"));
			flag = 1;
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("No popup found", 1);
		}
		
		if(flag==1 && popup.getText().contains("Warning(s):"))
			TLM.accessTLM().addReport("Closing the warning popup! ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(popup.findElement(By.cssSelector("span[data-dojo-attach-point='closeButtonNode']"))), 1);
		else
			TLM.accessTLM().addReport("Skipping the close warning popup", 1, "EQ", 1, 1);
	}
	
		//Click on Section Action in Test plans > sections > action corresponding to a Particular section 
	/*
	 * @param Section_Name, Action
	 * 
	 *   Action 
	 * 1: Copy Section to Target Test Plans : copy_sectionTP (This Parameter should be passed corresponding to the give action
	 * 2: Edit Target Test Plans            : targetTP         """"""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""
	 * 3: Export this Template              : export           """"""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""
	 * 4: Copy This Template                : copy             """"""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""
	 * 5: Delete this Template              : delete           """"""""""""""""""""""""""""""""""""""""""""""""""""""""""""""""
	 */
	public int clickOnSectionAction(String Section_Name, String Action){
		String Xpath = null;
		
		try{ 
			//Xpath = "//a[text()='"+Section_Name+"']//following::img[contains(@src,'"+Action+"')][1]";
			Xpath = "//a[text()='"+Section_Name+"']//following::span[contains(@class,'"+Action+"')][1]";
			
			TLM.accessTLM().addReport("Clicking on Section Action! "+Action+" ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath))), 1);
			return 1;
		
		}catch(Exception exc)
		{	
			TLM.accessTLM().addReport(""+Section_Name +" is not Present", 1, "EQ", 1, 1);
			return 0;
		}
	}
	
	// This method is used to open SubSetting in test Plan (Right Arrow image)
	// Parameter: ex- Program Loudness
	public int clickToOpenSubSettings(String subSettng_Name) {
		    String Xpath = null;
//		    Xpath = "img[name='"+subSettng_Name+"']";
			Xpath = "div[name='"+subSettng_Name+"']";
			WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.cssSelector((Xpath)));
//			if(ele.getAttribute("src").contains("down")) {
			if(ele.getAttribute("open").equals(true)) {
				TLM.accessTLM().addReport("Sub Setting"+ subSettng_Name+ "Is already opened",1);
				return 0;
			}else {
				TLM.accessTLM().addReport("Clickingo on SubSetting"+subSettng_Name +"",1,"EQ",WebUtilityNew.accessWebUtilityNew().clickElement(ele), 1);
				return 1;
			}
			
	}
	
	

	//tr[./td/span[text()='Concealment Artifacts persist for']]//span[@role='option'][1]



	public int getDropDownAfterTextInThirdPane(String label, int n)
	{	String xpath = "//tr[./td/span[text()='" + label +"']]//span[@role='option']";
		return WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath)).get(n));		
	}
	

	
	public void expandRestrictionDropdownInThirdPane(String componentname, int n){
		WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");
		WebUtilityNew.accessWebUtilityNew().clickElement(thirdpane.findElements
				(By.cssSelector("span[componentname='"+componentname+"'] span[class='conditionCell'] span[role='option']")).get(n));	
	}
	
	public void setTextInThirdPaneInputUsingName(String name, int n,String valueToBeSet){
		WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");
		WebUtilityNew.accessWebUtilityNew().setElementText(thirdpane.findElements(By.cssSelector("input[name='name']")).get(n), valueToBeSet);		
	}
	
	public int  getSizeofDropDown(String componentname){
		WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");
		return (thirdpane.findElements(By.cssSelector("span[componentname='"+componentname+"'] span[class='conditionCell'] span[role='option']")).size());	
	}
	
	public void verifyLogDisable(String name)
	{
		WebElement logBlackFrames = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//td[@name='"+ name +"'][2]/span"));
		if(logBlackFrames.getText().trim().equalsIgnoreCase("---")){
			this.objBrowser.objTLM.addReport(" Log for " + name + " is disable", 1,"EQ",1,1);		
		}
		else{
			this.objBrowser.objTLM.addReport(" Log for " + name + " is not disable", 1,"EQ",0,1);		
			
		}
	
	}
	/***************************
	 * 
	 * @param wordlistname name of word list in which words are to be added
	 * @param delimiter 
	 * @param option file or text
	 * @param text_or_path text or file to be uploaded 
	 */
	public int addWordsToWordList(String wordlistname, String delimiter, String option, String text_or_path){
		int flag=0;
		try{

		Browser.getBrowserInstance().delay(2);
		Navigator.navigateTo("Word Lists");
		Browser.getBrowserInstance().delay(1);
		flag = flag + WebUtilityNew.accessWebUtilityNew().clickOnLink(wordlistname);
		//flag = flag + SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
	//	flag = flag + SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add");
		
		flag = flag + WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		flag = flag + WebUtility.accessWebUtility().selectFormButton(null, "Add");
		Select select = new Select(TestplanOR.getElement("DELIMITER"));
		select.selectByValue(delimiter);
		
		String optionxpath = "//input[@type='radio' and @value='"+option+"']";
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(optionxpath)));
		
		if(option.equals("file"))
		{
			TestplanOR.getElement("FILE_TO_UPLOAD").sendKeys(text_or_path);
		}
		else if(option.equals("text"))
		{
			TestplanOR.getElement("WORDS_TO_UPLOAD").sendKeys(text_or_path);
		}
			
		flag = flag + WebUtilityNew.accessWebUtilityNew().clickOnLink("Add");
		
		//flag = flag + SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Done");
		if(Browser.getBrowserInstance().isAPIStepMarkPresent(1))
		{
			return 1;
		}
		flag = flag +  WebUtility.accessWebUtility().selectFormButton(null, "Done");
		
		
		}catch(Exception e)
		{	TLM.accessTLM().addReport("Exception occured" + e.getMessage() + e.getStackTrace() , 1);
			flag=0;
			return 0;
		}
		if(flag==5)
			return 1;
		else
			return 1;
	}
	
	public void verifyWordInWordList(String word)
	{	int flag = 0;
		String xpath = "//div[@word='"+word+"' and @class='wordContainer']";
		
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath)).size()==1)
			flag++;
		
		TLM.accessTLM().addReport("The word " + word + " verified in list", 1, "EQ", flag, 1);
		
	}
	/*****
	 * clicks to expland dropdown in the third pane og a test plan
	 * @param label
	 * @return
	 */
	public int expandDropdownAfterTextInThirdPane(String label)
	{	String xpath = "//div[@data-dojo-attach-point='thirdColumn']//*[normalize-space(text())='"+label+"']//following::span[@role='option'][1]";
		return WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));		
	}
	/*****
	 * clicks to expland dropdown in the third pane og a test plan
	 * @param label
	 * @param n index of the element
	 * @return
	 */
	public int expandDropdownAfterTextInThirdPane(String label, int n)
	{	String xpath = "//div[@data-dojo-attach-point='thirdColumn']//*[normalize-space(text())='"+label+"']//following::span[@role='option']["+n+"]";
		return WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));		
	}
	/*****
	 *  Used for verification of the text in test cases - testplan
	 * @param componentname
	 * @return STring of the text in a component in test plan
	 */
	public String getDataAsStringInComponent(String component)
	{
		String xpath = "//*[@componentname='"+component+"']";
		return Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)).getText();
	}

	/********
	 * Clicks on the feature/check in the opened test plan. Section should be opened.
	 * @param displayedtext the text of the check/feature to be clicked on
	 * @return 1 pass 0 fail.
	 */
	public int clickOnTestPlanCheckUsingName(String displayedtext)
	{
		int flag= 0;
		String xpath ="//td[normalize-space(text())='"+displayedtext+"']";
		try {	
			flag= WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
		}catch (Exception e) {
			TLM.accessTLM().addReport("EXCEPTION OCCURED IN clickOnTestPlanCheckUsingName",1, "EQ",1,0);
			flag=0;
			// TODO: handle exception
		}
		return flag;
	}
	/********
	 * Can be used to get the list of all the available test plans on Baton.
	 * @return
	 */
	public ArrayList<String> getTestPlanList()
	{	ArrayList<String> list = new ArrayList<String> ();
		
		String xp = "//a[contains(@href,'#Planner/TestPlans/') and contains(@class,'withoutColour')]";
		 
		for(WebElement el : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xp)))
		{
			list.add(el.getText());
		}
		
		return list;
	}
	
	
	
	
	public WebElement getRestrictionInputElementAfterText(String text, int i)
	{	WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");
		String xpath = "//*[normalize-space(text())='" + text
			+ "']//following::input[not(@readonly) and not(@aria-disabled='true') and not(@type='hidden')]["+i+"]";
		WebElement elem = null; 
		try{
		elem = thirdpane.findElement(By.xpath(xpath));
		
		System.out.println(elem.getText());
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception occured while findling element by name in restriction pane for name =" + text, 1,"EQ", 1,0);
		}
		elem.click();
		return elem;
	}

	public WebElement getRestrictionInputByName(String name, int i)
	{
	    WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");

	    String xpath = "(//input[contains(@name,'" + name + "') "
	                   + "and not(@readonly) "
	                   + "and not(@aria-disabled='true') "
	                   + "and @type='text'])[" + i + "]";

	    try {
	        return thirdpane.findElement(By.xpath(xpath));
	    } catch (Exception e) {
	        TLM.accessTLM().addReport(
	            "Exception while finding restriction input for name = " + name,
	            1, "EQ", 1, 0
	        );
	        return null;
	    }
	}

	/******
	 * Works same but works only on displayed dropdown elements
	 * @param label
	 * @param n
	 * @return
	 */
	public int expandDisplayedDropdownAfterTextInThirdPane(String label, int n)
	{	String xpath = "//div[@data-dojo-attach-point='thirdColumn']//*[normalize-space(text())='"+label+"']";
		int s = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath+"/following::span[@role='option']")).size();
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		WebElement finalel = null;
		int i=1, ctr =0;
		while(i<=s)
		{	
			//finalel = elem.findElement(By.xpath("./following::span[@role='option']["+i+"]"));
			finalel = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("(//div[@data-dojo-attach-point='thirdColumn']//*[normalize-space(text())='"+ label +"']/following::span[@role='option']["+i+"])[1]"));
			System.out.println(finalel);
			if(finalel.isDisplayed())
				ctr++;
			if(ctr==n)
				break;
			
				i++;
		}
		return WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));		
	}
	
	/***
	 * 
	 * @param text the label shown before the dropdown in which override has to be selected
	 */
	public void selectOverrideForTestPlanSetting(String text)
	{	TLM.accessTLM().addReport("Expanding dropdown after text "+text, 1, "EQ", 1,SuiteUtility.accessSuiteUtility().expandDropdownAfterText(text));
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
	}
	
	public void enableShowAdvancedOptions()
	{	try{
		WebElement e = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Show Advanced Options");
		if(e.isSelected())
			TLM.accessTLM().addReport("Checkbox for show advanced options already enabled", 1);
		else
			{	e.click();
				TLM.accessTLM().addReport("Clicked on checkbox for show advanced options", 1, "EQ", 1, 1);		
			}
		}catch(Exception e)
		{	TLM.accessTLM().addReport("Exception occured in clicking on checkbox for show advanced options", 1, "EQ", 1, 2);				
		}
	}
	
	/**********
	 * click on minus button to remove the value
	 * @param searchtext
	 */
	public void clickOnMinusButtonAfterText(String searchtext)
	{
		//*[contains(text(),'M and N')]//following::span[contains(@class,'plusIcon')][1]
		
		String xpath = "//*[contains(text(),'"+searchtext+"')]//following::span[contains(@class,'minusIcon') or contains(@class,'minusDijitButton')][1]";
		System.out.println(xpath);
		WebElement el= null;
		for(WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath)))
		{
			if(elem.isDisplayed())
			{	el = elem;
				break;
			}
		}
		
		TLM.accessTLM().addReport("[TESTPLAN | CLICK ON MINUS BUTTON] Minus button click ", 1, "EQ",WebUtilityNew.accessWebUtilityNew().clickElement(el), 1);		
		
	}
	public void clickOnPlusIcon(int n) {
		List<WebElement> ele = TestplanOR.getListOfElements("ADD_LAYOUT");		
		while(n-->0) {
			for(WebElement el1 : ele) {
				if(el1.isDisplayed())
					TLM.accessTLM().addReport("Clicking on PLUS Icon", WebUtility.accessWebUtility().clickElement(el1));
			}
		}
	}
	
	public void ClickOnSection(String Section) {
		/*** This method is used to click on Left Pane like 
		 * Audio, Video, Data, Image, Combination, EyeballQC, Test Plan Setting
		 * Uses : TestplanNew.accessTestplanNew().ClickOnSection("Audio"); 
		 * ***/
		WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(text(),'"+Section+"')]")));
	}
	
	public WebElement getNodeFeatureFromFlatViewOfTestPlan(String Feature) {
		/*** This method is used to return Webelement of a Particular Node(ie: AC3 Audio, AAC Audio, Container Description)    
		 *   After clicking on Flat view of a test plan
		 * Uses : TestplanNew.accessTestplanNew().getNodeFeatureFromFlatViewOfTestPlan("AC3 Audio"); 
		 * ***/
		String Xpath =  "//span[text()='"+Feature+"']//following::table[not(contains(@style,'display: none'))][1]";
		//String Xpath =  "//span[text()='"+Feature+"']";
				WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		System.out.println(elem.getSize());
		return elem;
	}
	
	public void ImportFile_On_Verification_Page(String FilePath) {
		/*** This method is used to Import TestPlan(.XML)   
		 *   Usages:   TestplanNew.accessTestplanNew().ImportFile_On_Verification_Page("AllFormatTestPlan");
		 *   Doesn't Return Anythings
		 ***/
		WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[contains(text(),'Import')]")));
		for (WebElement titleElem : Browser.getBrowserInstance().getDriverInstance().findElements(By.className("dijitDialogTitleBar"))) {
			System.out.println(titleElem.getText());
			if ((titleElem.getAttribute("title") != null && titleElem.getAttribute("title").equals("Import Verification Settings"))
					|| titleElem.getText().trim().equals("Import Verification Settings")) {
				WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@type='file']"));
				TLM.accessTLM().addReport("Sending File Path or Choosing File Path",1);
				ele.sendKeys(FilePath);
				break;
			}
		}
		TLM.accessTLM().addReport("Clicking on Import Button On PopUP ", 1, "EQ",WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'Import')]"))),1);
	}
	public void Change_StateOf_OverrideAudioLevel(int state) {
		/*** This method is used to Click on the Button (OverrideAudioLeve)  after opening any test Plan then Test Plan Settings
		 *   Parameter : 1 to On & 0 to off
		 *   Usages:   TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(0);
		 *   Doesn't Return Anythings
		 ***/
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@class='sliderbutton_red round']"));
		String Hex_code = Color.fromString(ele.getCssValue("border-color")).asHex();
		if(state ==0 && (Hex_code.contains("#cd5c5c") || Hex_code.contains("#8b8b8b")) ) {
			TLM.accessTLM().addReport("OverrideAudioLeve Button is already off", 1);
		}
		else if(state == 0 && Hex_code.contains("#4caf50")) {
			TLM.accessTLM().addReport("Clicking on OverrideAudioLevel (ON)", 1);
			ele.click();
		}
		else if(state == 1 && Hex_code.contains("#4caf50")) {
			TLM.accessTLM().addReport("OverrideAudioLeve Button is already On", 1);
		}
		else if(state == 1 && Hex_code.contains("#262436") || Hex_code.contains("#8b8b8b")) {
			TLM.accessTLM().addReport("Clicking on OverrideAudioLevel (OFF)", 1);
			ele.click();
		}
	}
	
	/****
	 * Created By : Rohit 
	 * Call : TestplanNew.accessTestplanNew().Verify_SubCategory("Bit Rate")
	 * @param feature
	 * @return 1 if feautre in third column is found else return 0;
	 */
	public int Verify_SubCategory(String feature) {
		String Xpath = "//td[normalize-space(text())='"+feature+"']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		if(ele.isDisplayed())
			return 1;
		return 0;
	}
	/***
	 * verify values in test plan xml on export as xml
	 * use case: 		int passed = this.VerifyValuesInXML("TP_A_0261", ValueToCheck);
	 * @param TestPlanName
	 * @param valueToCheck
	 * @return
	 */
	
	public int VerifyValuesInXML(String TestPlanName, String valueToCheck) {
		/** Export Required TestPlan */
		int flag=0;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object TaskReport = null ;
		Vector export = new Vector();
		export.addElement(TestPlanName);
		try{
			TaskReport = AdminBaton.execute("Planner.TestPlans.xmlExport", export);
			}catch(Exception e){
				e.printStackTrace();
				}
		
		String Report = TaskReport.toString();
		/** Confirm Folder */
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT" ;    
		File newFile = new File(FolderName);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is created.", 1);
		}
		/*******************************************************************************/
		/** Store TestPlan on Specified Folder */
		String first_filename = FolderName + "/"+ TestPlanName + ".xml";
		File File = new File(first_filename);
		if(File.exists()){
			File.delete();
		}
		Writer writer;
		try {
			writer = new FileWriter(first_filename);
			writer.write(TaskReport.toString());
			writer.close();
		} catch (IOException e1) {
			System.out.println(e1.getMessage());
		}
		//Reading xml file line by line
		//reading file line by line in Java using BufferedReader       
        FileInputStream fis = null;
        BufferedReader reader = null;
      
        try {
            fis = new FileInputStream(first_filename);
            reader = new BufferedReader(new InputStreamReader(fis));
          
            System.out.println("Reading File line by line using BufferedReader");
          flag= 0;
            String line = reader.readLine();
            while(line != null){
                System.out.println(line);
                String text = valueToCheck;
                if(line.contains(text))
                {
                	flag++;
                	break;
                }
                line = reader.readLine();
            }           
          
        } catch (FileNotFoundException ex) {
        } catch (IOException ex) {
          
        } finally {
            try {
                reader.close();
                fis.close();
            } catch (IOException ex) {
            }
        }
        
        return flag;
		
	}
	
	
	public WebElement getRestrictionElementByComponentName(String name)
	{	WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");
		WebElement elem = null; 
		try{
		elem = thirdpane.findElement(By.xpath(".//td[@componentname='"+name+"']"));
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception occured while findling element by name in restriction pane for name =" + name, 1,"EQ", 1,0);
		}
		return elem;
	}
	/****
	 * 
	 * @param testplan the nema of the testplan to be deleted
	 */
	public void deleteTestPlan(String testplan)
	{ 
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText(testplan);
		SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Delete");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
	}
	/**********
	 * 
	 * @param tpname name of testplan
	 * @return the number of testplans found 
	 */
	public int verifyTestplanExits(String tpname)
	{	int flag =0;
		Navigator.navigateTo("PLANNER");
		flag = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//a[text()='"+tpname+"']")).size();
	
		return flag;
	}
	/*******
	 * 
	 * @param colname THe name of the column on which the list has to be sorted
	 * @return
	 */
	public int sortTestPlanListBy(String colname)
	{	int flag = 0;
		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[text()='Summary']"));
		flag = WebUtilityNew.accessWebUtilityNew().clickElement(el);
		
		return flag;
	}	
	
	/*******
	 * 
	 * @param tpname Name of the verison on whihc action has to be performed
	 * @param action Name of the title attribute of the action (title attribute of img tag)
	 * @return
	 */
	public int clickOnTestPlanVersionAction(String versionname, String action)
	{	int flag = 0;
		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//td[text()='"+versionname+"']/following::span[@title='"+action+"']"));
		flag = WebUtilityNew.accessWebUtilityNew().clickElement(el);
		return flag;
	}
	
	public int  testPlanComparision(String Testplan1, String Testplan2, String Type, String Key) {
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText(Testplan1);
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText(Testplan2);
		//Browser.getBrowserInstance().delay(9);
		String parentwindow = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		//WebUtilityNew.accessWebUtilityNew().clickOnLink("Compare");
		
		WebElement anchor = driver.findElement(By.linkText("Compare"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", anchor);
		
	//	WebUtility.accessWebUtility().clickButtonWhenClickable(null, "Compare");	
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		for (String str : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(str);
		}
		String Xpath;
		String Tp1 = "";String Tp2 = "";String Tp3 = "";
		if(Type.contains("File Formats")) {
			SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("File Formats");
		}
		else if(Type.contains("Test Plan Settings")) {
			SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plan Settings");
		}
		else if(Type.contains("Sections")) {
			SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Sections");
		}
		WebElement el = null;
		for(int i=1; i<=3 ;i++){
			Xpath = "//table[@class='DiffTableGenerator']//tr[.//*[text()='"+Key+"']]//td["+i+"]";
			el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
			if(i==1)
				Tp1 = el.getText();
			if(i==2)
				Tp2 = el.getText();
			if(i==3)
				Tp3 = el.getText();
			
		}
		TLM.accessTLM().addReport("TestPlan1 is :"+Testplan1+" and KEY is : "+ Key+ " Value is : "+ Tp2, 1);
		TLM.accessTLM().addReport("TestPlan2 is :"+Testplan2+" and KEY is : "+ Key+ " Value is : "+ Tp3, 1);
		Browser.getBrowserInstance().delay(2);
		if (Browser.getBrowserInstance().getDriverInstance().getWindowHandle() != parentwindow) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
		Navigator.navigateTo("TASKS");
		Navigator.navigateTo("PLANNER");
		int flag = 0;
		if(Tp1.equals(Key)) {
			if(Tp2.equals(Tp3)) {
				flag++;
				TLM.accessTLM().addReport("TestPlan1 and Testplan2 value are same for Key: "+Key, 1);
			}
				
		}
		if(flag == 0) {
			TLM.accessTLM().addReport("TestPlan1 and Testplan2 value are not same for Key: "+Key, 1);
		}
		return flag;
	}
	
	public void searchFeature(String feature) {		
		
		try{
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@class='searchCell']//input"));
		WebUtility.accessWebUtility().clickElement(elem);
		elem.clear();
		elem.sendKeys(feature);
		elem.sendKeys(Keys.ENTER);
		
		TLM.accessTLM().addReport("Search Feature" + feature, 1 , "EQ", 1, 1);
		}catch(Exception e)
		{

			TLM.accessTLM().addReport("Search Feature" + feature, 1 , "EQ", 0, 1);
		}
		
		
	}
	
	public void checkNewIconExist(String feature) {		
			
			try{
				WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//td[@name='"+feature+"']//span[@class='performanceimg']"));
				if(elem.isDisplayed()) {
					TLM.accessTLM().addReport("NEW ICON SHOWING " + feature, 1 , "EQ", 1, 1);
				}
				else {
					TLM.accessTLM().addReport("NEW ICON DISABLE " + feature, 1 , "EQ", 0, 1);
					
				}
			}catch(Exception e)
			{
	
				TLM.accessTLM().addReport("NEW ICON SHOWING" + feature, 1 , "EQ", 0, 1);
			}
			
			
		}
	
	public void getFeatureComponent(String feature) {
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().
				findElement(By.xpath("//span[text()='"+ feature + "']//following::table[1]"));		
		
	}
	
	public boolean validateMultiSelectSelected(String selectName, List<String> expectedSelected) {
	    boolean status = true;

	    try {
	        // Locate the multi-select <select> element by name attribute (partial match)
	        String selectXpath = "//select[contains(@name,'" + selectName + "')]";
	        WebElement selectElem = Browser.getBrowserInstance()
	                .getDriverInstance()
	                .findElement(By.xpath(selectXpath));

	        // Fetch all <option> elements
	        List<WebElement> options = selectElem.findElements(By.tagName("option"));

	        // Loop through expected selections
	        for (String expected : expectedSelected) {
	            boolean foundSelected = false;

	            for (WebElement opt : options) {

	                // Compare option text
	                if (opt.getText().trim().equalsIgnoreCase(expected.trim())) {

	                    String bgColor = opt.getCssValue("background-color");

	                    // Selected color for Dojo multi-select = rgb(220, 229, 255)
	                    if (bgColor != null && bgColor.contains("220, 229, 255")) {
	                        foundSelected = true;
	                    }
	                    break;
	                }
	            }

	            // If one expected value is NOT selected → FAIL
	            if (!foundSelected) {
	                status = false;
	                TLM.accessTLM().addReport(
	                        "FAIL: '" + expected + "' is NOT selected in multiselect '" + selectName + "'",
	                        1, "EQ", 0, 1);
	            } else {
	                TLM.accessTLM().addReport(
	                        "PASS: '" + expected + "' is selected in multiselect '" + selectName + "'",
	                        1, "EQ", 1, 1);
	            }
	        }
	    } catch (Exception e) {
	        TLM.accessTLM().addReport(
	                "[ERROR] Could not validate multiselect: " + selectName + " | Reason: " + e.getMessage(),
	                1);
	        return false;
	    }

	    return status;
	}

	
}

