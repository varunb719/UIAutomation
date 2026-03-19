package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_I_0050 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify sub check “Essence Container UL” is added under MXF/Video Track Property when test plan is imported."
				+ "Verify PSE Guidelines is added under related setting of check PSE Video Flash and “ITU-R BT.1702 2018(v1.0)” is default value on importing test plan of previous version.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0050, TP_I_0052");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_I_0050(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_I_0050", 1);
		/******** Go to testplan page. ***********/
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("MXF");
		
		TestplanNew.accessTestplanNew().setCheckForFeature("Video Track Properties");
		TestplanNew.accessTestplanNew().enableShowAdvancedOptions();
		Browser.getBrowserInstance().delay(5);
		if(TestplanNew.accessTestplanNew().getDataAsStringInComponent("EssenceContainerUL").contains("060E2B34"))
			flag=1;
		
		TLM.accessTLM().addReport("Verified the value 060E2B34 in Essence Container UL", 1, "EQ", 1, flag);
		flag=0;	
		
		//TP_I_0052
		
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Flashy Video");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("PSE Guidelines", 1);
		WebElement popup = TestplanOR.getDisplayedElement("ALERT_MENU_POPUP");
		
		if(popup.findElements(By.xpath("//tr[contains(@aria-label,'ITU-R BT.1702 2018 (v1.0)') and @aria-selected='true']")).size()==1)
			flag=1;
		
		TLM.accessTLM().addReport("Verified the value ITU-R BT.1702 2018 (v1.0) selected by default in PSE Guidelines ", 1, "EQ", 1, flag);
		flag=0;	
		
		System.out.println(popup.getText());
			if(popup.getText().contains("ITU-R BT.1702 2018 (v1.0)") &&
				popup.getText().contains("ITU-R BT.1702 / Ofcom (v 1.0)") &&
				popup.getText().contains("ITU-R BT.1702 / Ofcom (v 2.0)") &&
				popup.getText().contains("NAB-J (v 1.0)"))
				flag++;
			
			
		TLM.accessTLM().addReport("Verified all the values in dropdown for PSE Guidelines", 1, "EQ", 1, flag);
		flag=0;	
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0050.",1); 
	}
}
