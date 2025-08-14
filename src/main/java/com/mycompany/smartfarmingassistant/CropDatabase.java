
package com.mycompany.smartfarmingassistant;
import java.util.HashMap;
import java.util.Map;

public class CropDatabase {
    private Map<String, String> crops = new HashMap<>();

    public CropDatabase() {
        crops.put("rice", "Grows in wet season, needs clay soil, high water supply.");
        crops.put("wheat", "Grows in winter, needs loamy soil, moderate water.");
        crops.put("potato", "Grows in cool season, sandy soil preferred.");
    }

    public String getCropInfo(String cropName) {
        return crops.get(cropName.toLowerCase());
    }

    public void addCrop(Crop crop) {
        crops.put(crop.getName().toLowerCase(), crop.getDescription());
    }
}