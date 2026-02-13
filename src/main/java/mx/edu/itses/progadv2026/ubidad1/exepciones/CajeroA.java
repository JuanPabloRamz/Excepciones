/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.progadv2026.ubidad1.exepciones;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Ramir
 */
public class CajeroA {
    public static void main(String[] args) throws SaldoInsuficiente {
        Scanner sc = new Scanner(System.in);
        double saldoInicial;
        double montoRetiro;
        try{
            System.out.println("Ingrese el saldo inicial :) : ");
            saldoInicial = sc.nextDouble();
            
            System.out.println("Ingres el monto a retirar $ : ");
            montoRetiro= sc.nextDouble();
            
            if(montoRetiro>saldoInicial){
                throw new SaldoInsuficiente("Error.. saldo insuficiente :( ");
            }
            if(montoRetiro<=0){
                throw new IllegalArgumentException("Error.. la cantidad a retirar debe ser mayor a 0");
                
            }
            double saldoFinal = saldoInicial-montoRetiro;
            System.out.println("Retiro completado, su saldo actual es de: " + saldoFinal);
            
            
           
          }catch(InputMismatchException e){
            System.out.println("Error debe de ingresar un valor numerico");
        }finally{
            sc.close();
        }
    }
    

}
