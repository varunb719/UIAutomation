package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
public class TP_J_0202 {

	public HashMap<String, String> attributeMap = null;
	private final void intializeTestCase(){
		attributeMap = new HashMap<String,String>();
		attributeMap.put("SCENERIO", "Verify that a new setting Create separate Report for each group of audio tracks"
				+ " has been added in Baton under Planner ->"+ "+ Test Plans ->Any Container Test Plan -> "
				+ "Test Plan Settings -> Common Settings -> related Audio/Video Files.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_J_0202");
		attributeMap.put("SVN_REVISION", "NONE");
		attributeMap.put("PRIORITY", "2");
	}
	public  TP_J_0202(Browser browser){
		intializeTestCase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/*******************
	 * Execute Test Case
	 ******************/
	public final void executeTestcase(){
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_J_0202", 1);
		/*** Go to Planner & open any Container Test Plans  ***/
		Testplan.accessTestplan().openTestplan("Data Test Plan");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Common settings");
		/*** Verify Check Corresponding to Given text ***/
		String Xpath = "//span[text()='Create separate Report for each group of audio tracks']//following::input[1]";
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[ Report | Check corresponding to 'Create separate Report for each group of audio tracks' ]", 1, "NE", elem.isSelected() ? 1 : 0, 1);
	}
	/***************
	 * Clean State  *
	 ***************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ Report | cleanState ] : Execution initiated for TP_J_0202 ..... ",1);
	}
}