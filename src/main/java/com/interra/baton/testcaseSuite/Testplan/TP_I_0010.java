
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_I_0010 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton overwrite existing test plan if checkbox \"Overwrite Test Plan with same name\" is enabled and show the appropriate message.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0010");
		attributeMap.put("SVN_REVISION","<66506>");	
	}
	public TP_I_0010 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		int flag =0;
		Testplan.accessTestplan().importTestplan("TP_I_0010.xml");
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew().openTestplan("TP_I_0010");
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		WebElement el = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Active Format");
		
		if(!el.isSelected())
			flag++;

		el = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Active Pixels");
		
		if(!el.isSelected())
			flag++;

		TLM.accessTLM().addReport("Verification of the checkbox not being selected on import of first test plan", 1, "EQ" , flag,2);
		
		//Import test plan with override flag checked

		String PathafterQuadPathForTestPlan = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathafterQuadPathForTestPlan = "batonDump\\";
		}
		else{
			PathafterQuadPathForTestPlan = "batonDump/";
		}

		String TestplanName = null;
		String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+PathafterQuadPathForTestPlan+"TP_I_0010.xml";
		System.out.println("The File Path is   "+FilePath);
		
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			FilePath=FilePath.replace("/","\\");
		}
		System.out.println("The Value after the Replacing of the Slash "+FilePath);
		
		Navigator.navigateTo("Test Plans");
		
		TestplanNew.accessTestplanNew().clickOnButtonWithText("Import");
		
		WebElement chooseFilesElem = TestplanOR.getElement("CHOOSE_FILES_9_0");
		chooseFilesElem.sendKeys(FilePath);

		WebElement pop = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		Browser.getBrowserInstance().delay(1);
		
		WebElement ele = SuiteUtility.accessSuiteUtility().getDisplayedInputBeforeText("Overwrite Test Plan(s) with same name.");
		ele.click();
		
		TLM.accessTLM().addReport("Clicking on button to import test plan! ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(pop.findElement(By.cssSelector("input[data-dojo-attach-point='importButton']"))),1);
		
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
	
		flag =0;
		TestplanNew.accessTestplanNew().openTestplan("TP_I_0010");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		el = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Active Format");
		
		if(el.isSelected())
			flag++;

		el = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Active Pixels");
		
		if(el.isSelected())
			flag++;

		TLM.accessTLM().addReport("Verification of the checkbox being selected after import of second test plan", 1, "EQ" , flag,2);
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
//		  Home.accessHome().batonLogin("admin", "admin",1);
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0010 ..... ",1); 
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("TP_I_0010");
     	 Testplan.accessTestplan().deleteTestplan(array,"OK");
     }
}