package com.ebac.modulo18;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class MyTreeMap {
    public static void main(String[] args) {
        TreeMap<String, Object> myHashMap = new TreeMap<>();
        myHashMap.put("Escritores", new ArrayList<>(List.of("Cortázar", "Bombal", "Borges", "Vargas Llosa", "Paz", "Cristina Rivera")));
        myHashMap.put("Pintores", new ArrayList<>(List.of("Goya", "Carrington", "Maria Izquierdo", "Saturnino Herrán")));
        myHashMap.put("Obras de teatro", new ArrayList<>(List.of("Antígona", "Hamlet", "Romeo y Julieta")));
        myHashMap.putIfAbsent("Escultores", new ArrayList<>(List.of("Jorge Marín", "Carlos Vivar", "Teresa Margolles")));
        System.out.println(myHashMap.get("Escritores"));
        myHashMap.putIfAbsent("Escultores", new ArrayList<>(List.of("Jorge Marín", "Carlos Vivar", "Teresa Margolles")));
        System.out.println(myHashMap);
        myHashMap.remove("Obras de teatro");
        System.out.println(myHashMap);
        System.out.println(myHashMap.size());
        System.out.println(myHashMap.keySet());
        System.out.println(myHashMap.values());
        System.out.println(myHashMap.entrySet());
    }
}
