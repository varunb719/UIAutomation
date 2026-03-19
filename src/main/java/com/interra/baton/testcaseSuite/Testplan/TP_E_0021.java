package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.amazonaws.services.fsx.model.UpdateFileSystemOntapConfiguration;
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
public class TP_E_0021 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that save as is working fine for image description section.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_E_0021");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_E_0021(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Testplan.accessTestplan().testplanSettingsSection("Global Test Plan","Supported Formats",1);
		TreeMap<String,TreeMap<String,ArrayList<String>>> FormatTable = new TreeMap<String,TreeMap<String,ArrayList<String>>>();
		ArrayList<String> list0 = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> innermap=new TreeMap<String, ArrayList<String>>(); 
		innermap.put("GIF",list0); 
		innermap.put("JPEG",list0); 
		FormatTable.put("Elementary Image Formats", innermap);
	//	try { 
			Testplan.accessTestplan().setSupportedFormatInsideTestplan(FormatTable);
		//}
		//catch(Exception e) {
		//	 TLM.accessTLM().addReport(" [ REPORT | TP_E_0021 ] :  Supported Format related issue filled ",1);
		//}
		
		TreeMap<String,String> FormatTable1 = new TreeMap<String,String>();
		FormatTable1.put("Image","Image Description");
		Testplan.accessTestplan().saveasTestplanSection("Global Test Plan","ID1",FormatTable1);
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
			Browser.getBrowserInstance().delay(5);
			elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
			 wb = elementparser.getElementObj();
		     flag=0;
			 list = new ArrayList<WebElement>();
			 list = wb.findElements(By.tagName("span"));
			 for (WebElement e: list) {
					if(e.getText().trim().equals("Image") && e.isDisplayed()){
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
					if(e.getText().trim().equals("Image Description")){
						e.click();
						break;
					}
			 	}	
				int FLAG=0;
				elementparser = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM");
				wb = elementparser.getElementObj();
				for (WebElement e:wb.findElements(By.tagName("a"))) {
						if(e.getText().trim().equals("ID1")){
							FLAG+=1;
							break;		
						}
				}
				 TLM.accessTLM().addReport(" [ REPORT | TP_E_0021 ] :  Save as is working fine for Image description section ",1,"EQ", FLAG==1?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0021 ..... ",1); 
     }
}