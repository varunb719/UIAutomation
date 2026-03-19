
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
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0114 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that type=\"complex\" is shown in testplan xml");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_Q_0114");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0114(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0114", 1);
		int flag =0;

		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("ITU");
		TestplanNew.accessTestplanNew().setCheckForFeature("EBU");
		TestplanNew.accessTestplanNew().setCheckForFeature("CALM");
		TestplanNew.accessTestplanNew().setCheckForFeature("OP59");
		TestplanNew.accessTestplanNew().setCheckForFeature("ARIB");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(8);
		String ARIB = "<component check=\"true\" name=\"TruePeakLevelARIB\" type=\"complex\" label=\"True Peak Level\" log=\"false\" value_format=\"json\" complex_value_type=\"TruePeak\" rule=\"!=\" unit=\"dBTP\" restriction=\"[{&quot;value&quot;:&quot;v &gt; -1&quot;,&quot;channel&quot;:&quot;all&quot;}]\"/>";
		String ITU = "<component check=\"true\" name=\"TruePeakLevelITU\" type=\"complex\" label=\"True Peak Level\" log=\"false\" value_format=\"json\" complex_value_type=\"TruePeak\" rule=\"!=\" unit=\"dBTP\" restriction=\"[{&quot;value&quot;:&quot;v &gt; -1&quot;,&quot;channel&quot;:&quot;all&quot;}]\"/>";
		String EBU = "<component check=\"true\" name=\"TruePeakLevelEBU\" type=\"complex\" label=\"True Peak Level\" log=\"false\" value_format=\"json\" complex_value_type=\"TruePeak\" rule=\"!=\" unit=\"dBTP\" restriction=\"[{&quot;value&quot;:&quot;v &gt; -1&quot;,&quot;channel&quot;:&quot;all&quot;}]\"/>";
		String CALM = "<component check=\"true\" name=\"True Peak Level\" type=\"complex\" label=\"True Peak Level\" log=\"false\" value_format=\"json\" complex_value_type=\"TruePeak\" rule=\"!=\" unit=\"dBTP\" restriction=\"[{&quot;value&quot;:&quot;v &gt; -2&quot;,&quot;channel&quot;:&quot;all&quot;}]\"/>";
		String OP59 = "<component check=\"true\" name=\"TruePeakLevelOP59\" type=\"complex\" label=\"True Peak Level\" log=\"false\" value_format=\"json\" complex_value_type=\"TruePeak\" rule=\"!=\" unit=\"dBTP\" restriction=\"[{&quot;value&quot;:&quot;v &gt; -2&quot;,&quot;channel&quot;:&quot;all&quot;}]\"/>";
		
		flag = this.VerifyValuesInXML("TP_A_AllFormatTestPlan", ARIB, ITU, EBU, CALM, OP59);
		System.out.println(flag);
		TLM.accessTLM().addReport("TP_Q_0114 : VERIFICATION OF COMPLEX BEING MENTIONED AS TYPE FOR MENTIONED CHECKS IN THE XML", 1, "EQ",flag, 5);
	}
	
	private int VerifyValuesInXML(String TestPlanName, String valueToCheck1, String valueToCheck2, String valueToCheck3, String valueToCheck4, String valueToCheck5) {
		/** Export Required TestPlan */
		int flag=0;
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
                if(line.contains(valueToCheck1) || line.contains(valueToCheck2) || line.contains(valueToCheck3) || line.contains(valueToCheck4) || line.contains(valueToCheck5))
                {
                	System.out.println(line);
                	flag++;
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0086", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_AllFormatTestPlan");
		
	}
}
