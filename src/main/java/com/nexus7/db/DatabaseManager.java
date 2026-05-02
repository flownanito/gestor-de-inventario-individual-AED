package com.nexus7.db;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.nexus7.model.AstroComponent;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * [AI GENERATED]
 * Repositorio: Nexus-7 Galactic Arsenal
 * Propósito: Gestor de persistencia en un único archivo JSON utilizando Gson.
 */
public class DatabaseManager {
    private static final String FILE_PATH = "inventory.json";
    private final Gson gson;
    private List<AstroComponent> components;

    public DatabaseManager() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        this.components = loadData();
    }

    /**
     * Carga los datos desde el archivo JSON.
     * Si el archivo no existe, inicializa una lista vacía.
     */
    private List<AstroComponent> loadData() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(file)) {
            Type listType = new TypeToken<ArrayList<AstroComponent>>() {}.getType();
            List<AstroComponent> data = gson.fromJson(reader, listType);
            return data != null ? data : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Error al cargar la base de datos: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Guarda la lista actual en el archivo JSON.
     */
    public void saveData() {
        try (Writer writer = new FileWriter(FILE_PATH)) {
            gson.toJson(components, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar la base de datos: " + e.getMessage());
        }
    }

    public List<AstroComponent> getAll() {
        return new ArrayList<>(components);
    }

    public void add(AstroComponent component) {
        components.add(component);
        saveData();
    }

    public boolean update(AstroComponent updatedComponent) {
        for (int i = 0; i < components.size(); i++) {
            if (components.get(i).getId().equals(updatedComponent.getId())) {
                components.set(i, updatedComponent);
                saveData();
                return true;
            }
        }
        return false;
    }

    public boolean delete(String id) {
        boolean removed = components.removeIf(c -> c.getId().equals(id));
        if (removed) {
            saveData();
        }
        return removed;
    }

    public List<AstroComponent> search(String query) {
        String lowerQuery = query.toLowerCase();
        return components.stream()
                .filter(c -> c.getName().toLowerCase().contains(lowerQuery) || 
                             c.getCategory().toLowerCase().contains(lowerQuery) ||
                             c.getId().toLowerCase().contains(lowerQuery))
                .toList();
    }

    /**
     * Importa datos desde un archivo externo y los guarda en el JSON principal.
     */
    public boolean importFromFile(File externalFile) {
        try (Reader reader = new FileReader(externalFile)) {
            Type listType = new TypeToken<ArrayList<AstroComponent>>() {}.getType();
            List<AstroComponent> newData = gson.fromJson(reader, listType);
            if (newData != null) {
                for (AstroComponent newComp : newData) {
                    // Si el ID ya existe, lo actualizamos, si no, lo añadimos
                    boolean found = false;
                    for (int i = 0; i < components.size(); i++) {
                        if (components.get(i).getId().equals(newComp.getId())) {
                            components.set(i, newComp);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        components.add(newComp);
                    }
                }
                saveData();
                return true;
            }
        } catch (Exception e) {
            System.err.println("Error al importar archivo: " + e.getMessage());
        }
        return false;
    }
}
