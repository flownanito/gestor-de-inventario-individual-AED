package com.nexus7.model;

/**
 * [AI GENERATED]
 * Repositorio: Nexus-7 Galactic Arsenal
 * Propósito: Modelo de datos para componentes astronómicos/robóticos.
 */
public class AstroComponent {
    private String id;
    private String name;
    private String category;
    private String manufacturer;
    private int powerLevel;
    private String status;
    private String description;

    public AstroComponent() {}

    public AstroComponent(String id, String name, String category, String manufacturer, int powerLevel, String status, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.manufacturer = manufacturer;
        this.powerLevel = powerLevel;
        this.status = status;
        this.description = description;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public int getPowerLevel() { return powerLevel; }
    public void setPowerLevel(int powerLevel) { this.powerLevel = powerLevel; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return name + " (" + id + ")";
    }
}
