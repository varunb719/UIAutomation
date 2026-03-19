package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0073 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that if multiple test plans are selected, then by default 'do nothing' should be selected.");
		attributeMap.put("JIRA_ID", " NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0073");
		attributeMap.put("SVN_REVISION", "97385");
	}

	public TP_D_0073(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 * Execute the Test case *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0072", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().RemoveAndImportTestPlan("Audio Test Plan");
		Testplan.accessTestplan().RemoveAndImportTestPlan("MP4 Test Plan");
		Testplan.accessTestplan().RemoveAndImportTestPlan("Data Test Plan");
		Testplan.accessTestplan().RemoveAndImportTestPlan("Image Test Plan");
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Audio Track", "Add");
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "AllFormatTestPlan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Audio Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "MP4 Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Data Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Image Test Plan", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Testplan.accessTestplan().editTags(taglist);
		Browser.getBrowserInstance().delay(4);
		HashMap<String, ArrayList<String>> tags = new HashMap<>();
		ArrayList<String> subtag = new ArrayList<String>();
		tags.put("check", subtag);
		tags.put("Audio Track", subtag);
		Testplan.accessTestplan().selectTagsfromTagsBar(tags, 0);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		int flag = 0;
		ArrayList<String> tagname = new ArrayList<String>();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
			if(eleminner.getText().isEmpty() == false) 	{
				Browser.getBrowserInstance().delay(2);
				tagname.add(eleminner.getText());
			}
			if (eleminner.getText().equals("AllFormatTestPlan") || eleminner.getText().equals("Audio Test Plan")  
					|| eleminner.getText().equals("MP4 Test Plan") || eleminner.getText().equals("Data Test Plan")
					|| eleminner.getText().equals("Image Test Plan"))  {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Selected testplans are listed", 1, "EQ", flag, 5);
		TLM.accessTLM().addReport("Report|Testcase]: Testplans with tag are only listed", 1, "EQ", tagname.size(), 5);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0073", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().RemoveAndImportTestPlan("Audio Test Plan");
		Testplan.accessTestplan().RemoveAndImportTestPlan("MP4 Test Plan");
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().RemoveAndImportTestPlan("Image Test Plan");
	}
}
