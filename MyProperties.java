package com.ebac.modulo18;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class MyProperties {
    public static void main(String[] args) throws IOException {
        Properties myProperties = new Properties();
        myProperties.setProperty("Nombre", "Alejandro");
        myProperties.setProperty("Edad", "28");
        myProperties.setProperty("Hobby", "Leer");
        myProperties.setProperty("Trabajo", "IT");
        myProperties.storeToXML(new FileOutputStream("archivo.xml"), "My config");
        Properties valorDesdeXML = new Properties();
        valorDesdeXML.loadFromXML(new FileInputStream("archivo.xml"));
        System.out.println(valorDesdeXML);
    }
}
