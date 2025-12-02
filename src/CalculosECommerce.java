package LabFuncionesJava;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.util.Scanner;

public class CalculosECommerce {

    public static boolean validarPeso(double peso){
       return peso>0 && peso<=50;
    }

    public static double solicitarPeso(){
        Scanner scanner = new Scanner(System.in);
        double peso;
        do{
            System.out.println("Ingrese el peso, recuerde el valor debe estar en el rango de 0 a 50Kg: " );
            peso = scanner.nextInt();
        }while(!validarPeso(peso));
        return peso;
    }

    public static int calcularTarifaBase(double peso){
        if (peso<=1){
            return (int) 5;
        } else if (peso <=5){
            return (int) 10;
        } else if (peso<=20) {
            return (int) 20;
        }else{
            return (int) 50;
        }
    }

    public static int calcularRecargoDistancia(int distancia){
        if (distancia<10){
            return (int) 0;
        } else if (distancia <50){
            return (int) 5;
        } else if (distancia<200) {
            return (int) 15;
        }else{
            return (int) 30;
        }
    }

    public static int calcularRecargoTipo(String tipo){
        switch (tipo){
            case "1":
                return 0;
            case "2":
                return 15;
            case "3":
                return 30;
            default:
                return -1;
        }
    }

    public static String solicitarTipo() {
        Scanner scanner = new Scanner(System.in);
        String tipo;
        int recargo;
        do {
            System.out.println("Seleccione un tipo de envío: ");
            System.out.println("1. Normal");
            System.out.println("2. Express");
            System.out.println("3. Prioritario");
            tipo = scanner.nextLine();
            recargo = calcularRecargoTipo(tipo);
        } while (recargo == -1);
        return tipo;
    }

    public static String nombreTipo(String tipo){
        if (tipo.equals("1")){
            return "Normal";
        }else if (tipo.equals("2")){
            return "Express";
        }else {
            return "Prioritario";
        }
    }

    public static String guiones(){
        String guion = "";
        for (int i = 0; i < 15; i++) {
            guion += "-";
        }
        return guion;
    }

    public static String generarResumen(double peso, double distancia, String tipo) {
        String resumen="";
        resumen+=guiones();
        resumen+="RESUMEN";
        resumen+=guiones()+"\n";
        resumen+="Datos Registrados: \n";
        resumen+="Peso Válido       : "+peso+"Kg\n";
        resumen+="Distancia         : "+distancia+"Km\n";
        resumen+="Tipo              : "+nombreTipo(tipo)+"\n\n";
        resumen+="Liquidación: \n";
        resumen+="Tarifa Base       : USD "+calcularTarifaBase(peso)+"\n";
        resumen+="Recargo Distancia : USD "+calcularRecargoDistancia((int)distancia)+"\n";
        resumen+="Recargo Tipo Envío: USD "+calcularRecargoTipo(tipo)+"\n";
        resumen+="Total envío       : USD "+(calcularTarifaBase(peso)+calcularRecargoDistancia((int) distancia)+calcularRecargoTipo(tipo))+"\n";
        resumen+=guiones();
        resumen+=" F I N ";
        resumen+=guiones();
        return resumen;
    }
}
