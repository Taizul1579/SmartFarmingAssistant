
package com.mycompany.smartfarmingassistant;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CropDatabase db = new CropDatabase();
        CropService service = new HybridCropService(db);

        System.out.print("Enter crop name: ");
        String cropName = scanner.nextLine();

        String info = service.findCropInfo(cropName);
        System.out.println("\nDetails for '" + cropName + "':");
        System.out.println(info);
    }
}