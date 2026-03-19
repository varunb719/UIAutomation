package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y413 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y413 :Verify that task can be searched on the basis of Metadata, if AND operator is applied and multiple Name-value pairs are specified.>");
		attributeMap.put("JIRA_ID", "BTN-31828");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y413");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y413(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y413. ",1);
		/**Navigate to Tasks and Further to Search Menu.**/
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		// Some files which contains 'Silence' as Video/Image Error : village_300_2f.m2v , demostream.avi
		/**Click on Search menu**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getAttribute("name").contains(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Tab on Menu. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(30);
		/**Click on Operator Dropdown.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if(null != elem.getAttribute("role") && elem.getAttribute("role").trim().contains("option") && elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("OR"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Operator Dropdown. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		Browser.getBrowserInstance().delay(4);
		/**Values fetch from Dropdown.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", 
				ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj())) {
			if(elem.isDisplayed() && null!= elem.getAttribute("aria-label") && elem.getAttribute("aria-label").trim().equals(SuiteUtility.accessSuiteUtility().getValue("AND"))) {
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
			if(elem.isDisplayed() && null!= elem.getAttribute("value") && elem.getAttribute("value").trim().equals(SuiteUtility.accessSuiteUtility().getValue("Video_FR"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Frame Rate Option in the dropdown.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		/**Enter Text in Value Text.**/
		int i=0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("SMARTFOLDERDEFAULTPERFORMACTION").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").trim().contains(SuiteUtility.accessSuiteUtility().getValue("infoInput"))) {
				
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
			if(i==1 && null != elem.getAttribute("class") && elem.getAttribute("class").trim().contains("metaSelectDropDown")) {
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
			if(i==1 && elem.isDisplayed() && null!= elem.getAttribute("value") && elem.getAttribute("value").trim().equals(SuiteUtility.accessSuiteUtility().getValue("Video_RES"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Resolution Option in the dropdown.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(4);
				break;
			} else {
				if(null!= elem.getAttribute("value") && elem.getAttribute("value").trim().equals(SuiteUtility.accessSuiteUtility().getValue("Video_RES"))) {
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
			if(null != elem.getAttribute("name") && elem.getAttribute("name").trim().contains(SuiteUtility.accessSuiteUtility().getValue("infoInput"))) {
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y413. ", 1);
	}
}

