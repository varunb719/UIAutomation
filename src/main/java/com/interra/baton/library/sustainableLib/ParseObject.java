package com.interra.baton.library.sustainableLib;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.codehaus.jackson.JsonNode;
import org.json.JSONArray;
import org.json.JSONObject;

import com.google.gson.Gson;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;

public class ParseObject {

	public static String getKeyValueFromJson(String jsonstring, String key)

	{
		String value = null;
		try {
			JSONObject jo = new JSONObject(jsonstring);
			value = (String) jo.get(key).toString();
		} catch (Exception e) {
			System.out.println("Exception occured in fetching value from json object" + e.getMessage());
		}

		return value;
	}

	public static JSONArray getTASKidsArrayFromJson(String jsonstring, String key)

	{
		JSONArray value = null;
		try {
			JSONObject jo = new JSONObject(jsonstring);
			value = (JSONArray) jo.get(key);
			return value;

		} catch (Exception e) {
			System.out.println("Exception occured in fetching value from json object" + e.getMessage());
		}

		return value;
	}

	public static String getKeyValueFromRESPONSE(String jsonstring, String key) {
		String value = null;
		try {

			JSONObject jo = new JSONObject(jsonstring);
			value = (String) jo.get("RESPONSE").toString();

			JSONObject inner = new JSONObject(value);
			value = (String) inner.get(key).toString();

			// JSONObject jsonObject = new JSONObject(jsonstring);
			// JSONObject getSth = jsonObject.getJSONObject("RESPONSE");
			// Object level = getSth.get(key);

		} catch (Exception e) {
			System.out.println("Exception occured in fetching value from json object" + e.getMessage());
		}

		return value;
	}

	public static String getTaskInfo(String jsonstring, String key) {
		String value = null;
		try {
			if (key.equals("taskID")) {
				JSONObject jo = new JSONObject(jsonstring);
				value = (String) jo.get(key).toString();
				return value;
			} else {
				JSONObject jo = new JSONObject(jsonstring);
				value = (String) jo.get("taskInfo").toString();
				JSONObject inner = new JSONObject(value);
				value = (String) inner.get(key).toString();
				return value;
			}

		} catch (Exception e) {
			System.out.println("Exception occured in fetching value from json object" + e.getMessage());
		}

		return value;
	}

	public static String getResponseCode(String jsonstring)
	{
		String value = null;
		JSONObject jo = new JSONObject(jsonstring);
		try{
		value = (String) jo.get("RETURN CODE").toString();
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception in fetching response code!" + e.getMessage(),1 );
		}
		return value;
	}
	
	
	public static String getResponseBody(String jsonstring)
	{	String value = null;
		JSONObject jo = new JSONObject(jsonstring);
		try{
		value = (String) jo.get("RESPONSE").toString();
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception in fetching response body!" + e.getMessage(),1 );
		}
		return value;
	}
	
	public static JSONObject buildJsonFromTreeMap(TreeMap<String, Object> parameters) {
        JSONObject json = new JSONObject();

        // Access action
        if (parameters.get("action") != null) {
            json.put("action", parameters.get("action"));
        }

        // Access filter details
        if (parameters.get("filter") != null) {
            TreeMap<String, Object> filterDetails = (TreeMap<String, Object>) parameters.get("filter");
            JSONObject filter = new JSONObject();
            filter.put("name", filterDetails.get("name"));
            filter.put("match", filterDetails.get("match"));
            filter.put("event", filterDetails.get("event"));

            // Get actions array
            JSONArray actions = (JSONArray) filterDetails.get("actions");
            filter.put("actions", actions);

            // Get criteria array
            JSONArray criteria = (JSONArray) filterDetails.get("criteria");
            filter.put("criteria", criteria);

            // Notifications array
            filter.put("notifications", (JSONArray) filterDetails.get("notifications"));

            json.put("filter", filter);
        }

        return json;
    }	
	 
	
	public static Object getJSONData(Object obj, Object val, ArrayList<Object> value) {
		if (obj.getClass().toString().contains("LinkedHashMap")) {
			Map<Object, Object> map = (Map<Object, Object>) obj;
			for (Object key : map.keySet()) {
				if (key.getClass().toString().contains("String") && key.toString().equals(val)) {
					value.add(map.get(key));
				} else {
					if (map.get(key) != null) {
						getJSONData(map.get(key), val, value);
					}
				}
			}
		}

		else if (obj.getClass().toString().contains("ArrayList")) {
			ArrayList<Object> arr = (ArrayList<Object>) obj;
			for (Object key : arr) {
				if (key.getClass().toString().contains("LinkedHashMap")) {
					getJSONData(key, val, value);
				}
			}
		}
		return value;
	}

	public static void getJSONMap(Object obj, Object val1, Object val2, Map<Object, Object> dataMap) {

		if (obj.getClass().toString().contains("LinkedHashMap")) {
			Map<Object, Object> map = (Map<Object, Object>) obj;
			for (Object key : map.keySet()) {
				if (key.getClass().toString().contains("String") && key.toString().equals(val1)
						&& map.keySet().contains(val2)) {
					dataMap.put(map.get(val1), map.get(val2));
				} else {
					if (map.get(key) != null) {
						getJSONMap(map.get(key), val1, val2, dataMap);
					}
				}
			}
		}
		else if (obj.getClass().toString().contains("ArrayList")) {
			ArrayList<Object> arr = (ArrayList<Object>) obj;
			for (Object key : arr) {
				if (key.getClass().toString().contains("LinkedHashMap")) {
					getJSONMap(key, val1, val2, dataMap);
				}
			}
		}
	}

	public ArrayList<Integer> errcodeFromExtraInfo(Object response) {
		JSONObject jsonObject = new JSONObject(response);
		String extraInfo = jsonObject.get("extraInfo").toString();
		Object obj = new Object();
		obj = convertJSONToObject(extraInfo);
		ArrayList<Object> codeList = (ArrayList<Object>) this.getJSONData(obj, "errorCodes", new ArrayList<Object>());
		ArrayList<Integer> content = new ArrayList<Integer>();
		for (int i = 0; i < codeList.size(); i++) {
			String tmp = codeList.get(i).toString().replace(".0", "");
			tmp = tmp.replaceAll("\\[", "");
			tmp = tmp.replaceAll("\\]", "");
			content.add(Integer.parseInt(tmp));
		}
		return content;
	}

	public Object convertJSONToObject(Object resp) {
		Object obj = null;
		Gson gson = null;
		obj = new Object();
		gson = new Gson();
		obj = gson.fromJson((String) resp, obj.getClass());
		return obj;
	}
	
	public static Map<String, List<String>> extractFormatDetails(JsonNode rootJson) {
	    Map<String, List<String>> result = new HashMap<>();
	    result.put("imageFormats", new ArrayList<>());
	    result.put("audioFormats", new ArrayList<>());
	    result.put("textFormats", new ArrayList<>());
	    result.put("videoFormats", new ArrayList<>());
	    result.put("containerFormats", new ArrayList<>());

	    Set<String> imageFormats = new HashSet<>();
	    rootJson.get("imageFormats").forEach(node -> imageFormats.add(node.asText()));
	    Set<String> audioFormats = new HashSet<>();
	    rootJson.get("audioFormats").forEach(node -> audioFormats.add(node.asText()));
	    Set<String> textFormats = new HashSet<>();
	    rootJson.get("textFormats").forEach(node -> textFormats.add(node.asText()));
	    Set<String> videoFormats = new HashSet<>();
	    rootJson.get("videoFormats").forEach(node -> videoFormats.add(node.asText()));
	    Set<String> containerFormats = new HashSet<>();
	    rootJson.get("containerFormats").forEach(node -> containerFormats.add(node.asText()));


	    JsonNode allFormats = rootJson.get("allFormats");

	    for (JsonNode formatGroup : allFormats) {
	        String type = formatGroup.get("type").asText();
	        JsonNode formats = formatGroup.get("formats");

	        for (JsonNode format : formats) {
	            String name = format.get("name").asText();
	            JsonNode essences = format.get("essences");

	            if (essences.isArray() && essences.size() == 0) {
	                if (imageFormats.contains(name)) {
	                    result.get("imageFormats").add(name);
	                } else if (audioFormats.contains(name)) {
	                    result.get("audioFormats").add(name);
	                } else if (textFormats.contains(name)) {
	                    result.get("textFormats").add(name);
	                } else if (videoFormats.contains(name)) {
	                    result.get("videoFormats").add(name);
	                }
	                else if (containerFormats.contains(name)) {
	                    result.get("containerFormats").add(name);
	                }
	                
	            }
	            else {
	            	if (containerFormats.contains(name)) {
	                    result.get("containerFormats").add(name);
	                }

	            }
	            
	        }
	    }

	    return result;
	}
	
	
	public static boolean validateExcelTextExistsInSheet(
	        Map<String, Map<Integer, List<Object>>> excelData,
	        String sheetName,
	        List<String> requiredTexts
	) {
	    try {
	        Map<Integer, List<Object>> sheetData = excelData.get(sheetName);

	        if (sheetData == null) {
	            TLM.accessTLM().addReport(
	                    "[ERROR] Sheet not found: " + sheetName, 1
	            );
	            return false;
	        }

	        boolean finalStatus = true;

	        for (String expectedText : requiredTexts) {

	            boolean found = false;

	            // Normalize expected text
	            String expected = expectedText
	                    .replaceAll("\\s+", " ")
	                    .trim()
	                    .toLowerCase();

	            for (List<Object> row : sheetData.values()) {
	                for (Object cell : row) {

	                    if (cell == null) continue;

	                    String cellValue = cell.toString()
	                            .replaceAll("\\s+", " ")
	                            .trim()
	                            .toLowerCase();

	                    if (cellValue.contains(expected)) {
	                        found = true;
	                        break;
	                    }
	                }
	                if (found) break;
	            }

//	            TLM.accessTLM().addReport(
//	                    "Validation: Sheet [" + sheetName + "] contains text '" + expectedText + "'",
//	                    1, "EQ",
//	                    found ? 1 : 0,
//	                    1
//	            );

	            if (!found) finalStatus = false;
	        }

	        return finalStatus;

	    } catch (Exception e) {
	        TLM.accessTLM().addReport(
	                "[ERROR] validateExcelTextExistsInSheet(): " + e.getMessage(),
	                1
	        );
	        return false;
	    }
	}

//	public static boolean validateExcelColumnsInSheet(
//	        Map<String, Map<Integer, List<Object>>> excelData,
//	        String sheetName,
//	        List<String> requiredColumns
//	) {
//	    try {
//	    	
//	    	Set<String> sheetNames = excelData.keySet();
//
//	    	for (String sheet : sheetNames) {
//	    	    System.out.println("Sheet found: " + sheet);
//	    	}
//	        Map<Integer, List<Object>> sheetData = excelData.get(sheetName);
//
//	        if (sheetData == null) {
//	            TLM.accessTLM().addReport("[ERROR] Sheet not found: " + sheetName, 1);
//	            return false;
//	        }
//
//	        // Find header row
//	        List<Object> headerRow = null;
//	        for (List<Object> row : sheetData.values()) {
//	            for (Object cell : row) {
//	                if (cell != null && requiredColumns.contains(cell.toString().trim())) {
//	                    headerRow = row;
//	                    break;
//	                }
//	            }
//	            if (headerRow != null) break;
//	        }
//
//	        if (headerRow == null) {
//	            TLM.accessTLM().addReport("[ERROR] Header row not found in sheet: " + sheetName, 1);
//	            return false;
//	        }
//
//	        // Convert header
//	        List<String> headerList = new java.util.ArrayList<>();
//	        for (Object col : headerRow) headerList.add(col == null ? "" : col.toString().trim());
//
//	        boolean status = true;
//
//	        for (String col : requiredColumns) {
//	            boolean exists = headerList.contains(col);
//
//	            TLM.accessTLM().addReport(
//	                    "Validation: Sheet [" + sheetName + "] must contain '" + col + "'",
//	                    1, "EQ",
//	                    exists ? 1 : 0,
//	                    1
//	            );
//
//	            if (!exists) status = false;
//	        }
//
//	        return status;
//
//	    } catch (Exception e) {
//	        TLM.accessTLM().addReport("[ERROR] validateExcelColumnsInSheet(): " + e.getMessage(), 1);
//	        return false;
//	    }
//	}
	
	public static boolean validateExcelColumnsInSheet(
	        Map<String, Map<Integer, List<Object>>> excelData,
	        String sheetName,
	        List<String> requiredValues
	) {
	    try {
	        Map<Integer, List<Object>> sheetData = excelData.get(sheetName);

	        if (sheetData == null) {
	            TLM.accessTLM().addReport(
	                    "[ERROR] Sheet not found: " + sheetName, 1
	            );
	            return false;
	        }

	        /* =====================================================
	         * 1️⃣ TRY HEADER VALIDATION (STRICT)
	         * ===================================================== */
	        List<Object> headerRow = null;

	        List<String> knownHeaders = Arrays.asList(
	                "#", "Severity", "Type", "Synopsis", "Description"
	        );

	        for (List<Object> row : sheetData.values()) {

	            int headerMatchCount = 0;

	            for (Object cell : row) {
	                if (cell == null) continue;

	                String value = cell.toString().trim();
	                if (knownHeaders.contains(value)) {
	                    headerMatchCount++;
	                }
	            }

	            // 🔥 real header row must contain at least 2 known headers
	            if (headerMatchCount >= 2) {
	                headerRow = row;
	                break;
	            }
	        }

	        // ✅ HEADER MODE (OLD TEST CASES)
	        if (headerRow != null) {

	            List<String> headerList = new ArrayList<>();
	            for (Object col : headerRow) {
	                headerList.add(col == null ? "" : col.toString().trim());
	            }

	            boolean status = true;

	            for (String col : requiredValues) {
	                boolean exists = headerList.contains(col);
//
//	                TLM.accessTLM().addReport(
//	                        "Validation: Sheet [" + sheetName + "] must contain '" + col + "'",
//	                        1, "EQ",
//	                        exists ? 1 : 0,
//	                        1
//	                );

	                if (!exists) status = false;
	            }

	            return status;
	        }

	        /* =====================================================
	         * 2️⃣ FALLBACK → FULL SHEET TEXT SEARCH
	         * ===================================================== */
	        boolean finalStatus = true;

	        for (String expectedText : requiredValues) {

	            boolean found = false;
	            String expected = normalize(expectedText);

	            for (List<Object> row : sheetData.values()) {
	                for (Object cell : row) {
	                    if (cell == null) continue;

	                    String cellValue = normalize(cell.toString());
	                    if (cellValue.contains(expected)) {
	                        found = true;
	                        break;
	                    }
	                }
	                if (found) break;
	            }

	            TLM.accessTLM().addReport(
	                    "Validation: Sheet [" + sheetName + "] contains text '" + expectedText + "'",
	                    1, "EQ",
	                    found ? 1 : 0,
	                    1
	            );

	            if (!found) finalStatus = false;
	        }

	        return finalStatus;

	    } catch (Exception e) {
	        TLM.accessTLM().addReport(
	                "[ERROR] validateExcelColumnsInSheet(): " + e.getMessage(),
	                1
	        );
	        return false;
	    }
	}

	private static String normalize(String value) {
	    return value
	            .replaceAll("\\s+", " ")
	            .trim()
	            .toLowerCase();
	}


	public static String validateJsonFileKeyExists(String jsonFilePath, String key) {
		 String value = null;
	    try {
	        // --- Read JSON file ---
	        StringBuilder sb = new StringBuilder();
	        try (BufferedReader br = new BufferedReader(new FileReader(jsonFilePath))) {
	            String line;
	            while ((line = br.readLine()) != null) {
	                sb.append(line);
	            }
	        }

	        String jsonString = sb.toString();

	        value = ParseObject.getKeyValueFromJson(jsonString, key);
	        return value;

	    } catch (Exception e) {
	        TLM.accessTLM().addReport(
	                "[ERROR] validateJsonKeyExists(): " + e.getMessage(),
	                1
	        );
	        return value;
	    }
	}



	
	
	
}
