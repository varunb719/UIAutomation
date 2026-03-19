package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y416 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y416 :Verify that, at Baton Tasks-Search page,a new search “Metadata” parameter has been added for single-multiple tasks info searching.>");
		attributeMap.put("JIRA_ID", "BTN-31449,30362");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y416");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y416(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y416. ",1);
		/**Navigate to Tasks and Further to Search Menu.**/
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		// Some files which contains 'Silence' as Video/Image Error : village_300_2f.m2v , demostream.avi
		/**Click on Search menu**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getAttribute("name").contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Tab on Menu. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(30);
		/**Click on Operator Dropdown.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if(null != elem.getAttribute("role") && elem.getAttribute("role").trim().contains("option") && elem.getText().trim().equals("OR")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Operator Dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		Browser.getBrowserInstance().delay(4);
		/**Values fetch from Dropdown.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if(elem.isDisplayed() && null!= elem.getAttribute("aria-label") && elem.getAttribute("aria-label").trim().equals("AND")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on AND Option in the dropdown.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**Click on Name Dropdown under Metadata.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("select", 
				ElementParser.accessParser().processElementAsForm("SMARTFOLDERDEFAULTPERFORMACTION").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").trim().contains("metaSelectDropDown")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Name Dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Click on Frame Rate option.**/
		/**Values fetch from Dropdown.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("option", 
				ElementParser.accessParser().processElementAsForm("SMARTFOLDERDEFAULTPERFORMACTION").getElementObj())) {
			if(elem.isDisplayed() && null!= elem.getAttribute("value") && elem.getAttribute("value").trim().equals("Video_FR")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Frame Rate Option in the dropdown.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		/**Enter Text in Value Text.**/
		int i=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("SMARTFOLDERDEFAULTPERFORMACTION").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").trim().contains("infoInput")) {
				
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on value text field. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(2);
					elem.sendKeys("25");
					Browser.getBrowserInstance().delay(2);
					elem.sendKeys(Keys.ENTER);
					Browser.getBrowserInstance().delay(4);
					break;
			}
		}
		/**Click on + icon**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SMARTFOLDERDEFAULTPERFORMACTION").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").trim().contains("wbPlusIcon")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on + icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		/**Click on Name Dropdown under Metadata.**/
		Browser.getBrowserInstance().delay(5);
		i=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("select", 
				ElementParser.accessParser().processElementAsForm("SMARTFOLDERDEFAULTPERFORMACTION").getElementObj())) {
			if(i==1 && null != elem.getAttribute("role") && elem.getAttribute("role").trim().contains("listbox")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Name Dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			} else {
				i++;
			}
			if(i > 3){
				break;
			}
		}
		/**Click on Resolution option.**/
		/**Values fetch from Dropdown.**/
		i=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("option", 
				ElementParser.accessParser().processElementAsForm("SMARTFOLDERDEFAULTPERFORMACTION").getElementObj())) {
			if(i==1 && elem.isDisplayed() && null!= elem.getAttribute("value") && elem.getAttribute("value").trim().equals("Video_RES")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Resolution Option in the dropdown.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			} else {
				if(null!= elem.getAttribute("value") && elem.getAttribute("value").trim().equals("Video_RES")) {
					i++;
				}
			}
			if(i > 3){
				break;
			}
		}
		/**Enter Text in Value Text.**/
		i=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("SMARTFOLDERDEFAULTPERFORMACTION").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").trim().contains("infoInput")) {
				if(i==1) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on value text field. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(2);
					elem.sendKeys("720x608");
					Browser.getBrowserInstance().delay(2);
					elem.sendKeys(Keys.ENTER);
					Browser.getBrowserInstance().delay(4);
					break;
				}else {
					i++;
				}
				if(i>3){
					break;
				}
			}
		}
		/**Click on Search Button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		List<String> internalList = new ArrayList<String>();
		internalList = this.conditionCheck();
		if(internalList.size() ==5 && internalList.contains("example.mxf") && internalList.contains("trailer.gxf")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to search on basis of Exclude Video/Image quality issues.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to search on basis of Exclude Video/Image quality issues.", 1, "EQ", 0, 1);
		}
		/**Save the search**/
		/**Click on Save Search Button**/
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchsaveicon") && null != elem.getAttribute("title") && elem.getAttribute("title").equals("Save Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Search button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**Input Save Search Name**/
		WebElement savePopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(savePopup != null) {
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", savePopup)) {
				if(null != elem.getAttribute("name") && elem.getAttribute("name").equals("searchname")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Input Textbox.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					elem.sendKeys("SaveSearchY416");
					Browser.getBrowserInstance().delay(3);
					elem.sendKeys(Keys.ENTER);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			/**Click on Save Button on Popup.**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div", savePopup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("save") && elem.getText().trim().equals("Save")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button on Popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					SuiteUtility.accessSuiteUtility().clickOnDivWithText("Save");
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
		} else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Popup to Save Search does not Appear. Test Execution Stops.", 1, "EQ", 1, 0);
			return;
		}
		/**Open Saved Search**/
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("DELETESEARCHQUERY").getElementObj())){
			if(null!=elem.getAttribute("name") && elem.getAttribute("name").equals("SaveSearchY416")){
				TLM.accessTLM().addReport("[ REPORT | Testcase ] : Clicking on   "+  elem.getAttribute("name") + ".", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		List<String> internalList1 = new ArrayList<String>();
		internalList1 = this.conditionCheck();
		if(internalList.equals(internalList1)) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Save Operation is working fine. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Save Operation is working fine. ", 1, "EQ", 0, 1);
		}
		/**
		 * Click on Modify Search Button.
		 */
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("editsearchicon") && null != elem.getAttribute("title") && elem.getAttribute("title").equals("Modify")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Modify Search button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**Click on - sign**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SMARTFOLDERDEFAULTPERFORMACTION").getElementObj())) {
			if(elem.isDisplayed() && null != elem.getAttribute("class") && elem.getAttribute("class").trim().contains("wbMinusIcon") && elem.getAttribute("value").contains("1")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on - sign. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
		/**Click on Search Button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		internalList.clear();
		internalList = this.conditionCheck();
		if(internalList.size() ==8 && !internalList.contains("CMXC07053_TEST_ERRORFIELD_RINGING")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to select single or multiple item values and sequentially provide the same.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to select single or multiple item values and sequentially provide the same.", 1, "EQ", 0, 1);
		}
		MonitorTask.accessMonitorTask().deleteSearchQuery("SaveSearchY416");
	}
	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck(){
		Browser.getBrowserInstance().delay(5);
		  int fileName = -1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("File");
				if (fileName > 0 )
					break;
		  }
		  List<String> list1= new ArrayList<String>();
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		  for (WebElement elem : l){
        Table objTable = new Table(elem);  
	        	for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
                  list1.add(ele.getText());
		  }
		  }
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y416. ", 1);
	}
}

