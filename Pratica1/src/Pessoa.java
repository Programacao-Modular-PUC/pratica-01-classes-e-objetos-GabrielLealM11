

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Gabriel Leal
 */
import java.time.LocalDate;

public class Pessoa {

    private String nome;
    private String sobrenome;
    private double altura;
    private double peso;
    private double imc;
    private Data dataNascimento;

    public Pessoa(String nome, String sobrenome, double altura, double peso, Data dataNascimento) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.altura = altura;
        this.peso = peso;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() {
        return nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public double getAltura() {
        return altura;
    }

    public double getPeso() {
        return peso;
    }

    public double getImc() {
        return imc;
    }

    public void calculaIMC() {
        imc = peso / (altura * altura);
    }

    public String informaObesidade() {

        if (imc < 18.5)
            return "Abaixo do peso";
        else if (imc < 25)
            return "Peso normal";
        else if (imc < 30)
            return "Sobrepeso";
        else if (imc < 35)
            return "Obesidade grau 1";
        else if (imc < 40)
            return "Obesidade grau 2";
        else
            return "Obesidade grau 3";
    }

    public int calculaIdade() {

        LocalDate hoje = LocalDate.now();

        int idade = hoje.getYear() - dataNascimento.getAno();

        if (hoje.getMonthValue() < dataNascimento.getMes() ||
           (hoje.getMonthValue() == dataNascimento.getMes() &&
            hoje.getDayOfMonth() < dataNascimento.getDia())) {

            idade--;
        }

        return idade;
    }

    public String nomeReferencia() {
        return sobrenome + ", " + nome.toUpperCase();
    }
}