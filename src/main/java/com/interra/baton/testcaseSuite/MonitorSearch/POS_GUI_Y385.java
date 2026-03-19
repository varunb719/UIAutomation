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

public class POS_GUI_Y385 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y385 :Verify that user is able to search on the basis of Exclude Audio/Video quality issues from Search filter.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y385");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y385(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y385. ",1);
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
		
		/**Click on Video/Image Dropdown.**/
		MonitorTask.accessMonitorTask().expandComboBoxAfterText("Video/Image", 1);
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if(elem.isDisplayed() && null!= elem.getAttribute("role") && elem.getAttribute("role").equals("menuitemcheckbox") && elem.getAttribute("title").trim().equals("Black Bars")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Black Bars in Video/Image Dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		
		/**Click on Include/Exclude Dropdown under Quality issues.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("role") && elem.getAttribute("role").equals("option") && elem.getText().trim().equals("Include")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Include/Exclude Dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**Click on Exclude option.**/
		/**Values fetch from Dropdown.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if(elem.isDisplayed() && null!= elem.getAttribute("aria-label") && elem.getAttribute("aria-label").trim().equals("Exclude")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Exclude Option in the dropdown.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		/**Click on Audio Dropdown.**/
		MonitorTask.accessMonitorTask().expandComboBoxAfterText("Audio", 1);
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if(elem.isDisplayed() && null!= elem.getAttribute("role") && elem.getAttribute("role").equals("menuitemcheckbox") && elem.getAttribute("title").trim().equals("Silence")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Slience in Audio Dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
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
		List<String> internalList = new ArrayList<String>();
		internalList = this.conditionCheck();
		if(internalList.size() >0 && !internalList.contains("silence.wav") && !internalList.contains("village_300_2f.m2v") && !internalList.contains("demostream.avi")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to search on basis of Exclude Video/Image quality issues.", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to search on basis of Exclude Video/Image quality issues.", 1, "EQ", 0, 1);
		}
		/**POS_GUI_Y380**/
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
					elem.sendKeys("SaveSearchY385");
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
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			savePopup=SuiteUtility.accessSuiteUtility().getBatonPopup();
			if(savePopup != null) {
				WebUtility.accessWebUtility().selectPopupFormButton(savePopup, "save");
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
			if(null!=elem.getAttribute("name") && elem.getAttribute("name").equals("SaveSearchY385")){
				TLM.accessTLM().addReport("[ REPORT | Testcase ] : Clicking on   "+  elem.getAttribute("name") + ".", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		List<String> internalList1 = new ArrayList<String>();
		internalList1 = this.conditionCheck();
		if(internalList1.equals(internalList)) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to search on the basis of Exclude Audio/Video quality issues from Search filter.", 1, "EQ", 1, 1);
			MonitorTask.accessMonitorTask().deleteSearchQuery("SaveSearchY385");
			return;
		}
		MonitorTask.accessMonitorTask().deleteSearchQuery("SaveSearchY385");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User is able to search on the basis of Exclude Audio/Video quality issues from Search filter.", 1, "EQ", 0, 1);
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y385. ", 1);
	}
}
