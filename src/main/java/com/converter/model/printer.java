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


    //Objetivo -> Retornar los Datos Contenidos en el Documento Json en Formato String
    public String searchDocJson(){

        try {
        
            //Obtener Directorio del Documento Json
            Path path = Paths.get("data");
            //Si no existe, crear el directorio
            if(path == null) new File("data").mkdir();
            //Buscar Documento Json dentro del Directorio
            path = Paths.get("data", "doc.json");
            //Enviar Datos en formato String
            return Files.readString(path);

        } catch (Exception e) {
            System.out.println("Some Problem at searchDocJson.printer: " + e.getMessage());
            return "Fail searching that DocJson";
        }
    }

    //Objetivo -> Retornar Array Con los Registros Contenidos en el Documento Json
    public List<history> readJson(){

        try {

            //Declarar GSON
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            //Obtener Datos del Documento Json en Formato String
            String json = searchDocJson();

            /*
                Java en Momento de Ejecucion No diferencia el tipo de Dato en Listas.
                Para Manipular Correctamente el GSON, 
                se requiere saber con exactitud que tipo de Dato se va Convertir,
                en este caso List<history>.

                new TypeToken<tipo_de_dato> -> Clase Gson que captura tipos de Datos.
                Los {} Son importantes, Sin ellos no detecta el tipo de dato.
            */

            Type type = new TypeToken<List<history>>(){}.getType();
            //Generar Lista del Historial de Registro de COnversiones
            List<history> records = gson.fromJson(json, type);
            //Retornar Lista con Registros, o una lista vacia al no poseer datos.
            return records != null ? records : new ArrayList<>();

        } catch (Exception e) {
            System.out.println("Error al leer archivo: " + e.getMessage() + "Line: " + e.getLocalizedMessage());
            return new ArrayList<>();
        }
    }

    //Objetivo -> Agregar Nuevo Registro al Array de Historial y Actualizar Documento Json
    public void addRecord(history record){

        try {

            //Obtener Lista de Historial de Registros
            List<history> records = readJson();
            //Agregar Nuevo Registro
            records.add(record); 
            //Actualizar Documento Json
            writeJson(records);

        } catch (Exception e) {
            System.out.println("Some Error at addRecord.printer: " + e.getMessage());
        }
    }

    //Objetivo -> Escribir dentro del Documento Json
    public void writeJson(List<history> records){

        try {

            //Declarar Variable GSON
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            //Declarar Archivo que se va a trabajar
            FileWriter docJson = new FileWriter("data/doc.json");
            //Escribir en el docJson los registros de Conversiones de Monedas
            docJson.write(gson.toJson(records));
            //Cerrar Documento
            docJson.close();
            
        } catch (Exception e) {
            System.out.println("Error al exportar archivo: " + e.getMessage());
        }
    }

    //Objetivo -> Mostrar En CMD Lectura del Documento JSON
    public void showJson(){

        try {
            
            //Declarar Variable GSON
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            //Obtener Datos del Documento Json en Formato String
            String json = searchDocJson();
            //Capturar Tipo de Dato (List<history>) a Convertir por el GSON
            Type type = new TypeToken<List<history>>(){}.getType();
            //Generar Lista del Historial de Registro de COnversiones
            List<history> records = gson.fromJson(json, type);
            //Presentacion de Datos
            System.out.println("*** HISTORIAL REGISTROS ***");
            //Recorrer Datos del Historial
            for(history r : records){
                System.out.println(r.toString() + "\n");
            }
            System.out.println("**************************");

        } catch (Exception e) {
            System.out.println("Error al leer archivo: " + e.getMessage() + "\nLine: " + e.getLocalizedMessage());
        }
    }

}
