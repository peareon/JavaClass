package com.ebac.modulo18;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MyHashMap {
    public static void main(String[] args) {
        HashMap<String, Object> myHashMap = new HashMap();
        myHashMap.put("Escritores", new ArrayList<String>(List.of("Cortázar", "Bombal", "Borges", "Vargas Llosa", "Paz", "Cristina Rivera")));
        myHashMap.put("Pintores", new ArrayList<>(List.of("Goya", "Carrington", "Maria Izquierdo", "Saturnino Herrán")));
        myHashMap.put("Obras de teatro", new ArrayList<>(List.of("Antígona", "Hamlet", "Romeo y Julieta")));
        System.out.println(myHashMap.get("Escritores"));
        System.out.println(myHashMap);
        myHashMap.remove("Obras de teatro");
        System.out.println(myHashMap);
        System.out.println(myHashMap.size());
        System.out.println(myHashMap.keySet());
        System.out.println(myHashMap.values());
        System.out.println(myHashMap.entrySet());

    }
}
