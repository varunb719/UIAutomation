package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_D_0027 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton shows the testplan in categorization manner according to the tag while register pre-QC filter in smart folder.");
		attributeMap.put("JIRA_ID", " NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_D_0027");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_D_0027(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_D_0027", 1);
		// Apply tag to 2 testplans
		LinkedHashMap<String, String> taglist = new LinkedHashMap<String, String>();
		taglist.put("Scanning", "Add");
		Testplan.accessTestplan().gotoTestplanPage();
		WebElement wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Audio Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Material eXchange Format (MXF) Test Plan","CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Testplan.accessTestplan().editTags(taglist);
		// Register a smart folder
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolder_TP_D28" });

		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		SmartFolder.accessSmartFolder().clickonAddFilter(path);

		// Change the Smart folder to Advance mode and add filter
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	//	WebElement element = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
	//	WebUtility.accessWebUtility().selectPopupFormButton(element,"addFilterButton");
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> criteria= new TreeMap<String, String[]>();
		TreeMap<String,String[]> action=new TreeMap<String,String[]>();
		TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PreQC"});
		outermap.put("Basic Information", innemap);

		criteria.put("File Properties",new String[]{"File Name","matches","*.*"});
		action.put("QC",new String[]{" "});
		outermap.put("Criteria selection:", criteria);
		outermap.put("Perform this action", action);
		this.objBrowser.setAPIStepMark(1);
		SmartFolder.accessSmartFolder().addingCondition(outermap, "Pre QC");

		//Select the tags and validate the testplans
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test Plan");
		// Select tags from tagbar in popup
		HashMap<String, ArrayList<String>> tagsToselect = new HashMap<String, ArrayList<String>>();
		ArrayList<String> subtags = new ArrayList<String>();
		tagsToselect.put("Scanning", subtags);
		Testplan.accessTestplan().selectTagsfromTagsBar(tagsToselect, 1);
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if (eleinner.getText().trim().contains("Choose Test Plan")) {
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(eleinner).perform();
				break;
			}
		}
		// Validate 2 testplans are listed
		ArrayList<WebElement> tagname = new ArrayList<WebElement>();
		int flag = 0;
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", webelementpop)) {
			if (eleminner.getText().equals("") == false)
				tagname.add(eleminner);
				System.out.println(eleminner);

			if (eleminner.getText().contains("Material eXchange Format (MXF) Test Plan")
					|| eleminner.getText().contains("Audio Test Plan")) {
				flag++;
				TLM.accessTLM().addReport("Report|Testcase]: Testplan listed:" + eleminner.getText(), 1, "EQ", 1, 1);
			}
		}
		tagname.remove(0);
		System.out.println(tagname.get(0));
	
		System.out.println(tagname.size());
		TLM.accessTLM().addReport("Report|Testcase]: Both tagged testplans are listed", 1, "EQ", flag, 2);
		
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Material eXchange Format (MXF) Test Plan",
				"RadioButton", "ON", "Backward");
		webelementpop =SuiteUtility.accessSuiteUtility().getBatonPopup("Choose Test Plan");
		// Click OK button
		for (WebElement e : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != e.getAttribute("data-dojo-attach-point")
					&& e.getAttribute("data-dojo-attach-point").equals("ok")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on OK Button sucessfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}

		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		taglist.replace("Scanning", "Remove");
		Testplan.accessTestplan().gotoTestplanPage();
		wbj = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Audio Test Plan", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(wbj, "Material eXchange Format (MXF) Test Plan",
				"CheckBox", "ON", "Backward");
		Testplan.accessTestplan().selectBasicAction("Add/ Remove Tags");
		Testplan.accessTestplan().editTags(taglist);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution  initiated for TP_D_0027", 1);
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();

	}
}

