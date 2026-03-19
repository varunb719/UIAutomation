package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;



public class TP_A_0938 {
	
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that after fresh installation, user is able to give different restrictions to different dropout types.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0938");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_0938(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * @throws InterruptedException 
	 ************************/
	public final void executeTestcase() throws InterruptedException  {
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0938.",1);
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Open Test Plan  -> Video Quality .",1);			
		Navigator.navigateTo("PLANNER");
		//TestplanNew.accessTestplanNew().importTestplan(filepath);
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Video Dropout");		
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Move to Third Pane .",1);		
		ArrayList<WebElement> restrictions = new ArrayList<WebElement>();
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");	
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Click on Configure Button .",1);				
		//WebUtility.accessWebUtility().clickElement(restrictions.get(0).findElement(By.xpath("//span[@data-dojo-attach-point='advanceControl']")));
		WebUtility.accessWebUtility().clickElement(TestplanOR.getDisplayedElement("ADVANCE_BUTTON"));
		ArrayList<String> dropoutTypes  = new ArrayList<String>();
		dropoutTypes.add("Digital Ingest");
		dropoutTypes.add("Analog Ingest");
		dropoutTypes.add("Transcoding");
		dropoutTypes.add("Editing");
		
		for(int i = 0; i< dropoutTypes.size(); i ++){
			System.out.println(dropoutTypes.get(i));
		//	WebUtility.accessWebUtility().clickElement(restrictions.get(0).findElement(By.xpath("//span[']")));
			WebElement checkType =  SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(dropoutTypes.get(i));
			if(checkType.isSelected()) {
				this.objBrowser.objTLM.addReport("[ Testcase ] : Dropout Type available", 1,"EQ",1,1);
			}
			else {
				this.objBrowser.objTLM.addReport("[ Testcase ] : Dropout Type is not available", 1,"EQ",0,1);
			
			}
			
		}
				
		Thread.sleep(5000);
		
		WebElement advanceBtn = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='basicMode']"));
		//WebElement advanceBtn = TestplanOR.getDisplayedElement("BASIC_MODE");
		try {
			WebUtility.accessWebUtility().clickElement(advanceBtn);
			this.objBrowser.objTLM.addReport("[ Testcase ] :  Clickable Advance Button", 1,"EQ",1,1);
			
		}
		catch(Exception e){
			this.objBrowser.objTLM.addReport("[ Testcase ] : Not Clickable Advance Button", 1,"EQ",0,1);
			
		}
		
		
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@data-dropouttype='Digital Ingest']")).click();
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@data-dropouttype='Analog Ingest']")).click();
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@data-dropouttype='Transcoding']")).click();
		Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@data-dropouttype='Editing']")).click();		
		
		ArrayList<String> dropoutChecks = new ArrayList<String>();
		dropoutChecks.add("Unwanted Frames persist for");
	 	
		dropoutChecks.add("Boundary Artifacts persist for");	
		dropoutChecks.add("Frame-wide Errors persist for");	
		dropoutChecks.add("Jittering persist for");
		dropoutChecks.add("Horizontal Line Error persist for");	
		dropoutChecks.add("Slice Interchange persist for");	
		dropoutChecks.add("Editing Artifact persist for");
		dropoutChecks.add("Color Distortion persist for");
		dropoutChecks.add("Frame/ Field Corruption persist for");
		dropoutChecks.add("Block Distortion persist for");
		dropoutChecks.add("Chroma Dropouts persist for");	
		dropoutChecks.add("Line Repetition Errors persist for");
		dropoutChecks.add("Gray Frames persist for");
//		
		dropoutChecks.add("Vertical Sync Loss persist for");
		dropoutChecks.add("Blotches persist for");
		dropoutChecks.add("Scratches persist for");
		dropoutChecks.add("Vertical Line Error persist for");
		dropoutChecks.add("Blocky Dropouts persist for");
		dropoutChecks.add("Checkerboard Pattern persist for");
		dropoutChecks.add("Vertical Line Pattern persist for");
		dropoutChecks.add("Field/Frame Distortion persist for");
		dropoutChecks.add("Stripe Errors persist for");
		dropoutChecks.add("Stuck Blocks/ Slices persist for");
		dropoutChecks.add("Concealment Artifacts persist for");
//		 	
		for(int i = 0;i< dropoutChecks.size(); i++){
			SuiteUtility.accessSuiteUtility().VerifyDisplayedText(dropoutChecks.get(i));
			
		}
		 	

		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0938.", 1);
		
	}

}
