package com.interra.baton.testcaseSuite.Settings;


import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0469 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on fresh installation a new setting 'Enforce cores per task allocation setting' has been added under Setup -> Settings ->System Settings -> Miscellaneous -> Task Manager Settings.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0469");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0469(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0469 ..... ", 1);
		
		Others.accessOthers().gotoOthers();

		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		
		Browser.getBrowserInstance().delay(10);
		
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		String text = null;
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", form)){
			if(elem.getText().contains("Enforce cores per task setting")){
				for(WebElement elm : ElementParser.accessParser().getListOfElements("div", elem)){
					if(null != elm.getAttribute("class") && elm.getAttribute("class").contains("dijitCheckBoxDisabled")){
						text = elm.getAttribute("class");
						break outer;
					}
				}
			}
		}
		System.out.println("TEXT GOT " + text);
		

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] :Enforce cores per task setting successfully found disabled", 1, "EQ", text.contains("dijitCheckBoxDisabled") ? 1 : 0,
				1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0469..... ", 1);
	}
}
