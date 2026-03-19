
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


public class TP_Q_0095 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on Import testplan Creative mismatch duration check is properly displayed in testplan."
				+ "Verity that Export testplan Creative Duration mismatch is properly dispalyed on xml.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_Q_0095, TP_Q_0096");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0095(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0086", 1);
		int flag =0;

		Testplan.accessTestplan().RemoveAndImportTestPlan("ALLFORMATTESTPLAN_NEW");
		TestplanNew.accessTestplanNew().openTestplan("ALLFORMATTESTPLAN_NEW");
		TestplanNew.accessTestplanNew().selectTestplanSection("VAST");
		TestplanNew.accessTestplanNew().setCheckForFeature("CreativeDurationMismatch");

		String contents = TestplanOR.getElement("THIRD_PANE").getText(); 
		
		if(contents.contains("Creative Duration Mismatch"))
			flag++;
				
		TLM.accessTLM().addReport("TP_Q_0095 : VERIFICATION OF Creative Duration Mismatch CHECK AND IT BEING OPENED IN THE THIRD PANE", 1, "EQ",flag, 1);
		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		//TP_Q_0096
		flag =0;
		
		
		
//		
//		String previous =  Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
//		TestplanNew.accessTestplanNew().testplanSettingsSection("TP_A_AllFormatTestPlan","Actions",0);
//		Browser.getBrowserInstance().delay(2);
//		TestplanNew.accessTestplanNew().clickOnLink("Export this Test Plan");
//		
//		Browser.getBrowserInstance().delay(2);
//		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
//			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
//		}
//		String el = Browser.getBrowserInstance().getDriverInstance().getPageSource();
////		System.out.println(el.getText());
//		
//		
//		if(el.contains("name=\"CreativeDurationMismatch\" originalRestriction=\"v > 0ms\" restriction=\"v > 0\" type=\"duration\""))
//		{	flag++;
//		}
//		
//		TLM.accessTLM().addReport("TP_Q_0095 : VERIFICATION OF Creative Duration Mismatch CHECK IN THE TESTPLAN XML", 1, "EQ",flag, 1);
//		
//		
//		Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		
		//  name="CreativeDurationMismatch" originalRestriction="v > 0" restriction="v > 0" type="duration"/>
//		flag = this.VerifyValuesInXML("ALLFORMATTESTPLAN_NEW", "name=\"CreativeDurationMismatch\" originalRestriction=\"v &gt; 0ms\" restriction=\"v &gt; 0\" type=\"duration\"");
		flag = this.VerifyValuesInXML("ALLFORMATTESTPLAN_NEW", "name=\"CreativeDurationMismatch\" type=\"duration\" label=\"Creative Duration Mismatch\" restriction=\"v &gt; 0\" originalRestriction=\"v &gt; 0\"/>");	
		TLM.accessTLM().addReport("TP_Q_0095 : VERIFICATION OF Creative Duration Mismatch CHECK IN THE TESTPLAN XML", 1, "EQ",flag, 1);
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0086", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("ALLFORMATTESTPLAN_NEW");
		
	}
}
