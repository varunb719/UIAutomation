package com.interra.baton.testcaseSuite.OtherLocation;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.model.Bucket;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ListObjectsRequest;
import com.amazonaws.services.s3.model.ObjectListing;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3ObjectSummary;

import com.amazonaws.AmazonServiceException;

public class FTPNEXIO_ReferencedFile {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify Referenced File from FTP location Using Server type as Nexio");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "FTPNEXIO_ReferencedFile");
		attributeMap
				.put("SVN_REVISION",
						"71477");
	}

	public FTPNEXIO_ReferencedFile(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws IOException 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for FTPNEXIO_ContainerFile ..... ",
		
						1);
		
		
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("AllFormatTestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement("ftp://btngui@" +SuiteUtility.accessSuiteUtility().getSecondFTPIPAddress() 
				+ "/BatonDump/TestStreams/Referenced_MXF/Nike_spot.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		/**
		 * Register Smart Folder
		 *
		 */
		
		Browser.getBrowserInstance().delay(30);
		
		ArrayList<String> dest = new ArrayList<String>();
        Object taskIdList = null;
		
		int limitWaitTime = 0;
		while(limitWaitTime < 100){
		
        try{
        	taskIdList = AdminBaton.execute("Tasks.allTasks", new Vector());
            dest.add(taskIdList.toString());
            if(!dest.get(0).equals("[]")){
            	break;
            }
            else{
    			Browser.getBrowserInstance().delay(10);
    			limitWaitTime+=1;
    			dest.clear();
    		}
            
            }catch(Exception e){
                System.out.println("Exception : ");
                }
		}
		if(dest.size()>2){
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : Multiple file scheduled Not onlt Main File Scheduled....."
	  						 + " .. ", 1, "EQ", 0, 1);
			return;
		}
		
		/**
		 * Now check that Task is finished or not
		 * 
		 */
		String taskid=dest.get(0).replace("[", "").replace("]","");
		System.out.println("The Task Id value is   "+taskid);
		String finishTask=SuiteUtility.accessSuiteUtility().waitforFinishTask(taskid);
		if(finishTask.equals("The Verification of the Scheduled task is Completed")){
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : The verification is completed for the file....."
	  						 + " .. ", 1, "EQ", 1, 1);
		}else{
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : The verification is completed for the file....."
	  						 + " .. ", 1, "EQ", 0, 1);
		}
		
		Object TaskReport = null;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams.clear();
		verifyFileParams = new Vector();
		verifyFileParams.addElement(taskid);
		TaskReport = AdminBaton.execute("Tasks.reportInBVR", verifyFileParams);
		String report = TaskReport.toString();
		System.out.println(report);
		if(report.contains("hierarchy value=\"(SYS)(SYS Level=-1- Name=-Source Package- ID=-1- IDName=-TrackID-/)(SYS Level=-2- Name=-MPEG2 Video- ID=-2- parent=-1-/)(SYS Level=-1- Name=-Source Package- ID=-2- IDName=-TrackID-/)(SYS Level=-2- Name=-AIFF Audio- ID=-3- parent=-2-/)(/SYS)\""))
		{
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : Referenced File has been scheduled from FTP Nexio Location and has been verified succesfully"
	  						 + " .. ", 1, "EQ", 1, 1);
		}
		else{
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : Referenced File has been scheduled from FTP Nexio Location and has been verified succesfully"
	  						 + " .. ", 1, "EQ", 0, 1);
		}
		
	}	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for FTPNEXIO_ContainerFile ..... ",
						1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}

	
	
}
