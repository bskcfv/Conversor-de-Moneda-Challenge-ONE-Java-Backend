package com.converter.model;

public class history {
    private Double amount;
    private Double result;
    private String fromCode;
    private String toCode;
    private String convertAt;


    public history(Double amount, Double result, String fromCode, String toCode, String convertAt){
        this.amount = amount;
        this.result = result;
        this.fromCode = fromCode;
        this.toCode = toCode;
        this.convertAt = convertAt;
    }

    public Double getAmount() {
        return amount;
    }

    public String getConvertAt() {
        return convertAt;
    }

    public String getFromCode() {
        return fromCode;
    }

    public Double getResult() {
        return result;
    }

    public String getToCode() {
        return toCode;
    }


    /*Arreglar return, falta detallar lo presentado en el CMD */

    @Override
    public String toString() {
        return "Fecha: " + convertAt + " Monto: " + this.amount + " From: " + fromCode + " To: " + toCode;
    }
}
