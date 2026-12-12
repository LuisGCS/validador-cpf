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

    public static int calcularDigito(String digitos, int pesoInicial){
        int soma = 0;
        int peso = pesoInicial;

        for(int i = 0; i < digitos.length(); i++){
            int numero = Character.getNumericValue(digitos.charAt(i));
            soma += numero * peso;
            peso --;
        }

        int resto = soma % 11;
        return resto < 2 ? 0 : 11 - resto;
    }

    public static boolean isValido(String cpf){
        if(!temOnzeDigitos(cpf)){
            return false;
        }

        if(todosDigitosIguais(cpf)){
            return false;
        }

        String limpo = limpar(cpf);

        int primeiroDigito = calcularDigito(limpo.substring(0, 9), 10);
        int segundoDigito = calcularDigito(limpo.substring(0, 10), 11);

        int digitoDez = Character.getNumericValue(limpo.charAt(9));
        int digitoOnze = Character.getNumericValue(limpo.charAt(10));

        return primeiroDigito == digitoDez && segundoDigito  == digitoOnze;
    }
}
