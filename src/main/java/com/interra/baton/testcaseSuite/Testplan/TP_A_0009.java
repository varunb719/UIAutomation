package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0009 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can copy any Test Plan successfully. ...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0009");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		int flag =0;
		boolean TestplanName=Testplan.accessTestplan().isTestplanExists("abc");
		if(TestplanName==false){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0009 ] :  Testplan with the name is not existed without copying it .. ",1, "EQ",1, 1);
		}
		else{
			ArrayList<String> array = new ArrayList<String>();
			array.add("ÚªÝªÔªãªÔ");
			Testplan.accessTestplan().deleteTestplan(array,"OK");	
		}
		Navigator.navigateTo("Test Plans");
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan","ÚªÝªÔªãªÔ","okButton");
			
		if(Testplan.accessTestplan().isTestplanExists("ÚªÝªÔªãªÔ")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0009 ] :  copied  Test Plan successfully... ",1, "EQ",1, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0009 ] :  copied  Test Plan successfully... ",1, "EQ",0, 1);	
		}		
		
		String win =Testplan.accessTestplan().compareTestPlans("Global Test Plan", "ÚªÝªÔªãªÔ");
		
		Browser.getBrowserInstance().delay(3);
		
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement sec = tabparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", sec)) {
			System.out.println(elem.getText());
			
			if (elem.getText().contains("There is no difference between selected Test Plans.")){
				flag++;
				break;
			}
			
		}
		
		TLM.accessTLM().addReport(" VALIDATED THAT NO DIFF IS SHOWN FOR CLONED TEST PLAN.", 1, "EQ",
				flag, 1);
		
		if(!win.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
			Browser.getBrowserInstance().getDriverInstance().close();
		
		Browser.getBrowserInstance().getDriverInstance().switchTo().window(win);
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0009 ..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("ÚªÝªÔªãªÔ");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
     }
}