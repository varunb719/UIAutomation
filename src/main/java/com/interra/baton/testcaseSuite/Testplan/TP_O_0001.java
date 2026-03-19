
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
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
public class TP_O_0001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the look and feel of Conformance Check page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_O_0001");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_O_0001(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		Testplan.accessTestplan().gotoConformanceChecks();
		ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb= elementparser1.getElementObj();
		int flag=0;
		List<WebElement> list= new ArrayList<WebElement>();
		List<String> list1= new ArrayList<String>();
		list=ElementParser.accessParser().getListOfElements("div", wb);
		for(WebElement e: list){
			list1.add(e.getText());
		}
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		if(list1.contains("Import") && list1.contains("Export") && list1.contains("Quick Edit"))
		{
				flag+=1;
				TLM.accessTLM().addReport(" [ REPORT | TP_O_0001 ] : All the buttons present on ConformanceChecks page",1, "EQ",1, 1);
			}	
		TLM.accessTLM().addReport(" [ REPORT | TP_O_0001 ] : All the buttons are present on ConformanceChecks page",1, "EQ",flag==1?1:0, 1);
		this.objBrowser.objTLM.addReport("ALB [Conformancepage] : This API takes user to specified Conformance Page.", 1);
		int count = 0;
		int row = 0 ;
		int col = 0;
		int flag1=0;
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		wb = elementparser.getElementObj();
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("table", wb);
		while (count < elemList.size()) {
			if(flag1==5){break;}
			Table objTable = new Table(elemList.get(count));
			row = objTable.getRowCount();
			col = objTable.getColCountOfRow(row-1);
			for(int i =0 ; i<row;i++){
				for(int j =0; j<col;j++){
					if(objTable.getCellInstance(i, j).getText().equals("All") || objTable.getCellInstance(i, j).getText().equals("Container")
						|| objTable.getCellInstance(i, j).getText().equals("Audio") || objTable.getCellInstance(i, j).getText().equals("Video")
						|| objTable.getCellInstance(i, j).getText().equals("Data")){
						flag1+=1;
						System.out.println(objTable.getCellInstance(i, j).getText());
					}
//					if(objTable.getCellInstance(i, j).getAttribute("class").equals("nav-text")){
						
					
				}
			}
		}
	}
	
		
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0001 ..... ",1); 
     }
}