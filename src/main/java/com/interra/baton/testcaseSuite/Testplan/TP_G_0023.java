package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
//import com.interra.baton.library.appSpecificLib.EssenceFormat;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_G_0023 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private int flag=0;
	private XmlRpcClient AdminBaton; 
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that if a application process a task  in queue when one or more elementary format contained in the container format of the test plan used by that task are removed.....>");
		attributeMap.put("JIRA_ID", "BTN-28969");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0023");
		attributeMap.put("SVN_REVISION","<72646>");	
	}
	public TP_G_0023(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	
	public final void executeTestcase() throws XmlRpcException {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		if(Testplan.accessTestplan().isTestplanExists("Global Test Plan")==false){
			String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/DefaultTestPlan";
	    	String Testplan="Global Test Plan.xml";
	    	// File file1 = new File(Path);           
	        Vector importtestplan = new Vector();	       
	        String testdata=  readFile(Path +"/"+ Testplan);    
	        Object object1 = null ;
	        try {
	                   importtestplan.addElement(testdata);
	                   object1 = AdminBaton.execute("Planner.TestPlans.xmlImport", importtestplan);
	                   if(object1.toString().contains("True")){
	       				this.objBrowser.objTLM.addReport(" [ Report | POS_GUI_R0088 ] : Testplan get imported.",1,"EQ", 1, 1);
	       			}else{ 
	       				this.objBrowser.objTLM.addReport(" [ Report | POS_GUI_R0088 ] : Testplan get imported.",1,"EQ", 0, 1);
	       				}
	        } 
	        catch (IOException e) {
	              e.printStackTrace();
	        }
	        importtestplan.clear();      
		}  
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Testplan.accessTestplan().testplanSettingsSection("Global Test Plan","Supported Formats",1);
	   ArrayList<String> list = new ArrayList<String>();	     
	   TreeMap<String, TreeMap<String,ArrayList<String>>> FormatTable = new TreeMap<String, TreeMap<String,ArrayList<String>>>();
	   TreeMap<String, ArrayList<String>> innermap=new TreeMap<String,ArrayList<String>>(); 
	   list.add("OFF");
	   list.add("MPEG4Part2Video");
	   innermap.put("QuickTime",list); 
	   FormatTable.put("Containers", innermap);
 //     Testplan.accessTestplan().setSupportedFormatInsideTestplan(FormatTable);
	  //9.1.0 - working this method
//	   String parenttype = "MP4";
//	   String format ="EssenceFormat.MP4.MPEG4Part2Video";
		 
	 // Testplan.accessTestplan().setSupportedFormat(parenttype, format) ;
	  // 9.2 M1 - DOM changes - name not showing 
	  
	  String parenttype = "QuickTime";
	  String format ="MPEG4Part2Video";
		 
	  Testplan.accessTestplan().setSupportedFormat_withEssence(parenttype, format);
	  SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
      Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MP4Streams/Shakira.mp4","Global Test Plan","null");
 	  MonitorTask.accessMonitorTask().waitForTaskFinished();
 	  Map<String, ArrayList<String>> data = VerificationReport.accessVerificationReport().openVRInNewWindow("Shakira.mp4");
 	  VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
 	  HashMap<String,HashMap<String,HashMap<String,String>>> ResultMap= VerificationReport.accessVerificationReport().getAllErrors();
 	  System.out.println(ResultMap);
 	 if(ResultMap.get("AAC Audio (ID=2)").get("1").get("synopsis").contains("The check specified on the Header Type of the AAC audio failed.")){
 		flag+=1;
 	}
 	if(ResultMap.get("MPEG4 Video (ID=1)").isEmpty()){
 		flag+=1;	
 	}
 	TLM.accessTLM().addReport(" [ MESS | Testcase ] :Verified  that if a application process a task  in queue when one or more elementary format contained in the container format of the test plan used by that task are removed",1, "EQ",flag==2?1:0, 1);	 
 	VerificationReport.accessVerificationReport().closeVRInNewWindow(data);
	}
	/*******************
	 * Clean the State *
	 *******************/
public String readFile (String file) {		 
	File fileHandle = new File(file);
	Scanner scanner = null;
	String data = "";
	try {
		scanner = new Scanner(fileHandle);
		while(scanner.hasNext()) {
			data = data + scanner.nextLine().trim();
		}
	} catch (FileNotFoundException e) {
		e.printStackTrace();
	}
	return data;
	
}
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0023 ..... ",1); 
		MonitorTask.accessMonitorTask().adminAction("Delete All Tasks");
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
	  }
	  
}
