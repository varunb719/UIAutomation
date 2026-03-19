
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


public class TP_Q_0092 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verity that Export testplan Package Bitrate is properly dispalyed on xml.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_Q_0092");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0092(Browser browser) {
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

		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("PackageBitrate");
		
		WebElement el = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Bitrate is");
		WebUtilityNew.accessWebUtilityNew().setElementText(el, "300");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Bitrate is", 1);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("not equal to");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Bitrate is", 2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Kbps");
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(5);
		//flag = this.VerifyValuesInXML("TP_A_AllFormatTestPlan", "<item check=\"true\" index=\"0\" label=\"Package Bitrate\" level=\"1\" log=\"false\" name=\"PackageBitrate\" severity=\"Serious\"><component check=\"true\" complex_value_type=\"MultipleBitrate\" label=\"Bitrate\" name=\"Bitrate\" restriction=\"[\"(v != 300000)\",\"(v != 300000000)\"]\" rule=\"==\" type=\"complex\" unit=\"bps\" value_format=\"json\"");
		//&lt;component check=\"true\" complex_value_type=\"MultipleBitrate\" label=\"Bitrate\" name=\"Bitrate\" restriction=\"[\"(v != 300000)\"]\" rule=\"==\" type=\"complex\" unit=\"bps\" value_format=\"json\"/&gt;
//		flag += this.VerifyValuesInXML("TP_A_AllFormatTestPlan","<component check=\"true\" complex_value_type=\"MultipleBitrate\" label=\"Bitrate\" name=\"Bitrate\" restriction=\"[&quot;(v != 300000)&quot;]\"");
		
		flag = this.VerifyValuesInXML("TP_A_AllFormatTestPlan", "<item check=\"true\" index=\"0\" label=\"Package Bitrate\" level=\"1\" log=\"false\" \"name=\"PackageBitrate\" severity=\"Serious\">");
				
		flag+=this.VerifyValuesInXML("TP_A_AllFormatTestPlan", "<component check=\"true\" name=\"Bitrate\" type=\"complex\" label=\"Bitrate\" value_format=\"json\" complex_value_type=\"MultipleBitrate\" rule=\"==\" unit=\"bps\" restriction=\"[&quot;(v != 300000)&quot;]\"");
		TLM.accessTLM().addReport("TP_Q_0092 : Export testplan Package Bitrate is properly dispalyed on xml.", 1, "EQ",flag, 1);		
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
                System.out.println("Text === " +  text);
                if(line.contains(text))
                {
                	flag++;
                	break;
                }
                else {
                	System.out.println("Not getting value");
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
		
		
	}
}
