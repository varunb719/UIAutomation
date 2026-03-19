package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_W026 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the correctness of  a test plan created through Generate Test Plan option for multiple formats..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W026 , POS_GUI_W039, POS_GUI_W040 , POS_GUI_W059");
		attributeMap.put("SVN_REVISION","67951");
	}

	public POS_GUI_W026 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W026.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/************************* Schedule Files with  .******************************/
		Folders.accessFolders().profileTask(Path + "/LXFStreams/Bell/TESTPOP1SD-30" ,new String []{"ALL"});
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters1 = new Vector();
		parameters1.addElement(Path + "/H264Bitstreams/BBC/Adaptive_test_interra.264");
			try{
				AdminBaton.execute("Profiles.profileFile", parameters1);
				}catch(Exception e){
					e.printStackTrace();
					}
		Vector parameters2 = new Vector();
		parameters2.addElement(Path + "/MP3/Disa/compl.mp3");
			try{
				AdminBaton.execute("Profiles.profileFile", parameters2);
				}catch(Exception e){
					e.printStackTrace();
					}
		Vector parameters3 = new Vector();
		parameters3.addElement(Path + "/MXFStreams/ProTV/258388d20.mxf");
			try{
				AdminBaton.execute("Profiles.profileFile", parameters3);
				}catch(Exception e){
					e.printStackTrace();
					}
		Profiler.accessProfiler().waitForTaskFinished();
		/************************** Generate TestPlan **********************************/
		ArrayList<String> list= new ArrayList<String>();
      	list.add("TESTPOP1SD-30");
      	list.add("Adaptive_test_interra.264");
      	list.add("compl.mp3");
      	list.add("258388d20.mxf");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"TestplanW026");
		/************************** Validate the Testplan **********************************/
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().openTestplan("TestplanW026");
		Testplan.accessTestplan().selectTestplanSection("H.264 Video");
		Testplan.accessTestplan().selectTestplanSection("LXF");
		Testplan.accessTestplan().selectTestplanSection("MXF");
		Testplan.accessTestplan().selectTestplanSection("MPEG Audio");
		/************************** Generate TestPlan without name **********************************/
		ArrayList<String> list1 = new ArrayList<String>();
      	list1.add("258388d20.mxf");
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser= ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
		WebElement wb= elementparser.getElementObj();
		for(String element:list){
			WebUtility.accessWebUtility().editFormElementForLabel(wb, element, "CheckBox", "ON", "Backward");
			}
		//Clicking on Generate Test Plan button
		elementparser= ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		wb= elementparser.getElementObj();
		WebUtility.accessWebUtility().selectPopupFormButton(wb, "generatebtn");
		wb=SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		Profiler.accessProfiler().enterTestplanName("");
		
//		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Test Plan Name:", "Edit", "", "Forward");
//		for(WebElement e1: ElementParser.accessParser().getListOfElements("div", wb)){
//			System.out.println("The Text of teh pop up is  "+e1.getText());
//			if(e1.getText().trim().equals("Generate")){
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "+ e1.getText().trim() + " .. ",
//						1,"EQ",WebUtility.accessWebUtility().clickElement(e1) == 1 ? 1 : 0, 1);
//				try{
//				e1.click();
//				}
//				catch(Exception e){}
//
//				break;
//				}
//			}
//		
		this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : Clicked on Generate button in POP up.", 1 , "EQ" , 1,	
				WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("PROFILE_POPUP_GENERATE_BUTTON")));
//		Browser.getBrowserInstance().delay(2);
		
//		String msg1 = SuiteUtility.accessSuiteUtility().getToasterMessage();
//	    TLM.accessTLM().addReport("Toaster msg : " +msg1,1);
//	    System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"Please specify a test plan name.\"").replace("\"", ""));
//	    System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"Please specify a test plan name.\""));
//	    if(msg1.contains(SuiteUtility.accessSuiteUtility().getValue("\"Please specify a test plan name.\"").replace("\"", ""))){
//	    	TLM.accessTLM().addReport("[ REPORT | Toaster Msg ] : Please specify a test plan name.",1,"EQ",1, 1);
//		}else{
//			TLM.accessTLM().addReport("[ REPORT | Toaster Msg ] : Please specify a test plan name. Reason : " + msg1,1,"EQ",1, 0);
//		}
//	    SuiteUtility.accessSuiteUtility().closeBatonPopup();
//	    /************************** Generate TestPlan With space as name **********************************/
//		ArrayList<String> list2 = new ArrayList<String>();
//      	list2.add("258388d20.mxf");
//		Profiler.accessProfiler().gotoProfiler();
//		Browser.getBrowserInstance().delay(5);
//		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("SEARCHTABLE");
//		WebElement wb2 = elementparser2.getElementObj();
//		for(String element:list2){
//			WebUtility.accessWebUtility().editFormElementForLabel(wb2, element, "CheckBox", "ON", "Backward");
//			}
//		//Clicking on Generate Test Plan button
//		elementparser= ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
//		wb= elementparser.getElementObj();
//		WebUtility.accessWebUtility().selectPopupFormButton(wb, "generatebtn");
//		wb=SuiteUtility.accessSuiteUtility().getBatonPopup();
//				
////		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Test Plan Name:", "Edit", " ", "Forward");
//		WebUtilityNew.accessWebUtilityNew().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Test Plan Name", 2), " ");
//		for(WebElement e1: ElementParser.accessParser().getListOfElements("div", wb)){
//			System.out.println("The Text of teh pop up is  "+e1.getText());
//			if(e1.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Generate"))){
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the "+ e1.getText().trim() + " .. ",
//						1,"EQ",WebUtility.accessWebUtility().clickElement(e1) == 1 ? 1 : 0, 1);
//				try{
//				e1.click();
//				}
//				catch(Exception e){}
//
//				break;
//				}
//			}
//		this.objBrowser.objTLM.addReport("ALB [Profiler::generateProfiledTestPlan] : Clicked on Generate button in POP up.", 1 , "EQ" , 1,	
//				WebUtility.accessWebUtility().clickElement(CommonUtility.getDisplayedElement("PROFILE_POPUP_GENERATE_BUTTON")));
////		Browser.getBrowserInstance().delay(2);
//		String msg2 = SuiteUtility.accessSuiteUtility().getToasterMessage();
//	    TLM.accessTLM().addReport("Toaster msg : " +msg2,1);
//	    if(msg2.contains(SuiteUtility.accessSuiteUtility().getValue("\"Please specify a test plan name.\"").replace("\"", ""))){
//	    	TLM.accessTLM().addReport("[ REPORT | Toaster Msg ] : Please specify a test plan name.",1,"EQ",1, 1);
//		}else{
//			TLM.accessTLM().addReport("[ REPORT | Toaster Msg ] : Please specify a test plan name. Reason : " + msg2,1,"EQ",1, 0);
//		}
//	    SuiteUtility.accessSuiteUtility().closeBatonPopup();
//	    /**************************** Delete all Profile files. **************************************/
//	   SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W026.",1);
		/******************** Delete Profile files.. ***************************/
		 SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/********************** Remove TestPlan *************************/
		 Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestplanW026");
	}

}
