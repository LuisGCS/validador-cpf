package br.com.luisgcs.validadorcpf;

public class Main {

    public static void main(String[] args) {

        System.out.println(ValidadorCpf.calcularDigito("529982247", 10));
        System.out.println(ValidadorCpf.calcularDigito("5299822472", 11));
    }
}