/**
 * Classe de testes unitários para a classe {@link DNANucleotideCounter}.
 * 
 * Utiliza JUnit 5 para validar diferentes cenários de entrada:
 * - Sequências válidas com todos os nucleotídeos.
 * - Sequências contendo caracteres inválidos.
 * - Sequências com mais de 10% de erros (devem retornar null).
 * - Sequência vazia (deve lançar exceção).
 * - Sequências em letras minúsculas.
 * - Cenários com exatamente 10% de erros.
 * - Sequências com apenas um tipo de nucleotídeo.
 * - Sequências contendo caracteres especiais inválidos.
 * 
 * @author Lucas Luidy
 */

package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DNANucleotideCounterTest {
    
    private DNANucleotideCounter counter;
    
    @BeforeEach
    public void setUp() {
        counter = new DNANucleotideCounter();
    }
    
    @Test
    @DisplayName("Verifica contagem correta para sequência válida 'AAAGTCTGAC'")
    public void testContagemNucleotideosValidos() {
        int[] resultado = counter.calculoDeNucleotideos("AAAGTCTGAC");
        assertArrayEquals(new int[]{4, 2, 2, 2, 0}, resultado);
    }
    
    @Test
    @DisplayName("Verifica contagem com um caractere inválido em 'AACTGTCGBA'")
    public void testContagemComUmErro() {
        int[] resultado = counter.calculoDeNucleotideos("AACTGTCGBA");
        assertArrayEquals(new int[]{3, 2, 2, 2, 1}, resultado);
    }
    
    @Test
    @DisplayName("Verifica retorno null quando erros > 10% da sequência 'ABC TEM FALHA'")
    public void testSequenciaInvalidaComMaisDe10PorcentoErros() {
        int[] resultado = counter.calculoDeNucleotideos("ABC TEM FALHA");
        assertNull(resultado);
    }
    
    @Test
    @DisplayName("Verifica exceção quando a sequência está vazia")
    public void testSequenciaVazia() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            counter.calculoDeNucleotideos("");
        });
        
        assertEquals("A sequência de DNA não pode estar vazia", exception.getMessage());
    }
    
    @Test
    @DisplayName("Verifica contagem correta para sequência toda em minúsculas 'aacgtt'")
    public void testSequenciaEmMinusculas() {
        int[] resultado = counter.calculoDeNucleotideos("aacgtt");
        assertArrayEquals(new int[]{2, 1, 1, 2, 0}, resultado);
    }
    
    @Test
    @DisplayName("Verifica contagem com exatamente 10% de erros (não deve retornar null)")
    public void testSequenciaComExatos10PorcentoErros() {
        // Sequência de 10 caracteres com 1 erro (exatamente 10%)
        int[] resultado = counter.calculoDeNucleotideos("AACGTBAGTA");
        assertArrayEquals(new int[]{4, 1, 2, 2, 1}, resultado);
    }
    
    @Test
    @DisplayName("Verifica contagem para sequência com apenas um tipo de nucleotídeo 'AAAAA'")
    public void testSequenciaComUmUnicoNucleotideo() {
        int[] resultado = counter.calculoDeNucleotideos("AAAAA");
        assertArrayEquals(new int[]{5, 0, 0, 0, 0}, resultado);
    }
    
    @Test
    @DisplayName("Verifica comportamento com caracteres especiais inválidos")
    public void testCaracteresEspeciaisInvalidos() {
        int[] resultado = counter.calculoDeNucleotideos("A@C#G$T%");
        assertNull(resultado); // 5 erros em 8 caracteres (>10%)
    }
}