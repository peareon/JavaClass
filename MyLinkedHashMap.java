package com.ebac.modulo18;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class MyLinkedHashMap {
    public static void main(String[] args) {
        LinkedHashMap<String, Object> myLinkedHashMap = new LinkedHashMap<>();
        myLinkedHashMap.put("Escritores", new ArrayList<String>(List.of("Cortázar", "Bombal", "Borges", "Vargas Llosa", "Paz", "Cristina Rivera")));
        myLinkedHashMap.put("Pintores", new ArrayList<>(List.of("Goya", "Carrington", "Maria Izquierdo", "Saturnino Herrán")));
        myLinkedHashMap.put("Obras de teatro", new ArrayList<>(List.of("Antígona", "Hamlet", "Romeo y Julieta")));
        System.out.println(myLinkedHashMap.get("Escritores"));
        System.out.println(myLinkedHashMap);
        myLinkedHashMap.remove("Obras de teatro");
        System.out.println(myLinkedHashMap);
        System.out.println(myLinkedHashMap.size());
        System.out.println(myLinkedHashMap.keySet());
        System.out.println(myLinkedHashMap.values());
        System.out.println(myLinkedHashMap.entrySet());
    }
}
