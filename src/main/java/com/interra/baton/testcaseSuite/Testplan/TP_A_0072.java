
package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
public class TP_A_0072 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the checks present in MPEG-2 Transport container section..");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0072");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0072(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
//		Copy any built in testplan 
		  Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		  TreeMap<String,TreeMap<String, String>> FormatTable = new TreeMap<String, TreeMap<String, String>>();
		  FormatTable=Testplan.accessTestplan().getLCDetailsForSpecificSection("Global Test Plan","MPEG-2 Transport");	
		 // String Map="{Ancillary Data={Check=--, Log=false}, Audio PID to Language Map={Check=false, Log=false}, DVB AU Data={Check=false, Log=false}, DVB Subtitle={Check=false, Log=false}, ETV-BIF={Check=false, Log=false}, ETV-EBIF PIDs={Check=false, Log=false}, Neilsen ID3 Tags={Check=false, Log=false}, Null Packets={Check=true, Log=true}, PCR Duration={Check=--, Log=false}, PCR Inaccuracy={Check=false, Log=--}, PCR Interval={Check=false, Log=--}, PCR PIDs Expected={Check=false, Log=true}, PCR in Video={Check=false, Log=false}, PCR-PTS Analysis={Check=false, Log=--}, PID to Table ID Map={Check=false, Log=--}, PMT PIDs Expected={Check=false, Log=false}, PSI Interval={Check=false, Log=--}, PTS Incremental={Check=false, Log=--}, Packet Size={Check=true, Log=true}, Program Count={Check=false, Log=false}, SCTE-35 Info={Check=false, Log=false}, SIT PIDs={Check=false, Log=false}, Teletext={Check=false, Log=false}, Teletext Language={Check=false, Log=false}, Timing Info={Check=false, Log=false}, Transport Lag={Check=false, Log=false}, Unknown PIDs={Check=false, Log=false}}";
		  //updated for 7.4
		  String Map ="{Ancillary Data={Check=--, Log=false}, Audio PID to Language Map={Check=false, Log=false}, DVB AU Data={Check=false, Log=false}, DVB Subtitle={Check=false, Log=false}, ETV-BIF={Check=false, Log=false}, ETV-EBIF PIDs={Check=false, Log=false}, Nielsen ID3 Tags={Check=false, Log=false}, Null Packets={Check=true, Log=true}, PCR Duration={Check=--, Log=false}, PCR Inaccuracy={Check=false, Log=--}, PCR Interval={Check=false, Log=--}, PCR PIDs Expected={Check=false, Log=true}, PCR in Video={Check=false, Log=false}, PCR-PTS Analysis={Check=false, Log=--}, PID to Stream Type Map={Check=false, Log=false}, PID to Table ID Map={Check=false, Log=--}, PMT PIDs Expected={Check=false, Log=false}, PSI Interval={Check=false, Log=--}, PTS Incremental={Check=false, Log=--}, Packet Size={Check=true, Log=true}, Program Count={Check=false, Log=false}, SCTE-35={Check=false, Log=false}, SIT PIDs={Check=false, Log=false}, Teletext={Check=false, Log=false}, Teletext Language={Check=false, Log=false}, Timing Info={Check=false, Log=false}, Transport Lag={Check=false, Log=false}, Unknown PIDs={Check=false, Log=false}}";
		  
		  TreeMap<String,TreeMap<String, String>> Dict1= this.Converter(Map);
		  TLM.accessTLM().addReport("CURRENT MAP > " + FormatTable,1);
		  if(mapsAreEqual(Dict1,FormatTable)){
			  TLM.accessTLM().addReport(" [ TESTCASES | TP_A_0072 ] : Verify the checks present in MPEG-2 Program container section ",1,"EQ",1, 1);	
				return;
			 }
		  TLM.accessTLM().addReport(" [ TESTCASES | TP_A_0072 ] : Verify the checks present in MPEG-2 Program container section ",1,"EQ",0, 1);
	}
	public TreeMap<String,TreeMap<String, String>> Converter(String Map){
		TreeMap<String, TreeMap<String, String>> FormatTable1 = new TreeMap<String, TreeMap<String, String>>();
		String newmap = Map;
		newmap = newmap.replace("},", "},={");
		System.out.println(newmap);
		for(String str : newmap.split(",=")){
			TreeMap<String, String> innerdata = new TreeMap<String, String>(); 
			System.out.println(str);
			str = str.replace("{ ", "");
			str = str.replace("{", "");
			str = str.replace("=", "");
			str = str.replace("}", "");
			System.out.println(str);
			Pattern pattern1 = Pattern.compile("(.*)Check(.*), Log(.*)");
		    Matcher matcher = pattern1.matcher(str);
		    if(matcher.matches()){
		    	System.out.println(matcher.group(1).toString());
		    	System.out.println(matcher.group(2).toString());
		    	System.out.println(matcher.group(3).toString());
		    	innerdata.put("Check", matcher.group(2).toString());
		    	innerdata.put("Log", matcher.group(3).toString());
		    	FormatTable1.put(matcher.group(1).toString(), innerdata);
		    }
		    System.out.println(FormatTable1.toString());
		}
		
		return FormatTable1;
	}
	public boolean mapsAreEqual(TreeMap<String,TreeMap<String, String>> mapA, TreeMap<String,TreeMap<String, String>> mapB) {

	    try{
	        for (String k : mapB.keySet())
	        {
	        	System.out.println("The value of thwe e ke "+k);
	            if (!mapA.get(k).equals(mapB.get(k))) {
	                return false;
	            }
	        } 
	        for (String y : mapA.keySet())
	        {
	        	System.out.println("The value of thwe e y  "+y);
	            if (!mapB.containsKey(y)) {
	                return false;
	            }
	        } 
	    } catch (NullPointerException np) {
	        return false;
	    }
	    return true;
	}
		
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0072 ..... ",1); 
     }
}