package LabFuncionesJava;

import java.util.Scanner;

import static LabFuncionesJava.CalculosECommerce.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double peso = solicitarPeso();
        System.out.println("Ingrese la distancia en Km: ");
        int distancia = scanner.nextInt();
        String tipo = solicitarTipo();
        String resumen = generarResumen(peso, distancia,tipo);
        System.out.println(resumen);
    }
}