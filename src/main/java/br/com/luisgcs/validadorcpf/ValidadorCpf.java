package br.com.luisgcs.validadorcpf;

public class ValidadorCpf {

    public static String limpar(String texto) {
        return texto.replaceAll("[^0-9]","");
    }

    public static boolean temOnzeDigitos(String cpf){
        String limpo = limpar(cpf);
        return limpo.length() == 11;
    }

    public static boolean todosDigitosIguais(String cpf){
        String limpo = limpar(cpf);
        if(limpo.isEmpty()){
            return false;
        }
        String repetido = String.valueOf(limpo.charAt(0)).repeat(limpo.length());
        return limpo.equals(repetido);
    }
}
