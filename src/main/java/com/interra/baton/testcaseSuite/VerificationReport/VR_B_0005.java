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

public class VR_B_0005 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that the video quality errors are displayed in the summary section of VR.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_B_0005");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public VR_B_0005 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_B_0005.",	1);
		String FilePath1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				+ "/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/FreezeFrameStreams/GeneratedStreams/FFflwr.m2v";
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
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("FFflwr.m2v");
		HashMap<String, HashMap<String, HashMap<String, String>>> data = 
				VerificationReport.accessVerificationReport().getSummaryPageNodeDetails();
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Data : " + data, 1);
		if(data.keySet().contains("Video") && data.get("Video").keySet().size() > 0){	
			TLM.accessTLM().addReport("[ REPORT | Testcase ] : video quality errors are displayed in the summary section of VR.", 1,"EQ",1, 1);
				}else{
					TLM.accessTLM().addReport("[ REPORT | Testcase ] : video quality errors are displayed in the summary section of VR.", 1,"EQ",0, 1);
					}
			VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
//		if(data.toString().equals("{Video={Encoded bitrate={Status=Failed, MPEG2 Video=104.86 Mbps( 1Error )}, "
//				+ "MB Count per Slice={Status=Failed, MPEG2 Video=( 1Error )}, Chroma Change={Status=Passed, MPEG2 Video=}, "
//				+ "Brightness={Status=Passed, MPEG2 Video={Min: 12, Max: 35}}, Ghosting Artifact={Status=Passed, MPEG2 Video=}, "
//				+ "CC608 Language={Status=Passed, MPEG2 Video=}, frame_pred_frame_dct={Status=Failed, MPEG2 Video=( 1Error )}, "
//				+ "Freeze Frames={Status=Failed, MPEG2 Video=( 4Errors )}, Timecode Discontinuity={Status=, MPEG2 Video=Info not found}, "
//				+ "Color Information={Status=Passed, MPEG2 Video=(Color Matrix : 709)(Color Primaries : 709) (Transfer Characteristics : ...}, "
//				+ "VITC PAL/NTSC={Status=Passed, MPEG2 Video=}, Shot Transition={Status=Passed, MPEG2 Video=}, Frame-Average Light Level={Status=, "
//				+ "MPEG2 Video=Info not found}, CC708 Validity={Status=Passed, MPEG2 Video=}, Defective Pixel={Status=Passed, MPEG2 Video=}, "
//				+ "GOP Status={Status=Failed, MPEG2 Video=Open( 1Error )}, Black Bars={Status=Failed, "
//				+ "MPEG2 Video=Black Bar Width : {Dominant Left Bar Width: Not Present, Dominant Right ...( 4Errors )}, "
//				+ "Video Format={Status=, MPEG2 Video=Info not found}, Conformance={Status=Passed, MPEG2 Video=}, "
//				+ "Contrast={Status=Passed, MPEG2 Video={Min: 80, Max: 84}}, White Point={Status=Failed, MPEG2 Video=[F1, D65, D55]( 6Errors )}, "
//				+ "Subtitle={Status=Failed, MPEG2 Video=( 3Errors )}, intra_vlc_format={Status=Passed, MPEG2 Video=}, "
//				+ "Field Dominance Error={Status=Passed, MPEG2 Video=}, SMPTE328M Timecode={Status=, MPEG2 Video=Info not found}, "
//				+ "Video Signal Level={Status=Failed, MPEG2 Video=( 1Error )}, Image Tilting={Status=Passed, MPEG2 Video=}, "
//				+ "Level={Status=Passed, MPEG2 Video=Main}, Pattern Noise={Status=Passed, MPEG2 Video=}, Frame Size={Status=Failed, "
//				+ "MPEG2 Video=( 21Errors )}, Scan Order={Status=, MPEG2 Video=Info not found}, "
//				+ "GOP Structure={Status=Failed, MPEG2 Video=GOP Structure : {GOP(s): (1, 12, 100.0 %), Average GOP Length: 12, "
//				+ "Maxim...( 1Error )}, Ringing Artifacts={Status=Failed, MPEG2 Video=( 6Errors )}, "
//				+ "Display Aspect Ratio={Status=Failed, MPEG2 Video=3:2( 1Error )}, Subtitle Language={Status=Passed, MPEG2 Video=}, "
//				+ "Subtitles in Teletext PAL={Status=, MPEG2 Video=Info not found}, PSE Video Flash={Status=Passed, MPEG2 Video=( 1Info )}, "
//				+ "Profile={Status=Passed, MPEG2 Video=Main}, SMPTE 2052={Status=Failed, MPEG2 Video=Not Present( 1Error )}, "
//				+ "WSS PAL={Status=, MPEG2 Video=Info not found}, Picture Scanning Type={Status=Passed, MPEG2 Video=Progressive}, "
//				+ "Cadence Pattern={Status=Failed, MPEG2 Video=( 1Error )}, GOP Header={Status=Failed, MPEG2 Video=( 1Error )}, "
//				+ "Blank Frames={Status=Passed, MPEG2 Video=}, Active Pixels={Status=Failed, "
//				+ "MPEG2 Video={Area: 720x480, Coverage: 100.0 %}( 1Error )}, Duplicate Frames={Status=Passed, MPEG2 Video=}, "
//				+ "q_scale_type={Status=Passed, MPEG2 Video=}, Word Matcher={Status=Passed, MPEG2 Video=}, "
//				+ "Pixel Aspect Ratio={Status=Passed, MPEG2 Video=1:1}, Bitrate={Status=Failed, "
//				+ "MPEG2 Video=(Average Bitrate : 14.35 Mbps)(Instantaneous Bitrate : {minimum: 3.19 Mb...( 1Error )}, "
//				+ "Closed Captions={Status=Failed, MPEG2 Video=Not Present( 1Error )}, Pixelation={Status=Passed, MPEG2 Video=}, "
//				+ "Validity={Status=Passed, MPEG2 Video=}, Black Frames={Status=Passed, MPEG2 Video=}, Moire Pattern={Status=Passed, MPEG2 Video=}, "
//				+ "Line Ending Sequence={Status=Passed, MPEG2 Video=}, Program Rating={Status=Passed, MPEG2 Video=}, "
//				+ "SeqHdr and SeqExtn={Status=Failed, MPEG2 Video=( 21Errors )}, Blurriness={Status=Passed, MPEG2 Video=}, "
//				+ "progressive_sequence={Status=Failed, MPEG2 Video=1( 1Error )}, Mosquito Noise={Status=Passed, MPEG2 Video=}, "
//				+ "Frame-Maximum Light Level={Status=, MPEG2 Video=Info not found}, Film Grain Noise={Status=Passed, MPEG2 Video={Min: 1, Max: 1}}, "
//				+ "Analog Noise={Status=Passed, MPEG2 Video=}, High Frequency Noise={Status=Passed, MPEG2 Video=}, Telecine={Status=Passed, "
//				+ "MPEG2 Video=(Cadence Pattern : {Cadence: 2-2, Start: 00:00:00:00, End: 00:00:29:16})...}, intra_dc_precision={Status=Passed, "
//				+ "MPEG2 Video=}, CC608 Validity={Status=Passed, MPEG2 Video=}, Caption Alignment={Status=Passed, MPEG2 Video=}, "
//				+ "Duration={Status=Passed, MPEG2 Video={Duration: 00:00:29:680, Duration(SMPTE): 00:00:29:17, Duration(Frames):...}, "
//				+ "top_field_first={Status=Passed, MPEG2 Video=0}, Combing Artifact={Status=Failed, MPEG2 Video=( 1Error )}, "
//				+ "Motion Jerk={Status=Passed, MPEG2 Video=}, RGB Color Gamut={Status=Failed, MPEG2 Video=( 1Error )}, "
//				+ "TimeCode Type={Status=Passed, MPEG2 Video=}, alternate_scan={Status=Passed, MPEG2 Video=}, "
//				+ "Halfline Blanking={Status=Passed, MPEG2 Video=}, OP47 Data={Status=Failed, MPEG2 Video=Not Present( 1Error )}, "
//				+ "Resolution={Status=Failed, MPEG2 Video=720x480( 1Error )}, Upconversion={Status=Passed, MPEG2 Video=}, "
//				+ "Chroma Format={Status=Passed, MPEG2 Video=4:2:0}, repeat_first_field={Status=Passed, MPEG2 Video=}, "
//				+ "temporal_reference={Status=Failed, MPEG2 Video=( 21Errors )}, progressive_frame={Status=Failed, MPEG2 Video=( 1Error )}, "
//				+ "Field Order={Status=Failed, MPEG2 Video=Top Field First( 1Error )}, Frame Rate={Status=Passed, MPEG2 Video=25.0}, "
//				+ "Picture Coding Type={Status=Failed, MPEG2 Video=I and P( 21Errors )}, Start TimeCode={Status=Passed, MPEG2 Video=}, "
//				+ "Dropout={Status=Passed, MPEG2 Video=}, vbv_delay={Status=Failed, MPEG2 Video=( 1Error )}, Action Safe Area={Status=Failed, "
//				+ "MPEG2 Video=( 4Errors )}, picture_structure={Status=Passed, MPEG2 Video=Frame}, Light Level={Status=, MPEG2 Video=Info not found}, "
//				+ "Color Banding={Status=Passed, MPEG2 Video=}, Credits={Status=Passed, MPEG2 Video=Not Present}, "
//				+ "Caption Data={Status=Failed, MPEG2 Video=(Divicom 608 : Not Present)(SCTE-20 608 : Not Present)( 2Errors )}, "
//				+ "Active Format={Status=Failed, MPEG2 Video=Info not found( 1Error )}, CC708 Language={Status=Passed, MPEG2 Video=}, "
//				+ "Blockiness={Status=Passed, MPEG2 Video=}, bit_rate_extension={Status=Passed, MPEG2 Video=0}, "
//				+ "Color Bar={Status=Failed, MPEG2 Video=Not Present( 1Error )}, Bits per Pixel={Status=Passed, MPEG2 Video=}}}") || 
//				data.toString().equals("{Container={Compare Container and Elementary Metadata={Status=Passed, Elementary File=}, DolbyE Track Count={Status=Passed, Elementary File=}, "
//						+ "Track Sub-segment Count Mismatch={Status=Passed, Elementary File=}, DID SDID={Status=Passed, Elementary File=}, Audio Track Count={Status=Passed, Elementary File=}, "
//						+ "Conformance={Status=Passed, Elementary File=}, Location of Closed Captions={Status=Passed, Elementary File=}, Track Duration Mismatch={Status=Passed, Elementary File=}, "
//						+ "Synchronization={Status=Passed, Elementary File=}, Bitrate={Status=Passed, Elementary File=}, Video Track Count={Status=Passed, Elementary File=}, "
//						+ "Closed Captions={Status=Passed, Elementary File=}, Subtitle={Status=Passed, Elementary File=}, File Size={Status=Passed, Elementary File=}, "
//						+ "Mismatch in Audio and Video Duration={Status=Passed, Elementary File=}, Loudness Mismatch in Audio Tracks={Status=Passed, Elementary File=}, "
//						+ "Audio Metadata Mismatch={Status=Passed, Elementary File=}, Loudness Range={Status=Passed, Elementary File=}, MD5 Value={Status=Passed, Elementary File=}, "
//						+ "Video Metadata Mismatch={Status=Passed, Elementary File=}, 4C Teletrax Watermarks={Status=Passed, Elementary File=}}, Video={Encoded bitrate={Status=Failed, "
//						+ "MPEG2 Video=104.86 Mbps( 1Error )}, MB Count per Slice={Status=Failed, MPEG2 Video=( 1Error )}, Chroma Change={Status=Passed, MPEG2 Video=}, "
//						+ "Brightness={Status=Passed, MPEG2 Video={Min: 12, Max: 35}}, Ghosting Artifact={Status=Passed, MPEG2 Video=}, CC608 Language={Status=Passed, MPEG2 Video=}, "
//						+ "frame_pred_frame_dct={Status=Failed, MPEG2 Video=( 1Error )}, Freeze Frames={Status=Failed, MPEG2 Video=( 4Errors )}, Timecode Discontinuity={Status=, MPEG2 Video=Info not found}, "
//						+ "Color Information={Status=Passed, MPEG2 Video=(Color Matrix : 709)(Color Primaries : 709) (Transfer Characteristics : ...}, VITC PAL/NTSC={Status=Passed, MPEG2 Video=}, "
//						+ "Shot Transition={Status=Passed, MPEG2 Video=}, Frame-Average Light Level={Status=, MPEG2 Video=Info not found}, CC708 Validity={Status=Passed, MPEG2 Video=}, "
//						+ "Defective Pixel={Status=Passed, MPEG2 Video=}, GOP Status={Status=Failed, MPEG2 Video=Open( 1Error )}, Black Bars={Status=Failed, MPEG2 Video=Black Bar Width : {Dominant Left Bar Width: Not Present, Dominant Right ...( 4Errors )}, Video Format={Status=, MPEG2 Video=Info not found}, Conformance={Status=Passed, MPEG2 Video=}, Contrast={Status=Passed, MPEG2 Video={Min: 80, Max: 84}}, White Point={Status=Failed, MPEG2 Video=[F1, D65, D55]( 6Errors )}, Subtitle={Status=Failed, MPEG2 Video=( 3Errors )}, intra_vlc_format={Status=Passed, MPEG2 Video=}, Field Dominance Error={Status=Passed, MPEG2 Video=}, SMPTE328M Timecode={Status=, MPEG2 Video=Info not found}, Video Signal Level={Status=Failed, MPEG2 Video=( 1Error )}, Image Tilting={Status=Passed, MPEG2 Video=}, Level={Status=Passed, MPEG2 Video=Main}, Pattern Noise={Status=Passed, MPEG2 Video=}, Frame Size={Status=Failed, MPEG2 Video=( 21Errors )}, Scan Order={Status=, MPEG2 Video=Info not found}, GOP Structure={Status=Failed, MPEG2 Video=GOP Structure : {GOP(s): (1, 12, 100.0 %), Average GOP Length: 12, Maxim...( 1Error )}, Ringing Artifacts={Status=Failed, MPEG2 Video=( 6Errors )}, Display Aspect Ratio={Status=Failed, MPEG2 Video=3:2( 1Error )}, Subtitle Language={Status=Passed, MPEG2 Video=}, Subtitles in Teletext PAL={Status=, MPEG2 Video=Info not found}, PSE Video Flash={Status=Passed, MPEG2 Video=( 1Info )}, Profile={Status=Passed, MPEG2 Video=Main}, SMPTE 2052={Status=Failed, MPEG2 Video=Not Present( 1Error )}, WSS PAL={Status=, MPEG2 Video=Info not found}, Picture Scanning Type={Status=Passed, MPEG2 Video=Progressive}, Cadence Pattern={Status=Failed, MPEG2 Video=( 1Error )}, GOP Header={Status=Failed, MPEG2 Video=( 1Error )}, Blank Frames={Status=Passed, MPEG2 Video=}, Active Pixels={Status=Failed, MPEG2 Video={Area: 720x480, Coverage: 100.0 %}( 1Error )}, Duplicate Frames={Status=Passed, MPEG2 Video=}, q_scale_type={Status=Passed, MPEG2 Video=}, Word Matcher={Status=Passed, MPEG2 Video=}, Pixel Aspect Ratio={Status=Passed, MPEG2 Video=1:1}, Bitrate={Status=Failed, MPEG2 Video=(Average Bitrate : 14.35 Mbps)(Instantaneous Bitrate : {minimum: 3.19 Mb...( 1Error )}, Closed Captions={Status=Failed, MPEG2 Video=Not Present( 1Error )}, Pixelation={Status=Passed, MPEG2 Video=}, Validity={Status=Passed, MPEG2 Video=}, Black Frames={Status=Passed, MPEG2 Video=}, Moire Pattern={Status=Passed, MPEG2 Video=}, Line Ending Sequence={Status=Passed, MPEG2 Video=}, Program Rating={Status=Passed, MPEG2 Video=}, SeqHdr and SeqExtn={Status=Failed, MPEG2 Video=( 21Errors )}, Blurriness={Status=Passed, MPEG2 Video=}, progressive_sequence={Status=Failed, MPEG2 Video=1( 1Error )}, Mosquito Noise={Status=Passed, MPEG2 Video=}, Frame-Maximum Light Level={Status=, MPEG2 Video=Info not found}, Film Grain Noise={Status=Passed, MPEG2 Video={Min: 1, Max: 1}}, Analog Noise={Status=Passed, MPEG2 Video=}, High Frequency Noise={Status=Passed, MPEG2 Video=}, Telecine={Status=Passed, MPEG2 Video=(Cadence Pattern : {Cadence: 2-2, Start: 00:00:00:00, End: 00:00:29:16})...}, intra_dc_precision={Status=Passed, MPEG2 Video=}, CC608 Validity={Status=Passed, MPEG2 Video=}, Caption Alignment={Status=Passed, MPEG2 Video=}, Duration={Status=Passed, MPEG2 Video={Duration: 00:00:29:680, Duration(SMPTE): 00:00:29:17, Duration(Frames):...}, top_field_first={Status=Passed, MPEG2 Video=0}, Combing Artifact={Status=Failed, MPEG2 Video=( 1Error )}, Motion Jerk={Status=Passed, MPEG2 Video=}, RGB Color Gamut={Status=Failed, MPEG2 Video=( 1Error )}, TimeCode Type={Status=Passed, MPEG2 Video=}, alternate_scan={Status=Passed, MPEG2 Video=}, Halfline Blanking={Status=Passed, MPEG2 Video=}, OP47 Data={Status=Failed, MPEG2 Video=Not Present( 1Error )}, Resolution={Status=Failed, MPEG2 Video=720x480( 1Error )}, Upconversion={Status=Passed, MPEG2 Video=}, Chroma Format={Status=Passed, MPEG2 Video=4:2:0}, repeat_first_field={Status=Passed, MPEG2 Video=}, temporal_reference={Status=Failed, MPEG2 Video=( 21Errors )}, progressive_frame={Status=Failed, MPEG2 Video=( 1Error )}, Field Order={Status=Failed, MPEG2 Video=Top Field First( 1Error )}, Frame Rate={Status=Passed, MPEG2 Video=25.0}, Picture Coding Type={Status=Failed, MPEG2 Video=I and P( 21Errors )}, Start TimeCode={Status=Passed, MPEG2 Video=}, Dropout={Status=Passed, MPEG2 Video=}, vbv_delay={Status=Failed, MPEG2 Video=( 1Error )}, Action Safe Area={Status=Failed, MPEG2 Video=( 4Errors )}, picture_structure={Status=Passed, MPEG2 Video=Frame}, Light Level={Status=, MPEG2 Video=Info not found}, Color Banding={Status=Failed, MPEG2 Video=( 10Errors )}, Credits={Status=Passed, MPEG2 Video=Not Present}, Caption Data={Status=Failed, MPEG2 Video=(Divicom 608 : Not Present)(SCTE-20 608 : Not Present)( 2Errors )}, Active Format={Status=Failed, MPEG2 Video=Info not found( 1Error )}, CC708 Language={Status=Passed, MPEG2 Video=}, Blockiness={Status=Passed, MPEG2 Video=}, bit_rate_extension={Status=Passed, MPEG2 Video=0}, Color Bar={Status=Failed, MPEG2 Video=Not Present( 1Error )}, Bits per Pixel={Status=Passed, MPEG2 Video=}}}")){

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_B_0005.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			} catch (Exception e) {
				e.printStackTrace();
				}

	}
}