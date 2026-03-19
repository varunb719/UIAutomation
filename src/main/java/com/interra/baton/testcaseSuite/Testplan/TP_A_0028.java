package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0028 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Ent Only: Verify that user cannot rename Test Plan successfully with user credentials..>");
		attributeMap.put("JIRA_ID", "BTN-23836");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0028");
		attributeMap.put("SVN_REVISION","<65412>");	
		attributeMap.put("Edition", "NotStandard");
	}
	public TP_A_0028(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		Browser.getBrowserInstance().delay(5);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user","user",1);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		int Testplan=0;
		int coumn=-1;
		int coumn1=-1;
		int flag1=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())) {
			Table objTable1 = new Table(elem);
			try{				
				coumn = objTable1.getColIdxOfHeader("Name");
				coumn1 = objTable1.getColIdxOfHeader("Actions");
			}catch(Exception e){
				e.getStackTrace();
			}			
			if (coumn > 0 && coumn1 >0)
				break;
		}
		List<WebElement> list = new ArrayList<WebElement>();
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
			if(objTable.getCellInstance(row,1).getText()!=null && objTable.getCellInstance(row,1).getText().trim().equals("Global Test Plan")){
				Testplan+=1;
				list = new ArrayList<WebElement>();
				list = objTable.getElementObjListOfCell(row,coumn1);
				for (WebElement element : list) {		
						if(null != element.getAttribute("src") && element.getAttribute("src").contains("dots-three-vertical")){
							TLM.accessTLM().addReport(" [ REPORT | TP_A_0028 ] : Clicking done on the More options .. ",
									1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
							ElementParser Testplan_region=ElementParser.accessParser().processElementAsForm("TESTPLAN_REGION");
							WebElement Elem = Testplan_region.getElementObj();
							for(WebElement elem :ElementParser.accessParser().getListOfElements("span",Elem)){
								if(elem.getText().trim().equals("Rename")){
									TLM.accessTLM().addReport(" [ REPORT | TP_A_0028 ] :  user can not rename any Test Plan  with user credentials ",
											1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 0 : 1, 1);
									flag1+=1;
									return;
								}
							}
						}		
				}
				if(flag1==0){
					TLM.accessTLM().addReport(" [ REPORT | TP_A_0028 ] : user can not rename any Test Plan  with user credentials... ",1, "EQ",1,1);
				
				}
			}
			}
			}
		}	
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0028 ..... ",1); 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
     }
}