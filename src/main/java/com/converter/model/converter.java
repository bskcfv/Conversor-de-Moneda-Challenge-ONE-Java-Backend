package com.converter.model;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.converter.exception.cashException;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class converter {

    private String url;
    //Lista que va a contener monedas Disponibles
    private List<String> Cash = new ArrayList<>();

    private Gson gson = new GsonBuilder()
                            .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                            .create();

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Gson getGson() {
        return gson;
    }

    public void setCash(List<String> cash) {
        this.Cash = cash;
    }

    public List<String> getCash() {
        return Cash;
    }

    //Objetivo -> Obtener Monedas Disponibles Segun la API
    public void catchCodes(){
        
        //Modificamos el Url Necesario
        setUrl("https://v6.exchangerate-api.com/v6/07119e44d4beca5fa8c609c8/codes");

        //Instanciamos Objeto Cliente para Request
        HttpClient client = HttpClient.newHttpClient();
        //Declarar Nueva Request
        HttpRequest request = HttpRequest.newBuilder()
                                        //Obtencion de Url con un getter
                                        .uri(URI.create(getUrl()))
                                        .build();
        try {
            //Obtener Response
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            //Obtener Body del Response
            String json = response.body();
            //Procesar tipo de Dato
            //Instanciar Objeto GSON
            Gson gson = getGson();
            //Convertir JSON en un Objeto para recibir Codigos de Monedas
            codes codes = gson.fromJson(json, codes.class);
            //Procesar datos de List<List<String>> a List<String> dentro del Array Cash
            setCash(codes.availableCodes());
            
        } catch (Exception e) {
            throw new RuntimeException("Error en la Solicitud: " + e.getMessage());
        }
    }

    //Objetivo -> Verificar que los Codes de Monedas que escriben los Usuarios esten Disponibles.
    public Boolean verifyItems(String firstMoney, String secondMoney){
        
        //Obtener Monedas Disponibles Sí no ha sido consultado Previamente
        //Objetivo -> No Consumir Requests Innecesariamente
        if(getCash().isEmpty()) catchCodes();
        
        //Instanciar Monedas Disponibles
        List<String> moneyList = getCash();
        //Verificar Solicitud
        try {
            //Verificar Si alguna de las dos busquedas retorna false
            if(!moneyList.contains(firstMoney) || !moneyList.contains(secondMoney)){
                //Será enviado un false
                return false;
            }
            //Si ha logrado pasar la verificacion, significa que todo es correcto
            return true;

        } catch (Exception e) {
            throw new RuntimeException("Error improvisto: " + e.getMessage());
        }
        
    }
    
    /* OBJETIVO ->  REGISTRAR DATO EN EL DOC JSON */
    public void resultRegister(Double amount, Mount result, String from, String to){

        //Crear Objeto que guarde el historial en base a los datos Solicitados
        history history = new history(amount, result.conversion_result(), from, to, LocalDateTime.now().toString());
        //Declarar Objeto capaz de crear el json
        printer imprimir = new printer();
        //Agregar Record en el doc Json
        imprimir.addRecord(history);

    }

    //Objetivo -> Recibir Datos del Cliente y realizar Conversion de Monedas
    public Double convertidor(Double amount, String from, String to){

        //Verificar Monedas Solicitadas
        Boolean next = verifyItems(from, to);
        if(!next) throw new cashException(
            """        
            Moneda No Permitida.
            Verifique el tipo de monedas Disponibles: \n
            """ + getCash()
        );
        //Inicializamos la url con un setter
        setUrl("https://v6.exchangerate-api.com/v6/07119e44d4beca5fa8c609c8/pair" + "/" + from  + "/" + to + "/" + amount);
        //Instanciamos Objeto Cliente para Request
        HttpClient client = HttpClient.newHttpClient();
        //Declarar Request
        HttpRequest request = HttpRequest.newBuilder()
                                        //Obtencion de Url con un getter
                                        .uri(URI.create(getUrl()))
                                        .build();
        try {
            //Obtener Response
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            //Obtener Body del Response
            String json = response.body();
            //Procesar tipo de Dato
            //Instanciar Objeto GSON
            Gson gson = getGson();
            //Convertir JSON en un Objeto
            Mount result = gson.fromJson(json, Mount.class);
            //Registrar Conversion en el documento Json
            resultRegister(amount, result, from, to);
            //Retornar Resultado
            return result.conversion_result();

        } catch (Exception e) {
            throw new RuntimeException("Error en la Solicitud: " + e.getMessage());
        }
        
    }
}
