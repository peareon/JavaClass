package com.ebac.modulo18;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;

public class MyHashTable {
    public static void main(String[] args) {
        Hashtable<String, Object> myHashTable = new Hashtable<>();
        myHashTable.put("Escritores", new ArrayList<String>(List.of("Cortázar", "Bombal", "Borges", "Vargas Llosa", "Paz", "Cristina Rivera")));
        myHashTable.put("Pintores", new ArrayList<>(List.of("Goya", "Carrington", "Maria Izquierdo", "Saturnino Herrán")));
        myHashTable.put("Obras de teatro", new ArrayList<>(List.of("Antígona", "Hamlet", "Romeo y Julieta")));
        System.out.println(myHashTable.get("Escritores"));
        System.out.println(myHashTable);
        myHashTable.remove("Obras de teatro");
        System.out.println(myHashTable);
        System.out.println(myHashTable.elements());
        System.out.println(myHashTable.keys());
    }
}
