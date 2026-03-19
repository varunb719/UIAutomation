package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.HashMap;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J346 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to search long stream name thorough search box present in 'Schedule/Folders' page.");
		attributeMap.put("JIRA_ID", "BTN-30621");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J346");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J346(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J346.", 1);
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+File.separator+"Baton Regression" +File.separator+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"Mpeg2TPTStreams"+File.separator+"Microsoft";
		/**
		 * Click on Folders.
		 */
		Navigator.navigateTo("FOLDERS");
		/**
		 * Enter the path on Explorer.
		 */
		for (WebElement web : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("title")!=null && web.getAttribute("title").equalsIgnoreCase("Click to explore registered locations")){
                web.click();
                TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on explore registered locations", 1);
                break;
                }
			}
		
		Browser.getBrowserInstance().delay(3);
		for (WebElement web : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(web.getAttribute("class")!=null && web.getAttribute("class").equalsIgnoreCase("newexploreinput")){
				web.sendKeys(Path);
                web.sendKeys(Keys.ENTER);
                TLM.accessTLM().addReport("[REPORT | executeTestcase] : The File or Folder path is set in "
                		+ "Search Box  on Right side in BreadCrum.", 1);
                break;
			}
			
		}
		/**
		 * Click on Search Box on Folders menu Page.
		 */
		String initialwidth = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("foldersearchinput") && elem.getAttribute("placeholder").contains("Search")) {
				initialwidth = elem.getCssValue("width");
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on search box", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Send the file name to searchbox.
		 */
		String finalwidth = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(null != elem.getAttribute("placeholder") && elem.getAttribute("placeholder").contains("Search") && elem.getAttribute("title").contains("Click to explore registered locations")) {
				finalwidth = elem.getCssValue("width");
				elem.sendKeys("PuppetryArts_TCon_AVC_720x480i2997_5400(ES3500)kbps_Interlaced(BFF)_CBR_(1)Video_(2)Audio_5_12_2009_CC(F1)(3secFRWD_ADJST)_SPTS_7min42sec_v1.ts");
				Browser.getBrowserInstance().delay(2);
				elem.sendKeys(Keys.ENTER);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Sent the file name on search box. ", 1);
				break;
			}
		}
		int widthflag=0;
		if(Integer.parseInt(finalwidth.split("px")[0]) > (2*Integer.parseInt(initialwidth.split("px")[0]))) {
			widthflag=1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Width Increases after click. ", 1, "EQ", widthflag, 1);
		/**
		 * Verify that only one file is present.
		 */
		int count =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("type") && elem.getAttribute("type").equals("checkbox")) {
				count ++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Only one file is present. ", 1, "EQ", count,2);
		/**
		 * Check for the name of file.
		 */
		int present =0;
		String filename = "PuppetryArts_TCon_AVC_720x480i2997_5400(ES3500)kbps_Interlaced(BFF)_CBR_(1)Video_(2)Audio_5_12_2009_CC(F1)(3secFRWD_ADJST)_SPTS_7min42sec_v1.ts";
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elem.getText() != null && elem.getText().trim().contains(filename)) {
				present =1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Same File is present which has been search.", 1, "EQ", present, 1);
		/**
		 * Click on Explorer on Folders Page.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Folders/Explorer/Browse")) {
				TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Navigated to Explorer.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Now look for the width of search box again.
		 */
		initialwidth = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("foldersearchinput") && elem.getAttribute("placeholder").contains("Search")) {
				initialwidth = elem.getCssValue("width");
				break;
			}
		}
		widthflag =0;
		if(Integer.parseInt(initialwidth.split("px")[0]) < Integer.parseInt(finalwidth.split("px")[0])) {
			widthflag=1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Width of search box is back to normal. ", 1, "EQ", widthflag, 1);
		/**
		 * Check for tooltip on the search box.
		 */
		String tooltip = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("foldersearchinput") && elem.getAttribute("placeholder").contains("Search")) {
				tooltip = elem.getAttribute("title").trim();
				break;
			}
		}
		int tool =0;
		if(tooltip.equals(filename)) {
			tool=1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Tooltip of search box is correct. ", 1, "EQ", tool, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J346", 1);
	}
}