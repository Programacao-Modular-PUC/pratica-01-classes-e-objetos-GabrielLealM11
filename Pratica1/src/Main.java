/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author 1447250
 */
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Digite o primeiro cateto: ");
        double c1 = scanner.nextDouble();
        
        System.out.println("Digite o segundo cateto: ");
        double c2 = scanner.nextDouble();
        
        TrianguloRetangulo triangulo = new TrianguloRetangulo(c1, c2);
        
        double hipotenusa = triangulo.calculaHipotenusa();
        double area = triangulo.calculaArea();
        
        System.out.println("Hipotenusa = " + hipotenusa);
        System.out.println("Área do triangulo = " + area);
        
        scanner.close();
    }
}
