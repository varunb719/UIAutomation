package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_D_0072 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	private XmlRpcClient AdminBaton;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on selecting a single Test plan and then clicking on Add/ Remove tags, applied tags are shown highlighted.");
		attributeMap.put("JIRA_ID", " NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_D_0072");
		attributeMap.put("SVN_REVISION", "97385");
	}

	public TP_D_0072(Browser browser) {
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
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Audio Track", "Add");
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "AllFormatTestPlan", "CheckBox", "ON", "Backward");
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
				tagname.add(eleminner.getText());
			}
			if (eleminner.getText().equals("AllFormatTestPlan")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Selected testplans are listed", 1, "EQ", flag, 1);
		TLM.accessTLM().addReport("Report|Testcase]: Testplans with tag are only listed", 1, "EQ", tagname.size(), 1);

		/*** Verify using creating Test plan from scratch ***/
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_D_0072");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		ArrayList<String> Arraylist3 = new ArrayList<String>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		ArrayList<String> Arraylist5 = new ArrayList<String>();
		Arraylist1.add("Containers");
		Arraylist2.add("Elementary Video Formats");
		Arraylist3.add("Elementary Audio Formats");
		Arraylist4.add("Elementary Image Formats");
		Arraylist5.add("Elementary Text Formats");
		ElementeryFormats.put("Containers", Arraylist1);
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
		ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		ElementeryFormats.put("Elementary Text Formats", Arraylist5);

		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(5);
		// As per sheet - Test case validation does not contain below mentioned condition and After 9x URL does not contain TP Name - Commenting this line 
//		if(Browser.getBrowserInstance().getDriverInstance().getCurrentUrl().contains("TP_D_0072"))
//			TLM.accessTLM().addReport("Test plan added succesfully", 1, "EQ", 1, 1);
//		else
//			TLM.accessTLM().addReport("Test plan creation failed", 1, "EQ", 1, 0);

		taglist.put("Resolution", "Add");
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement wbj1 = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj1, "TP_D_0072", "CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Testplan.accessTestplan().editTags(taglist);
		Browser.getBrowserInstance().delay(4);
		HashMap<String, ArrayList<String>> tags1 = new HashMap<>();
		ArrayList<String> subtag1 = new ArrayList<String>();
		tags1.put("check", subtag1);
		tags1.put("Resolution", subtag1);
		Testplan.accessTestplan().selectTagsfromTagsBar(tags1, 0);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		int flag1 = 0;
		ArrayList<String> tagname1 = new ArrayList<String>();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("a", wbj)) {
			if(eleminner.getText().isEmpty() == false) 	{
				tagname1.add(eleminner.getText());
			}
			if (eleminner.getText().equals("TP_D_0072")) {
				flag1++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan found: " + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Selected testplans are listed", 1, "EQ", flag1, 1);
		TLM.accessTLM().addReport("Report|Testcase]: Testplans TP_D_0072 with tag are only listed", 1, "EQ", tagname1.size(), 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0072", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");		
		ArrayList<String> array = new ArrayList<String>();
		array.add("TP_D_0072");
		Testplan.accessTestplan().deleteTestplan(array,"OK");
	}
}
