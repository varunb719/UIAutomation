package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0114C {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	private XmlRpcClient AdminBaton;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on reschedule page, schedule page, testplan mapping page and smart folder testplan page tags are shown according to select"
				+ " filter criteria AND the testplan page."
				+ "Verify that on reschedule page, schedule page, testplan mapping page and smart folder testplan page tags are shown according to select filter criteria ANY "
				+ "          the testplan page.."
				+ "Verify that Filtering Criteria is working when and is applied ");
		attributeMap.put("JIRA_ID", " BTN-26091");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0114C,TP_D_0115C");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0114C(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ Report | executeTestcase ] : Execution initiated for TP_D_0114C", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0114");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_D_0115");
		HashMap<String, String> tagdetail = new HashMap<String, String>();
		// Tag details
		tagdetail.put("tag1", "for audio");
		tagdetail.put("tag2", "for video");
		// Add the tag
		Testplan.accessTestplan().createTag(tagdetail);
		Testplan.accessTestplan().gotoTestplanPage();

		// Apply tags to testplans
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0114", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("tag1", "Add");
		Testplan.accessTestplan().editTags(taglist);
		String confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied", 1, "EQ",
					confirm.contains("Tags applied Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied" + e.getMessage(), 1, "EQ", 0, 1);
		}
		Browser.getBrowserInstance().delay(4);
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "TP_D_0115", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
//		taglist.put("tag2", "Add");
//		Testplan.accessTestplan().editTags(taglist);
		WebElement plusicon1 = SuiteUtility.accessSuiteUtility().getDivElementText("tag1");
		WebElement plusicon2 = SuiteUtility.accessSuiteUtility().getDivElementText("tag2");
		WebUtility.accessWebUtility().clickElement(plusicon1.findElement(By.xpath(".//following::div[contains(@class,'addIcon')]")));
		WebUtility.accessWebUtility().clickElement(plusicon2.findElement(By.xpath(".//following::div[contains(@class,'addIcon')]")));
		WebUtility.accessWebUtility().clickElement(plusicon2.findElement(By.xpath(".//following::div[contains(@class,'addIcon')]")));
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Apply");
		confirm = null;
		try {
			confirm = SuiteUtility.accessSuiteUtility().getToasterMessage().trim();
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied", 1, "EQ",
					confirm.contains("Tags applied Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("[Report|Testcase]:Tags applied" + e.getMessage(), 1, "EQ", 0, 1);
		}
		Browser.getBrowserInstance().delay(4);
		// Smart folder
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		// Goto change the tag preferences
		for (int ctr = 0; ctr < 2; ctr++) 
		{
			String value=change();
			if(ctr==0)
			{
                 // Register smart folder 
//				TreeMap<String, TreeMap<String, String[]>> map= new TreeMap<String,	TreeMap<String,String[]>>(); 
//				TreeMap<String, String[]> inneMap= new  TreeMap<String, String[]>(); 
//				TreeMap<String, String[]> inneMap1= new	  TreeMap<String, String[]>(); 
//				inneMap.put("Path", new String[]{path});
//				inneMap.put("Name:", new String[]{"Seetting Smart Folder"});
//				inneMap.put("summary:", new String[]{"summary of the smaret folde"});
//				map.put("Basic Information", inneMap); 
//				inneMap1.put("File Name:", new  String[]{"matches","*.*"});
//				inneMap1.put("QC with Test Plan:", new String[]{"Audio Test Plan"});
//				inneMap1.put("Priority:", new String[]{"Immediate"});
//				map.put("Pre-QC Filters", inneMap1);
//				Browser.getBrowserInstance().setAPIStepMark(1);	  
//				SmartFolder.accessSmartFolder().smartfolderregister(map);
				
				TreeMap<String, String[]> map= new TreeMap<String, String[]>();
				map.put("Path",new String[]{path});
				map.put("Name:",new String[]{ "SmartFolderAutomation"});
			
				SmartFolder.accessSmartFolder().registerSmartFolder(map);
				String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
				String path1=SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+"/WatchDump/watch_2";
				SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Main Hoon Don.mp3",path1);
				/**
				 * Change the Smart folder to Advance mode
				 */
			    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
			    
			    /**
			     * Adding the Pre QC condition
			     */
				  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
				  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
				  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
				  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
				  innemap.put("Filter Name", new String[]{"PreQC"});
				  outermap.put("Basic Information", innemap);
				  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
				  outermap.put("Criteria selection:", inneMap1);
				  inneMap2.put("QC", new String[]{"Audio Test Plan"});
				  outermap.put("Perform this action", inneMap2);
				  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
				  SmartFolder.accessSmartFolder().gotoSmartFolderPage();
				  SmartFolder.accessSmartFolder().openSmartFolder("SmartFolderAutomation");
				  String xpath = "//a[text()='Pre QC']";
				  int report = WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
					TLM.accessTLM().addReport(
							"[ API | editSmartFolderAdvancemode ] : Clicking on the smartfolder filter which has to be Editted  Pre QC . ",
							1, "EQ", report, 1);
				
					/**
					 * This code is used to edit the button
					 */
					SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editFilterButton");

				WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test Plan");
				check(value);
			}	
			else
			{
				// Open existing smart folder and validate the changes
				SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown("Folders/SmartFolders/List");
				Browser.getBrowserInstance().delay(5);
				SmartFolder.accessSmartFolder().openSmartFolder(path);
				WebElement element=ElementParser.accessParser().processElementAsForm("WATCHFOLDERMIGRATIONPAGE").getElementObj();
				for(WebElement eleminner: ElementParser.accessParser().getListOfElements("button", element))
				{
					if(eleminner.getText().trim().equals("Edit"))
					{
						eleminner.click();
						break;
					}
				}
				WebElement webElement = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
				WebUtility.accessWebUtility().selectPopupFormButton(webElement, "input", "browseBtn");
				check(value);
			}
		}
	}
					
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		ArrayList<String> tagname = new ArrayList<String>();
		this.objBrowser.objTLM.addReport(" [ Report | cleanState ] : Execution  initiated for TP_D_0114C", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
		}
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0114");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_D_0115");
		tagname.add("tag1");
		tagname.add("tag2");
		Testplan.accessTestplan().deleteTag(tagname);
	}
	/********************Function to change tag preference****************************************************/
	String func(WebElement ele)
	{
		String value = null;
		JavascriptExecutor exe = (JavascriptExecutor) objBrowser.getDriverInstance();
		try {
			TLM.accessTLM().addReport("Report|Testcase]: Clicked on filter options", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
			value = exe	.executeScript("return window.getComputedStyle(arguments[0], ':after').getPropertyValue('content');", ele).toString();
			if (value.equals("none"))
				value = exe.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", ele).toString();

		} catch (Exception ex) {
			value = exe.executeScript("return window.getComputedStyle(arguments[0], ':before').getPropertyValue('content');", ele).toString();
		}

		return value;
	}
	/**************** Function to work on smartfolder popup and validae the testplans********************************/
	void check(String res)
	{
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		HashMap<String,ArrayList<String>>tagsToselect=new HashMap<String,ArrayList<String>>();
		ArrayList<String> subtags = new ArrayList<String>();
		tagsToselect.put("tag1", subtags);
		tagsToselect.put("tag2", subtags);
		Testplan.accessTestplan().selectTagsfromTagsBar(tagsToselect, 1);
		WebElement wbj = ElementParser.accessParser().processElementAsForm("TESTPLAN_TEMPLATE_LISTING").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", wbj))
		{
			if (eleminner.getText().isEmpty() == false)
			{
				subtags.add(eleminner.getText());
			}
		}
		if (res.contains("All")) {
			TLM.accessTLM().addReport("Report|Testcase]: Condition for all filter validated", 1, "EQ",
					subtags.size() == 2 ? 1 : 0, 1);
		}
		else if (res.contains("Any")) {
			TLM.accessTLM().addReport("Report|Testcase]: Condition for Any filter validated", 1, "EQ",
					subtags.size() == 3 ? 1 : 0, 1);
		}
		subtags.clear();
		Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
		actions.sendKeys(Keys.ESCAPE).build().perform();
		SuiteUtility.accessSuiteUtility().closeBatonPopup();	
	}

	/************* Function to alter tag preference : Set value to any/all************************/
	String change()
	{
		Testplan.accessTestplan().gotoTestplanPage();
		String res = null;
		Browser.getBrowserInstance().delay(4);
		WebElement eleinner = ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TAGS").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", eleinner)) {
			if (elem.getAttribute("title").equals("Manage Tags")) {

				TLM.accessTLM().addReport("Clicked on Manage tag successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		WebElement Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (eleminner.getText().equals("Tag Preferences") && eleminner.isDisplayed()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on Tag preferences", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Elempop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", Elempop)) {
			if (ele.getAttribute("id") != null && ele.getAttribute("id").equals("on")) {
				TLM.accessTLM().addReport("Report|Testcase]: Found the filter options ", 1);

				// Change the tag preference
				res = func(ele);
				break;
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Value obtained is:" + res, 1);
		// Click on save icon
		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("input", Elempop)) {
			if (elem1.getAttribute("value") != null && elem1.getAttribute("value").equals("Save")) {
				TLM.accessTLM().addReport("Tags saved successfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
				break;
			}
		}
		try {
			String message = SuiteUtility.accessSuiteUtility().getToasterMessage();
			TLM.accessTLM().addReport("Report|Testcase]: Saved the changes", 1, "EQ",
					message.contains("Settings saved Successfully") ? 1 : 0, 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Report|Testcase]:Saved the changes" + e.getMessage(), 1, "EQ", 0, 1);
		}
		return res;
	}
}
