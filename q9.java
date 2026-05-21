/*
 * TP03 - AEDS II - PUC Minas
 * Aluno: matricula 865115
 * Questao 09 - Matriz Dinamica (Java). Implementa uma matriz como grade de celulas com 4 ponteiros (direita, baixo, esquerda, cima); imprime diagonal principal, diagonal secundaria, soma e multiplicacao.
 */
import java.util.Scanner;

class Celula {
    int valor;
    Celula direita, baixo, esquerda, cima;
    Celula(int v) { valor = v; }
}

class Matriz {
    private int linhas, colunas;
    private Celula cabeca; // sentinela superior-esquerda (linha 0, coluna 0 da grade real)

    public Matriz(int linhas, int colunas) {
        this.linhas = linhas;
        this.colunas = colunas;
        // cria grade de celulas com valor 0
        Celula[][] grid = new Celula[linhas][colunas];
        for (int i = 0; i < linhas; i++)
            for (int j = 0; j < colunas; j++)
                grid[i][j] = new Celula(0);
        // conexoes
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                if (j + 1 < colunas) grid[i][j].direita = grid[i][j + 1];
                if (j - 1 >= 0)      grid[i][j].esquerda = grid[i][j - 1];
                if (i + 1 < linhas)  grid[i][j].baixo = grid[i + 1][j];
                if (i - 1 >= 0)      grid[i][j].cima = grid[i - 1][j];
            }
        }
        cabeca = (linhas > 0 && colunas > 0) ? grid[0][0] : null;
    }

    public int getLinhas() { return linhas; }
    public int getColunas() { return colunas; }

    public void setValor(int i, int j, int v) {
        Celula c = cabeca;
        for (int k = 0; k < i; k++) c = c.baixo;
        for (int k = 0; k < j; k++) c = c.direita;
        c.valor = v;
    }

    public int getValor(int i, int j) {
        Celula c = cabeca;
        for (int k = 0; k < i; k++) c = c.baixo;
        for (int k = 0; k < j; k++) c = c.direita;
        return c.valor;
    }

    public Matriz somar(Matriz m) {
        Matriz r = new Matriz(linhas, colunas);
        Celula a = cabeca, b = m.cabeca, c = r.cabeca;
        Celula linhaA = a, linhaB = b, linhaC = c;
        for (int i = 0; i < linhas; i++) {
            Celula ca = linhaA, cb = linhaB, cc = linhaC;
            for (int j = 0; j < colunas; j++) {
                cc.valor = ca.valor + cb.valor;
                ca = ca.direita; cb = cb.direita; cc = cc.direita;
            }
            linhaA = linhaA.baixo; linhaB = linhaB.baixo; linhaC = linhaC.baixo;
        }
        return r;
    }

    public Matriz multiplicar(Matriz m) {
        Matriz r = new Matriz(linhas, m.colunas);
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < m.colunas; j++) {
                int s = 0;
                for (int k = 0; k < colunas; k++) s += getValor(i, k) * m.getValor(k, j);
                r.setValor(i, j, s);
            }
        }
        return r;
    }

    public void mostrarDiagonalPrincipal() {
        StringBuilder sb = new StringBuilder();
        Celula c = cabeca;
        int n = Math.min(linhas, colunas);
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(" ");
            sb.append(c.valor);
            if (i < n - 1) c = c.direita.baixo;
        }
        System.out.println(sb.toString());
    }

    public void mostrarDiagonalSecundaria() {
        StringBuilder sb = new StringBuilder();
        int n = Math.min(linhas, colunas);
        // ir até (0, n-1)
        Celula c = cabeca;
        for (int j = 0; j < n - 1; j++) c = c.direita;
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(" ");
            sb.append(c.valor);
            if (i < n - 1) c = c.baixo.esquerda;
        }
        System.out.println(sb.toString());
    }

    public void mostrar() {
        Celula linha = cabeca;
        for (int i = 0; i < linhas; i++) {
            Celula c = linha;
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < colunas; j++) {
                if (j > 0) sb.append(" ");
                sb.append(c.valor);
                c = c.direita;
            }
            System.out.println(sb.toString());
            linha = linha.baixo;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int casos = Integer.parseInt(sc.nextLine().trim());
        for (int caso = 0; caso < casos; caso++) {
            String[] dim = sc.nextLine().trim().split("\\s+");
            int l = Integer.parseInt(dim[0]), c = Integer.parseInt(dim[1]);
            Matriz m1 = new Matriz(l, c);
            for (int i = 0; i < l; i++) {
                String[] v = sc.nextLine().trim().split("\\s+");
                for (int j = 0; j < c; j++) m1.setValor(i, j, Integer.parseInt(v[j]));
            }
            Matriz m2 = new Matriz(l, c);
            for (int i = 0; i < l; i++) {
                String[] v = sc.nextLine().trim().split("\\s+");
                for (int j = 0; j < c; j++) m2.setValor(i, j, Integer.parseInt(v[j]));
            }
            m1.mostrarDiagonalPrincipal();
            m2.mostrarDiagonalSecundaria();
            m1.somar(m2).mostrar();
            m1.multiplicar(m2).mostrar();
        }
    }
}

