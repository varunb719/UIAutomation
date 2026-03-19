package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_Y446 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;


	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check for working of OR, AND operator in metadata with video format" +
		                 "Verify that user can select video format along with other search criteria and search is happening prioperly" +
				         "Verify that user can save the search if video format is used.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y446, POS_GUI_Y447, POS_GUI_Y448");
		attributeMap.put("SVN_REVISION", "NONE");
	}

	public POS_GUI_Y446(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_Y446", 1);
	Navigator.navigateTo("Search");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/** Click on OR/AND Dropdown */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("OR");
		/** select AND value from dropdown */
		SuiteUtility.accessSuiteUtility().clickOnTdWithText("AND");
		 /** Click on Plus icon */
        int plusIcon = WebUtilityNew.accessWebUtilityNew().clickElement(MonitorTaskOR.getElement("MONITOR_PLUSICON"));
		this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on Plus Icon", 1, "EQ", plusIcon , 1);
	
		/** Select Video format and Resolution from dropdown and pass value */
		int count =0;
		List<WebElement> nameDropdown =  SuiteUtility.accessSuiteUtility().selectvalueUsingDataDojo("infoItemSelectBox");
		for(WebElement namelist:nameDropdown){
			if(namelist.isDisplayed() && count == 0){
			WebUtility.accessWebUtility().clickElement(namelist);
			SuiteUtility.accessSuiteUtility().selectvaluefromDropdownusingDatadojo(namelist,"Video Format");
			count++;
			SuiteUtility.accessSuiteUtility().setValueusinglabel("Value", "HD", 1);
			}
			else if(namelist.isDisplayed() && count == 1) {
				WebUtility.accessWebUtility().clickElement(namelist);
				SuiteUtility.accessSuiteUtility().selectvaluefromDropdownusingDatadojo(namelist,"Resolution");
				SuiteUtility.accessSuiteUtility().setValueusinglabel("Value", "1920x1080", 2);
			}
		}	

		/** click on Search button */
		TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search Button",1,	"EQ",
				WebUtility.accessWebUtility().clickElement(MonitorTaskOR.getElement("SEARCH_BUTTON")) == 1 ? 1 : 0, 1);

		/** check HD file for AND operator**/
		int glitchFile = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("Glitch-FULL.mov");
		TLM.accessTLM().addReport("[Report : Test] :AND operator is working in Metadata: glitch file is visible",1, "EQ",glitchFile ,1);
		/** check number of HD file */
		List<WebElement> numberofHDFile = SuiteUtility.accessSuiteUtility().getAnchorWithClass("withoutColour FileNameLink");
		int HDcount = 0;
		for(WebElement elem:numberofHDFile){
			if(elem.isDisplayed())
			{
				HDcount++;
			}
		}
		TLM.accessTLM().addReport("[Report : Test] : 1 HD file is available",1, "EQ",HDcount==1 ? 1:0 ,1);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("New Search");
		/** Click on 'OR' Dropdown */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("OR");
		/** select 'OR' value from dropdown */
		SuiteUtility.accessSuiteUtility().clickOnTdWithText("OR");
		 /** Click on Plus icon */
        int plusIconforOR = WebUtilityNew.accessWebUtilityNew().clickElement(MonitorTaskOR.getElement("MONITOR_PLUSICON"));
		this.objBrowser.objTLM.addReport("API : Smart Folder | Clicked on Plus Icon", 1, "EQ", plusIconforOR , 1);
	
		/** Select Video format and Resolution from dropdown and pass value */
		int countnew =0;
		List<WebElement> nameDropdownfOROR =  SuiteUtility.accessSuiteUtility().selectvalueUsingDataDojo("infoItemSelectBox");
		for(WebElement namelist:nameDropdownfOROR){
			if(namelist.isDisplayed() && countnew == 0){
			WebUtility.accessWebUtility().clickElement(namelist);
			SuiteUtility.accessSuiteUtility().selectvaluefromDropdownusingDatadojo(namelist,"Video Format");
			countnew++;
			SuiteUtility.accessSuiteUtility().setValueusinglabel("Value", "HD", 1);
			}
			else if(namelist.isDisplayed() && countnew == 1) {
				WebUtility.accessWebUtility().clickElement(namelist);
				SuiteUtility.accessSuiteUtility().selectvaluefromDropdownusingDatadojo(namelist,"Resolution");
				SuiteUtility.accessSuiteUtility().setValueusinglabel("Value", "1920x1080", 2);
				WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
				
			}
		}	
	
		/** click on Search button */
		TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search Button",1,	"EQ",
				WebUtility.accessWebUtility().clickElement(MonitorTaskOR.getElement("SEARCH_BUTTON")) == 1 ? 1 : 0, 1);
		/** check HD format file for OR operator**/
		int GlitchFile = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("Glitch-FULL.mov");
		int minutesFile = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("10 minutes.mxf");
		TLM.accessTLM().addReport("[Report : Test] :Glitch file is available",1, "EQ",GlitchFile ,1);
		TLM.accessTLM().addReport("[Report : Test] :OR operator is working in Metadata: Glitch and 10 minutes file is visible",1, "EQ",minutesFile ,1);
		/** check number of HD file */
		List<WebElement> numberofHDORFile = SuiteUtility.accessSuiteUtility().getAnchorWithClass("withoutColour FileNameLink");
		int HDORcount = 0;
		for(WebElement elem:numberofHDORFile){
			if(elem.isDisplayed())
			{
				HDORcount++;
			}
		}
		TLM.accessTLM().addReport("[Report : Test] : 1 HD and 1920x1080 resolution file is available",1, "EQ",HDORcount==2 ? 1:0 ,1);

		/** Steps of POS_GUI_Y447 **/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("New Search");
		/** Click on Name dropdown and select video format */
		List<WebElement> NameDropdown =  SuiteUtility.accessSuiteUtility().selectvalueUsingDataDojo("infoItemSelectBox");
		for(WebElement namelist:NameDropdown){
			if(namelist.isDisplayed()){
			WebUtility.accessWebUtility().clickElement(namelist);
			SuiteUtility.accessSuiteUtility().selectvaluefromDropdownusingDatadojo(namelist,"Video Format");
			break;
		}
		}
		/** pass value in text box */
		SuiteUtility.accessSuiteUtility().setValueusinglabel("Value", "HD", 1);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("HD");
		/** click on Testplan */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Choose Test Plans");
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Enable All Logs GlobalTestPlan"), 1);
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		/** select Content Location */
		MonitorTask.accessMonitorTask().expandComboBoxAfterText("Content Location", 1);
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("\\\\192.168.4.150"), 1);
		/** click on Search button */
		TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search Button",1,	"EQ",
				WebUtility.accessWebUtility().clickElement(MonitorTaskOR.getElement("SEARCH_BUTTON")) == 1 ? 1 : 0, 1);

		/** check HD file **/
		int Glitchfile = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("Glitch-FULL.mov");
		TLM.accessTLM().addReport("[Report : Test case POS_GUI_Y447] :Tesplan and content location is selected during Serch of HD format: glitch file is visible",1, "EQ",Glitchfile ,1);
		/** check number of HD file */
		List<WebElement> HDFile = SuiteUtility.accessSuiteUtility().getAnchorWithClass("withoutColour FileNameLink");
		int newHDcount = 0;
		for(WebElement elem:HDFile){
			if(elem.isDisplayed())
			{
				newHDcount++;
			}
		}
		TLM.accessTLM().addReport("[Report : Test] : 1 HD file is available",1, "EQ",HDcount==1 ? 1:0 ,1);

		/** steps of POS_GUI_Y448 */
	    MonitorTask.accessMonitorTask().saveSearch("POS_GUI_Y448");
	    int clickeonPOS_GUI_Y448 = SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("POS_GUI_Y448");
	    TLM.accessTLM().addReport("[Report : Test] :Search is saved successfully",1, "EQ",clickeonPOS_GUI_Y448 ,1);
	    /** check HD file **/
		int savedfile = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("Glitch-FULL.mov");
		TLM.accessTLM().addReport("[Report : Test Case POS_GUI_Y448] :saved glitch file is visible for Video format",1, "EQ",savedfile ,1);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y446. ", 1);
		MonitorTask.accessMonitorTask().deleteSearchQuery("POS_GUI_Y448");
	}

}
