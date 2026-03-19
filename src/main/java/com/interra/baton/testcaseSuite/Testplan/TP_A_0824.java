
package com.interra.baton.testcaseSuite.Testplan;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0824 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;
	TreeMap<String, String> usermap;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that now from 6.4 and later, name of user who last modified and last modified time of the testplan Will be displayed in testplan description");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0824, TP_A_0881");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_A_0824(Browser browser) {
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
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0824, TP_A_1431, TP_A_1429", 1);
		/******** Create NEw Test Plan ***********/
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TestPlanFromScratch1350");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		Arraylist1.add("Containers");
		ElementeryFormats.put("Containers", Arraylist1);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(5);

		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Halfline Blanking", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}
		Testplan.accessTestplan().testplanSettingsSection("TestPlanFromScratch1350", "Description", 1);
		flag = 0;
		String s = null;
		sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION_DESCRIPTION_NORMALTABLE");
		sec = sectionparser.getElementObj();
		for (WebElement elm1 : ElementParser.accessParser().getListOfElements("td", sec)) {
			if (elm1.getText().equals("Last updated")) {
				TLM.accessTLM().addReport(" [ MESS | Testcase ] :Label Last Updated found", 1, "EQ", 1, 1);
				flag++;
				continue;
			}
			if (flag == 1) {
				s = elm1.getText();
				break;
			}
		}
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yy, HH:mm:ss");
		try {
			Date date = simpleDateFormat.parse(s);
			System.out.println("date : " + simpleDateFormat.format(date));
			this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] : The last modified time is displayed ", 1, "EQ", 1,
					1);
		} catch (ParseException ex) {
			this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] : The date and time is displayed  ", 1, "EQ", 0, 1);
		}
		flag = 0;
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Get Baton Edition.*/
		Object BatonEdition = null ;
		try{
			BatonEdition = AdminBaton.execute("edition", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}

	
		
		for (WebElement elm1 : ElementParser.accessParser().getListOfElements("td", sec)) {
			if (elm1.getText().equals("Last updated by")) {
				TLM.accessTLM().addReport(" [ MESS | Testcase ] :Label Last Updated By found", 1, "EQ", 1, 1);
				flag++;
			}
			if (flag == 1 && elm1.getText().equals("Administrator") && BatonEdition.toString().trim().equals("Enterprise Edition") ) {
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Label Administrator found", 1, "EQ", 1, 1);
				flag++;
				break;
			} 
			if( flag == 1 && elm1.getText().equals("Anonymous") && !(BatonEdition.toString().trim().equals("Enterprise Edition"))){
					TLM.accessTLM().addReport(" [ MESS | Testcase ] : Label Aonymous found", 1, "EQ", 1, 1);
					flag++;
					break;	
				}
			
		}
		TLM.accessTLM().addReport(" [ MESS | Testcase ] :Last Updated By administrator label found", 1, "EQ", flag,2);

		/*******************
		 * TP_A_1431 
		 * Verify that in the test plan XMLs proper restrictions should bereflected for a newly created test Plan*
		 *******************/
		Testplan.accessTestplan().selectTestplanSection("MXF");

		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		WebElement fe = featuresparser.getElementObj();
		List<WebElement> list_features = new ArrayList<WebElement>();
		list_features.clear();
		list_features = new ArrayList<WebElement>();
		list_features = ElementParser.accessParser().getListOfElements("tr", fe);
		flag=0;
		for (WebElement tab1 : list_features) {
			if (tab1.getText().trim().contains("Video Track Properties")) {
				tab1.click();
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew().enableShowAdvancedOptions();
		WebElement el = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Field Dominance");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
		int flag = 0;
		List<String> input1 = new ArrayList<String>();
		input1.add("is");input1.add("is not");
		for(String itr : input1) {
			SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Field Dominance", 1);
			Browser.getBrowserInstance().delay(3);
			SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown(itr);
			flag++;
		}
		input1.clear();
		input1.add("Field 2 first");input1.add("Present");input1.add("Field 1 first");

		for(String itr : input1) {
			SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Field Dominance", 2);
			Browser.getBrowserInstance().delay(3);
			SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown(itr);
			flag++;
		}

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :All the fields are added for Field Dominance check in Main Check - Video Track Properties", 1, "EQ",flag, 5);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0824, TP_A_1431, TP_A_1429", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanFromScratch1350");
	}
}