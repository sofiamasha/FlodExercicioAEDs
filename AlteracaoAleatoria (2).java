/**
 * Alteração Aleatória
 * @author Lanna Santos da Silva
 */

import java.util.Random;

public class AlteracaoAleatoria{

     /*
     * Verifica se a entrada eh "FIM".
     */
    public static boolean isFIM(String string){
        return (string.length() == 3 && string.charAt(0) == 'F' && string.charAt(1) == 'I' && string.charAt(2) == 'M');
    }

    /*
     * Percorre a string e substitui todas as ocorrencias de uma letra por outra.
     */
    public static String alteracaoAleatoria(String string, char letra1, char letra2){
        String stringAlterada = "";
        int tam = string.length();

        for(int i = 0; i < tam; i++){
            if (string.charAt(i) == letra1)
                stringAlterada += letra2;
            else
                stringAlterada += string.charAt(i);
        }
        return stringAlterada;
    }

    // Método principal   
    public static void main(String[] args){
        String str;
        String strAlterada;
        Random gerador = new Random() ;
        gerador.setSeed(4);

        /*
         * Le varias strings ate encontrar "FIM".
         * Para cada entrada, gera duas letras e faz a substituicao.
         */
        while(!isFIM(str = MyIO.readLine())){
            // Desloca o caractere 'a' a partir de um número aleatório entre 0 e 25 e converte para char
            char letra01 = (char)('a' + (Math.abs(gerador.nextInt()) % 26));
            char letra02 = (char)('a' + (Math.abs(gerador.nextInt()) % 26));

            strAlterada = alteracaoAleatoria(str, letra01, letra02);        
            
            MyIO.println(strAlterada);
        }
    }
}