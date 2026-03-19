package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.util.concurrent.Monitor;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_Y444 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;


	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that new options are present in the video format section in search tab ." +
				                     "Verify that user can select any of the given options in video formats and files are search accordingly");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y444,POS_GUI_Y445");
		attributeMap.put("SVN_REVISION", "NONE");
	}

	public POS_GUI_Y444(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_Y444", 1);
	Navigator.navigateTo("Search");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/** Click on name dropdown and Select value */
		List<WebElement> Dropdown =  SuiteUtility.accessSuiteUtility().selectvalueUsingDataDojo("infoItemSelectBox");
		for(WebElement namelist:Dropdown){
			if(namelist.isDisplayed()){
			WebUtility.accessWebUtility().clickElement(namelist);
			SuiteUtility.accessSuiteUtility().selectvaluefromDropdownusingDatadojo(namelist,"Video Format");
			break;
		}
		}
		/** pass value in text box */
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("Value"));
		SuiteUtility.accessSuiteUtility().setValueusinglabel(SuiteUtility.accessSuiteUtility().getValue("Value"), "HD", 1);
		int HD = SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("HD");
		TLM.accessTLM().addReport("[Report : Test] :HD value is present",1, "EQ",HD ,1);
		/** check for PAL */
	
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("New Search");
		WebUtility.accessWebUtility().refreshBrowser();
	
		/** Click on name dropdown */
		List<WebElement> DropdownofPAL =  SuiteUtility.accessSuiteUtility().selectvalueUsingDataDojo("infoItemSelectBox");
		for(WebElement namelist:DropdownofPAL){
			if(namelist.isDisplayed()){
			WebUtility.accessWebUtility().clickElement(namelist);
			SuiteUtility.accessSuiteUtility().selectvaluefromDropdownusingDatadojo(namelist,"Video Format");
			break;
		}
		}
	
		/** pass value in text box */
		SuiteUtility.accessSuiteUtility().setValueusinglabel(SuiteUtility.accessSuiteUtility().getValue("Value"), "PAL", 1);
		int PAL = SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PAL");
		TLM.accessTLM().addReport("[Report : Test] :PAL value is present",1, "EQ",PAL ,1);
		/** Check for component */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("New Search");
		WebUtility.accessWebUtility().refreshBrowser();
		List<WebElement> Dropdownofcomp =  SuiteUtility.accessSuiteUtility().selectvalueUsingDataDojo("infoItemSelectBox");
		for(WebElement namelist:Dropdownofcomp){
			if(namelist.isDisplayed()){
			WebUtility.accessWebUtility().clickElement(namelist);
			SuiteUtility.accessSuiteUtility().selectvaluefromDropdownusingDatadojo(namelist,"Video Format");
			break;
		}
		}
	
		/** pass value in text box */
		SuiteUtility.accessSuiteUtility().setValueusinglabel(SuiteUtility.accessSuiteUtility().getValue("Value"), "Component", 1);
		int com = SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Component");
		TLM.accessTLM().addReport("[Report : Test] :Component is present",1, "EQ",com ,1);
		/** Steps for POS_GUI_Y445 */
	     WebUtility.accessWebUtility().refreshBrowser();
		/* Search task for HD format */
		/** Click on name dropdown and Select value */
		List<WebElement> nameDropdown =  SuiteUtility.accessSuiteUtility().selectvalueUsingDataDojo("infoItemSelectBox");
		for(WebElement namelist:nameDropdown){
			if(namelist.isDisplayed()){
			WebUtility.accessWebUtility().clickElement(namelist);
			SuiteUtility.accessSuiteUtility().selectvaluefromDropdownusingDatadojo(namelist,"Video Format");
			break;
		}
		}
		/** pass value in text box */
		SuiteUtility.accessSuiteUtility().setValueusinglabel(SuiteUtility.accessSuiteUtility().getValue("Value"), "HD", 1);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("HD");
		/** click on Search button */
		TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search Button",1,	"EQ",
				WebUtility.accessWebUtility().clickElement(MonitorTaskOR.getElement("SEARCH_BUTTON")) == 1 ? 1 : 0, 1);
		/** check HD format file **/
		int HDFile = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("Glitch-FULL.mov");
		TLM.accessTLM().addReport("[Report : Test] :HD file is available",1, "EQ",HDFile ,1);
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
		WebUtility.accessWebUtility().refreshBrowser();
		/** Check PAL format file */
		/** Click on name dropdown */
		List<WebElement> nameDropdownofPAL =  SuiteUtility.accessSuiteUtility().selectvalueUsingDataDojo("infoItemSelectBox");
		for(WebElement namelist:nameDropdownofPAL){
			if(namelist.isDisplayed()){
			WebUtility.accessWebUtility().clickElement(namelist);
			SuiteUtility.accessSuiteUtility().selectvaluefromDropdownusingDatadojo(namelist,"Video Format");
			break;
		}
		}
	
		/** pass value in text box */
		SuiteUtility.accessSuiteUtility().setValueusinglabel(SuiteUtility.accessSuiteUtility().getValue("Value"), "PAL", 1);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PAL");
		/** click on Search button */
		TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search Button",1,	"EQ",
				WebUtility.accessWebUtility().clickElement(MonitorTaskOR.getElement("SEARCH_BUTTON")) == 1 ? 1 : 0, 1);
		/** check PAL format file **/
		int PALFile = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("10 minutes.mxf");
		TLM.accessTLM().addReport("[Report : Test] :PAL file is available",1, "EQ",PALFile ,1);
		/** check number of PAL file */
		List<WebElement> numberofPALFile = SuiteUtility.accessSuiteUtility().getAnchorWithClass("withoutColour FileNameLink");
		int PALcount = 0;
		for(WebElement elem:numberofPALFile){
			if(elem.isDisplayed())
			{
				PALcount++;
			}
		}
		TLM.accessTLM().addReport("[Report : Test] :3 PAL file is available",1, "EQ",PALcount==3 ? 1:0 ,1);
		/** Search Component format file */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("New Search");
		WebUtility.accessWebUtility().refreshBrowser();
		/** Click on name dropdown */
		List<WebElement> nameDropdownofcomp =  SuiteUtility.accessSuiteUtility().selectvalueUsingDataDojo("infoItemSelectBox");
		for(WebElement namelist:nameDropdownofcomp){
			if(namelist.isDisplayed()){
			WebUtility.accessWebUtility().clickElement(namelist);
			SuiteUtility.accessSuiteUtility().selectvaluefromDropdownusingDatadojo(namelist,"Video Format");
			break;
		}
		}
	
		/** pass value in text box */
		SuiteUtility.accessSuiteUtility().setValueusinglabel(SuiteUtility.accessSuiteUtility().getValue("Value"), "Component", 1);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Component");
		/** click on Search button */
		TLM.accessTLM().addReport(" [ REPORT | searchTasks ] : Clicking done on the Search Button",1,	"EQ",
				WebUtility.accessWebUtility().clickElement(MonitorTaskOR.getElement("SEARCH_BUTTON")) == 1 ? 1 : 0, 1);
		/** check Component format file **/
		int componentFile = SuiteUtility.accessSuiteUtility().checkAnchorTagWithText("Profile.gxf");
		TLM.accessTLM().addReport("[Report : Test Case POS_GUI_Y445] :Component and all other format file is available",1, "EQ",componentFile ,1);
		/** check number of Component file */
		List<WebElement> numberofCOMFile = SuiteUtility.accessSuiteUtility().getAnchorWithClass("withoutColour FileNameLink");
		int COMcount = 0;
		for(WebElement elem:numberofCOMFile){
			if(elem.isDisplayed())
			{
				COMcount++;
			}
		}
		TLM.accessTLM().addReport("[Report : Test] :4 Component file is available",1, "EQ",COMcount==4 ? 1:0 ,1);
	
 
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y445. ", 1);
	}


}
