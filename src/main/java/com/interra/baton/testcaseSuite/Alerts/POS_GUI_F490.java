package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_F490 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F490");
	}

	public POS_GUI_F490(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_F490", 1);
//		#FF0000 - RED
//		#0000FF -Blue
//		#008000 -Green
//		#800080 - Purple
		RestApiCaller.accessRestApiCaller().importReportTemplate("Color_Template", true);
		ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\ALLTypeSeverityTP.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
		/** Schedule file. **/
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "ALLTypeSeverityTP");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
     	/**Click on Search on Menu.**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search on Menu Tab.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
     	/***Enter the regular expression***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").contains("filename")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on file name textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				elem.clear();
				elem.sendKeys("CSM_MultitaskingKids.mpg");
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/** Click on search button **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")&& elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(15);
		/**Verify total number of tasks on all tasks page.**/
		List<String> internalList = new ArrayList<String>();
		internalList = this.conditionCheck();
		if(internalList.size() >0 && internalList.contains("CSM_MultitaskingKids.mpg") && internalList.contains("CSM_MultitaskingKids.mpg")) {
			System.out.println("found...............");
		}
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Color_Template");
        List<Map<String, String>> colorInfoList = RMLParser.accessRMLParser().getParaTextAndColor(rml_filename);
        HashMap<String, Integer> colorMatchMap = new HashMap<>();
        for (Map<String, String> m : colorInfoList) {
            if(m.get("text").equals("Warning") && m.get("textColor").equals("#008000")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Serious") && m.get("textColor").equals("#0000ff")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Info") && m.get("textColor").equals("#800080")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Fatal") && m.get("textColor").equals("#ff0000")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
        }
        System.out.println(colorMatchMap);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_F485 ] : After editing the color of different severity and it is reflected properly in PDF reports...",
				1, "EQ",colorMatchMap.keySet().size() , 4);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_F490 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Color_Template", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
	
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
}
