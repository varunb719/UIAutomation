
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_L_0011 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that a user with Planner rights can upload, publish and delete a test image.>+"
				+ "Verify that planner user can add any eye ball QC checks present at global level.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_L_0011, TP_K_002");
		attributeMap.put("SVN_REVISION","<76706>");	
	}
	public TP_L_0011(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		TLM.accessTLM().addReport(" [ REPORT | TP_L_0011 ] : Execution started for TP_L_0011, TP_A_1135", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner",1);
//		String filepath="/batonDump/Bitmap/Tom_AllQualityErr64.jpg";
		String filepath=null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			filepath = "batonDump\\Bitmap\\Tom_AllQualityErr64.jpg";
			
		}
		else{
			filepath = "batonDump/Bitmap/Tom_AllQualityErr64.jpg";
		}
		TreeMap<String,TreeMap<String,String>> FileDetails = new TreeMap<String,TreeMap<String,String>>();
		TreeMap<String,String> innermap=new TreeMap<String,String>(); 
		innermap.put(filepath,"Tom_AllQualityErr64"); 
		FileDetails.put("Test Images", innermap);
        Testplan.accessTestplan().uploadTestColorBarImage(FileDetails);
        if(Testplan.accessTestplan().isImageExists("Tom_AllQualityErr64", "Test Images") == 1){
        	TLM.accessTLM().addReport(" [ REPORT | TP_L_0011 ] : Tom_AllQualityErr64 EXISTS ON THE TEST IMAGE PAGE",1,"EQ",1, 1);
        }
        else{
        	TLM.accessTLM().addReport(" [ REPORT | TP_L_0011 ] : Tom_AllQualityErr64 EXISTS ON THE TEST IMAGE PAGE",1,"EQ",0, 1);
        }

        /* imagesPublishtoCheckerServers*/
        Testplan.accessTestplan().imagesPublishtoCheckerServers();
        Testplan.accessTestplan().checkingandDeletingPulishedImage("Tom_AllQualityErr64");
        /* delete testimage*/
        Testplan.accessTestplan().deleteImages("Tom_AllQualityErr64", "Test Images");
      //  Testplan.accessTestplan().deleteImages("Tom_AllQualityErr64","Test Images");
        if(Testplan.accessTestplan().isImageExists("Tom_AllQualityErr64", "Test Images") != 1){
        	TLM.accessTLM().addReport(" [ REPORT | TP_L_0011 ] : Tom_AllQualityErr64 EXISTS ON THE TEST IMAGE PAGE",1,"EQ",1, 1);
        }
        else{
        	TLM.accessTLM().addReport(" [ REPORT | TP_L_0011 ] : Tom_AllQualityErr64 EXISTS ON THE TEST IMAGE PAGE",1,"EQ",0, 1);
        }
        
        /*******************
    	 * TP_A_1135
    	 * Verify that planner user can add any eye ball QC checks present at global level. *
    	 *******************/
        
        Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan","TP_A_1135");
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Type *", "Audio");
		map.put("Name *", "QCCheck1135");
		map.put("Label *", "EyeBallQC1135");
		map.put("Description", "It is EyeBall Qc");
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);
			
		/********Verify New Eye Ball QC check added ***********/
		Testplan.accessTestplan().openTestplan("TP_A_1135");
		Testplan.accessTestplan().selectTestplanSection("Audio");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("EyeBallQC1135");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate The log and checks. *************/
		if (data.get("EyeBallQC1135").get("Check").equals("OFF")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check has been added and is visible in Test Plan ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check has been added and is visible in Test Plan ", 1, "EQ", 0, 1);
		}
		
	}


		
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_L_0011, TP_A_1135 ..... ",1); 
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TP_A_1135");
		try{
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			System.out.println(object.toString());
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Copied TestPlan......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Copied TestPlan......",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}	
		List<String> list = new ArrayList<String>();
		list.add("QCCheck1135");
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		
     }
}