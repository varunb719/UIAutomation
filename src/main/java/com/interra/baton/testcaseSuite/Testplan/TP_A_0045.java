package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import com.interra.baton.library.sustainableLib.Table;
import org.apache.xmlrpc.XmlRpcClient;

public class TP_A_0045 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user with planner credentials can change the testplan description.......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0045");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0045(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		/* copied testplan through admin*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("Global Test Plan");
		para.addElement("Copied TestPlan");
		try{
			object = AdminBaton.execute("Planner.TestPlans.copyTestPlan", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : Testplan get copy.",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}
		
		if(Testplan.accessTestplan().isTestplanExists("Copied TestPlan")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0045 ] :  Copied TestPlan testplan  is exist .. ",1, "EQ",1, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0045 ] :   Copied TestPlan testplan  is exist.... ",1, "EQ",0, 1);	
		}
		/* Login out */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner",1);
		
		TreeMap<String,String> ValueMap= new TreeMap<String,String>();
		Testplan.accessTestplan().testplanSettingsSection("Copied TestPlan","Description",1);
		ElementParser elementparserMain= ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	    WebElement wbMain = elementparserMain.getElementObj();
		int Row=0;
		String parent_h = this.objBrowser.getDriverInstance().getWindowHandle();
		System.out.println(parent_h);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("NORMALTABLE");
		WebElement  wb = elementparser.getElementObj();
	    for (WebElement tableElem : ElementParser.accessParser().getListOfElements("table", wb)){
	        Table objTable = new Table(tableElem);
	        int row=objTable.getRowCount();
			System.out.println(row);
			for(int i=0;i<row;i++){
				if(objTable.getCellInstance(i,0).getText().trim().equals("Summary")){
					WebUtility.accessWebUtility().editFormElementForLabel(wb,"Summary","Edit","This is summary","Forward");}
				if(objTable.getCellInstance(i,0).getText().trim().equals("Details")){
				this.objBrowser.getDriverInstance().switchTo().frame("testPlanDescription_iframe");
				elementparser=ElementParser.accessParser().processElementAsForm("IFRAME");
				wb = elementparser.getElementObj();
				for (WebElement ELEM : ElementParser.accessParser().getListOfElements("ALL", wb)){
						if(ELEM.getAttribute("contenteditable").equals("true")){
							this.objBrowser.objTLM
			        		.addReport("REPORT [TP_A_0045] : Clear the previous values in description.......", 1);
							ELEM.clear();
							this.objBrowser.objTLM
			        		.addReport("REPORT [TP_A_0045] : Send new values to  description .......", 1);
							ELEM.sendKeys("NEW DESCRIPTION");
							break;
						}
					}
				}
			}}
	    this.objBrowser.getDriverInstance().switchTo().window(parent_h);
	    elementparser=ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL");
		wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("input", wb)){
			if(null!=Elem.getAttribute("value") && Elem.getAttribute("value").equals("Save Changes")){
				TLM.accessTLM().addReport(" [ REPORT | TP_A_0045 ] :Going to click on save changes ",1, "EQ",WebUtility.accessWebUtility().clickElement(Elem)==1?1:0, 1);
				
			}
		}
	    Testplan.accessTestplan().selectTestplanAction("Copied TestPlan","See Description");
	    WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
	    for(WebElement elem :ElementParser.accessParser().getListOfElements("div", webelementpop)){
	    	System.out.println(elem.getText());
	    	if(elem.getText().equals("NEW DESCRIPTION")){
	    		TLM.accessTLM().addReport(" [ REPORT | TP_A_0045 ] :Changed Details is seen at front page through planner  ",1, "EQ",1, 1);
	    		break;
	    	}
	    }
	    for (WebElement spanObj : ElementParser.accessParser().getListOfElements("span", webelementpop)){
	    	if(spanObj.getAttribute("title")!=null &&spanObj.getAttribute("title").trim().contains("Cancel")){
	    		TLM.accessTLM().addReport(" [ REPORT | TP_A_0045 ] :Click on Cancel on status message",1, "EQ",WebUtility.accessWebUtility().clickElement(spanObj)==1?1:0, 1);
	    		break;
	    	}
	    }
	    Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Browser.getBrowserInstance().delay(5);
		elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		int coumn=-1;
		int coumn1=-1;
		int flag1=0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("TESTPLANPAGE_TABLE_FORM").getElementObj())) {
			Table objTable1 = new Table(elem);
			try{
				
				coumn = objTable1.getColIdxOfHeader("Name");
				coumn1 = objTable1.getColIdxOfHeader("Summary");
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
			int Row1 =objTable.getRowCount();
			int coumns = objTable. getColCountOfRow(Row1-1);
			if(Row1>0){
			for(int row=0;row<Row1;row++){
					if(flag1==1){
						break;}
			if(objTable.getCellInstance(row,1).getText()!=null && objTable.getCellInstance(row,1).getText().trim().equals("Copied TestPlan")){		
				flag1+=1;	    
				if(objTable.getCellInstance(row,coumn1).getText().equals("This is summary")){
					TLM.accessTLM().addReport(" [ REPORT | TP_A_0045 ] :Changed Summary is seen at front page through planner ",1, "EQ",flag1, 1);	
				}
				break;
			}
			}
			}
		}
		if(flag1==0){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0045 ] :Changed Summary is seen at front page through planner",1, "EQ",0, 1);
		}
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0045 ..... ",1); 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copied TestPlan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");
     }
}