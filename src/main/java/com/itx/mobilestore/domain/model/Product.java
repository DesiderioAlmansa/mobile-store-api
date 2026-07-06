package com.itx.mobilestore.domain.model;

import java.util.List;

public class Product {
    private final String id;
    private final String brand;
    private final String model;
    private final double price;
    private final String imageUrl;
    private final String cpu;
    private final String ram;
    private final String os;
    private final String displayResolution;
    private final String battery;
    private final String cameras;
    private final String dimensions;
    private final String weight;
    private final List<ProductOption> storageOptions;
    private final List<ProductOption> colorOptions;

    public Product(String id, String brand, String model, double price, String imageUrl,
                   String cpu, String ram, String os, String displayResolution,
                   String battery, String cameras, String dimensions, String weight,
                   List<ProductOption> storageOptions, List<ProductOption> colorOptions) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.imageUrl = imageUrl;
        this.cpu = cpu;
        this.ram = ram;
        this.os = os;
        this.displayResolution = displayResolution;
        this.battery = battery;
        this.cameras = cameras;
        this.dimensions = dimensions;
        this.weight = weight;
        this.storageOptions = storageOptions;
        this.colorOptions = colorOptions;
    }

    // getters
    public String getId() { return id; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getPrice() { return price; }
    public String getImageUrl() { return imageUrl; }
    public String getCpu() { return cpu; }
    public String getRam() { return ram; }
    public String getOs() { return os; }
    public String getDisplayResolution() { return displayResolution; }
    public String getBattery() { return battery; }
    public String getCameras() { return cameras; }
    public String getDimensions() { return dimensions; }
    public String getWeight() { return weight; }
    public List<ProductOption> getStorageOptions() { return storageOptions; }
    public List<ProductOption> getColorOptions() { return colorOptions; }
}