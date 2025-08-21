package com.jefersonnascimento.program;

import java.util.Scanner;

public class Application {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite uma palavra ou frase:");
        String text = sc.nextLine();

        String standardized = text.replaceAll(" ", "").toLowerCase();

        String inverted = "";
        for (int i = standardized.length() - 1; i >= 0; i--) {
            inverted += standardized.charAt(i);
        }

        if (standardized.equals(inverted)) {
            System.out.println("Resultado: É um palíndromo!");
        } else {
            System.out.println("Resultado: Não é um palíndromo!");
        }

        sc.close();
    }
}
