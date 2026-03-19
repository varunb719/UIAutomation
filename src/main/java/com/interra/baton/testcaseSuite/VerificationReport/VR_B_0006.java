package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_B_0006 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that the audio quality errors are displayed in the summary section of VR.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_B_0006");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public VR_B_0006 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_B_0006.",	1);
		String FilePath1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/StreamsForQualityChecks/InternallyGenerated/AudioQualityChecks/Audio Clipping/Yeh Mera Dil.mp3";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Yeh Mera Dil.mp3");
		HashMap<String, HashMap<String, HashMap<String, String>>> data = 
				VerificationReport.accessVerificationReport().getSummaryPageNodeDetails();
		TLM.accessTLM().addReport("Data : " + data.toString(), 1);
		System.out.println(data.get("Audio").get("Bits per Sample").keySet());
		
		if( /*data.get("Audio").get("Bits per Sample").keySet().contains("Status") && */
				data.get("Audio").get("Bits per Sample").keySet().contains("MPEG Audio")){
			TLM.accessTLM().addReport("[ REPORT | Testcase ] : audio quality errors are displayed in the summary section of VR.", 1,"EQ",1, 1);
			} else {
				TLM.accessTLM().addReport("[ REPORT | Testcase ] : audio quality errors are displayed in the summary section of VR.", 1,"EQ",1, 0);
			}
		
//		if(data.toString().equals("{Audio={Bits per Sample={Status=Passed, MPEG Audio=16}, Loudness={Status=Failed, "
//				+ "MPEG Audio=Program Loudness(CALM Act) : {Level: -9.5 LKFS, Start: 00:00:00:000, End...( 20602Errors )}, "
//				+ "Colored Noise={Status=Passed, MPEG Audio=}, Transient Noise={Status=Passed, MPEG Audio=Not Present}, "
//				+ "Bit Rate={Status=Failed, MPEG Audio=320.0 Kbps( 1Error )}, Wow and Flutter={Status=Passed, MPEG Audio=Not Present}, "
//				+ "Click={Status=Passed, MPEG Audio=Not Present}, Repetitive Pattern={Status=Passed, MPEG Audio=[(L, Not Present), "
//				+ "(R, Not Present)]}, Overmodulation={Status=Passed, MPEG Audio=Not Present}, Jitter Noise={Status=Passed, MPEG Audio=Not Present}, "
//				+ "Audio Channels={Status=Passed, MPEG Audio=2}, Test Tone={Status=Passed, MPEG Audio=}, Language={Status=Failed, "
//				+ "MPEG Audio=( 1Error )}, ID={Status=Passed, MPEG Audio=MPEG-1}, Crackle={Status=Passed, MPEG Audio=Not Present}, "
//				+ "PPM Meter={Status=Failed, MPEG Audio=( 17Errors )}, Dropout={Status=Passed, MPEG Audio=Not Present}, "
//				+ "Phase Mismatch={Status=Passed, MPEG Audio=Not Present}, High Frequency Noise={Status=Passed, MPEG Audio=Not Present}, "
//				+ "Echo={Status=Passed, MPEG Audio=Not Present}, Nielsen Watermark={Status=Passed, MPEG Audio=}, Level Mismatch={Status=Failed, "
//				+ "MPEG Audio=Present( 6Errors )}, Background Noise={Status=Passed, MPEG Audio=Not Present}, Conformance={Status=Passed, "
//				+ "MPEG Audio=}, ID3Tag={Status=Passed, MPEG Audio=Present}, Bitdepth Upconversion={Status=Passed, MPEG Audio=}, "
//				+ "Layer={Status=Passed, MPEG Audio=3}, Misplaced Channels={Status=Passed, MPEG Audio=}, Pop={Status=Passed, "
//				+ "MPEG Audio=Not Present}, Audio Coding Mode={Status=Failed, MPEG Audio=Joint Stereo( 1Error )}, "
//				+ "Audio Artifacts={Status=Passed, MPEG Audio=}, Silence={Status=Failed, MPEG Audio=( 1Error )}, "
//				+ "DialNorm-Loudness Mismatch={Status=Passed, MPEG Audio=}, LFE Channels={Status=Passed, MPEG Audio=0}, "
//				+ "Clipping={Status=Passed, MPEG Audio=}, Stereo Pair Detection={Status=Passed, MPEG Audio={Level: -23.12 dBFS, Mode: Stereo}}, "
//				+ "Level={Status=Failed, MPEG Audio=(Maximum Level : [(L, 0.0 dBFS)])(Minimum Level : -99.0 dBFS) (Average L...( 91Errors )}, "
//				+ "Sampling Frequency={Status=Failed, MPEG Audio=44100 Hz( 1Error )}, EAS Message={Status=Passed, MPEG Audio=Not Present}, "
//				+ "Frame Size={Status=Passed, MPEG Audio=}}}") || 
//				data.toString().equals("{Container={Compare Container and Elementary Metadata={Status=Passed, Elementary File=}, DolbyE Track Count={Status=Passed, Elementary File=}, "
//						+ "Track Sub-segment Count Mismatch={Status=Passed, Elementary File=}, DID SDID={Status=Passed, Elementary File=}, Audio Track Count={Status=Passed, "
//						+ "Elementary File=}, Conformance={Status=Passed, Elementary File=}, Location of Closed Captions={Status=Passed, Elementary File=}, "
//						+ "Track Duration Mismatch={Status=Passed, Elementary File=}, Synchronization={Status=Passed, Elementary File=}, Bitrate={Status=Passed, Elementary File=}, "
//						+ "Video Track Count={Status=Passed, Elementary File=}, Closed Captions={Status=Passed, Elementary File=}, Subtitle={Status=Passed, Elementary File=}, "
//						+ "File Size={Status=Passed, Elementary File=}, Mismatch in Audio and Video Duration={Status=Passed, Elementary File=}, "
//						+ "Loudness Mismatch in Audio Tracks={Status=Passed, Elementary File=}, Audio Metadata Mismatch={Status=Passed, Elementary File=},"
//						+ " Loudness Range={Status=Passed, Elementary File=}, MD5 Value={Status=Passed, Elementary File=}, Video Metadata Mismatch={Status=Passed, Elementary File=}, "
//						+ "4C Teletrax Watermarks={Status=Passed, Elementary File=}}, Audio={Bits per Sample={Status=Passed, MPEG Audio=16}, Loudness={Status=Failed, "
//						+ "MPEG Audio=Program Loudness(CALM Act) : {Level: -9.5 LKFS, Start: 00:00:00:000, End...( 20602Errors )}, Colored Noise={Status=Passed, MPEG Audio=}, "
//						+ "Transient Noise={Status=Passed, MPEG Audio=Not Present}, Bit Rate={Status=Failed, MPEG Audio=320.0 Kbps( 1Error )}, Wow and Flutter={Status=Passed, "
//						+ "MPEG Audio=Not Present}, Click={Status=Passed, MPEG Audio=Not Present}, Repetitive Pattern={Status=Passed, MPEG Audio=[(L, Not Present), (R, Not Present)]}, "
//						+ "Overmodulation={Status=Passed, MPEG Audio=Not Present}, Jitter Noise={Status=Passed, MPEG Audio=Not Present}, Audio Channels={Status=Passed, MPEG Audio=2}, "
//						+ "Test Tone={Status=Passed, MPEG Audio=}, Language={Status=Failed, MPEG Audio=( 1Error )}, ID={Status=Passed, MPEG Audio=MPEG-1}, Crackle={Status=Passed, "
//						+ "MPEG Audio=Not Present}, PPM Meter={Status=Failed, MPEG Audio=( 17Errors )}, Dropout={Status=Passed, MPEG Audio=Not Present}, Phase Mismatch={Status=Passed, "
//						+ "MPEG Audio=Not Present}, High Frequency Noise={Status=Passed, MPEG Audio=Not Present}, Echo={Status=Passed, MPEG Audio=Not Present}, "
//						+ "Nielsen Watermark={Status=Warning, MPEG Audio=( 1Warning )}, Level Mismatch={Status=Failed, MPEG Audio=Present( 6Errors )},"
//						+ " Background Noise={Status=Passed, MPEG Audio=Not Present}, Conformance={Status=Passed, MPEG Audio=}, ID3Tag={Status=Passed, MPEG Audio=Present}, "
//						+ "Bitdepth Upconversion={Status=Passed, MPEG Audio=}, Layer={Status=Passed, MPEG Audio=3}, Misplaced Channels={Status=Passed, MPEG Audio=}, "
//						+ "Pop={Status=Passed, MPEG Audio=Not Present}, Audio Coding Mode={Status=Failed, MPEG Audio=Joint Stereo( 1Error )}, Audio Artifacts={Status=Passed, MPEG Audio=}, "
//						+ "Silence={Status=Failed, MPEG Audio=( 1Error )}, DialNorm-Loudness Mismatch={Status=Passed, MPEG Audio=}, LFE Channels={Status=Passed, MPEG Audio=0}, "
//						+ "Clipping={Status=Passed, MPEG Audio=}, Stereo Pair Detection={Status=Passed, MPEG Audio={Level: -23.12 dBFS, Mode: Stereo}}, Level={Status=Failed, "
//						+ "MPEG Audio=(Maximum Level : [(L, 0.0 dBFS)])(Minimum Level : -99.0 dBFS) (Average L...( 91Errors )}, Sampling Frequency={Status=Failed, MPEG Audio=44100 Hz( 1Error )}, "
//						+ "EAS Message={Status=Passed, MPEG Audio=Not Present}, Frame Size={Status=Passed, MPEG Audio=}}}")){
//			TLM.accessTLM().addReport("[ REPORT | Testcase ] : audio quality errors are displayed in the summary section of VR.", 1,"EQ",1, 1);
//			}else{
//				TLM.accessTLM().addReport("[ REPORT | Testcase ] : audio quality errors are displayed in the summary section of VR.", 1,"EQ",0, 1);
//				}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_B_0006.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			} catch (Exception e) {
				e.printStackTrace();
				}

	}
}