package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.PureRest;
import com.interra.baton.testcaseSuite.Azure_Local.SmartFolder_AES3;

import io.restassured.response.Response;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Node;


public class SF_E_137 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that if Setting 'This folder contains only single file assets' is enabled in Smart Folder setting ten it is displayed properly on exporting a Smart folder");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_E_137");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_E_137(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_E_137 . ", 1);
		
		/** Delete all previous smart folders **/
		try {
			SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in executing delete ALL  smart Folder API", 1);
		}
		
		/** Register Smart Folder **/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_137");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_137_moveLocation");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
		
		String smartFolder_Xml_dump_path = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"SF_E_137";
		File file = new File(smartFolder_Xml_dump_path);
		file.mkdirs();
		String checker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> checker_data = RestApiCaller.accessRestApiCaller().getCheckerDataOfGivenChecker(checker, null);
		  
		Object coresObj = checker_data.get("core_per_task");
		String cores = (coresObj != null) ? coresObj.toString() : "";
	
		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller().registerSmartFolder(path, "SF_E_137", "SmartFolder REST API", null).getBody().asString()).optString("id", null);

		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}
		
		/** Adding the Pre QC condition **/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innermap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "PreQC" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("Video", new String[]{"video_format","is_in","J2CVideo"});
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("qc", new String[]{"ALLFORMATTESTPLAN_NEW","normal", cores, ""});
		outermap.put("Perform this action", innerMap2);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId, "Pre QC", null);
		
		TreeMap<String, String[]> innerMap3 = new TreeMap<String, String[]>();
		outermap= new TreeMap<String, TreeMap<String,String[]>>();
	 	innermap= new TreeMap<String, String[]>();
	 	innerMap1= new TreeMap<String, String[]>();
	 	innerMap2= new TreeMap<String, String[]>();
	 	innerMap3= new TreeMap<String, String[]>();
	 	innermap.put("Filter Name", new String[]{"PostQC"});
	 	outermap.put("Basic Information", innermap);
	 	innerMap1.put("Video", new String[]{"video_format","is_in","J2CVideo"});
	 	outermap.put("Criteria selection:", innerMap1);
	 	innerMap2.put("move", new String[]{moveLocation});
	 	outermap.put("Perform this action", innerMap2);
	 	SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap,SFId,"Post QC", null );
	 	
	 	JSONObject objSettings = new JSONObject();
	 	objSettings.put("ignore_reference_files", true);
	 	SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().updateSmartFolderSettings(objSettings,SFId,null );
	 	
	 	JSONArray sfIDs = new JSONArray();
	 	sfIDs.put(SFId);
	 	/* Export Smart Folder */
	 	SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().exportSmartFolders(sfIDs,smartFolder_Xml_dump_path+File.separator+"SF_E_137.xml",null);
	 	String final_string = this.readXMLValue(smartFolder_Xml_dump_path+File.separator+"SF_E_137.xml");
	 	
	 	TLM.accessTLM().addReport("The Setting 'ignoreReferenceFiles' found after Exporting the Smart Folder ", 1, "EQ", final_string.equals("Setting found.")?1:0, 1);
	 	
	 	
	 	
	}
	
	
	private String readXMLValue(String xmlPath) {
        try {
            File file = new File(xmlPath);
            if (!file.exists()) {
                System.err.println("File not found: " + xmlPath);
                return "File Not Found.";
            }

            byte[] raw = readAllBytes(file);
            if (raw.length == 0) return "File empty.";

            // detect BOM/encoding and starting index
            Charset charset = detectCharsetAndAdjustStart(raw);
            int start = findStartOfXml(raw);
            if (start >= raw.length) return "Setting NOT found."; // nothing after start

            // Convert portion (from start) to string using detected charset
            String full = new String(raw, start, raw.length - start, charset);

            // Try to find explicit closing tag for root element
            String closing = "</smartfolder>";
            int closeIdx = full.indexOf(closing);
            int endIndexExclusive;
            if (closeIdx >= 0) {
                endIndexExclusive = start + closeIdx + closing.length();
            } else {
                // fallback: find last '>' in the remaining bytes (truncate trailing garbage after last >)
                int lastGt = full.lastIndexOf('>');
                if (lastGt >= 0) {
                    endIndexExclusive = start + lastGt + 1;
                } else {
                    // no end found — let parser attempt and fail
                    endIndexExclusive = raw.length;
                }
            }

            if (endIndexExclusive <= start) return "Setting NOT found.";

            // Prepare cleaned byte input
            byte[] cleanedBytes = new String(raw, start, endIndexExclusive - start, charset).getBytes(charset);
            InputStream in = new ByteArrayInputStream(cleanedBytes);

            // Parse and check attribute
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(false);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(in);
            doc.getDocumentElement().normalize();

            XPath xpath = XPathFactory.newInstance().newXPath();
            String value = (String) xpath.evaluate("/smartfolder/properties/@ignoreReferenceFiles",
                                                  doc, XPathConstants.STRING);

            if ("true".equalsIgnoreCase(value)) return "Setting found.";
            return "Setting NOT found.";

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }

    // --- helpers ---

    private static byte[] readAllBytes(File f) throws Exception {
        try (FileInputStream fis = new FileInputStream(f)) {
            long ln = f.length();
            if (ln > Integer.MAX_VALUE) throw new IllegalArgumentException("File too large");
            byte[] b = new byte[(int) ln];
            int off = 0, r;
            while ((r = fis.read(b, off, b.length - off)) > 0) off += r;
            return b;
        }
    }

    // Return index where XML starts (after BOM or before first '<')
    private static int findStartOfXml(byte[] raw) {
        if (raw.length >= 3 && (raw[0] & 0xFF) == 0xEF && (raw[1] & 0xFF) == 0xBB && (raw[2] & 0xFF) == 0xBF) {
            return 3;
        }
        if (raw.length >= 2) {
            int b0 = raw[0] & 0xFF;
            int b1 = raw[1] & 0xFF;
            if (b0 == 0xFE && b1 == 0xFF) return 2;
            if (b0 == 0xFF && b1 == 0xFE) return 2;
        }
        for (int i = 0; i < raw.length; i++) {
            if (raw[i] == '<') return i;
        }
        return 0;
    }

    // Detect charset from BOM; default to UTF-8.
    private static Charset detectCharsetAndAdjustStart(byte[] raw) {
        if (raw.length >= 3 && (raw[0] & 0xFF) == 0xEF && (raw[1] & 0xFF) == 0xBB && (raw[2] & 0xFF) == 0xBF) {
            return StandardCharsets.UTF_8;
        }
        if (raw.length >= 2) {
            int b0 = raw[0] & 0xFF;
            int b1 = raw[1] & 0xFF;
            if (b0 == 0xFE && b1 == 0xFF) return Charset.forName("UTF-16BE");
            if (b0 == 0xFF && b1 == 0xFE) return Charset.forName("UTF-16LE");
        }
        return StandardCharsets.UTF_8;
    }
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_E_137 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {
			e.printStackTrace();
		}
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_137"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_137_moveLocation"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"SF_E_137");
	}

}
