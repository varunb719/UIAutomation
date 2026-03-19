
package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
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

public class TP_A_0401 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the look and feel of new check Shot Transition under video quality.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0401");
		attributeMap.put("SVN_REVISION", "78188");
	}

	public TP_A_0401(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0401, TP_A_0402", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0401");
		Testplan.accessTestplan().openTestplan("TP_A_0401");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("Shot Transition");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		Browser.getBrowserInstance().delay(3);
		/** Click on the plus button in restriction tab **/
		System.out.println(data);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate The log and checks. *************/
		// modified in 7.6 as now both log and check are enabled
		if (data.get("Shot Transition").get("Log").equals("OFF") && data.get("Shot Transition").get("Check").equals("OFF")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Shot Transition Check is only checkable not loggable ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Shot Transition Check is only checkable not loggable  ", 1, "EQ", 0, 1);
		}
		value.add("Check");
		map.put("Shot Transition", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		
		//Verify value in restriction pane.
		flag=0;
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		for (WebElement tab : ElementParser.accessParser().getListOfElements("span", tablist)) {
			System.out.println(tab.getText());
			if (flag==0 && tab.getText()!=null && tab.getText().trim().equals("Shot Length")) {
				flag++;
			}
			if(flag==1 && tab.getText()!=null && tab.getText().trim().equals("less than")  ){
				flag++;
				break;
			}
		}
		for (WebElement tab : ElementParser.accessParser().getListOfElements("input", tablist)) {
			System.out.println(tab.getText());
			if (tab.getAttribute("name")!=null && tab.getAttribute("name").equals("Frequency")  && tab.getAttribute("value").equals("150")) {
				flag++;
				break;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Componenet Shot Transition is present with default value.",
				1, "EQ", flag,3);
		
		 WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "Shot Length", "DropDown", "sec", "Forward", 2);
		
   	Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
//   	Browser.getBrowserInstance().delay(3);
//	String ValueToCheck = "component check=\"true\" label=\"Shot Length\" name=\"Frequency\" originalRestriction=\"v &lt; 150s\" restriction=\"v &lt; 150000\" type=\"extended_duration\"/>";
//	int passed = this.VerifyValuesInXML("TP_A_0401", ValueToCheck);
//	TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Combination check Value should get saved and should reflect in XML ", 1,
//			"EQ", passed, 1);
	
	}
	
	private int VerifyValuesInXML(String TestPlanName, String valueToCheck) {
		/** Export Required TestPlan */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object TaskReport = null ;
		Vector export = new Vector();
		export.addElement(TestPlanName);
		try{
			TaskReport = AdminBaton.execute("Planner.TestPlans.xmlExport", export);
			}catch(Exception e){
				e.printStackTrace();
				}
		
		String Report = TaskReport.toString();
		/** Confirm Folder */
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT" ;    
		File newFile = new File(FolderName);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is created.", 1);
		}
		/*******************************************************************************/
		/** Store TestPlan on Specified Folder */
		String first_filename = FolderName + "/"+ TestPlanName + ".xml";
		File File = new File(first_filename);
		if(File.exists()){
			File.delete();
		}
		Writer writer;
		try {
			writer = new FileWriter(first_filename);
			writer.write(TaskReport.toString());
			writer.close();
		} catch (IOException e1) {
			System.out.println(e1.getMessage());
		}
		//Reading xml file line by line
		//reading file line by line in Java using BufferedReader       
        FileInputStream fis = null;
        BufferedReader reader = null;
      
        try {
            fis = new FileInputStream(first_filename);
            reader = new BufferedReader(new InputStreamReader(fis));
          
            System.out.println("Reading File line by line using BufferedReader");
          flag= 0;
            String line = reader.readLine();
            while(line != null){
                System.out.println(line);
                String text = valueToCheck;
                if(line.contains(text))
                {
                	flag++;
                	break;
                }
                line = reader.readLine();
            }           
          
        } catch (FileNotFoundException ex) {
        } catch (IOException ex) {
          
        } finally {
            try {
                reader.close();
                fis.close();
            } catch (IOException ex) {
            }
        }
        
        return flag;
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0401, TP_A_0750", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0401");

	}
}