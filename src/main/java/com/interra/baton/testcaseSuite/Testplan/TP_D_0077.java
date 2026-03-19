package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0077 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that tag option is working properly when testplan is imported through xml and zip file.");
		attributeMap.put("JIRA_ID", " NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0077");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0077(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0077", 1);
		String FilePath ="Cinavia Watermark log.xml";
		Testplan.accessTestplan().importTestplan(FilePath);
		Navigator.navigateTo("Test Plans");// Apply tag to the testplan
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Cinavia Watermark log", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		LinkedHashMap<String, String> Mp4tag = new LinkedHashMap<String, String>();
		Mp4tag.put("Audio Track", "Add");
		Testplan.accessTestplan().editTags(Mp4tag);

//		// Validate the popup message
		String confirm=null;
		try
		{
			confirm=SuiteUtility.accessSuiteUtility().getToasterMessage();
			TLM.accessTLM().addReport("[ REPORT | TP_D_0077 ] : Tags applied",1, "EQ",
					confirm.contains("Tags applied Successfully") ? 1 : 0, 1);
		} catch(Exception e) {
			TLM.accessTLM().addReport("[ REPORT | TP_D_0077 ] :  Tags applied: "+e.getMessage() ,1, "EQ", 0, 1);
		}

		// Check for zip file
		 confirm=null;
	    FilePath ="TestPlans_ZIP"+ File.separator + "AssortedTP.zip";
		this.objBrowser.setAPIStepMark(1);
		Testplan.accessTestplan().importTestplan(FilePath);
		Browser.getBrowserInstance().delay(4);
//		SuiteUtility.accessSuiteUtility().closeBatonPopup();
//		Browser.getBrowserInstance().delay(4);
		 wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "aaaaaaaaaaaaaaaaabbbbbbbbbbbbbbbccccccccccccccdddddddddddddddddeeeeeeeeeeeeeeef", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj,"10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1","CheckBox","ON","Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Testplan.accessTestplan().editTags(Mp4tag);
		try
		{
			confirm=SuiteUtility.accessSuiteUtility().getToasterMessage();
			TLM.accessTLM().addReport("[ REPORT | TP_D_0077 ] : Tags applied",1, "EQ",
					confirm.contains("Tags applied Successfully") ? 1 : 0, 1);
		} catch(Exception e) {
			TLM.accessTLM().addReport("[ REPORT | TP_D_0077 ] :  Tags applied: "+e.getMessage() ,1, "EQ", 0, 1);
		}
		String tag=Testplan.accessTestplan().hoveroverTag("aaaaaaaaaaaaaaaaabbbbbbbbbbbbbbbccccccccccccccdddddddddddddddddeeeeeeeeeeeeeeef");
		TLM.accessTLM().addReport("Report|Testcase]: Tags applied", 1, "EQ", ((tag.contains("1") && tag.contains("2") && tag.contains("6") && tag.contains("8")) ==true) ? 1:0 ,1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0077", 1);
		 ArrayList<String> array = new ArrayList<String>();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Cinavia Watermark log");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("aaaaaaaaaaaaaaaaabbbbbbbbbbbbbbbccccccccccccccdddddddddddddddddeeeeeeeeeeeeeeef");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("WarningTP_new");
		array.add("호뮻호뮻");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
	  
	}
}






