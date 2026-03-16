import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Exercício 1

        System.out.println("Exercicio 1");

        System.out.print("Digite o cateto 1: ");
        double c1 = scanner.nextDouble();

        System.out.print("Digite o cateto 2: ");
        double c2 = scanner.nextDouble();

        TrianguloRetangulo t = new TrianguloRetangulo(c1, c2);

        System.out.println("Hipotenusa: " + t.calculaHipotenusa());
        System.out.println("Area: " + t.calculaArea());

        // Exercício 2

        Pessoa[] pessoas = new Pessoa[10];

        int i = 0;

        scanner.nextLine();

        while (i < 10) {

            System.out.println("\nCadastro " + (i + 1));

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("Sobrenome: ");
            String sobrenome = scanner.nextLine();

            System.out.print("Peso: ");
            double peso = scanner.nextDouble();

            System.out.print("Altura: ");
            double altura = scanner.nextDouble();

            System.out.print("Dia de nascimento: ");
            int dia = scanner.nextInt();

            System.out.print("Mes de nascimento: ");
            int mes = scanner.nextInt();

            System.out.print("Ano de nascimento: ");
            int ano = scanner.nextInt();

            scanner.nextLine();

            Data nascimento = new Data(dia, mes, ano);

            Pessoa p = new Pessoa(nome, sobrenome, altura, peso, nascimento);

            p.calculaIMC();

            pessoas[i] = p;

            if (i > 0) {

                Pessoa anterior = pessoas[i - 1];

                if (anterior.getNome().equalsIgnoreCase(nome) &&
                    anterior.getSobrenome().equalsIgnoreCase(sobrenome)) {
                    break;
                }
            }

            i++;
        }

        System.out.println("\nRESULTADOS");

        for (int j = 0; j < i; j++) {

            Pessoa p = pessoas[j];

            System.out.println("\nCadastro " + (j + 1));
            System.out.println("Nome completo: " + p.getNome() + " " + p.getSobrenome());
            System.out.println("Nome de referencia: " + p.nomeReferencia());
            System.out.println("Idade: " + p.calculaIdade());
            System.out.println("Peso: " + p.getPeso());
            System.out.println("Altura: " + p.getAltura());
            System.out.println("IMC: " + p.getImc());
            System.out.println("Classificacao: " + p.informaObesidade());
        }

        scanner.close();
    }
}