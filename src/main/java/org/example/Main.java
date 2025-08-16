package org.example;
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) { //preciso ter essa função public static void main
        exercicio01();
       // exercicio02();
     //   exercicio03();
       // exercicio04();
      //  exercicio05();
       // exercico06();
       // exercicio07();
    }

    static void exercicio01() {
        System.out.println("Bem vindo ao sistema de jogador!");
    }

    static void exercicio02() {
//        String nome = "Mariana Silva";
//        String cargo = "Analista de Sistemas";
//        Double salario = 4500.00;
        //se eu digitar em objeto (double em maiúscula) e acessar salario., vou ter acesso a váios métodos

        Scanner leitor = new Scanner(System.in); //criando um objeto do tipo scanner

        //leitor. -> vai aparecer vários métodos

        System.out.println("Digite seu nome: ");
        String nome = leitor.nextLine();

        System.out.println("Digite seu cargo: ");
        String cargo = leitor.nextLine();

        System.out.println("Digite seu salário: ");
        String salario = leitor.nextLine();
        leitor.nextLine();

        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: " + salario);
    }

    static void exercicio03() {
        String produto = "teclado";
        int codigo = 12345;
        double preco = 99.90;
        boolean promocao = true;
        System.out.println("Produto: " + produto);
        System.out.println("Código: " + codigo);
        System.out.println("Preço: " + preco);
        System.out.println("Promoção: "  + promocao);
    }

    static void exercicio04() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o valor do produto: ");
        double valorProduto = scanner.nextDouble();

        if (valorProduto > 100) {
            double valorComDesconto = valorProduto -((valorProduto*10)/100);
            System.out.println("Valor final com desconto: " + valorComDesconto);
        }else{
            System.out.println("Valor final sem desconto: " + valorProduto);
        }
    }

    static void exercicio05() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();

        if (idade < 12) {
            System.out.print("Categoria: infantil: ");
        }else if (idade >= 12 && idade <= 17){
            System.out.print("Categoria: Adolescente: ");
        }else{
            System.out.print("Categoria: Adulto: ");
        }
    }

    static void exercico06() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a primeira nota: ");
        System.out.print("Digite a segunda nota: ");
        System.out.print("Digite a terceira nota: ");
        System.out.print("Digite a quarta: ");
        System.out.print("Digite a quinta: ");

        double nota01 = scanner.nextDouble();
        double nota02 = scanner.nextDouble();
        double nota03 = scanner.nextDouble();
        double nota04 = scanner.nextDouble();
        double nota05 = scanner.nextDouble();

        double[] listaNotas = new double[5];

        listaNotas[0] = nota01;
        listaNotas[1] = nota02;
        listaNotas[2] = nota03;
        listaNotas[3] = nota04;
        listaNotas[4] = nota05;

        double media = (nota01 + nota02 + nota03 + nota4 + nota5)/5;
        System.out.println(Arrays.toString(listaNotas));
        System.out.print("Média: " + media);
    }

    static void exercicio07(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite seu peso: ");
        System.out.print("Digite sua altura: ");

        double peso = scanner.nextDouble();
        double altura = scanner.nextDouble();

        double calculoImc = (peso / altura * altura);

        System.out.print("Seu IMC: " + calculoImc);
    }

    static void exercicio08() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome completo do cliente: ");
        String nome = scanner.nextLine();

        int numeroCaracteres = nome.replace(" ", "").length();

        String nomeMaiusculo = nome.toUpperCase();

        boolean contemSilva = nome.toLowerCase().contains("silva");

        System.out.println("Número de caracteres: " + numeroCaracteres);
        System.out.println("Maiúsculas: " + nomeMaiusculo);
        System.out.println("Contém \"Silva\": " + contemSilva);
    }
}