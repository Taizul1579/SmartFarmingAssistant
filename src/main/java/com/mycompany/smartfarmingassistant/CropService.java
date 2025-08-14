
package com.mycompany.smartfarmingassistant;
public abstract class CropService {
    protected CropDatabase database;

    public CropService(CropDatabase database) {
        this.database = database;
    }

    public abstract String findCropInfo(String cropName);
}