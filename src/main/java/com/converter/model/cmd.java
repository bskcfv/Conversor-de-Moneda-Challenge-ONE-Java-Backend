package com.converter.model;

import java.util.Scanner;

public class cmd {

    private String Menu = """
            
            Conversor de Monedas:

            1. Dolar -> Peso Argentino
            2. Peso Argentino -> Dolar
            3. Dolar -> Real Brasileno
            4. Real Brasileno -> Dolar
            5. Dolar -> Peso Colombiano
            6. Peso Colombiano -> Dolar
            7. Salir

            Elija Una Opcion Valida:

            """;

    public String getMenu() {
        return Menu;
    }

    public void resultMessage(String from, String to, Double amount, Double value){
        System.out.printf(" %f %s equivalen a %f %s ", amount, from, value, to);
    }


    public void menu(){

        Scanner teclado = new Scanner(System.in);
        converter converter = new converter();
        Double amount;
        Double value;
        Integer option = 0;

        while (option != 7) {
            
        System.out.println(getMenu());

        option = Integer.valueOf(teclado.nextLine());

            switch (option) {
                case 1:
                    System.out.println("Escriba el monto: ");
                    amount = Double.valueOf(teclado.nextLine());
                    value = converter.convertidor(amount, "USD", "ARS");
                    resultMessage("USD", "ARL", amount, value);
                    break;
                case 2:
                    System.out.println("Escriba el monto: ");
                    amount = Double.valueOf(teclado.nextLine());
                    value = converter.convertidor(amount, "ARS", "USD");
                    resultMessage("ARL", "USD", amount, value);
                    break;
                case 3:
                    System.out.println("Escriba el monto: ");
                    amount = Double.valueOf(teclado.nextLine());
                    value = converter.convertidor(amount, "USD", "BRL");
                    resultMessage("USD", "BRL", amount, value);
                    break;
                case 4:
                    System.out.println("Escriba el monto: ");
                    amount = Double.valueOf(teclado.nextLine());
                    value = converter.convertidor(amount, "BRL", "USD");
                    resultMessage("BRL", "USD", amount, value);
                    break;
                case 5:
                    System.out.println("Escriba el monto: ");
                    amount = Double.valueOf(teclado.nextLine());
                    value = converter.convertidor(amount, "USD", "COP");
                    resultMessage("USD", "COP", amount, value);
                    break;
                case 6:
                    System.out.println("Escriba el monto: ");
                    amount = Double.valueOf(teclado.nextLine());
                    value = converter.convertidor(amount, "COP", "USD");
                    resultMessage("COP", "USD", amount, value);
                    break;
                case 7:
                    System.out.println("Hasta Luego");
                    teclado.close();
                    break;
            
                default:
                    System.out.println("Número No Valido");
            }
            
        }

    }
}
