package com.converter.model;

import java.util.Scanner;

public class cmd {

    private String Menu = """
            
            Conversor de Monedas:

            1. Elegir por tu cuenta
            2. Dolar -> Peso Colombiano
            3. Peso Colombiano -> Dolar
            5. Guardar Historial
            4. Ver Historial
            5. Salir

            Elija Una Opcion Valida:

            """;

    public String getMenu() {
        return Menu;
    }

    public void resultMessage(String from, String to, Double amount, Double value){
        System.out.printf(" %f %s equivalen a %f %s ", amount, from, value, to);
    }

    public void badgesSelected(Scanner teclado, converter converter){

        try {    

            //Proceso de Seleccion de Monedas
            System.out.println("Escriba la Moneda Base: ");
            String from = String.valueOf(teclado.nextLine());

            System.out.println("Escriba la Moneda Resultante: ");
            String to = String.valueOf(teclado.nextLine());

            //Proceso de Escritura del Monto
            System.out.println("Escriba el monto: ");
            Double amount = Double.valueOf(teclado.nextLine());

            //Proceso de Conversion
            Double value = converter.convertidor(amount, from.toUpperCase(), to.toUpperCase());

            //Enviar por CMD Resultado de la operacion
            resultMessage(from, to, amount, value);

        } catch (Exception e) {
            System.out.println("Porfavor Intente de nuevo: " + e.getMessage());
        }
    }


    public void menu(){

        Scanner teclado = new Scanner(System.in);
        converter converter = new converter();
        Double amount;
        Double value;
        Integer option = 0;

        while (option != 5) {
            
        System.out.println(getMenu());

        option = Integer.valueOf(teclado.nextLine());

            switch (option) {
                case 1:
                    badgesSelected(teclado, converter);
                    break;
                case 2:
                    System.out.println("Escriba el monto: ");
                    amount = Double.valueOf(teclado.nextLine());
                    value = converter.convertidor(amount, "USD", "COP");
                    resultMessage("USD", "COP", amount, value);
                    break;
                case 3:
                    System.out.println("Escriba el monto: ");
                    amount = Double.valueOf(teclado.nextLine());
                    value = converter.convertidor(amount, "COP", "USD");
                    resultMessage("COP", "USD", amount, value);
                    break;
                case 4:
                    printer printer = new printer();
                    printer.showJson();
                    break;
                case 5:
                    System.out.println("Hasta Luego");
                    teclado.close();
                    break;
            
                default:
                    System.out.println("Número No Valido");
            }
            
        }

    }
}
