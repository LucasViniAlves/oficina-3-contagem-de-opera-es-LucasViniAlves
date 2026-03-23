import java.util.Random;

/** 
 * MIT License
 *
 * Copyright(c) 2024-255 João Caram <caram@pucminas.br>
 *                       Eveline Alonso Veloso
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

public class App {
    static final int[] tamanhosTesteGrande =  { 31_250_000, 62_500_000, 125_000_000, 250_000_000, 500_000_000 };
    static final int[] tamanhosTesteMedio =   {     12_500,     25_000,      50_000,     100_000,     200_000 };
    static final int[] tamanhosTestePequeno = {          3,          6,          12,          24,          48 };

    static Random aleatorio = new Random(42);
    static long operacoes;
    static double nanoToMilli = 1.0 / 1_000_000;

    /**
     * Código de teste 1.
     * Complexidade esperada: O(n)
     */
    static int codigo1(int[] vetor) {
        int resposta = 0;
        operacoes++; // atribuição inicial

        for (int i = 0; i < vetor.length; i += 2) {
            operacoes++; // comparação do for / iteração considerada
            resposta += vetor[i] % 2;
            operacoes += 2; // módulo + soma/atribuição
        }
        operacoes++; // última comparação de saída do for
        return resposta;
    }

    /**
     * Código de teste 2.
     * Complexidade esperada: O(n)
     * (soma n + n/2 + n/4 + ...)
     */
    static int codigo2(int[] vetor) {
        int contador = 0;
        operacoes++; // atribuição inicial

        for (int k = vetor.length - 1; k > 0; k /= 2) {
            operacoes += 2; // atribuição/atualização + comparação do for externo

            for (int i = 0; i <= k; i++) {
                operacoes += 2; // comparação + incremento/iteração
                contador++;
                operacoes++; // incremento contador
            }
            operacoes++; // comparação final do for interno
        }
        operacoes++; // comparação final do for externo

        return contador;
    }

    /**
     * Código de teste 3.
     * Selection Sort
     * Complexidade esperada: O(n²)
     */
    static void codigo3(int[] vetor) {
        for (int i = 0; i < vetor.length - 1; i++) {
            operacoes += 2; // comparação + iteração do for externo

            int menor = i;
            operacoes++; // atribuição

            for (int j = i + 1; j < vetor.length; j++) {
                operacoes += 2; // comparação + iteração do for interno

                operacoes++; // comparação do if
                if (vetor[j] < vetor[menor]) {
                    menor = j;
                    operacoes++; // atribuição
                }
            }
            operacoes++; // comparação final do for interno

            int temp = vetor[i];
            vetor[i] = vetor[menor];
            vetor[menor] = temp;
            operacoes += 3; // 3 atribuições da troca
        }
        operacoes++; // comparação final do for externo
    }

    /**
     * Código de teste 4 (recursivo).
     * Fibonacci recursivo ingênuo
     * Complexidade esperada: exponencial
     */
    static int codigo4(int n) {
        operacoes++; // teste do if
        if (n <= 2) {
            operacoes++; // retorno base
            return 1;
        } else {
            operacoes++; // soma dos resultados
            return codigo4(n - 1) + codigo4(n - 2);
        }
    }

    /**
     * Gerador de vetores aleatórios.
     */
    static int[] gerarVetor(int tamanho) {
        int[] vetor = new int[tamanho];
        operacoes++; // criação do vetor

        for (int i = 0; i < tamanho; i++) {
            operacoes += 2; // comparação + iteração
            vetor[i] = aleatorio.nextInt(1, tamanho / 2);
            operacoes++; // geração/atribuição
        }
        operacoes++; // comparação final
        return vetor;
    }

    static void testarCodigo1() {
        System.out.println("\n===== CÓDIGO 1 =====");
        System.out.println("Tamanho;Operacoes;Tempo(ms);Resultado");

        for (int tamanho : tamanhosTesteGrande) {
            operacoes = 0;
            int[] vetor = gerarVetor(tamanho);

            long inicio = System.nanoTime();
            int resultado = codigo1(vetor);
            long fim = System.nanoTime();

            double tempoMs = (fim - inicio) * nanoToMilli;
            System.out.printf("%d;%d;%.3f;%d%n", tamanho, operacoes, tempoMs, resultado);
        }
    }

    static void testarCodigo2() {
        System.out.println("\n===== CÓDIGO 2 =====");
        System.out.println("Tamanho;Operacoes;Tempo(ms);Resultado");

        for (int tamanho : tamanhosTesteGrande) {
            operacoes = 0;
            int[] vetor = gerarVetor(tamanho);

            long inicio = System.nanoTime();
            int resultado = codigo2(vetor);
            long fim = System.nanoTime();

            double tempoMs = (fim - inicio) * nanoToMilli;
            System.out.printf("%d;%d;%.3f;%d%n", tamanho, operacoes, tempoMs, resultado);
        }
    }

    static void testarCodigo3() {
        System.out.println("\n===== CÓDIGO 3 =====");
        System.out.println("Tamanho;Operacoes;Tempo(ms)");

        for (int tamanho : tamanhosTesteMedio) {
            operacoes = 0;
            int[] vetor = gerarVetor(tamanho);

            long inicio = System.nanoTime();
            codigo3(vetor);
            long fim = System.nanoTime();

            double tempoMs = (fim - inicio) * nanoToMilli;
            System.out.printf("%d;%d;%.3f%n", tamanho, operacoes, tempoMs);
        }
    }

    static void testarCodigo4() {
        System.out.println("\n===== CÓDIGO 4 =====");
        System.out.println("n;Operacoes;Tempo(ms);Resultado");

        for (int n : tamanhosTestePequeno) {
            operacoes = 0;

            long inicio = System.nanoTime();
            int resultado = codigo4(n);
            long fim = System.nanoTime();

            double tempoMs = (fim - inicio) * nanoToMilli;
            System.out.printf("%d;%d;%.3f;%d%n", n, operacoes, tempoMs, resultado);
        }
    }

    public static void main(String[] args) {
        testarCodigo1();
        testarCodigo2();
        testarCodigo3();
        testarCodigo4();
    }
}