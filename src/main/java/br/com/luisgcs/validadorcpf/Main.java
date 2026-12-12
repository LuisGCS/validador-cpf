package br.com.luisgcs.validadorcpf;

public class Main {

    public static void main(String[] args) {

        System.out.println(ValidadorCpf.isValido("529.982.247-25")); // true
        System.out.println(ValidadorCpf.isValido("529.982.247-26")); // false
        System.out.println(ValidadorCpf.isValido("111.111.111-11")); // false
        System.out.println(ValidadorCpf.isValido("123"));            // false
    }
}