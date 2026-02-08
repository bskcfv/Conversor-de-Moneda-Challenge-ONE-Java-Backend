package com.converter.model;

import java.util.ArrayList;
import java.util.List;

public class codes {

    //Lista que contiene listas que contienen Strings
    private List<List<String>> supported_codes;

    public codes( List<List<String>> supported_codes){
        this.supported_codes = supported_codes;
    }
    
    public List<List<String>> getSupported_codes() {
        return supported_codes;
    }

    //Objetivo -> Retornar Lista Simple
    public List<String> availableCodes(){
        //Declarar Lista
        List<String> receptor = new ArrayList<>();

        //Recorrer Lista de Lista de Strings
        //Así Obtener solo Los Strings
        for(List<String> codes : getSupported_codes()){
            //Agregar a la Lista que será retornada, los codes necesarios
            receptor.add(codes.get(0));
        }
        //Retornar Lista de String Simple
        return receptor;
    }
}
