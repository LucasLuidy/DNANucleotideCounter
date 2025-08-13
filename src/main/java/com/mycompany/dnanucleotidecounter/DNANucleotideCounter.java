/**
 * Classe responsável por realizar a contagem de nucleotídeos em uma sequência de DNA.
 * 
 * Funcionalidades:
 * - Conta quantos nucleotídeos do tipo A, C, G e T existem em uma sequência informada.
 * - Conta a quantidade de caracteres inválidos (erros).
 * - Retorna `null` se a quantidade de erros for superior a 10% do tamanho da sequência.
 * - Lança exceção caso a sequência seja nula ou vazia.
 * 
 * Formato de retorno:
 * Um array de inteiros no formato: [A, C, G, T, erros].
 * 
 * @author Lucas Luidy
 */

package com.example;

public class DNANucleotideCounter {
    
    public int[] calculoDeNucleotideos(String sequenciaDNA) {
        if (sequenciaDNA == null || sequenciaDNA.isEmpty()) {
            throw new IllegalArgumentException("A sequência de DNA não pode estar vazia");
        }
        
        int a = 0, c = 0, g = 0, t = 0, erros = 0;
        
        for (char nucleotideo : sequenciaDNA.toCharArray()) {
            switch (Character.toUpperCase(nucleotideo)) {
                case 'A': a++; break;
                case 'C': c++; break;
                case 'G': g++; break;
                case 'T': t++; break;
                default: erros++;
            }
        }
        
        // Verifica se há mais de 10% de erros
        if (erros > (sequenciaDNA.length() * 0.1)) {
            return null;
        }
        
        return new int[]{a, c, g, t, erros};
    }
}