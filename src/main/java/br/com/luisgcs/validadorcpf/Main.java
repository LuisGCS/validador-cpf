package br.com.luisgcs.validadorcpf;

public class Main {

    public static void main(String[] args) {

        System.out.println(ValidadorCpf.temOnzeDigitos("529.982.247-25"));
        System.out.println(ValidadorCpf.temOnzeDigitos("123"));
        System.out.println(ValidadorCpf.temOnzeDigitos(""));

        System.out.println(ValidadorCpf.todosDigitosIguais("111.111.111-11"));
        System.out.println(ValidadorCpf.todosDigitosIguais("529.982.247-25"));
        System.out.println(ValidadorCpf.todosDigitosIguais(""));
    }
}