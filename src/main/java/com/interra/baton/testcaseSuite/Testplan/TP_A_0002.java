package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0002 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the look and feel of the test plan page...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0002");
		attributeMap.put("SVN_REVISION","< Baton test case doc's revision number on the basis of which test case has been automated. >");	
	}
	public TP_A_0002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0002 ..... ",1);
		this.objBrowser.delay(4);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Click on planner tab ..... ",1);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb=elementparser.getElementObj();
		String[] str_arr = new String[]{"Import","Export","Add/ Remove Tags","Delete","Create","Copy Checks"}; 
		List<String> list = new ArrayList<String>(Arrays.asList(str_arr));
		try{
			for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
				if(list.contains(Elem.getText())){					
					TLM.accessTLM().addReport(" [ REPORT | TP_A_0002 ] : Buttons "+ Elem.getText()+" is present in testplan page ",1);
					list.remove(Elem.getText());
				}
			}
		}
		catch(Exception e){
			
		}
		int Flag1=0;
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0002 ] : Buttons are  present in testplan page ",1,"EQ",list.isEmpty()==true?1:0,1);
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("a", wb)) {
			if(Elem.getText().equals("Compare")){
				Flag1+=1;
				break;
				
			}
		}	
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0002 ] : Compare is present in testplan page ",1,"EQ",Flag1==1?1:0,1);
		List<WebElement> elemList = ElementParser.accessParser().getListOfElements("ALL", wb);	
		String[] str_arr1 = new String[]{"Tags:","Standards","Container","Format","Resolution","Scanning","Frame Rate","VFormat","Recently Viewed","Name","Summary","Last Updated","Actions"};
		List<String> list2 = new ArrayList<String>(Arrays.asList(str_arr1));
		for (WebElement Elem : elemList) {
		if(list2.contains(Elem.getText())){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0002 ] : The value "+ Elem.getText()+" is present in testplan page ",1);
			list2.remove(Elem.getText());
		}
	}		
	TLM.accessTLM().addReport(" [ REPORT | TP_A_0002 ] : Verified the look and feel of the test plan page  .. ",1, "EQ",list2.isEmpty()==true?1:0, 1);
		
		Browser.getBrowserInstance().delay(10);
		System.out.println("sdsffsdf");
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0002 ..... ",1); 
     }
}