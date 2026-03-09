/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Gabriel Leal
 */
import java.util.Scanner;

public class MainPessoa {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Sobrenome: ");
        String sobrenome = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = scanner.nextInt();

        System.out.print("Altura (em metros): ");
        double altura = scanner.nextDouble();

        System.out.print("Peso (kg): ");
        double peso = scanner.nextDouble();

        Pessoa pessoa = new Pessoa(nome, sobrenome, idade, altura, peso);

        double imc = pessoa.calculaIMC();

        System.out.println("IMC: " + imc);
        System.out.println("Classificação: " + pessoa.informaObesidade());

        scanner.close();
    }
}
