package com.interra.baton.library.apiSpecificLib;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSchemaLib.SmartFolder_RestAPI_Schemas;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class SmartFolder_RestAPIs {
	
	public static String baseURL = com.interra.baton.DBManager_AutomationSuite.configuration.Configuration
			.accessConfiguration().getBaseURL();
	public static HashMap<String, String> dyn_values = new HashMap<>();
	private static volatile SmartFolder_RestAPIs objSmartFolder_RestAPI = null;
	HashMap<String, String> alert_Names = new HashMap<String, String>();
	

	public static SmartFolder_RestAPIs accessSmartFolder_RestAPIs() {
		if (null == objSmartFolder_RestAPI) {
			synchronized (SmartFolder_RestAPIs.class) {
				if (null == objSmartFolder_RestAPI) {
					objSmartFolder_RestAPI = new SmartFolder_RestAPIs();
				}
			}
		}
		return objSmartFolder_RestAPI;
	}

	public Response addPrePostFilters_RESTAPI(TreeMap<String, TreeMap<String, String[]>> outermap, String smartFolderId, String filterType, String token) {
		String labeName = null;
		JSONObject smartFolderFiltersSchema = null;
		String url = "";
		if (outermap.containsKey("VirtualSmartFolder")) {
			url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/virtualsmartfolders/"+smartFolderId+"/actions";
		}
		else {
			url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders/"+smartFolderId+"/actions";
		}
		
		// Check for Post Qc or pre QC
		if (filterType.equalsIgnoreCase("Pre QC")) {
			smartFolderFiltersSchema = SmartFolder_RestAPI_Schemas.accessSmartFolder_RestAPI_Schemas().preQCFilterSchema();
		} else {
			smartFolderFiltersSchema = SmartFolder_RestAPI_Schemas.accessSmartFolder_RestAPI_Schemas().postQCFilterSchema();
		}

		if (outermap.containsKey("Basic Information")) {
			String filtername[] = outermap.get("Basic Information").get("Filter Name");
			smartFolderFiltersSchema.getJSONObject("filter").put("name", filtername[0]);
		}

		if (outermap.containsKey("Criteria selection:")) {
			if (outermap.get("Criteria selection:").containsKey("Content")) {
				String content[] = outermap.get("Criteria selection:").get("Content");

				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("left",
						content[0]);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("operator",
						content[1]);
				JSONArray contentTypes = new JSONArray();
				JSONObject internalobjRightCriteria_STC = new JSONObject();
				if (content.length > 3) {
					if(content[0].equals("Start_Time_Code")) {
						
						internalobjRightCriteria_STC.put("value", content[2]);
						internalobjRightCriteria_STC.put("value1", content[3]);
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
						.put("right", internalobjRightCriteria_STC);
					}
					else {
						
					for (int i = 2; i < content.length; i++) {
						contentTypes.put(content[i]);
					}
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
							.put("right", contentTypes);
					}
				} else {
					if(content[0].equals("Start_Time_Code")) {
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
						.put("right", content[2]);
					}
					else {
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
							.put("right", contentTypes.put(content[2]));
					}
				}
			}

			if (outermap.get("Criteria selection:").containsKey("qc") || outermap.get("Criteria selection:").containsKey("QC Options")) {
				String QC[] = outermap.get("Criteria selection:").get("qc");
				if(QC==null) {
					QC = outermap.get("Criteria selection:").get("QC Options");
				}

				if (QC[0].equals("Number of Warnings") || QC[0].equals("Number of Errors")) {
				}

				if (QC[0].equals("error_types") || QC[0].equals("verification_result")) {
					
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("left",
							QC[0]);
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("operator",
							QC[1]);
					JSONArray qc_Options = new JSONArray();
					if (QC.length > 3) {
						
						for (int i = 2; i < QC.length; i++) {
							qc_Options.put(QC[i]);
						}
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
								.put("right", qc_Options);
					} else {
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
								.put("right", qc_Options.put(QC[2]));
					}
				}
			}

			if (outermap.get("Criteria selection:").containsKey("File Properties")) {
				String FileProperties[] = outermap.get("Criteria selection:").get("File Properties");
				if (FileProperties[0].equals("external_essence") || FileProperties[0].equals("file_name") || FileProperties[0].equals("file_path")) {
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
							.put("left", FileProperties[0]);
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
							.put("operator", FileProperties[1]);
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
					.put("right", FileProperties[2]);
				}
				if (FileProperties[0].equals("FileSize")) {
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
							.put("left", "file_size");
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
							.put("operator", FileProperties[1]);
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
					.put("right", FileProperties[2]);
					JSONObject internalobjRightCriteria = new JSONObject();
					
					if (FileProperties.length > 3) {
						if(FileProperties[1].equals("between")) {
							
							internalobjRightCriteria.put("value", FileProperties[2]);
							internalobjRightCriteria.put("value1", FileProperties[3]);
							internalobjRightCriteria.put("unit", FileProperties[4]);
							smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
									.put("right", internalobjRightCriteria);
						}
						
						}
						
					 else {
						internalobjRightCriteria.put("value", FileProperties[2]);
						internalobjRightCriteria.put("unit", FileProperties[3]);
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
								.put("right", internalobjRightCriteria);
				}
			}
			}

			if (outermap.get("Criteria selection:").containsKey("Audio")) {
				
				String Audio[] = outermap.get("Criteria selection:").get("Audio");
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("left",
						Audio[0]);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("operator",
						Audio[1]);
				
				JSONArray contentTypes = new JSONArray();
				if (Audio.length > 3) {
					if(Audio[1].equals("between")) {
						for (int i = 2; i < Audio.length; i++) {
							contentTypes.put(Integer.parseInt(Audio[i]));
						}
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
								.put("right", contentTypes);
					}
					else {
						for (int i = 2; i < Audio.length; i++) {
							contentTypes.put(Audio[i]);
						}
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
								.put("right", contentTypes);
					}
					
				} else {
					if (Audio[0].equals("audio_tracks_count") || Audio[0].equals("channels")) {
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
						.put("right", Integer.parseInt(Audio[2]));
					} 
					else {
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
						.put("right", contentTypes.put(Audio[2]));
					}
				}
			}

			if (outermap.get("Criteria selection:").containsKey("Video")) {
				String Video[] = outermap.get("Criteria selection:").get("Video");
				
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("left",
						Video[0]);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("operator",
						Video[1]);
				JSONArray contentTypes = new JSONArray();
				if (Video.length > 3) {
					if(Video[1].equals("between")) {
						for (int i = 2; i < Video.length; i++) {
							contentTypes.put(Integer.parseInt(Video[i]));
						}
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
								.put("right", contentTypes);
					}
					else {
						for (int i = 2; i < Video.length; i++) {
							contentTypes.put(Video[i]);
						}
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
								.put("right", contentTypes);
					}
					
				} else {
					if (Video[0].equals("video_tracks_count")) {
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
						.put("right", Integer.parseInt(Video[2]));
					}
					else if (Video[0].equals("scanning_type")) {
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
						.put("right", Video[2]);
					} 
					else {
						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
						.put("right", contentTypes.put(Video[2]));
					}
					
				}
				
			}
//
			if (outermap.get("Criteria selection:").containsKey("Link Filters")) {
				String LinkFilters[] = outermap.get("Criteria selection:").get("Link Filters");
			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("left",
					LinkFilters[0]);
			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("operator",
					LinkFilters[1]);
			JSONArray contentTypes = new JSONArray();
			
//			Get ID Of Filters on the basis of Name
			
					for (int i = 2; i < LinkFilters.length; i++) {
						String pre_post_filter_ID = "";
						
						// Get the raw JSON string from API
						String smartFolder_details = RestApiCaller.accessRestApiCaller().getSmartFolderDetails(smartFolderId);

						// Parse directly using org.json (no JSONParser needed)
						JSONObject obj_details_SF = new JSONObject(smartFolder_details);

						// Navigate into filters
						JSONObject filtersObj = obj_details_SF.getJSONObject("filters");

						// First loop: find filter id by name
						for (String key : filtersObj.keySet()) {
						    JSONArray filters = filtersObj.getJSONArray(key);

						    for (int j = 0; j < filters.length(); j++) {
						        JSONObject filter = filters.getJSONObject(j);
						        if (LinkFilters[i].equals(filter.getString("name"))) {
						            pre_post_filter_ID = filter.getString("id");
						        }
						    }
						}
						contentTypes.put(pre_post_filter_ID);
					}
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
							.put("right", contentTypes);
		}

			// Correct
			if (outermap.get("Perform this action").containsKey("correct")) {
				String correct[] = outermap.get("Perform this action").get("correct");
				JSONObject actionObject = new JSONObject();
				actionObject.put("type", "correct");
				
				
				JSONObject params = new JSONObject();
				params.put("outputformat", correct[0]);
				params.put("destination", correct[1]);
				if (correct.length > 2) {
					params.put("convention", correct[2]);
				}
				else {
					params.put("convention", "%FileName%.%FileExt%");
				}
				actionObject.put("params", params);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
				
			}
//			// Delete
			if (outermap.get("Perform this action").containsKey("delete")) {
				JSONObject actionObject = new JSONObject();
				actionObject.put("type", "delete");
				JSONObject params = new JSONObject();
				actionObject.put("params", params);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
			}
//			// Do Nothing
			if (outermap.get("Perform this action").containsKey("nothing")) {
				JSONObject actionObject = new JSONObject();
				actionObject.put("type", "nothing");
				JSONObject params = new JSONObject();
				actionObject.put("params", params);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
			}
//			// Profile
			if (outermap.get("Perform this action").containsKey("profile")) {
				JSONObject actionObject = new JSONObject();
				actionObject.put("type", "profile");
				JSONObject params = new JSONObject();
				String profile[] = outermap.get("Perform this action").get("profile");
				String priority = "";
				if (profile.length > 1) {
					priority = profile[0];
					switch (priority) {
		            case "Urgent": profile[0] = "urgent"; break;
		            case "Low": profile[0] = "low"; break;
		            case "Normal": profile[0] = "normal"; break;
		            case "High": profile[0] = "high"; break;
		            case "Immediate": profile[0] = "immediate"; break;
					}
					priority = profile[0];

				}
				else {
					priority = "normal";
				}
				params.put("priority", priority);
				actionObject.put("params", params);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
				
				
				}


			if (outermap.get("Perform this action").containsKey("markforreview")) {
				JSONObject actionObject = new JSONObject();
				actionObject.put("type", "markforreview");
				JSONObject params = new JSONObject();
				actionObject.put("params", params);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
			}
			if (outermap.get("Perform this action").containsKey("process")) {

				String process[] = outermap.get("Perform this action").get("process");
				JSONObject actionObject = new JSONObject();
				actionObject.put("type", "process");

				// build params with smartFolderIds
				JSONObject paramsObject = new JSONObject();
				JSONArray smartFolderIds = new JSONArray();
				for (String virtualSFName : process) {
					ArrayList<String> list_virtual =new ArrayList<String>();
					list_virtual.add(virtualSFName);
				    smartFolderIds.put(RestApiCaller.accessRestApiCaller().getListOfVirtualSmartFolderIDs(list_virtual).get(0));
				}
				paramsObject.put("smartFolderIds", smartFolderIds);

				// attach params to action
				actionObject.put("params", paramsObject);

				// finally add this action object into the existing "actions" array
				smartFolderFiltersSchema
				    .getJSONObject("filter")
				    .getJSONArray("actions")
				    .put(actionObject);
				

				
			}

			// Execute Script
			if (outermap.get("Perform this action").containsKey("executescript")) {
				String executeScript[] = outermap.get("Perform this action").get("executescript");
				JSONObject actionObject = new JSONObject();
				actionObject.put("type", "executescript");
				
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
				
				
				
				if (executeScript[0].equals("Synchronous")) {
					JSONObject params = new JSONObject();
					
					params.put("scripttype", executeScript[0]);
					params.put("timeout", executeScript[1]);
					params.put("executable", executeScript[2]);
					params.put("variables", executeScript[3]);
					actionObject.put("params", params);
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").getJSONObject(0).put("params",
							params);
//					if (executeScript.length > 3) {
//						this.editValue(SuiteBatonPopUp, "scriptarguments", executeScript[3]);
//					}
				} else {
					JSONObject params = new JSONObject();
					
					params.put("scripttype", executeScript[0]);
					params.put("executable", executeScript[1]);
					params.put("timeout", "");
					params.put("variables", executeScript[2]);
					actionObject.put("params", params);
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").getJSONObject(0).put("params",
							params);
//					if (executeScript.length > 2) {
//						this.editValue(SuiteBatonPopUp, "scriptarguments", executeScript[2]);
//					}
				}
			}
			// QC
			if (outermap.get("Perform this action").containsKey("qc")) {
				String qc[] = outermap.get("Perform this action").get("qc");
				JSONObject actionObject = new JSONObject();
				JSONObject paramsObject = new JSONObject();
				actionObject.put("params", paramsObject);
				actionObject.put("type", "qc");
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);

				JSONObject params = new JSONObject();
				String testplanVersion[] = qc[0].split(":");
				if(testplanVersion.length>1) {
					params.put("testplan", qc[0].split(":")[0]);
					qc[3] = qc[0].split(":")[1];
				}
				else {
					params.put("testplan", qc[0]);
					
				}
				
				params.put("priority", qc[1]);
				params.put("coresPerTask", qc[2]);
				params.put("version", qc[3]);
				

				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").getJSONObject(0).put("params",
						params);
			}
			
			if (outermap.get("Perform this action").containsKey("rename")) {
				String rename[] = outermap.get("Perform this action").get("rename");
				JSONObject actionObject = new JSONObject();
				JSONObject paramsObject = new JSONObject();
				actionObject.put("params", paramsObject);
				actionObject.put("type", "rename");
				
				JSONObject params = new JSONObject();
				params.put("convention", rename[0]);
				
				actionObject.put("params", params);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
			}
			
			// Copy operation
			if (outermap.get("Perform this action").containsKey("copy")) {
				String copy[] = outermap.get("Perform this action").get("copy");
				
				JSONObject actionObject = new JSONObject();
				JSONObject paramsObject = new JSONObject();
				actionObject.put("params", paramsObject);
				actionObject.put("type", "copy");
				
				
				JSONObject params = new JSONObject();
				params.put("destination", copy[0]);
				if (copy.length > 1) {
					params.put("convention", copy[1]);
				}
				actionObject.put("params", params);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
			}
			
			if (outermap.get("Perform this action").containsKey("move")) {
				String move[] = outermap.get("Perform this action").get("move");
				
				JSONObject actionObject = new JSONObject();
				JSONObject paramsObject = new JSONObject();
				actionObject.put("params", paramsObject);
				actionObject.put("type", "move");
				
				
				JSONObject params = new JSONObject();
				params.put("destination", move[0]);
				if (move.length > 1) {
					params.put("convention", move[1]);
				}
				actionObject.put("params", params);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
				
			}
			if (outermap.get("Perform this action").containsKey("copy report")) {
		        JSONObject actionObject = new JSONObject();
		        actionObject.put("type", "copy report");
		        
			    JSONObject params = new JSONObject();
			    String[] reportDetails = outermap.get("Perform this action").get("copy report");
			    if ("With file".equals(reportDetails[1])) {
			        params.put("destination", "");
			        params.put("withFile", true);
			    } else {
			        params.put("destination", reportDetails[1]);
			        params.put("withFile", false);
			    }
			    
			    params.put("outputformat", reportDetails[0].toLowerCase());
			    params.put("reportTemplate", reportDetails[2]);
			    
			    actionObject.put("params", params);
			    
			    // Add the new actionObject to the actions array
			    smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
		    }
			
			if (outermap.get("Perform this action").containsKey("copy report")) {
				
				JSONObject actionObject = new JSONObject();
				JSONObject paramsObject = new JSONObject();
				actionObject.put("params", paramsObject);
				actionObject.put("type", "copy report");
				JSONObject params = new JSONObject();
				
				if(outermap.get("Perform this action").containsKey("pdf")) {
					String copyReport_pdf[] = outermap.get("Perform this action").get("pdf");
					if(copyReport_pdf[0].equals("withFile")) {
						params.put("destination", "");
						params.put("outputformat", "pdf");
						params.put("reportTemplate", copyReport_pdf[1]);
						params.put("withFile", true);
					}
					else {
						params.put("destination", copyReport_pdf[0]);
						params.put("outputformat", "pdf");
						params.put("reportTemplate", copyReport_pdf[1]);
						params.put("withFile", false);
					}
					actionObject.put("params", params);
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
				}
				if(outermap.get("Perform this action").containsKey("xls")) {
					String copyReport_xls[] = outermap.get("Perform this action").get("xls");
					params = new JSONObject();
					if(copyReport_xls[0].equals("withFile")) {
						params.put("destination", "");
						params.put("outputformat", "xls");
						params.put("reportTemplate", copyReport_xls[1]);
						params.put("withFile", true);
					}
					else {
						params.put("destination", copyReport_xls[0]);
						params.put("outputformat", "xls");
						params.put("reportTemplate", copyReport_xls[1]);
						params.put("withFile", false);
					}
					actionObject.put("params", params);
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
									
					}
				if(outermap.get("Perform this action").containsKey("bvr")) {
					String copyReport_bvr[] = outermap.get("Perform this action").get("bvr");
					params = new JSONObject();
					if(copyReport_bvr[0].equals("withFile")) {
						params.put("destination", "");
						params.put("outputformat", "bvr");
						params.put("reportTemplate", copyReport_bvr[1]);
						params.put("withFile", true);
					}
					else {
						params.put("destination", copyReport_bvr[0]);
						params.put("outputformat", "bvr");
						params.put("reportTemplate", copyReport_bvr[1]);
						params.put("withFile", false);
					}
					actionObject.put("params", params);
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
					
					}
				if(outermap.get("Perform this action").containsKey("xml")) {
					String copyReport_xml[] = outermap.get("Perform this action").get("xml");
					params = new JSONObject();
					if(copyReport_xml[0].equals("withFile")) {
						params.put("destination", "");
						params.put("outputformat", "xml");
						params.put("reportTemplate", copyReport_xml[1]);
						params.put("withFile", true);
					}
					else {
						params.put("destination", copyReport_xml[0]);
						params.put("outputformat", "xml");
						params.put("reportTemplate", copyReport_xml[1]);
						params.put("withFile", false);
					}
					actionObject.put("params", params);
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
				
				}
				if(outermap.get("Perform this action").containsKey("json")) {
					String copyReport_json[] = outermap.get("Perform this action").get("json");
					params = new JSONObject();
					if(copyReport_json[0].equals("withFile")) {
						params.put("destination", "");
						params.put("outputformat", "json");
						params.put("reportTemplate", copyReport_json[1]);
						params.put("withFile", true);
					}
					else {
						params.put("destination", copyReport_json[0]);
						params.put("outputformat", "json");
						params.put("reportTemplate", copyReport_json[1]);
						params.put("withFile", false);
					}
					actionObject.put("params", params);
					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
					
				}
			}
			
		}
		
		for (Map.Entry<String, TreeMap<String, String[]>> outerEntry : outermap.entrySet()) {
			TreeMap<String, String[]> innerMap = outerEntry.getValue();
		    if (innerMap.containsKey("Alert Name")) {
		    	JSONObject notificationObject = new JSONObject();
				 notificationObject.put("type", innerMap.get("Alert Name")[0]);		        
				    JSONObject params = new JSONObject();
				    notificationObject.put("params", params);
				    
		    	
		    	if (innerMap.containsKey("E-mail Template:")) {
		    		params.put("emailTemplate", innerMap.get("E-mail Template:")[0]);
				}

				if (innerMap.containsKey("Send an E-mail Alert:")) {
					
					params.put("email", innerMap.get("Send an E-mail Alert:")[0]);
					
					
					String[] ids = innerMap.get("Send an E-mail Alert:");
					if (ids.length > 1) {
						params.put("email", ids[0]);
					    params.put("cc", ids[1]);

					} else {

						params.put("email", ids[0]);
					}

				}
				if (innerMap.containsKey("Send an HTTP Alert:")) {
					params.put("httpAddress", innerMap.get("Send an HTTP Alert:")[0]);
				}
				if (innerMap.containsKey("Send a UDP Alert:")) {
					params.put("udpAddress", innerMap.get("Send a UDP Alert:")[0]);
					params.put("udpPort", innerMap.get("Send a UDP Alert:")[1]);
				}
				if (innerMap.containsKey("Send a TCP Alert:")) {

					params.put("tcpAddress", innerMap.get("Send a TCP Alert:")[0]);
					params.put("tcpPort", innerMap.get("Send a TCP Alert:")[1]);
				}
				// Add the new actionObject to the actions array
			    smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("notifications").put(notificationObject);
		    }
		 
		}
		
		
		
		
		
		
//		sending schema to Post Call
		Response response_addFilters = null;
		response_addFilters = RestCall.accessRestCall().doPost(url, smartFolderFiltersSchema, token);
		System.out.println("Status Line: " + response_addFilters.getStatusLine());
		System.out.println("Body Line: " + response_addFilters.getBody().asString());
		System.out.println("Response is >>>" + response_addFilters.getStatusLine());
		if(response_addFilters.getStatusCode()==200) {
			TLM.accessTLM().addReport("[ SmartFolder REST ] Filter is added Successfully ....", 1);
		}
		return response_addFilters;
	}
	// Helper method to handle common logic
	private void addReportAction(String reportType, String[] reportDetails, JSONObject smartFolderFiltersSchema, JSONObject actionObject2) {
	    // Create new actionObject and paramsObject for each report type
	    JSONObject actionObject = new JSONObject();
	    actionObject.put("type", "copy report");
	    
	    JSONObject params = new JSONObject();
	    
	    if ("withFile".equals(reportDetails[0])) {
	        params.put("destination", "");
	        params.put("withFile", true);
	    } else {
	        params.put("destination", reportDetails[0]);
	        params.put("withFile", false);
	    }
	    
	    params.put("outputformat", reportType);
	    params.put("reportTemplate", reportDetails[1]);
	    
	    actionObject.put("params", params);
	    
	    // Add the new actionObject to the actions array
	    smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
	}

	public Response addPrePostDefaultAction_RestAPI(TreeMap<String, TreeMap<String, String[]>> outermap, String smartFolderId,
			String filterType, String token) {
		
		JSONObject addDefaultActionSchema = null;
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders/"+smartFolderId+"/actions";
		if (filterType.equalsIgnoreCase("Pre QC") || filterType.equalsIgnoreCase("pre")) {
			addDefaultActionSchema = SmartFolder_RestAPI_Schemas.accessSmartFolder_RestAPI_Schemas().preQC_default_FilterSchema();
		} else {
			addDefaultActionSchema = SmartFolder_RestAPI_Schemas.accessSmartFolder_RestAPI_Schemas().postQC_default_FilterSchema();
		}
		if (outermap.get("Perform these actions:")!=null && outermap.get("Perform these actions:").containsKey("correct")) {
			String correct[] = outermap.get("Perform these actions:").get("correct");
			JSONObject actionObject = new JSONObject();
			actionObject.put("type", "correct");
			
			
			JSONObject params = new JSONObject();
			params.put("outputformat", correct[0]);
			params.put("destination", correct[1]);
			if (correct.length > 2) {
				params.put("convention", correct[2]);
			}
			else {
				params.put("convention", "%FileName%.%FileExt%");
			}
			actionObject.put("params", params);
			addDefaultActionSchema.getJSONArray("actions").put(actionObject);
			
		}
//		// Delete
		if (outermap.get("Perform these actions:")!=null && outermap.get("Perform these actions:").containsKey("delete")) {
			JSONObject actionObject = new JSONObject();
			actionObject.put("type", "delete");
			JSONObject params = new JSONObject();
			actionObject.put("params", params);
			addDefaultActionSchema.getJSONArray("actions").put(actionObject);
		}
//		// Do Nothing
		if (outermap.get("Perform these actions:")!=null && outermap.get("Perform these actions:").containsKey("nothing")) {
			JSONObject actionObject = new JSONObject();
			actionObject.put("type", "nothing");
			JSONObject params = new JSONObject();
			actionObject.put("params", params);
			addDefaultActionSchema.getJSONArray("actions").put(actionObject);
		}

		if (outermap.get("Perform these actions:")!=null && outermap.get("Perform these actions:").containsKey("markforreview")) {
			JSONObject actionObject = new JSONObject();
			actionObject.put("type", "markforreview");
			JSONObject params = new JSONObject();
			actionObject.put("params", params);
			addDefaultActionSchema.getJSONArray("actions").put(actionObject);
		}
		if (outermap.get("Perform these actions:")!=null && outermap.get("Perform these actions:").containsKey("Process")) {

			String process[] = outermap.get("Perform these actions:").get("Process");
			JSONObject actionObject = new JSONObject();
			JSONObject paramsObject = new JSONObject();
			actionObject.put("params", paramsObject);
			actionObject.put("type", "process");
			
			JSONArray processTypes = new JSONArray();
				
			for (int i = 0; i < process.length; i++) {
				processTypes.put(process[i]);
			}
			addDefaultActionSchema.getJSONArray("criteria").getJSONObject(0).put("right",
					processTypes);

			addDefaultActionSchema.getJSONArray("actions").put(actionObject);

			
		}

		// Execute Script
		if (outermap.get("Perform these actions:")!=null && outermap.get("Perform these actions:").containsKey("executescript")) {
			String executeScript[] = outermap.get("Perform these actions:").get("executescript");
			JSONObject actionObject = new JSONObject();
			actionObject.put("type", "executescript");
			
			addDefaultActionSchema.getJSONArray("actions").put(actionObject);
			
			
			
			if (executeScript[0].equals("Synchronous")) {
				JSONObject params = new JSONObject();
				
				params.put("scripttype", executeScript[0]);
				params.put("timeout", executeScript[1]);
				params.put("executable", executeScript[2]);
				params.put("variables", executeScript[3]);
				actionObject.put("params", params);
				addDefaultActionSchema.getJSONArray("actions").getJSONObject(0).put("params",
						params);
//				if (executeScript.length > 3) {
//					this.editValue(SuiteBatonPopUp, "scriptarguments", executeScript[3]);
//				}
			} else {
				JSONObject params = new JSONObject();
				
				params.put("scripttype", executeScript[0]);
				params.put("executable", executeScript[1]);
				params.put("timeout", "");
				params.put("variables", executeScript[2]);
				actionObject.put("params", params);
				addDefaultActionSchema.getJSONArray("actions").getJSONObject(0).put("params",
						params);
//				if (executeScript.length > 2) {
//					this.editValue(SuiteBatonPopUp, "scriptarguments", executeScript[2]);
//				}
			}
		}
		// QC
		if (outermap.get("Perform these actions:")!=null && outermap.get("Perform these actions:").containsKey("qc")) {
			String qc[] = outermap.get("Perform these actions:").get("qc");
			JSONObject actionObject = new JSONObject();
			JSONObject paramsObject = new JSONObject();
			actionObject.put("params", paramsObject);
			actionObject.put("type", "qc");
			addDefaultActionSchema.getJSONArray("actions").put(actionObject);

			JSONObject params = new JSONObject();
			params.put("testplan", qc[0]);
			params.put("priority", qc[1]);
			
			if (qc.length > 2) {
				params.put("coresPerTask", qc[2]);
			}
			if (qc.length > 3) { 
				params.put("version", qc[3]);
			}
			actionObject.put("params", params);

			addDefaultActionSchema.getJSONArray("actions").getJSONObject(0).put("params",
					params);
		}
		
		if (outermap.get("Perform these actions:")!=null && outermap.get("Perform these actions:").containsKey("rename")) {
			String rename[] = outermap.get("Perform these actions:").get("rename");
			JSONObject actionObject = new JSONObject();
			JSONObject paramsObject = new JSONObject();
			actionObject.put("params", paramsObject);
			actionObject.put("type", "rename");
			
			JSONObject params = new JSONObject();
			params.put("convention", rename[0]);
			
			actionObject.put("params", params);
			addDefaultActionSchema.getJSONArray("actions").put(actionObject);
		}
		
		// Copy operation
		if (outermap.get("Perform these actions:")!=null && outermap.get("Perform these actions:").containsKey("copy")) {
			String copy[] = outermap.get("Perform these actions:").get("copy");
			
			JSONObject actionObject = new JSONObject();
			JSONObject paramsObject = new JSONObject();
			actionObject.put("params", paramsObject);
			actionObject.put("type", "copy");
			
			
			JSONObject params = new JSONObject();
			params.put("destination", copy[0]);
			if (copy.length > 1) {
				params.put("convention", copy[1]);
			}
			actionObject.put("params", params);
			addDefaultActionSchema.getJSONArray("actions").put(actionObject);
		}
		
		if (outermap.get("Perform these actions:")!=null && outermap.get("Perform these actions:").containsKey("move")) {
			String move[] = outermap.get("Perform these actions:").get("move");
			
			JSONObject actionObject = new JSONObject();
			JSONObject paramsObject = new JSONObject();
			actionObject.put("params", paramsObject);
			actionObject.put("type", "move");
			
			
			JSONObject params = new JSONObject();
			params.put("destination", move[0]);
			if (move.length > 1) {
				params.put("convention", move[1]);
			}
			actionObject.put("params", params);
			addDefaultActionSchema.getJSONArray("actions").put(actionObject);
			
		}
		if (outermap.get("Perform these actions:")!=null && outermap.get("Perform these actions:").containsKey("profile")) {
			JSONObject actionObject = new JSONObject();
			actionObject.put("type", "profile");
			JSONObject params = new JSONObject();
			String profile[] = outermap.get("Perform these actions:").get("profile");
			String priority = "";
			if (profile.length > 1) {
				priority = profile[0];
				switch (priority) {
	            case "Urgent": profile[0] = "urgent"; break;
	            case "Low": profile[0] = "low"; break;
	            case "Normal": profile[0] = "normal"; break;
	            case "High": profile[0] = "high"; break;
	            case "Immediate": profile[0] = "immediate"; break;
				}
				priority = profile[0];

			}
			else {
				priority = "normal";
			}
			params.put("priority", priority);
			actionObject.put("params", params);
			addDefaultActionSchema.getJSONArray("actions").put(actionObject);
			
			
			}

//		if (outermap.get("Perform these actions:").containsKey("copy report")) {
//	        JSONObject actionObject = new JSONObject();
//	        actionObject.put("type", "copy report");
//	        
//		    JSONObject params = new JSONObject();
//		    String[] reportDetails = outermap.get("Perform these actions:").get("copy report");
//		    if ("With File".equals(reportDetails[1])) {
//		        params.put("destination", "");
//		        params.put("withFile", true);
//		    } else {
//		        params.put("destination", reportDetails[1]);
//		        params.put("withFile", false);
//		    }
//		    
//		    params.put("outputformat", reportDetails[0].toLowerCase());
//		    String reportTemplateID = ReportTemplates.accessReportTemplates().getReportTemplateId(reportDetails[2]);
//		    
//		    
//		    params.put("reportTemplate", reportTemplateID);
//		    
//		    actionObject.put("params", params);
//		    
//		    // Add the new actionObject to the actions array
//		    addDefaultActionSchema.getJSONArray("actions").put(actionObject);
//	    }
		if (outermap.containsKey("Copy Report")) {
//			JSONObject actionObject = new JSONObject();
//			actionObject.put("type", "copy report");

//			JSONObject params = new JSONObject();
			// Iterate outer map
			for (Map.Entry<String, TreeMap<String, String[]>> outerEntry : outermap.entrySet()) {
				if(outerEntry.getKey().equals("Copy Report")) {
					
			    TreeMap<String, String[]> inner = outerEntry.getValue();

			    for (Map.Entry<String, String[]> innerEntry : inner.entrySet()) {
			        String innerKey = innerEntry.getKey();        // e.g. pdf, xml, json, bvr
			        String[] reportDetails = innerEntry.getValue();

			        // Build action object
			        JSONObject actionObject = new JSONObject();
			        actionObject.put("type", "copy report");

			        JSONObject params = new JSONObject();

			        // withFile or not
			        if ("With File".equalsIgnoreCase(reportDetails[0])) {
			            params.put("destination", "");
			            params.put("withFile", true);
			        } else {
			            params.put("destination", reportDetails[0]);
			            params.put("withFile", false);
			        }

			        // outputformat always comes from innerKey (pdf/xml/xls/json/bvr)
			        params.put("outputformat", innerKey.toLowerCase());

			        // reportTemplate
			        if (reportDetails.length > 1 && reportDetails[1] != null) {
			        	String reportTemplateId = ReportTemplates.accessReportTemplates().getReportTemplateId(reportDetails[1]);
			            params.put("reportTemplate", reportTemplateId);
			        } else {
			            params.put("reportTemplate", ReportTemplates.accessReportTemplates().getReportTemplateId("Detailed Report"));
			        }

			        actionObject.put("params", params);

			        // Add to actions array
			        addDefaultActionSchema.getJSONArray("actions").put(actionObject);
			    }
			}

				
			}
	    }
		
		
//		if (outermap.get("Perform these actions:").containsKey("copy report")) {
//			System.out.println(outermap.get("Perform these actions:").get("copy report"));
//			
//			for (Map.Entry<String, TreeMap<String, String[]>> outerEntry : outermap.entrySet()) {
//				
//			    TreeMap<String, String[]> inner = outerEntry.getValue();
//
//			    for (Map.Entry<String, String[]> innerEntry : inner.entrySet()) {
//			    	if (innerEntry.getKey().equals("copy report")||innerEntry.getKey().equals("Copy Report")) {
//			        String innerKey = innerEntry.getKey();        // e.g. pdf, xml, json, bvr
//			        String[] reportDetails = innerEntry.getValue();
//
//			        // Build action object
//			        JSONObject actionObject = new JSONObject();
//			        actionObject.put("type", "copy report");
//
//			        JSONObject params = new JSONObject();
//
//			        // withFile or not
//			        if ("With File".equalsIgnoreCase(reportDetails[1])) {
//			            params.put("destination", "");
//			            params.put("withFile", true);
//			        } else {
//			            params.put("destination", reportDetails[1]);
//			            params.put("withFile", false);
//			        }
//
//			        // outputformat always comes from innerKey (pdf/xml/xls/json/bvr)
//			        params.put("outputformat", reportDetails[0].toLowerCase());
//
//			        // reportTemplate
//			        if (reportDetails.length > 2 && reportDetails[2] != null) {
//			        	String reportTemplateId = ReportTemplates.accessReportTemplates().getReportTemplateId(reportDetails[2]);
//			            params.put("reportTemplate", reportTemplateId);
//			        } else {
//			            params.put("reportTemplate", ReportTemplates.accessReportTemplates().getReportTemplateId("Detailed Report"));
//			        }
//
//			        actionObject.put("params", params);
//
//			        // Add to actions array
//			        addDefaultActionSchema.getJSONArray("actions").put(actionObject);
//			    }
//			}
//
//				
//			}
//
////			if(outermap.get("Perform these actions:").containsKey("pdf")) {
////				String copyReport_pdf[] = outermap.get("Perform these actions:").get("pdf");
////				if(copyReport_pdf[0].equals("withFile")) {
////					params.put("destination", "");
////					params.put("outputformat", "pdf");
////					params.put("reportTemplate", copyReport_pdf[1]);
////					params.put("withFile", true);
////				}
////				else {
////					params.put("destination", copyReport_pdf[0]);
////					params.put("outputformat", "pdf");
////					params.put("reportTemplate", copyReport_pdf[1]);
////					params.put("withFile", false);
////				}
////				actionObject.put("params", params);
////				addDefaultActionSchema.getJSONArray("actions").put(actionObject);
////			}
////			if(outermap.get("Perform these actions:").containsKey("xls")) {
////				String copyReport_xls[] = outermap.get("Perform these actions:").get("xls");
////				params = new JSONObject();
////				if(copyReport_xls[0].equals("withFile")) {
////					params.put("destination", "");
////					params.put("outputformat", "xls");
////					params.put("reportTemplate", copyReport_xls[1]);
////					params.put("withFile", true);
////				}
////				else {
////					params.put("destination", copyReport_xls[0]);
////					params.put("outputformat", "xls");
////					params.put("reportTemplate", copyReport_xls[1]);
////					params.put("withFile", false);
////				}
////				actionObject.put("params", params);
////				addDefaultActionSchema.getJSONArray("actions").put(actionObject);
////								
////				}
////			if(outermap.get("Perform these actions:").containsKey("bvr")) {
////				String copyReport_bvr[] = outermap.get("Perform these actions:").get("bvr");
////				params = new JSONObject();
////				if(copyReport_bvr[0].equals("withFile")) {
////					params.put("destination", "");
////					params.put("outputformat", "bvr");
////					params.put("reportTemplate", copyReport_bvr[1]);
////					params.put("withFile", true);
////				}
////				else {
////					params.put("destination", copyReport_bvr[0]);
////					params.put("outputformat", "bvr");
////					params.put("reportTemplate", copyReport_bvr[1]);
////					params.put("withFile", false);
////				}
////				actionObject.put("params", params);
////				addDefaultActionSchema.getJSONArray("actions").put(actionObject);
////				
////				}
////			if(outermap.get("Perform these actions:").containsKey("xml")) {
////				String copyReport_xml[] = outermap.get("Perform these actions:").get("xml");
////				params = new JSONObject();
////				if(copyReport_xml[0].equals("withFile")) {
////					params.put("destination", "");
////					params.put("outputformat", "xml");
////					params.put("reportTemplate", copyReport_xml[1]);
////					params.put("withFile", true);
////				}
////				else {
////					params.put("destination", copyReport_xml[0]);
////					params.put("outputformat", "xml");
////					params.put("reportTemplate", copyReport_xml[1]);
////					params.put("withFile", false);
////				}
////				actionObject.put("params", params);
////				addDefaultActionSchema.getJSONArray("actions").put(actionObject);
////			
////			}
////			if(outermap.get("Perform these actions:").containsKey("json")) {
////				String copyReport_json[] = outermap.get("Perform these actions:").get("json");
////				params = new JSONObject();
////				if(copyReport_json[0].equals("withFile")) {
////					params.put("destination", "");
////					params.put("outputformat", "json");
////					params.put("reportTemplate", copyReport_json[1]);
////					params.put("withFile", true);
////				}
////				else {
////					params.put("destination", copyReport_json[0]);
////					params.put("outputformat", "json");
////					params.put("reportTemplate", copyReport_json[1]);
////					params.put("withFile", false);
////				}
////				actionObject.put("params", params);
////				addDefaultActionSchema.getJSONArray("actions").put(actionObject);
////				
////			}
//		}
		
	
	for (Map.Entry<String, TreeMap<String, String[]>> outerEntry : outermap.entrySet()) {
		TreeMap<String, String[]> innerMap = outerEntry.getValue();
	    if (innerMap.containsKey("Alert Name")) {
	    	JSONObject notificationObject = new JSONObject();
			 notificationObject.put("type", innerMap.get("Alert Name")[0]);		        
			    JSONObject params = new JSONObject();
			    notificationObject.put("params", params);
			    
	    	
	    	if (innerMap.containsKey("E-mail Template:")) {
	    		params.put("emailTemplate", innerMap.get("E-mail Template:")[0]);
			}

			if (innerMap.containsKey("Send an E-mail Alert:")) {
				
				params.put("email", innerMap.get("Send an E-mail Alert:")[0]);
				
				
				String[] ids = innerMap.get("Send an E-mail Alert:");
				if (ids.length > 1) {
					params.put("email", ids[0]);
				    params.put("cc", ids[1]);

				} else {

					params.put("email", ids[0]);
				}

			}
			if (innerMap.containsKey("Send an HTTP Alert:")) {
				params.put("httpAddress", innerMap.get("Send an HTTP Alert:")[0]);
			}
			if (innerMap.containsKey("Send a UDP Alert:")) {
				params.put("udpAddress", innerMap.get("Send a UDP Alert:")[0]);
				params.put("udpPort", innerMap.get("Send a UDP Alert:")[1]);
			}
			if (innerMap.containsKey("Send a TCP Alert:")) {

				params.put("tcpAddress", innerMap.get("Send a TCP Alert:")[0]);
				params.put("tcpPort", innerMap.get("Send a TCP Alert:")[1]);
			}
			// Add the new actionObject to the actions array
			addDefaultActionSchema.getJSONArray("notifications").put(notificationObject);
	    }
	 
	}
//	sending schema to Post Call
	Response response_addFilters = null;
	response_addFilters = RestCall.accessRestCall().doPost(url, addDefaultActionSchema, token);
	System.out.println("Status Line: " + response_addFilters.getStatusLine());
	System.out.println("Body Line: " + response_addFilters.getBody().asString());
	System.out.println("Response is >>>" + response_addFilters.getStatusLine());
	return response_addFilters;

		
		
	}
	
	public Response smartFolderResumeWatching_RestAPI(JSONArray sfIds, String resumeWatchingStatus) {
		String labeName = null;
		JSONObject resumeWatchingSchema = null;
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders/actions";
		resumeWatchingSchema = SmartFolder_RestAPI_Schemas.accessSmartFolder_RestAPI_Schemas().resumeWatchingSchema();
		
		resumeWatchingSchema.put("sfids",sfIds);
		if(resumeWatchingStatus=="Pick up new files only") {
			resumeWatchingSchema.put("verify_existing_files",false);
		}
		//sending schema to Post Call
		Response response_resumWatching = null;
		response_resumWatching = RestCall.accessRestCall().doPost(url, resumeWatchingSchema, null);
		return response_resumWatching;
		
	}
	
	public Response smartFolderSuspendWatching_RestAPI(JSONArray sfIds, String token) {
		String labeName = null;
		JSONObject resumeWatchingSchema = null;
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders/actions";
		resumeWatchingSchema = SmartFolder_RestAPI_Schemas.accessSmartFolder_RestAPI_Schemas().suspendWatchingSchema();
		
		resumeWatchingSchema.put("sfids",sfIds);
		
		//sending schema to Post Call
		Response response_resumWatching = null;
		response_resumWatching = RestCall.accessRestCall().doPost(url, resumeWatchingSchema, token);
		return response_resumWatching;
		
	}

	public Response updateSmartFolderSettings(JSONObject objSettings, String sfId, String token) {
		// TODO Auto-generated method stub
		JSONObject settings_SF_Schema = new JSONObject();
		settings_SF_Schema.put("settings", objSettings);
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders/"+ sfId;
		
		
		Response response_updateSettingSmartFolders = null;
		response_updateSettingSmartFolders = RestCall.accessRestCall().doPatch(url, settings_SF_Schema, token);
		return response_updateSettingSmartFolders;
		
	}
	
	public String exportSmartFolders(JSONArray sfIDs, String smartFolder_Xml_dump_path, String token) {
		JSONObject export_SF_Schema = new JSONObject();
		export_SF_Schema.put("action", "export");
		export_SF_Schema.put("ids", sfIDs);
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders/actions";
		
		
        Response response_exportSmartFolders = null;
		response_exportSmartFolders = RestCall.accessRestCall().doPost(url, export_SF_Schema, token);
		if(response_exportSmartFolders.statusCode()==200) {
			this.saveResponse(response_exportSmartFolders,smartFolder_Xml_dump_path );
			return response_exportSmartFolders.getBody().asString();
		}
		 byte[] zipResponse = response_exportSmartFolders.getBody().asByteArray();
        // Write the byte array to a ZIP file
        try (FileOutputStream fileOutputStream = new FileOutputStream(smartFolder_Xml_dump_path)) {
            fileOutputStream.write(zipResponse);
            System.out.println("response successfully written to " + smartFolder_Xml_dump_path);
        } catch (IOException e) {
            System.out.println("An error occurred while writing the response to the file.");
            e.printStackTrace();
        }
		return "Unable To Export";
		
	}
	
	public String exportVirtualSmartFolders(JSONArray sfIDs, String smartFolder_Xml_dump_path, String token) {
		JSONObject export_SF_Schema = new JSONObject();
		export_SF_Schema.put("action", "export");
		export_SF_Schema.put("ids", sfIDs);
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/virtualsmartfolders/actions";
		
		
		Response response_exportSmartFolders = null;
		response_exportSmartFolders = RestCall.accessRestCall().doPost(url, export_SF_Schema, token);
		if(response_exportSmartFolders.statusCode()==200) {
			this.saveResponse(response_exportSmartFolders,smartFolder_Xml_dump_path );
			return response_exportSmartFolders.getBody().asString();
		}
		 byte[] zipResponse = response_exportSmartFolders.getBody().asByteArray();
        // Write the byte array to a ZIP file
        try (FileOutputStream fileOutputStream = new FileOutputStream(smartFolder_Xml_dump_path)) {
            fileOutputStream.write(zipResponse);
            System.out.println("response successfully written to " + smartFolder_Xml_dump_path);
        } catch (IOException e) {
            System.out.println("An error occurred while writing the response to the file.");
            e.printStackTrace();
        }
		return "Unable To Export";
		
	}
	
	public void saveResponse(Response response, String targetPath) {
        try {
            byte[] body = response.getBody().asByteArray();
            String contentType = response.getHeader("Content-Type");
            System.out.println("Content-Type: " + contentType);

            if (isZip(body)) {
                // extract first .xml file from the zip bytes
                String xmlText = extractFirstXmlFromZip(body);
                if (xmlText == null) {
                    throw new IOException("ZIP contained no .xml entry");
                }
                Files.write(Paths.get(targetPath), xmlText.getBytes(StandardCharsets.UTF_8));
                System.out.println("Wrote extracted XML to " + targetPath);
            } else {
                // remove UTF-8 BOM if present, then write bytes as received
                byte[] cleaned = removeUtf8Bom(body);
                Files.write(Paths.get(targetPath), cleaned);
                System.out.println("Wrote raw XML bytes to " + targetPath);
            }
        } catch (Exception e) {
            System.err.println("Failed to save response: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static boolean isZip(byte[] b) {
        return b != null && b.length >= 4
                && b[0] == (byte)0x50 && b[1] == (byte)0x4B && b[2] == (byte)0x03 && b[3] == (byte)0x04;
    }

    private static String extractFirstXmlFromZip(byte[] zipBytes) throws IOException {
        try (ZipInputStream zis = new ZipInputStream(new ByteArrayInputStream(zipBytes))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().toLowerCase().endsWith(".xml")) {
                    ByteArrayOutputStream bos = new ByteArrayOutputStream();
                    byte[] buf = new byte[4096];
                    int r;
                    while ((r = zis.read(buf)) > 0) bos.write(buf, 0, r);
                    String text = new String(bos.toByteArray(), StandardCharsets.UTF_8);
                    // remove BOM if present
                    if (text.startsWith("\uFEFF")) text = text.substring(1);
                    return text;
                }
                zis.closeEntry();
            }
        }
        return null;
    }

    private static byte[] removeUtf8Bom(byte[] bytes) {
        if (bytes != null && bytes.length >= 3
                && bytes[0] == (byte)0xEF && bytes[1] == (byte)0xBB && bytes[2] == (byte)0xBF) {
            byte[] cleaned = new byte[bytes.length - 3];
            System.arraycopy(bytes, 3, cleaned, 0, cleaned.length);
            return cleaned;
        }
        return bytes;
    }
	
	

	public Response deleteSmartFolder(String sFId, String token) {
		// TODO Auto-generated method stub
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders/"+sFId;
		
		
		Response response_deleteSmartFolders = null;
		response_deleteSmartFolders = RestCall.accessRestCall().doDelete(url, token);
		return response_deleteSmartFolders;
		
	}
	
	public Response registerSFUsingRESTAPI(String streampath, String folderName, String folderDescription, String token) {
		
		TLM.accessTLM().addReport("[ SmartFolder REST ] calling registerSFUsingRESTAPI api....", 1);
		
		String temp = streampath;
		if (temp.startsWith("ftp://btngui@")) {
			temp = temp.replace("\\", "/");
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				temp = temp.replace("/", "\\");
			}
		}
		streampath = temp;
		
        Response response_registerSmartFolders = null;        
        JSONObject json = new JSONObject();
        try {
            // Create the JSON object with the provided parameters
            json.put("path", streampath);
            json.put("name", folderName);
            json.put("description", folderDescription);
            
            String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders";       
            
    		response_registerSmartFolders = RestCall.accessRestCall().doPost(url, json, token);
            
        } catch (Exception e) {
            System.out.println("Smart Folder Register" + e.getMessage());
            e.printStackTrace();
        }
        if (response_registerSmartFolders.getStatusCode() == 201) {
        	TLM.accessTLM().addReport("Smart Folder Registered Successfully.", 1, "EQ", 1, 1);
		}
        else {
        	TLM.accessTLM().addReport("Unable To register Smart Folder. Reason is >> " + response_registerSmartFolders.getBody().asString(), 1, "EQ", 0, 1);
		}
        
        
        return response_registerSmartFolders;
    }
	
	public Response registerVirtualSmartFolder(String folderName, String folderDescription, String token) {
        Response response_registerVirtualSmartFolders = null;
        JSONObject json = new JSONObject();
        try {
            // Create the JSON object with the provided parameters
            json.put("name", folderName);
            json.put("description", folderDescription);
            
            String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/virtualsmartfolders";       
            
            response_registerVirtualSmartFolders = RestCall.accessRestCall().doPost(url, json, token);
            
        } catch (Exception e) {
            System.out.println("Virtual Smart Folder Registered" + e.getMessage());
            e.printStackTrace();
        }
        
        return response_registerVirtualSmartFolders;
    }

	public String importSmartFolders(JSONObject jsonObject) {
		TLM.accessTLM().addReport("[ SmartFolderREST ] calling ImportSmartFolder api....", 1);
		
		Response resp = null;
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders/actions";
		resp = RestCall.accessRestCall().doPost_UsingMultipartGeneric(url, jsonObject, null);
		
		System.out.println(resp.getBody().asString());
		
		if(resp.getStatusCode() == 201)
			return "SmartFolder/SmartFolders imported successfully.";
		else {
			return "Unable to Import SmartFolder/SmartFolders.";
		}

		
	}
	
	public String importVirtualSmartFolders(JSONObject jsonObject) {
		TLM.accessTLM().addReport("[ SmartFolderREST ] calling ImportVirtualSmartFolder api....", 1);
		
		Response resp = null;
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/virtualsmartfolders/actions";
		resp = RestCall.accessRestCall().doPost_UsingMultipartGeneric(url, jsonObject, null);
		
		if(resp.getStatusCode() == 201)
			return "virtualsmartfolders imported successfully.";
		return resp.getBody().asString();
		
	}

	public JSONArray getListOfSmartFolderIDs(ArrayList<String> list) {
		
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders";
		
		Response response_ListSmartFolders = null;
		response_ListSmartFolders = RestCall.accessRestCall().doGet(url, null);
		String responseBody = response_ListSmartFolders.getBody().asString();

	    // Assuming the API returns a JSON array at the root level
	    JSONArray smartFoldersArray = new JSONArray(responseBody);

	    JSONArray matchingIDs = new JSONArray();

	    for (int i = 0; i < smartFoldersArray.length(); i++) {
	        JSONObject smartFolderObj = smartFoldersArray.getJSONObject(i);

	        if (smartFolderObj.has("path") && smartFolderObj.has("id")) {
	            String path = smartFolderObj.getString("path");

	            // Check if this path is in the provided list
	            if (list.contains(path)) {
	                String id = smartFolderObj.getString("id");
	                matchingIDs.put(id);
	            }
	        }
	    }

	    // Optionally print or log
	    System.out.println("Matching Smart Folder IDs: " + matchingIDs.toString());

	    return matchingIDs;
		
	}
	
	public String getIDOfVirtualSmartFolder(String nameVirtualSmartFolder) {
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/virtualsmartfolders";
		Response response_ListVirtualSmartFolders = null;
		response_ListVirtualSmartFolders = RestCall.accessRestCall().doGet(url, null);
		String responseBody = response_ListVirtualSmartFolders.getBody().asString();
	    // Assuming the API returns a JSON array at the root level
	    JSONArray smartFoldersArray = new JSONArray(responseBody);
	    String id_virtualSF = "";
	    for (int i = 0; i < smartFoldersArray.length(); i++) {
	        JSONObject smartFolderObj = smartFoldersArray.getJSONObject(i);

	        if (smartFolderObj.has("name") && smartFolderObj.has("id")) {
	            String name = smartFolderObj.getString("name");

	            // Check if this path is in the provided list
	            if (nameVirtualSmartFolder.equals(name)) {
	                id_virtualSF = smartFolderObj.getString("id");
	            }
	        }
	    }
	    // Optionally print or log
	    System.out.println("Matching Virtual Smart Folder IDs: " + id_virtualSF.toString());
	    return id_virtualSF;
		
	}

	public Response deleteVirtualSmartFolder(String name, String token) {
		String id = getIDOfVirtualSmartFolder(name);
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/virtualsmartfolders/"+id;
		Response response_deleteVirtualSmartFolders = null;
		response_deleteVirtualSmartFolders = RestCall.accessRestCall().doDelete(url, token);
		return response_deleteVirtualSmartFolders;
	}
	
	public String deleteAllFiltersOfVirtualSmartFolder(String name, String token) {
		String id = getIDOfVirtualSmartFolder(name);
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/virtualsmartfolders/"+id+"/actions";
		
		// Get the raw JSON string from API
		String virtual_smartFolder_details = RestApiCaller.accessRestApiCaller().getVirtualSmartFolderDetails(id);

		JSONObject root = new JSONObject(virtual_smartFolder_details);

		JSONArray idsArray = new JSONArray();

        JSONObject filtersObj = root.getJSONObject("filters");

        for (String eventKey : filtersObj.keySet()) {
            JSONArray arr = filtersObj.getJSONArray(eventKey);

            for (int i = 0; i < arr.length(); i++) {
                JSONObject filterObj = arr.getJSONObject(i);

                if (filterObj.has("id")) {
                	idsArray.put(filterObj.getString("id"));
                }
            }
        }
        
        JSONObject apiPayload = new JSONObject();
        apiPayload.put("filter_ids", idsArray);
        apiPayload.put("action", "delete_filters");
        
		Response response_deleteVirtualSmartFolders = null;
		response_deleteVirtualSmartFolders = RestCall.accessRestCall().doPost(url, apiPayload, token);
		System.out.println("Status Line: " + response_deleteVirtualSmartFolders.getStatusLine());
		System.out.println("Body Line: " + response_deleteVirtualSmartFolders.getBody().asString());
		System.out.println("Response is >>>" + response_deleteVirtualSmartFolders.getStatusLine());
		
		if(response_deleteVirtualSmartFolders.getStatusCode()==204) {
			return "All Virtual Smart Folders Filters Deleted Successfully.";
			
		}
		else {
			return "Unable To Delete All Virtual Smart Folders Filters.";
		}
		
	}

	public Response updatePrePostFilters_RESTAPI(TreeMap<String, TreeMap<String, String[]>> outermap, String sfId_Local, String filterName, String token) {

//		JSONObject smartFolderFiltersSchema = null;
		String url = "";
		if (outermap.containsKey("VirtualSmartFolder")) {
			url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/virtualsmartfolders/"+sfId_Local+"/actions";
			System.out.println(url);;
		}
		else{
			url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders/"+sfId_Local+"/actions";
		}
		
		// Check for Post Qc or pre QC
//		if (filterType.equalsIgnoreCase("Pre QC")) {
//			smartFolderFiltersSchema = SmartFolder_RestAPI_Schemas.accessSmartFolder_RestAPI_Schemas().preQCFilterSchema();
//		} else {
//			smartFolderFiltersSchema = SmartFolder_RestAPI_Schemas.accessSmartFolder_RestAPI_Schemas().postQCFilterSchema();
//		}
		

//		Logic to get the id of filter basedon its Name, this ID will be passed in the method updatePrePostFilters_RESTAPI
		JSONObject smartFolderFiltersSchema = new JSONObject();
		String pre_post_filter_ID = "";

		// Get the raw JSON string from API
		String smartFolder_details = RestApiCaller.accessRestApiCaller().getSmartFolderDetails(sfId_Local);

		// Parse directly using org.json (no JSONParser needed)
		JSONObject obj_details_SF = new JSONObject(smartFolder_details);

		// Navigate into filters
		JSONObject filtersObj = obj_details_SF.getJSONObject("filters");

		// First loop: find filter id by name
		for (String key : filtersObj.keySet()) {
		    JSONArray filters = filtersObj.getJSONArray(key);

		    for (int i = 0; i < filters.length(); i++) {
		        JSONObject filter = filters.getJSONObject(i);
		        if (filterName.equals(filter.getString("name"))) {
		            pre_post_filter_ID = filter.getString("id");
		            System.out.println(pre_post_filter_ID);
		        }
		    }
		}

		// Second loop: build API payload for the matched filter
		for (String event : filtersObj.keySet()) {
		    JSONArray filterArray = filtersObj.getJSONArray(event);

		    for (int i = 0; i < filterArray.length(); i++) {
		        JSONObject filter = filterArray.getJSONObject(i);

		        if (pre_post_filter_ID.equals(filter.getString("id"))) {
		            // Build payload as expected by edit_filter API
		            JSONObject finalFilter = new JSONObject();
		            finalFilter.put("id", filter.getString("id"));
		            finalFilter.put("name", filter.getString("name"));
		            finalFilter.put("event", filter.getString("event"));

		            // Convert operator structure
		            JSONObject criteriaObj = filter.getJSONObject("criteria");
		            JSONArray expressions = criteriaObj.getJSONArray("expressions");

		            JSONArray newCriteria = new JSONArray();
		            for (int j = 0; j < expressions.length(); j++) {
		                JSONObject expr = expressions.getJSONObject(j);

		                JSONObject newExpr = new JSONObject();
		                newExpr.put("operator", expr.get("operator"));
		                newExpr.put("left", expr.get("left"));
		                newExpr.put("right", expr.get("right"));

		                newCriteria.put(newExpr);
		            }

		            finalFilter.put("criteria", newCriteria);

		            // Actions & notifications are already in good format
		            finalFilter.put("actions", filter.getJSONArray("actions"));
		            finalFilter.put("notifications", filter.getJSONArray("notifications"));

		            // Map operator to match value
		            String operator = criteriaObj.getString("operator");
		            finalFilter.put("match", "and".equals(operator) ? "all" : "any");

		            // Wrap in root payload
		            
		            smartFolderFiltersSchema.put("action", "edit_filter");
		            smartFolderFiltersSchema.put("filter", finalFilter);

		            // Print or return payload
		            System.out.println(smartFolderFiltersSchema.toString(2)); // pretty print with indent
		        }
		    }
		}
		
		if (outermap.containsKey("Basic Information")) {
			String filtername[] = outermap.get("Basic Information").get("Filter Name");
			if (filtername != null && filtername.length > 0 && filtername[0] != null && !filtername[0].isEmpty()) {
			    smartFolderFiltersSchema.getJSONObject("filter").put("name", filtername[0]);
			}
			String matchingCriteria[] = outermap.get("Basic Information").get("Match Criteria :");
			if (matchingCriteria != null && matchingCriteria.length > 0 && matchingCriteria[0] != null && !matchingCriteria[0].isEmpty()) {
				if("Match all of the following".equals(matchingCriteria[0])) {
					smartFolderFiltersSchema.getJSONObject("filter").put("match", "all");
				}
				else {
					smartFolderFiltersSchema.getJSONObject("filter").put("match", "any");
				}
			    
			}
			
		}

		if (outermap.containsKey("Criteria selection:")) {
			if (outermap.get("Criteria selection:").containsKey("Content")) {
				// Get the array of criteria (reference, not a copy)
				JSONArray criteriaArray = smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria");

				// Get content values from outermap
				String[] content = outermap.get("Criteria selection:").get("Content");

				// Build new criteria object
				JSONObject newCriteria = new JSONObject();
				newCriteria.put("left", content[0]);
				newCriteria.put("operator", content[1]);
				JSONArray contentTypes = new JSONArray();
				JSONObject internalobjRightCriteria_STC = new JSONObject();
				if (content.length > 3) {
					if(content[0].equals("Start_Time_Code")) {
						internalobjRightCriteria_STC.put("value", content[2]);
						internalobjRightCriteria_STC.put("value1", content[3]);
						newCriteria.put("right", internalobjRightCriteria_STC);
					}
					else {
				    for (int i = 2; i < content.length; i++) {
				        contentTypes.put(content[i]);
				    }
				    newCriteria.put("right", contentTypes);
					}
				} else {
					if(content[0].equals("Start_Time_Code")) {
						newCriteria.put("right", content[2]);
					}
					else {
				    // exactly one right-hand value
					contentTypes.put(content[2]);
				    newCriteria.put("right", contentTypes);
					}
				}

				// Append the new criteria into the existing array
				criteriaArray.put(newCriteria);

				
			}

			if (outermap.get("Criteria selection:").containsKey("qc") || outermap.get("Criteria selection:").containsKey("QC Options")) {
//				String QC[] = outermap.get("Criteria selection:").get("qc");
//				if(QC==null) {
//					QC = outermap.get("Criteria selection:").get("QC Options");
//				}
//
//				if (QC[0].equals("Number of Warnings") || QC[0].equals("Number of Errors")) {
//				}
//
//				if (QC[0].equals("error_types") || QC[0].equals("verification_result")) {
//					
//					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("left",
//							QC[0]);
//					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("operator",
//							QC[1]);
//					JSONArray qc_Options = new JSONArray();
//					if (QC.length > 3) {
//						
//						for (int i = 2; i < QC.length; i++) {
//							qc_Options.put(QC[i]);
//						}
//						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//								.put("right", qc_Options);
//					} else {
//						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//								.put("right", qc_Options.put(QC[2]));
//					}
//				}
				// Get criteria array reference
				JSONArray criteriaArray = smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria");

				// Get QC array
				String[] QC = outermap.get("Criteria selection:").get("qc");
				if (QC == null) {
				    QC = outermap.get("Criteria selection:").get("QC Options");
				}

				if (QC != null && QC.length > 2) {

				    // For "Number of Warnings" / "Number of Errors"
				    if (QC[0].equals("warnings_count") || QC[0].equals("errors_count")) {
				    	 JSONObject newCriteria = new JSONObject();
				    	 if(QC[1].equals("between")) {
				    		 JSONArray qcOptions = new JSONArray();
						            for (int i = 2; i < QC.length; i++) {
						                qcOptions.put(QC[i]);
						            }
						            newCriteria.put("right", qcOptions);
				    	 }
				    	 else {
				    		 newCriteria.put("left", QC[0]);
						     newCriteria.put("operator", QC[1]);
						     newCriteria.put("right", QC[2]);
				    	 }
					        // Append new QC criteria
					        criteriaArray.put(newCriteria);
				    }

				    // For "error_types" / "verification_result"
				    if (QC[0].equals("error_types") || QC[0].equals("verification_result")) {

				        JSONObject newCriteria = new JSONObject();
				        newCriteria.put("left", QC[0]);
				        newCriteria.put("operator", QC[1]);

				        JSONArray qcOptions = new JSONArray();
				        if (QC.length > 3) {
				            for (int i = 2; i < QC.length; i++) {
				                qcOptions.put(QC[i]);
				            }
				            newCriteria.put("right", qcOptions);
				        } else {
				            newCriteria.put("right", QC[2]);
				        }

				        // Append new QC criteria
				        criteriaArray.put(newCriteria);
				    }
				}

			}

			if (outermap.get("Criteria selection:").containsKey("File Properties")) {
//				String FileProperties[] = outermap.get("Criteria selection:").get("File Properties");
//				if (FileProperties[0].equals("external_essence") || FileProperties[0].equals("file_name") || FileProperties[0].equals("file_path")) {
//					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//							.put("left", FileProperties[0]);
//					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//							.put("operator", FileProperties[1]);
//					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//					.put("right", FileProperties[2]);
//				}
				// Get criteria array
				JSONArray criteriaArray = smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria");

				// Build new criteria object
				String[] fileProperties = outermap.get("Criteria selection:").get("File Properties");

				if (fileProperties[0].equals("external_essence") 
				        || fileProperties[0].equals("file_name") 
				        || fileProperties[0].equals("file_path")) {

				    JSONObject newCriteria = new JSONObject();
				    newCriteria.put("left", fileProperties[0]);
				    newCriteria.put("operator", fileProperties[1]);
				    newCriteria.put("right", fileProperties[2]);

				    // Append it to criteria array
				    criteriaArray.put(newCriteria);
				}

			}

			if (outermap.get("Criteria selection:").containsKey("Audio")) {
				
//				String Audio[] = outermap.get("Criteria selection:").get("Audio");
//				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("left",
//						Audio[0]);
//				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("operator",
//						Audio[1]);
//				
//				JSONArray contentTypes = new JSONArray();
//				if (Audio.length > 3) {
//					if(Audio[1].equals("between")) {
//						for (int i = 2; i < Audio.length; i++) {
//							contentTypes.put(Integer.parseInt(Audio[i]));
//						}
//						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//								.put("right", contentTypes);
//					}
//					else {
//						for (int i = 2; i < Audio.length; i++) {
//							contentTypes.put(Audio[i]);
//						}
//						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//								.put("right", contentTypes);
//					}
//					
//				} else {
//					if (Audio[0].equals("audio_tracks_count") || Audio[0].equals("channels")) {
//						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//						.put("right", Integer.parseInt(Audio[2]));
//					} 
//					else {
//						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//						.put("right", contentTypes.put(Audio[2]));
//					}
//				}
				// Get criteria array reference
				JSONArray criteriaArray = smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria");

				// Get Audio selection
				String[] Audio = outermap.get("Criteria selection:").get("Audio");

				if (Audio != null && Audio.length > 2) {

				    JSONObject newCriteria = new JSONObject();
				    newCriteria.put("left", Audio[0]);
				    newCriteria.put("operator", Audio[1]);

				    JSONArray contentTypes = new JSONArray();

				    if (Audio.length > 3) {
				        if ("between".equalsIgnoreCase(Audio[1])) {
				            // numeric range values
				            for (int i = 2; i < Audio.length; i++) {
				                contentTypes.put(Integer.parseInt(Audio[i]));
				            }
				            newCriteria.put("right", contentTypes);
				        } else {
				            // multiple string values
				            for (int i = 2; i < Audio.length; i++) {
				                contentTypes.put(Audio[i]);
				            }
				            newCriteria.put("right", contentTypes);
				        }
				    } else {
				        // Single value case
				        if (Audio[0].equals("audio_tracks_count") || Audio[0].equals("channels")) {
				            newCriteria.put("right", Integer.parseInt(Audio[2]));
				        } else {
				            newCriteria.put("right", Audio[2]);
				        }
				    }

				    // Append new Audio criteria
				    criteriaArray.put(newCriteria);
				}

			}

			if (outermap.get("Criteria selection:").containsKey("Video")) {
//				String Video[] = outermap.get("Criteria selection:").get("Video");
//				
//				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("left",
//						Video[0]);
//				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("operator",
//						Video[1]);
//				JSONArray contentTypes = new JSONArray();
//				if (Video.length > 3) {
//					if(Video[1].equals("between")) {
//						for (int i = 2; i < Video.length; i++) {
//							contentTypes.put(Integer.parseInt(Video[i]));
//						}
//						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//								.put("right", contentTypes);
//					}
//					else {
//						for (int i = 2; i < Video.length; i++) {
//							contentTypes.put(Video[i]);
//						}
//						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//								.put("right", contentTypes);
//					}
//					
//				} else {
//					if (Video[0].equals("video_tracks_count")) {
//						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//						.put("right", Integer.parseInt(Video[2]));
//					} 
//					else {
//						smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//						.put("right", contentTypes.put(Video[2]));
//					}
//					
//				}
				// Get criteria array reference
				JSONArray criteriaArray = smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria");

				// Get Video selection
				String[] Video = outermap.get("Criteria selection:").get("Video");

				if (Video != null && Video.length > 2) {

				    JSONObject newCriteria = new JSONObject();
				    newCriteria.put("left", Video[0]);
				    newCriteria.put("operator", Video[1]);

				    JSONArray contentTypes = new JSONArray();

				    if (Video.length > 3) {
				        if ("between".equalsIgnoreCase(Video[1])) {
				            // numeric range
				            for (int i = 2; i < Video.length; i++) {
				                contentTypes.put(Integer.parseInt(Video[i]));
				            }
				            newCriteria.put("right", contentTypes);
				        } else {
				            // multiple string values
				            for (int i = 2; i < Video.length; i++) {
				                contentTypes.put(Video[i]);
				            }
				            newCriteria.put("right", contentTypes);
				        }
				    } else {
				        // Single value case
				        if (Video[0].equals("video_tracks_count")) {
				            newCriteria.put("right", Integer.parseInt(Video[2]));
				        } else {
				            newCriteria.put("right", Video[2]);
				        }
				    }

				    // Append the new Video criteria
				    criteriaArray.put(newCriteria);
				}

				
			}
//
			if (outermap.get("Criteria selection:").containsKey("Link Filters")) {
//				String LinkFilters[] = outermap.get("Criteria selection:").get("Link Filters");
//			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("left",
//					LinkFilters[0]);
//			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("operator",
//					LinkFilters[1]);
//			JSONArray contentTypes = new JSONArray();
//					for (int i = 2; i < LinkFilters.length; i++) {
//						contentTypes.put(LinkFilters[i]);
//					}
//					smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0)
//							.put("right", contentTypes);
				// Get criteria array reference
				JSONArray criteriaArray = smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria");

				// Get Link Filters selection
				String[] LinkFilters = outermap.get("Criteria selection:").get("Link Filters");

				if (LinkFilters != null && LinkFilters.length > 2) {

				    JSONObject newCriteria = new JSONObject();
				    newCriteria.put("left", LinkFilters[0]);
				    newCriteria.put("operator", LinkFilters[1]);
				    
				    JSONArray contentTypes = new JSONArray();
				    for (int i = 2; i < LinkFilters.length; i++) {
						
				    	 pre_post_filter_ID = "";
						// Get the raw JSON string from API
						String smartFolder_details1 = RestApiCaller.accessRestApiCaller().getSmartFolderDetails(sfId_Local);

						// Parse directly using org.json (no JSONParser needed)
						JSONObject obj_details_SF1 = new JSONObject(smartFolder_details1);

						// Navigate into filters
						JSONObject filtersObj1 = obj_details_SF1.getJSONObject("filters");

						// First loop: find filter id by name
						for (String key : filtersObj1.keySet()) {
						    JSONArray filters = filtersObj1.getJSONArray(key);

						    for (int j = 0; j < filters.length(); j++) {
						        JSONObject filter = filters.getJSONObject(j);
						        if (LinkFilters[i].equals(filter.getString("name"))) {
						            pre_post_filter_ID = filter.getString("id");
						        }
						    }
						}
						contentTypes.put(pre_post_filter_ID);
					}

				    newCriteria.put("right", contentTypes);

				    // Append the new Link Filters criteria
				    criteriaArray.put(newCriteria);
				}

		}
		}
		if (outermap.containsKey("Perform these actions")) {
			// Correct
		if (outermap.get("Perform these actions").containsKey("correct")) {
			String correct[] = outermap.get("Perform these actions").get("correct");
			JSONObject actionObject = new JSONObject();
			actionObject.put("type", "correct");
			
			
			JSONObject params = new JSONObject();
			params.put("outputformat", correct[0]);
			params.put("destination", correct[1]);
			if (correct.length > 2) {
				params.put("convention", correct[2]);
			}
			else {
				params.put("convention", "%FileName%.%FileExt%");
			}
			actionObject.put("params", params);
			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
			
		}
//		// Delete
		if (outermap.get("Perform these actions").containsKey("delete")) {
			JSONObject actionObject = new JSONObject();
			actionObject.put("type", "delete");
			JSONObject params = new JSONObject();
			actionObject.put("params", params);
			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
		}
//		// Do Nothing
		if (outermap.get("Perform these actions").containsKey("nothing")) {
			JSONObject actionObject = new JSONObject();
			actionObject.put("type", "nothing");
			JSONObject params = new JSONObject();
			actionObject.put("params", params);
			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
		}
//		// Profile
//		if (outermap.get("Perform these actions").containsKey("Profile")) {
//			this.optionvalue(SuiteBatonPopUp, "Profile");
//		}

		if (outermap.get("Perform these actions").containsKey("markforreview")) {
			JSONObject actionObject = new JSONObject();
			actionObject.put("type", "markforreview");
			JSONObject params = new JSONObject();
			actionObject.put("params", params);
			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
		}
		if (outermap.get("Perform these actions").containsKey("Process")) {

			String process[] = outermap.get("Perform these actions").get("Process");
			JSONObject actionObject = new JSONObject();
			JSONObject paramsObject = new JSONObject();
			actionObject.put("params", paramsObject);
			actionObject.put("type", "process");
			
			JSONArray processTypes = new JSONArray();
				
			for (int i = 0; i < process.length; i++) {
				processTypes.put(process[i]);
			}
			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("criteria").getJSONObject(0).put("right",
					processTypes);

			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);

			
		}

		// Execute Script
		if (outermap.get("Perform these actions").containsKey("executescript")) {
			String executeScript[] = outermap.get("Perform these actions").get("executescript");
			JSONObject actionObject = new JSONObject();
			actionObject.put("type", "executescript");
			
			if (executeScript[0].equals("Synchronous")) {
				JSONObject params = new JSONObject();
				
				params.put("scripttype", executeScript[0]);
				params.put("timeout", executeScript[1]);
				params.put("executable", executeScript[2]);
				params.put("variables", executeScript[3]);
				actionObject.put("params", params);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
//				if (executeScript.length > 3) {
//					this.editValue(SuiteBatonPopUp, "scriptarguments", executeScript[3]);
//				}
			} else {
				JSONObject params = new JSONObject();
				
				params.put("scripttype", executeScript[0]);
				params.put("executable", executeScript[1]);
				params.put("timeout", "");
				params.put("variables", executeScript[2]);
				actionObject.put("params", params);
				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
//				if (executeScript.length > 2) {
//					this.editValue(SuiteBatonPopUp, "scriptarguments", executeScript[2]);
//				}
			}
		}
		// QC
		if (outermap.get("Perform these actions").containsKey("qc")) {
			String qc[] = outermap.get("Perform these actions").get("qc");
//			JSONObject actionObject = new JSONObject();
//			JSONObject paramsObject = new JSONObject();
//			actionObject.put("params", paramsObject);
//			actionObject.put("type", "qc");
//			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
//
//			JSONObject params = new JSONObject();
//			params.put("testplan", qc[0]);
//			params.put("priority", qc[1]);
//			params.put("coresPerTask", qc[2]);
//			params.put("version", qc[3]);
//
//			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
			// create and populate the params object first
			JSONObject paramsObject = new JSONObject();
			paramsObject.put("testplan", qc[0]);
			paramsObject.put("priority", qc[1]);
			paramsObject.put("coresPerTask", qc[2]);
			paramsObject.put("version", qc[3]);

			// create the action object and attach the populated params
			JSONObject actionObject = new JSONObject();
			actionObject.put("params", paramsObject);
			actionObject.put("type", "qc");

			// add the fully-populated action object to the actions array ONCE
			smartFolderFiltersSchema
			    .getJSONObject("filter")
			    .getJSONArray("actions")
			    .put(actionObject);
		}
		
		if (outermap.get("Perform these actions").containsKey("rename")) {
			String rename[] = outermap.get("Perform these actions").get("rename");
			JSONObject actionObject = new JSONObject();
			JSONObject paramsObject = new JSONObject();
			actionObject.put("params", paramsObject);
			actionObject.put("type", "rename");
			
			JSONObject params = new JSONObject();
			params.put("convention", rename[0]);
			
			actionObject.put("params", params);
			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
		}
		
		// Copy operation
		if (outermap.get("Perform these actions").containsKey("copy")) {
			String copy[] = outermap.get("Perform these actions").get("copy");
			
			JSONObject actionObject = new JSONObject();
			JSONObject paramsObject = new JSONObject();
			actionObject.put("params", paramsObject);
			actionObject.put("type", "copy");
			
			
			JSONObject params = new JSONObject();
			params.put("destination", copy[0]);
			if (copy.length > 1) {
				params.put("convention", copy[1]);
			}
			actionObject.put("params", params);
			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
		}
		
		if (outermap.get("Perform these actions").containsKey("move")) {
			String move[] = outermap.get("Perform these actions").get("move");
			
			JSONObject actionObject = new JSONObject();
			JSONObject paramsObject = new JSONObject();
			actionObject.put("params", paramsObject);
			actionObject.put("type", "move");
			
			
			JSONObject params = new JSONObject();
			params.put("destination", move[0]);
			if (move.length > 1) {
				params.put("convention", move[1]);
			}
			actionObject.put("params", params);
			smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
			
		}
		}
		if (outermap.containsKey("Copy Report")) {
//			JSONObject actionObject = new JSONObject();
//			actionObject.put("type", "copy report");

//			JSONObject params = new JSONObject();
			// Iterate outer map
			for (Map.Entry<String, TreeMap<String, String[]>> outerEntry : outermap.entrySet()) {
				if(outerEntry.getKey().equals("Copy Report")) {
					
			    TreeMap<String, String[]> inner = outerEntry.getValue();

			    for (Map.Entry<String, String[]> innerEntry : inner.entrySet()) {
			        String innerKey = innerEntry.getKey();        // e.g. pdf, xml, json, bvr
			        String[] reportDetails = innerEntry.getValue();

			        // Build action object
			        JSONObject actionObject = new JSONObject();
			        actionObject.put("type", "copy report");

			        JSONObject params = new JSONObject();

			        // withFile or not
			        if ("With File".equalsIgnoreCase(reportDetails[0])) {
			            params.put("destination", "");
			            params.put("withFile", true);
			        } else {
			            params.put("destination", reportDetails[0]);
			            params.put("withFile", false);
			        }

			        // outputformat always comes from innerKey (pdf/xml/xls/json/bvr)
			        params.put("outputformat", innerKey.toLowerCase());

			        // reportTemplate
			        if (reportDetails.length > 1 && reportDetails[1] != null) {
			        	String reportTemplateId = ReportTemplates.accessReportTemplates().getReportTemplateId(reportDetails[1]);
			            params.put("reportTemplate", reportTemplateId);
			        } else {
			            params.put("reportTemplate", ReportTemplates.accessReportTemplates().getReportTemplateId("Detailed Report"));
			        }

			        actionObject.put("params", params);

			        // Add to actions array
			        smartFolderFiltersSchema.getJSONObject("filter")
			                                .getJSONArray("actions")
			                                .put(actionObject);
			    }
			}

				
			}
	    }
		
//		if (outermap.get("Perform these actions").containsKey("copy report")) {
//			
//			JSONObject actionObject = new JSONObject();
//			JSONObject paramsObject = new JSONObject();
//			actionObject.put("params", paramsObject);
//			actionObject.put("type", "copy report");
//			JSONObject params = new JSONObject();
//			
//			if(outermap.get("Perform these actions").containsKey("pdf")) {
//				String copyReport_pdf[] = outermap.get("Perform these actions").get("pdf");
//				if(copyReport_pdf[0].equals("withFile")) {
//					params.put("destination", "");
//					params.put("outputformat", "pdf");
//					params.put("reportTemplate", copyReport_pdf[1]);
//					params.put("withFile", true);
//				}
//				else {
//					params.put("destination", copyReport_pdf[0]);
//					params.put("outputformat", "pdf");
//					params.put("reportTemplate", copyReport_pdf[1]);
//					params.put("withFile", false);
//				}
//				actionObject.put("params", params);
//				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
//			}
//			outermap.get("Perform these actions").get("copy report")
//			if(outermap.get("Perform these actions").containsKey("xls")) {
//				String copyReport_xls[] = outermap.get("Perform these actions").get("xls");
//				params = new JSONObject();
//				if(copyReport_xls[0].equals("withFile")) {
//					params.put("destination", "");
//					params.put("outputformat", "xls");
//					params.put("reportTemplate", copyReport_xls[1]);
//					params.put("withFile", true);
//				}
//				else {
//					params.put("destination", copyReport_xls[0]);
//					params.put("outputformat", "xls");
//					params.put("reportTemplate", copyReport_xls[1]);
//					params.put("withFile", false);
//				}
//				actionObject.put("params", params);
//				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
//								
//				}
//			if(outermap.get("Perform these actions").containsKey("bvr")) {
//				String copyReport_bvr[] = outermap.get("Perform these actions").get("bvr");
//				params = new JSONObject();
//				if(copyReport_bvr[0].equals("withFile")) {
//					params.put("destination", "");
//					params.put("outputformat", "bvr");
//					params.put("reportTemplate", copyReport_bvr[1]);
//					params.put("withFile", true);
//				}
//				else {
//					params.put("destination", copyReport_bvr[0]);
//					params.put("outputformat", "bvr");
//					params.put("reportTemplate", copyReport_bvr[1]);
//					params.put("withFile", false);
//				}
//				actionObject.put("params", params);
//				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
//				
//				}
//			if(outermap.get("Perform these actions").containsKey("xml")) {
//				String copyReport_xml[] = outermap.get("Perform these actions").get("xml");
//				params = new JSONObject();
//				if(copyReport_xml[0].equals("withFile")) {
//					params.put("destination", "");
//					params.put("outputformat", "xml");
//					params.put("reportTemplate", copyReport_xml[1]);
//					params.put("withFile", true);
//				}
//				else {
//					params.put("destination", copyReport_xml[0]);
//					params.put("outputformat", "xml");
//					params.put("reportTemplate", copyReport_xml[1]);
//					params.put("withFile", false);
//				}
//				actionObject.put("params", params);
//				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
//			
//			}
//			if(outermap.get("Perform these actions").containsKey("json")) {
//				String copyReport_json[] = outermap.get("Perform these actions").get("json");
//				params = new JSONObject();
//				if(copyReport_json[0].equals("withFile")) {
//					params.put("destination", "");
//					params.put("outputformat", "json");
//					params.put("reportTemplate", copyReport_json[1]);
//					params.put("withFile", true);
//				}
//				else {
//					params.put("destination", copyReport_json[0]);
//					params.put("outputformat", "json");
//					params.put("reportTemplate", copyReport_json[1]);
//					params.put("withFile", false);
//				}
//				actionObject.put("params", params);
//				smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("actions").put(actionObject);
//				
//			}
//		}
		
		for (Map.Entry<String, TreeMap<String, String[]>> outerEntry : outermap.entrySet()) {
			TreeMap<String, String[]> innerMap = outerEntry.getValue();
		    if (innerMap.containsKey("Alert Name")) {
		    	JSONObject notificationObject = new JSONObject();
				 notificationObject.put("type", innerMap.get("Alert Name")[0]);		        
				    JSONObject params = new JSONObject();
				    notificationObject.put("params", params);
				    
		    	
		    	if (innerMap.containsKey("E-mail Template:")) {
		    		params.put("emailTemplate", innerMap.get("E-mail Template:")[0]);
				}

				if (innerMap.containsKey("Send an E-mail Alert:")) {
					
					params.put("email", innerMap.get("Send an E-mail Alert:")[0]);
					
					
					String[] ids = innerMap.get("Send an E-mail Alert:");
					if (ids.length > 1) {
						params.put("email", ids[0]);
					    params.put("cc", ids[1]);

					} else {

						params.put("email", ids[0]);
					}

				}
				if (innerMap.containsKey("Send an HTTP Alert:")) {
					params.put("httpAddress", innerMap.get("Send an HTTP Alert:")[0]);
				}
				if (innerMap.containsKey("Send a UDP Alert:")) {
					params.put("udpAddress", innerMap.get("Send a UDP Alert:")[0]);
					params.put("udpPort", innerMap.get("Send a UDP Alert:")[1]);
				}
				if (innerMap.containsKey("Send a TCP Alert:")) {

					params.put("tcpAddress", innerMap.get("Send a TCP Alert:")[0]);
					params.put("tcpPort", innerMap.get("Send a TCP Alert:")[1]);
				}
				// Add the new actionObject to the actions array
			    smartFolderFiltersSchema.getJSONObject("filter").getJSONArray("notifications").put(notificationObject);
		    }
		 
		}
		
		
		
		
		
		
//		sending schema to Post Call
		Response response_addFilters = null;
		response_addFilters = RestCall.accessRestCall().doPost(url, smartFolderFiltersSchema, token);
		System.out.println("Status Line: " + response_addFilters.getStatusLine());
		System.out.println("Body Line: " + response_addFilters.getBody().asString());
		System.out.println("Response is >>>" + response_addFilters.getStatusLine());
		return response_addFilters;
	
	}

	public String getSmartFolderDetails(String sfId_Local) {
		
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/smartfolders/"+sfId_Local;
		
		Response response_SmartFolders_detail = null;
		response_SmartFolders_detail = RestCall.accessRestCall().doGet(url, null);
		String responseBody = response_SmartFolders_detail.getBody().asString();

		return responseBody;
	}

	public JSONArray getListOfVirtualSmartFolderIDs(ArrayList<String> list) {
		// TODO Auto-generated method stub
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/virtualsmartfolders";
		
		Response response_ListSmartFolders = null;
		response_ListSmartFolders = RestCall.accessRestCall().doGet(url, null);
		String responseBody = response_ListSmartFolders.getBody().asString();

	    // Assuming the API returns a JSON array at the root level
	    JSONArray smartFoldersArray = new JSONArray(responseBody);

	    JSONArray matchingIDs = new JSONArray();

	    for (int i = 0; i < smartFoldersArray.length(); i++) {
	        JSONObject smartFolderObj = smartFoldersArray.getJSONObject(i);

	        if (smartFolderObj.has("name") && smartFolderObj.has("id")) {
	            String name = smartFolderObj.getString("name");

	            // Check if this path is in the provided list
	            if (list.contains(name)) {
	                String id = smartFolderObj.getString("id");
	                matchingIDs.put(id);
	            }
	        }
	    }

	    // Optionally print or log
	    System.out.println("Matching Smart Folder IDs: " + matchingIDs.toString());

	    return matchingIDs;
	}

	public String getVirtualSmartFolderDetails(String sfId_Local) {
		String url = Browser.getBrowserInstance().getBrowserURL() + "/api/v1/virtualsmartfolders/"+sfId_Local;
		
		Response response_virtualSmartFolders_detail = null;
		response_virtualSmartFolders_detail = RestCall.accessRestCall().doGet(url, null);
		String responseBody = response_virtualSmartFolders_detail.getBody().asString();

		return responseBody;
	}

}
