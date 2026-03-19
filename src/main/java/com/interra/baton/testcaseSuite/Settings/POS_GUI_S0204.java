package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_S0204 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<check that if any of the default template is edited and deleted , "
				+ "then in restore the edited fields are rollbacked.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0204");
		attributeMap.put("SVN_REVISION","64785");	
	}
	
	public POS_GUI_S0204(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0204.",1);
		/*****************/
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		Browser.getBrowserInstance().delay(2);
		ArrayList<String> array2 = new ArrayList<String>();
		array2.add("Detailed Report");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array2);
		Browser.getBrowserInstance().delay(2);
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(array2);
		Browser.getBrowserInstance().delay(2);
		/*****************/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("ON");
		insidemap.put("Show Review Results",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
		
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		Browser.getBrowserInstance().delay(2);
		ArrayList<String> array = new ArrayList<String>();
		array.add("Detailed Report");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		Browser.getBrowserInstance().delay(2);
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(array);
		Browser.getBrowserInstance().delay(2);
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		int out = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Edit Button.", 1,
				"EQ", out, 1);
//		List<WebElement> ReportNames = wb.findElements(By.tagName("span"));
//		for(WebElement Name : ReportNames){
//			if(Name.getText().equals("Edit")){
//				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Clicking done on the "+ Name.getText().trim() + " button ",1,"EQ",WebUtility.accessWebUtility().clickElement(Name) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
		
		List<WebElement> spannames = wb.findElements(By.tagName("span"));
		for(WebElement elem : spannames){
			if(elem.getText().trim().equals("Errors")){
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Clicking done on the "+ elem.getText().trim() + " button ",1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}	
		}	
		int flag = 0 ;
		int result = 0 ;
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb2 = elementparser2.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb2)){
			if(flag == 1){
				if(elem.getAttribute("role") != null && elem.getAttribute("role").equals("checkBox")){
					if(!elem.isSelected()){
						result = 1;
						break;
						}
					}
				}else{
					if(elem.getText() != null && elem.getText().trim().equals("Show Review Results")){
						flag = 1;
						}
					}
		}
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : default template is edited and deleted , "
				+ "then in restore the edited fields are rollbacked.",1,"EQ",result, 1);
		}
		
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{ 
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0204.",1);
		}
}


