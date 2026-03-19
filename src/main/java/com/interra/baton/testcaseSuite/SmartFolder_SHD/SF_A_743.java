package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_743 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that user can delete 10 Smart Folders.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_743,SF_A_744");
		attributeMap
				.put("SVN_REVISION",
						"76602");
	}

	public SF_A_743(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_743 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";
		String path1=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String path2=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String path3=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		String path5=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2";
		String path6=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		String path7=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_3";
		String path8=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_3";
		String path9=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_upgrade";
		String path11=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_upgrade";
		String path13=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/Smart_upgrade";
		String path19=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		
		
		String path20=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_Test1";
		String path10=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_Test1";
		String path12=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/Quar_Test1";
		String path14=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/Smart_Test1";
		String path15=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_Test1";
		String path16=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_Test11";
		String path17=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/Test14";
		String path18=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/Test15";		
		
		File f= new File(path20);
		if(!f.exists()){
			f.mkdir();
		}
		 f= new File(path10);
		if(!f.exists()){
			f.mkdir();
		}
		
		 f= new File(path12);
		if(!f.exists()){
			f.mkdir();
		}
		
		 f= new File(path14);
		if(!f.exists()){
			f.mkdir();
		}
		
		
		f= new File(path15);
		if(!f.exists()){
			f.mkdir();
		}
		
		
		 f= new File(path16);
		if(!f.exists()){
			f.mkdir();
		}
		
		
		 f= new File(path17);
		if(!f.exists()){
			f.mkdir();
		}
		
		
		 f= new File(path18);
		if(!f.exists()){
			f.mkdir();
		}
		
		
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
		Vector vecot= new Vector();
		vecot.add(path);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		vecot= new Vector();
		vecot.add(path1);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}

		vecot= new Vector();
		vecot.add(path2);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		vecot= new Vector();
		vecot.add(path3);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
//		vecot= new Vector();
//		vecot.add(path4);
//		try{
//			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
//			}
//			catch(Exception e){
//			}
		vecot= new Vector();
		vecot.add(path5);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		vecot= new Vector();
		vecot.add(path6);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		vecot= new Vector();
		vecot.add(path7);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		vecot= new Vector();
		vecot.add(path8);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		vecot= new Vector();
		vecot.add(path9);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		
		
		
		
		
		
		vecot= new Vector();
		vecot.add(path10);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		vecot= new Vector();
		vecot.add(path11);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		vecot= new Vector();
		vecot.add(path12);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		vecot= new Vector();
		vecot.add(path13);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		vecot= new Vector();
		vecot.add(path14);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		vecot= new Vector();
		vecot.add(path15);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		vecot= new Vector();
		vecot.add(path16);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		vecot= new Vector();
		vecot.add(path17);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		vecot= new Vector();
		vecot.add(path18);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		vecot= new Vector();
		vecot.add(path19);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		
		vecot= new Vector();
		vecot.add(path20);
		try{
			AdminBaton.execute("Planner.SmartFolders.register", vecot);	
			}
			catch(Exception e){
			}
		/**
		 * Delete one Smart Folder form the Front End 
		 */
		
		int flag=1;
		String smartfolderpath[]={path,path1,path2,path3,path5,path6,path7,path8,path9,path10,path11,path12,path13,path14,path15,path16,path17,path18,path19,path20};
//		String smartfolderpath[]={path4,path12,path13,path14,path15,path16};
		
		
		SmartFolder.accessSmartFolder().deleteSmartFolder(smartfolderpath, 1);
		SmartFolder.accessSmartFolder().gotoSmartFolderPage();
		Browser.getBrowserInstance().delay(5);
		for (WebElement element : ElementParser.accessParser()
				.getListOfElements(
						"div",
						ElementParser.accessParser()
								.processElementAsForm("CENTER_FORM")
								.getElementObj())) {
			if (element.getText().trim().equals("No Smart Folder registered.")) {
               flag=0;
               break;
			}
		}
		
			 this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] :MESS: The Selected Smart Folder has beeen deleted successfully...............", 1,"EQ",flag,0);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_743 ..... ",
						1);
		String path20=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_Test1";
		String path10=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_Test1";
		String path12=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/Quar_Test1";
		String path14=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/Smart_Test1";
		String path15=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_Test1";
		String path16=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_Test11";
		String path17=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/Test14";
		String path18=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/Test15";		
		
		File f= new File(path20);
		if(f.exists()){
			f.deleteOnExit();
		}
		f= new File(path10);
		if(f.exists()){
			f.deleteOnExit();
		}
		 f= new File(path12);
		if(f.exists()){
			f.deleteOnExit();
		}
		 f= new File(path14);
		if(f.exists()){
			f.deleteOnExit();
		}
		 f= new File(path15);
		if(f.exists()){
			f.deleteOnExit();
		}
				 f= new File(path16);
		if(f.exists()){
			f.deleteOnExit();
		}
		
		
		 f= new File(path17);
		if(f.exists()){
			f.deleteOnExit();
		}
		
		
		
		 f= new File(path18);
		if(f.exists()){
			f.deleteOnExit();
		}
		
	}
}
