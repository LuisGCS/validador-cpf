# Validador de CPF

Programa em Java, feito no console, que confere se um CPF é válido. Ele aceita o número com ou sem pontos e traço, recusa sequências repetidas (como 111.111.111-11) e calcula os dois dígitos verificadores.

Fiz este projeto para praticar lógica, orientação a objetos e testes automatizados com JUnit.

## Etapas

- [ ] Limpar o texto digitado e checar se tem 11 números
- [ ] Calcular os dígitos verificadores
- [ ] Menu no console para digitar um CPF
- [ ] Testes automatizados com JUnit

## Tecnologias

- Java 17
- Maven
- JUnit 5

## Como rodar

Precisa do JDK 17 ou superior e do Maven.

```bash
git clone https://github.com/LuisGCS/validador-cpf.git
cd validador-cpf
mvn compile
java -cp target/classes br.com.luisgcs.validadorcpf.Main
```

Ou abra a pasta no IntelliJ IDEA e execute a classe `Main`.

## Autor

Luis Guilherme, [github.com/LuisGCS](https://github.com/LuisGCS)
