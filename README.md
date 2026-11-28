# Contador de nucleotídeos de DNA

Uma classe Java que recebe uma sequência de **DNA** e conta quantas vezes aparecem as letras A, C, G e T. Ela também conta os caracteres inválidos, como espaços e símbolos, e aceita letras maiúsculas e minúsculas.

### Sobre a atividade

Este projeto foi feito em **2025** para a disciplina de **Programação Orientada a Objetos II**, no **IFNMG Campus Salinas**. A atividade pedia a implementação do método de contagem e a criação de testes unitários com **JUnit**.

Na avaliação, os testes seriam executados contra uma versão do método com erros inseridos de propósito. A ideia era verificar se os casos escolhidos conseguiam detectar esses erros. Cada teste usa `@DisplayName` para indicar o comportamento que verifica.

### Como usar

Chame o método `calculoDeNucleotideos` com a sequência que você quer analisar. O exemplo abaixo mostra uma classe com um método `main` para fazer essa chamada.

```java
import com.example.DNANucleotideCounter;
import java.util.Arrays;

public class Exemplo {
    public static void main(String[] args) {
        DNANucleotideCounter contador = new DNANucleotideCounter();
        int[] resultado = contador.calculoDeNucleotideos("AACGTBAGTA");

        System.out.println(Arrays.toString(resultado));
        // [4, 1, 2, 2, 1]
    }
}
```

O resultado segue a ordem `[A, C, G, T, inválidos]`. Nesse exemplo, `B` é o único caractere inválido. Como ele representa exatamente 10% da sequência, a contagem ainda é retornada.

Se os caracteres inválidos passarem de 10%, o método retorna `null`. Se a entrada for `null` ou uma string vazia, ele lança `IllegalArgumentException`.

### Como rodar os testes

Com o **JDK 11 ou superior** e o **Maven** instalados, execute os comandos abaixo no terminal.

```bash
git clone https://github.com/LucasLuidy/dna-nucleotide-counter.git
cd dna-nucleotide-counter
mvn test
```

Os testes usam **JUnit 5.8.2** e cobrem sequências válidas, letras minúsculas, entrada vazia e casos com exatamente 10% ou mais de 10% de caracteres inválidos.

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://github.com/LucasLuidy?tab=repositories&language=java)
[![JUnit5](https://img.shields.io/badge/JUnit5-f5f5f5?style=for-the-badge&logo=junit5&logoColor=red)](https://github.com/LucasLuidy?tab=repositories&q=junit5)
