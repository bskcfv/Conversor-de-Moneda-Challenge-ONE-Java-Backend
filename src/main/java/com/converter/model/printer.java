package com.converter.model;


import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.lang.reflect.Type;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

public class printer {

    public void generateJson(List<history> records){

        try {
            //Declarar Variable GSON
            Gson gson = new GsonBuilder().setPrettyPrinting().create();

            //Apuntar al directorio "data"
            File directory = new File("data");
            //Asegurar su Existencia, Si no existe, crear el directorio
            if(!directory.exists()) directory.mkdir();


            List<String> docs = new ArrayList<>();

            for(File doc : directory.listFiles()){
                //Si no es el archivo que se requiere, saltar iteracion
                if(doc.getName() != "doc.json"){
                    continue;
                }
                //Agregar el archivo correspondiente
                docs.add(doc.getName());
            }

            if(!docs.contains("doc.json")){     
                //Declarar Archivo que se va a trabajar
                FileWriter docJson = new FileWriter("data/doc.json");
                //Escribir en el docJson los registros de Conversiones de Monedas
                docJson.write(gson.toJson(records));
                //Cerrar Documento
                docJson.close();
            }else{    
                //Declarar Archivo que se va a trabajar
                FileWriter docJson = new FileWriter("data/doc.json", true);
                //Escribir en el docJson los registros de Conversiones de Monedas
                docJson.write(gson.toJson(records));
                //Cerrar Documento
                docJson.close();
            }
            
        } catch (Exception e) {
            System.out.println("Error al exportar archivo: " + e.getMessage());
        }
    }

    public void showJson(){
        try {
            //Declarar Variable GSON
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            //Obtener path del archivo
            Path path = Paths.get("data", "doc.json");
            //Leer Datos del Archivo 
            String json = Files.readString(path);

            Type type = new TypeToken<List<history>>(){}.getType();

            List<history> record = gson.fromJson(json, type);

            for(history r : record){
                System.out.println(r.toString());
            }

        } catch (Exception e) {
            System.out.println("Error al leer archivo: " + e.getMessage() + "Line: " + e.getLocalizedMessage());
        }

        
    }

}
