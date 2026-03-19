
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_E_0056 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user is able to edit a sample section named in unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_E_0056");
		attributeMap.put("SVN_REVISION","<23092016>");	
	}
	public TP_E_0056(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_E_0056 ..... ",1);
		Home.accessHome().batonLogin("admin","admin", 1);
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlans/Sections");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj(); 
		Browser.getBrowserInstance().delay(5);
	    elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
	    wb = elementparser.getElementObj();
		int flag=0;
		List<WebElement> list = new ArrayList<WebElement>();
		List<String> sectionList = new ArrayList<String>();
		for(WebElement div : wb.findElements(By.tagName("div"))){
			if(div.getAttribute("class")!=null && div.getAttribute("class").equals("dijitTreeRow")){
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = div.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for(WebElement span : list1){
					if(flag==1 && span.getAttribute("class")!=null && span.getAttribute("class").equals("dijitInline dijitTreeExpando dijitTreeExpandoClosed")){
						TLM.accessTLM().addReport(" [ MESS | Testcase ] : Format Independent is in closed now going to click on + ",1, "EQ",WebUtility.accessWebUtility().clickElement(span), 1);													
						break;						
					}
					if(span.getText().equals("Format Independent")){
						flag=1;
					}
				}
		}		
		}
		elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
	    wb = elementparser.getElementObj();
		for(WebElement divs : wb.findElements(By.tagName("div"))){
			if(divs.getAttribute("class")!=null && divs.getAttribute("class").equals("dijitTreeNodeContainer")){
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = divs.findElements(By.tagName("span"));
				Collections.reverse(list1);
				for(WebElement span : list1){
					if(span.getText().equals("Audio Description")){
						flag=1;
						TLM.accessTLM().addReport(" [ MESS | Testcase ] : Click on Audio description....",1, "EQ",WebUtility.accessWebUtility().clickElement(span), 1);
						break;
					}
				}
			}
		
		}
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(" [ MESS | Testcase ] : Clicked on Audio description....",1, "EQ",flag==1?1:0, 1);
		int FLAG=0;
		elementparser=ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		wb=elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {		
		 System.out.println(Elem.getText());
		 if(Elem.getText().equals("Create")){
		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +Elem.getText().trim() + " .. ",
		 1, "EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 :
		 0, 1);
		 break;
		 }
		 }
		Browser.getBrowserInstance().delay(5);
		flag=0;
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		list = webelementpop.findElements(By.tagName("input"));
		for (WebElement e: list) {
				if(e.getAttribute("id")!=null && e.getAttribute("id").equals("createSectionName")){
					e.clear();
					e.sendKeys("뮻호뮻호");
					flag=1;
					break;
				}
				
			}
		list = webelementpop.findElements(By.tagName("span"));
		for (WebElement e: list) {
			 if ((flag== 1 && null != e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").equals("containerNode"))||e.getText().equalsIgnoreCase("containerNode")) {
					Browser.getBrowserInstance().delay(2);
					WebUtility.accessWebUtility().clickElement(e);
					e.click();
					break;
					}
		}
		Browser.getBrowserInstance().delay(8);
		elementparser = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM");
		wb = elementparser.getElementObj();
		flag=0;
		list = wb.findElements(By.tagName("a"));
			for (WebElement e: list) {
				System.out.println(e.getText());
				if(e.getText().trim().equals("뮻호뮻호")){
					flag=1;
					break;
				}}
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(" [ MESS | Testcase ] : Verified that user can create new sections for any file format in the shared sections..",1, "EQ",flag==1?1:0, 1);		
		//COPY UNICODE
		int coumn=-1;
		int coumn1=-1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())) {
			Table objTable1 = new Table(elem);
			try{				
				coumn = objTable1.getColIdxOfHeader("Name");
				coumn1 = objTable1.getColIdxOfHeader("Actions");
			}catch(Exception e){
				e.getStackTrace();
			}			
			if (coumn > -1 && coumn1 >-1)
				break;
		}
		int flag1=0;
		List<WebElement> list2 = new ArrayList<WebElement>();
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())){
			if(flag1==1){
				break;}
			Table objTable = new Table(tableElem);		
			int Row =objTable.getRowCount();
			int coumns = objTable. getColCountOfRow(Row-1);
			if(Row>0){
			for(int row=0;row<Row;row++){
					if(flag1==1){
						break;}
			if(objTable.getCellInstance(row,0).getText()!=null && objTable.getCellInstance(row,0).getText().trim().equals("Sample Section")){
				list = new ArrayList<WebElement>();
				list = objTable.getElementObjListOfCell(row,coumn1);
				for (WebElement element : list) {
					if((null != element.getAttribute("class")) && element.getAttribute("class").contains("copyicon")){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the copy button for sample section .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						flag1+=1;
						break;
					}
				}
			}
		}}}
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		list = webelementpop.findElements(By.tagName("span"));
		for (WebElement e: list) {
			 if ((flag1== 1 && null != e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").equals("containerNode"))||e.getText().equalsIgnoreCase("containerNode")) {
					Browser.getBrowserInstance().delay(2);
					WebUtility.accessWebUtility().clickElement(e);
					break;
					}
		}
		elementparser = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM");
		wb = elementparser.getElementObj();
		flag=0;
		list = wb.findElements(By.tagName("a"));
			for (WebElement e: list) {
				System.out.println(e.getText());
				if(e.getText().trim().equals("Copy of Sample Section")){
					flag=1;
					break;
				}}
 		Browser.getBrowserInstance().delay(3);	
		//DELETE UNICODE
		this.deletesection("뮻호뮻호");
		elementparser = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM");
		wb = elementparser.getElementObj();
		flag=1;
		list = wb.findElements(By.tagName("a"));
			for (WebElement e: list) {
				if(e.getText().trim().equals("뮻호뮻호")){
					flag=0;
					break;
				}}
 		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport(" [ MESS | Testcase ] :Verified that user can delete copy of sample sections for any file format in the shared sections..",1, "EQ",flag==1?1:0, 1);
	
	}
	
	private void deletesection(String Sectionname){
		int flag1=0;
		int coumn=-1;
		int coumn1=-1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())) {
			Table objTable1 = new Table(elem);
			try{				
				coumn = objTable1.getColIdxOfHeader("Name");
				coumn1 = objTable1.getColIdxOfHeader("Actions");
			}catch(Exception e){
				e.getStackTrace();
			}			
			if (coumn > -1 && coumn1 >-1)
				break;
		}
		
		List<WebElement>  list = new ArrayList<WebElement>();
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())){
			if(flag1==1){
				break;}
			Table objTable = new Table(tableElem);		
			int Row =objTable.getRowCount();
			int coumns = objTable. getColCountOfRow(Row-1);
			if(Row>0){
			for(int row=0;row<Row;row++){
					if(flag1==1){
						break;}
			if(objTable.getCellInstance(row,0).getText()!=null && objTable.getCellInstance(row,0).getText().trim().equals(Sectionname)){
				list = new ArrayList<WebElement>();
				list = objTable.getElementObjListOfCell(row,coumn1);
				for (WebElement element : list) {
					if((null != element.getAttribute("class")) && element.getAttribute("class").contains("deletetemplate")){
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the copy button for sample section .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
						flag1+=1;
						break;
					}
				}
			}
		}}}
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		list = webelementpop.findElements(By.tagName("span"));
		for (WebElement e: list) {
			 if ((flag1== 1 && null != e.getAttribute("data-dojo-attach-point") && e.getAttribute("data-dojo-attach-point").equals("containerNode"))||e.getText().equalsIgnoreCase("containerNode")) {
					Browser.getBrowserInstance().delay(2);
					WebUtility.accessWebUtility().clickElement(e);
					break;
					}
		}
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_0056 ..... ",1); 
     }
}