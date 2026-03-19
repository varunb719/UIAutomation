package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_K_0025 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","When giving different severity for Eyeball QC checks.then some checks are enabled.and testplan .>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_K_0025");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_K_0025(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0025", 1);
		/******** Go to testplan page. ***********/
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_K_0025");
		Testplan.accessTestplan().openTestplan("TP_K_0025");
		Testplan.accessTestplan().selectTestplanSection("Audio");

		/** Change Required checks */
		HashMap<String, HashMap<String, HashMap<String, String>>> data4 = new HashMap<String, HashMap<String, HashMap<String, String>>>();
		HashMap<String, HashMap<String, String>> bit = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> Option2 = new HashMap<String, String>();

		Option2.put("Report as", "Warning");
		bit.put("Severity", Option2);
		data4.put("Check", bit);
		Testplan.accessTestplan().editRestrictionPane("AV Sync", data4);

		data4.clear();
		bit.clear();
		Option2.clear();

		Option2.put("Report as", "Fatal");
		bit.put("Severity", Option2);
		data4.put("Check", bit);
		Testplan.accessTestplan().editRestrictionPane("Hum", data4);

		//Change checks for video features
		Testplan.accessTestplan().selectTestplanSection("Video");
		Testplan.accessTestplan().editRestrictionPane("Slate", data4);

		Option2.replace("Report as", "Warning");
		Testplan.accessTestplan().editRestrictionPane("Aliasing", data4);

		Option2.replace("Report as", "Serious");
		Testplan.accessTestplan().editRestrictionPane("Spelling and Punctuation", data4);

		/** Save Changes */
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();

		Browser.getBrowserInstance().delay(8);
		/*  Export,rename,import testplan */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object TaskReport = null;
		Vector export = new Vector();
		export.addElement("TP_K_0025");
		try {
			TaskReport = AdminBaton.execute("Planner.TestPlans.xmlExport", export);
		} catch (Exception e) {
			e.printStackTrace();
		}

		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
		File newFile = new File(FolderName);
		if (newFile.isDirectory()) {
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		} else {
			newFile.mkdir();
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is created.", 1);
		}
		String first_filename = FolderName + File.separator+ "TP_K_0025.xml";
		File Old_name = new File(first_filename);
		File New_name=new File(FolderName + File.separator+  "TP_K_025.xml");
		if (Old_name.exists()== false) {
			Writer writer;
			try {
				writer = new FileWriter(first_filename);
				writer.write(TaskReport.toString());
				writer.close();
			} catch (IOException e1) {

				System.out.println(e1.getMessage());
			}
		}
		//Reading xml file line by line
		Old_name.renameTo(New_name);
		TLM.accessTLM().addReport("Report|Testcase]: File renamed successfully", 1);

		ArrayList<String> pathlist = new ArrayList<String>();

		pathlist.add(FolderName + File.separator + "TP_K_025.xml");
		Testplan.accessTestplan().importMultiTestplan(pathlist);

		Testplan.accessTestplan().openTestplan("TP_K_025");
		Testplan.accessTestplan().selectTestplanSection("Audio");
		String[] feature={"AV Sync","Hum","Slate","Spelling and Punctuation"};//in 7.4 aliasing removed as a eyeball qc check
		String[] severity={"Warning","Fatal","Warning","Serious"};
		int ctr=0;
		for(;ctr<2;ctr++)
			check(feature[ctr],severity[ctr]);
		Testplan.accessTestplan().selectTestplanSection("Video");
		for(;ctr<3;ctr++)
			check(feature[ctr],severity[ctr]);


	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_K_0025", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_K_025");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_K_0025");

	}
	
	void check(String feature,String severity)
	{
		int flag=0;
     	Testplan.accessTestplan().ClickOnTestPlanCheck(feature);
     	WebElement ele=ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for(WebElement elem: ElementParser.accessParser().getListOfElements("div", ele))
		{
			if (elem.getText().contains(severity))
			{
				flag=1;
				break;
				
			}
	}
		TLM.accessTLM().addReport("[Report|Testcase]: Severity "+severity+"found for feature "+feature,1,"EQ",flag,1 );
}

	
	}
		