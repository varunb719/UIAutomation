package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y296 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that  Audio Language check is present in Search->Audio quality and user can search tasks based on this.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y296");
		attributeMap.put("SVN_REVISION","92520");	
	}
	
	public POS_GUI_Y296 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y296.",1);
		
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Language");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(5);
		internalList = this.conditionCheck();
		if(internalList.size() == 3 && internalList.contains("Short Documentary On The Niqab In France [English Subtitles] [Francais].mp4") ){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  'Image Signal level' is present on search page and works fine.", 1, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  'Image Signal level' is present on search page and works fine.", 1, "EQ", 0, 1);	
			}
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
					elem.sendKeys("SaveSearchY296");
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
					Browser.getBrowserInstance().delay(5);
					WebElement Popup = null;
					Browser.getBrowserInstance().delay(1);
					for (WebElement el : CommonUtility.getListOfElements("BATON_POPUP")) {
						if (el.isDisplayed()) {
							Popup = el;
							break;
						}
					}
					if(Popup != null) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button on Popup ONCE AGAIN. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
						Browser.getBrowserInstance().delay(5);
					}
					break;
				}
			}
		} else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Popup to Save Search does not Appear. Test Execution Stops.", 1, "EQ", 1, 0);
			return;
		}
		/**Open Saved Search**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("DELETESEARCHQUERY").getElementObj())){
			if(null!=elem.getAttribute("name") && elem.getAttribute("name").equals("SaveSearchY296")){
				TLM.accessTLM().addReport("[ REPORT | Testcase ] : Clicking on   "+  elem.getAttribute("name") + ".", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		List<String> internalList1 = new ArrayList<String>();
		internalList1 = this.conditionCheck();
		if(internalList1.equals(internalList)) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Save Search is also working fine for Video/Image Signal Level.", 1, "EQ", 1, 1);
			MonitorTask.accessMonitorTask().deleteSearchQuery("SaveSearchY296");
			return;
		}
		MonitorTask.accessMonitorTask().deleteSearchQuery("SaveSearchY296");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Save Search is also working fine for Video/Image Signal Level.", 1, "EQ", 0, 1);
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
	public final void cleanState()
	{
		TLM.accessTLM().addReport(" [ REPORT | CleanState ] : Execution initiated for POS_GUI_Y296.",1);
     }
}