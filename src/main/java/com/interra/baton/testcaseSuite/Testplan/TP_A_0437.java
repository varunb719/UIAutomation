package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0437 {
		public HashMap<String, String> attributeMap;
		private Browser objBrowser;
		ElementParser elementparser1 = null;
		WebElement wb = null;
		private XmlRpcClient AdminBaton;
		int Row, Col;
		int chkFlg = 0;
		int featureFlg = 1;
		String checkFeature = "Compare System and Elementary metadata";
		ArrayList<String> ar = new ArrayList<String>();

		private final void initializeTestcase() {
			attributeMap = new HashMap<String, String>();
			attributeMap.put("SCENARIO", "Verify that each Comparison parameter has been set as a sub check under item ompare container and elementary meta data and each subcheck is independently checkable.");
			attributeMap.put("JIRA_ID", "NONE");
			attributeMap.put("PRIORITY", "1");
			attributeMap.put("TESTCASE_ID", "TP_A_0437");
			attributeMap.put("SVN_REVISION", "");
		}

		public TP_A_0437(Browser browser) {
			objBrowser = browser;
			initializeTestcase();
			objBrowser.objTLM.setAttributes(attributeMap);
		}

		/***************************************************************************************
		 * Execute the Testcase -
		 * Doubt: setCheckForFeature xpath build with name of DOM element and 
		 * clickOnCheckName xpath build with text (So faced issue while validating with same variable (checkFeature)
		 * Need to take text in td whle validating instead of setCheckForFeature ---- 
		 * Author - Garima
		 * 
		 ***************************************************************************************/
		public void chkFeature(int n ) {			
			this.objBrowser.objTLM.addReport("[ Testcase | executetestcase] : Open test plan TP_A_AllFormatTestPlan ", 1);			
			Navigator.navigateTo("PLANNER");
			TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
			
			this.objBrowser.objTLM.addReport("[ Testcase ] : Click on Test Plan section ", 1);
			TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
			
			
			if(n==1) {
				TLM.accessTLM().addReport("Setting check for Elementary Metadata", 1, "EQ", 1, 
			TestplanNew.accessTestplanNew().setCheckForFeature(checkFeature));
				
				
			}
			if(n==2){
				this.objBrowser.objTLM.addReport("[ Testcase ] : Validating checks enable/disable for checkfeature  ", 1);
				featureFlg = TestplanNew.accessTestplanNew().getCheckState(checkFeature);
				
				if(featureFlg == 0){
					featureFlg = 0;
				}
				else{
					Testplan.accessTestplan().clickOnCheckName("Compare Container and Elementary Metadata");
				}
			}
			
			
			if(featureFlg == 1) {
			this.objBrowser.objTLM.addReport("[ Testcase ] : Feature checked   ", 1);
			//this.objBrowser.getDriverInstance().findElement(By.xpath("//table[@class='normaltable3']"));
			String[] checkField = {"Mismatch in Bit Depth detected","Mismatch in Video Bit Rate detected","Mismatch in Chroma Format detected"
					,"Mismatch in Color Primaries detected","Mismatch in Color Matrix detected","Mismatch in Transfer Characteristics detected",
					"Mismatch in Display Aspect Ratio detected","Mismatch in Frame Rate detected","Mismatch in Picture Scanning Type detected",
					"Mismatch in Resolution detected","Mismatch in Video Duration detected","Mismatch in Average Bytes Per Second detected",
					"Mismatch in Channel Count detected", "Mismatch in Quantization Bits detected", "Mismatch in Sampling Frequency detected"
					,"Mismatch in Audio Duration detected"};
		//	ArrayList<WebElement> checkField  = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Compare System and Elementary metadata");
			for (int i =0 ;i< checkField.length;i++) {				
				this.objBrowser.objTLM.addReport("[ Testcase ] : check all subchecks  of Feature is selected or not ", 1);
				System.out.println("Check feature == " +  checkField[i]);
				
				WebElement checkInfo = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText(checkField[i]);
				
				if(checkInfo.isSelected()) {
					System.out.println("Check " + checkField[i] + "for feature ( " + checkFeature+  ") is selected");
					this.objBrowser.objTLM.addReport("[ Testcase ] : CHECK " + checkField[i] + "FOR FEATURE ( " + checkFeature + " )  IS  SELECTED", 1, "EQ",1,1);
				}
				else {
					System.out.println("Check " + checkField[i] + "for feature ( " + checkFeature+  ") is not  selected");
					
					this.objBrowser.objTLM.addReport("[ Testcase ] : CHECK " + checkField[i] + "FOR FEATURE ( " + checkFeature + " )  IS NOT SELECTED", 1, "EQ",0,1);
						chkFlg++;
					ar.add(checkField[i]);
				}
				
			}
			
			if(chkFlg != 0 ) {
				System.out.println("Some Fields are not checked " );
				for(int j = 0;j<ar.size();j++) {
				//	System.out.println(ar.get(j));
					this.objBrowser.objTLM.addReport("[ Testcase ] : CHECK " + ar.get(j) + "FOR FEATURE ( " + checkFeature + " )  IS NOT SELECTED", 1, "EQ",0,1);
					
				}
			}
			
			else{
				}
			
			if(n ==1){
				TestplanNew.accessTestplanNew().clickOnSaveChanges();
			}
			}

		}
		
		public final void executeTestcase()  {
			this.objBrowser.objTLM.addReport(" [ TestCase | executeTestcase ] : Execution initiated for TP_A_0437", 1);
			
			this.objBrowser.objTLM.addReport("[ TestCase | executeTestcase ] : Check all subcheck of Compare Container and Elementary Metadata ", 1);
			chkFeature(1);
			

			this.objBrowser.objTLM.addReport("[ TestCase | executeTestcase ] : Validate all subcheck of Compare Container and Elementary Metadata ", 1);
			chkFeature(2);
						

		}
		
		/*******************
		 * Clean the State *
		 *******************/
		  public final void cleanState(){
			this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0437 ..... ",1); 
		
	     }

}


