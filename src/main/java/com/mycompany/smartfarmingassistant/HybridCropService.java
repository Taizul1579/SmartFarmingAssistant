
package com.mycompany.smartfarmingassistant;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;

public class HybridCropService extends CropService {

    public HybridCropService(CropDatabase database) {
        super(database);
    }

    @Override
    public String findCropInfo(String cropName) {
        String info = database.getCropInfo(cropName);

        if (info != null) {
            return info; // Local result
        } else {
            // Online Wikipedia fetch
            String wikiInfo = fetchFromWikipedia(cropName);
            if (wikiInfo != null) {
                // Cache in local database
                database.addCrop(new Crop(cropName, wikiInfo));
                return wikiInfo;
            } else {
                return "No information found for '" + cropName + "'";
            }
        }
    }

    private String fetchFromWikipedia(String cropName) {
        try {
            String term = URLEncoder.encode(cropName.trim(), StandardCharsets.UTF_8);
            String apiUrl = "https://en.wikipedia.org/api/rest_v1/page/summary/" + term;

            HttpURLConnection conn = (HttpURLConnection) new URL(apiUrl).openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("User-Agent", "CropInfoApp/1.0");

            int code = conn.getResponseCode();
            if (code != 200) return null;

            try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
                StringBuilder sb = new StringBuilder();
                for (String line; (line = br.readLine()) != null; ) sb.append(line);
                JSONObject json = new JSONObject(sb.toString());
                return json.optString("extract", null);
            }

        } catch (Exception e) {
            return null;
        }
    }
}