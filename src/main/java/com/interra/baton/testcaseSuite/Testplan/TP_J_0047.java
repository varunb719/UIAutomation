package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0047 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Selective Analysis is not present in Global Settings ..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_J_0047");
		attributeMap.put("SVN_REVISION","71438");	
	}
	public TP_J_0047(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		//Step 1 :Go to Planner->Test Plans->Global Settings->Verification Settings->Audio Settings.
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb= elementparser1.getElementObj();
		elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb= elementparser1.getElementObj();
		WebElement Tableregion = null;
		Table objTable  =null;
		List<WebElement> Divlist= ElementParser.accessParser().getListOfElements("div",wb);
		for(WebElement div : Divlist){
				if(div.getAttribute("class")!=null && div.getAttribute("class").equals("dijitTitlePaneContentOuter")){
					if(div.isDisplayed()){
					Tableregion =div;
					break;
				}}
			}				
		for(WebElement elem : ElementParser.accessParser().getListOfElements("table",Tableregion)){
		try{			
			objTable = new Table(elem);
				break;
				}
		catch(Exception e){
				e.printStackTrace();
				}
			}			
		int flag=1;
		int Row =objTable.getRowCount();
		int Col =objTable.getColCountOfRow(Row-1);
		for(int row=0;row<Row;row++){	
				if(objTable.getCellInstance(row,0).getText()!=null && objTable.getCellInstance(row,0).getText()=="Selective Analysis"){
					flag=0;
					break;
			}
			}
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0047] :Selective Analysis should not present in Common Settings of Global Settings.",
				1, "EQ",flag==1?1:0, 1);
}


	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0047 ..... ",1); 
     }
}