package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_E_0011 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that save as is working fine for H.264 video section.- Verify this for all the other format specific sections in Video.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_E_0011");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_E_0011(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		//TODO IMPORT Global Test Plan
		TreeMap<String,String> FormatTable = new TreeMap<String,String>();
		FormatTable.put("Video","H.264 Video");
		Testplan.accessTestplan().saveasTestplanSection("Global Test Plan","H264Video",FormatTable);
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlans/Sections");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj(); 
		List<WebElement> list1 = new ArrayList<WebElement>();
//		Rows per page is not working fine so thats why need to change to 50 
		list1 = ElementParser.accessParser().getListOfElements("option",wb);
		for (WebElement elem : list1){
			if(elem.getText().equals("50")){
				WebUtility.accessWebUtility().clickElement(elem);
			}
		  }
		Browser.getBrowserInstance().delay(5);
	    elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
	    wb = elementparser.getElementObj();
		int flag=0;
		List<WebElement> list = new ArrayList<WebElement>();
		list = wb.findElements(By.tagName("span"));
		for (WebElement e : list) {
			if(e.getText().equals("Format Specific"))
			{
				int index=list.indexOf(e);
				list.subList(index, list.size()).clear();
				Collections.reverse(list);
				for(WebElement elem1 : list){
					if(elem1.getAttribute("class")!=null &&elem1.getAttribute("class").trim().equals("dijitInline dijitTreeExpando dijitTreeExpandoClosed")){        	  
                    	  WebUtility.accessWebUtility().clickElement(elem1);
                    	  flag+=1;
                    	  break;
                   }
				}}
				if(flag==1){break;}
			}
			elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
			 wb = elementparser.getElementObj();
		     flag=0;
			 list = new ArrayList<WebElement>();
			 list = wb.findElements(By.tagName("span"));
			 for (WebElement e: list) {
					if(e.getText().trim().equals("Video") && e.isDisplayed()){
						int index=list.indexOf(e);
						list.subList(index, list.size()).clear();
						Collections.reverse(list);
						for(WebElement elem1 : list){
							if(elem1.getAttribute("class")!=null &&elem1.getAttribute("class").trim().equals("dijitInline dijitTreeExpando dijitTreeExpandoClosed")){        	  
		                    	  WebUtility.accessWebUtility().clickElement(elem1);
		                    	  flag+=1;
		                    	  break;
		                  }	
					}}
					if(flag==1){break;}		
			 }
			 Browser.getBrowserInstance().delay(5);
			 elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
			 wb = elementparser.getElementObj();
		     flag=0;
			 list = new ArrayList<WebElement>();
			 list = wb.findElements(By.tagName("span"));
			 for(WebElement e: list) {
					if(e.getText().trim().equals("H.264 Video")){
						e.click();
						break;
					}
			 	}	
				int FLAG=0;
				elementparser = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM");
				wb = elementparser.getElementObj();
				for (WebElement e:wb.findElements(By.tagName("a"))) {
						if(e.getText().trim().equals("H264Video")){
							FLAG+=1;
							break;		
						}
				}
				 TLM.accessTLM().addReport(" [ REPORT | TP_E_0011 ] :  Save as is working fine for H.264 Video  in Video  section ",1,"EQ", FLAG==1?1:0, 1);
		}

	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0011 ..... ",1); 
     }
}