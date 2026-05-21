/**
 * Is
 * @author Lanna Santos da Silva
 */

public class Is{

    /*
     * Verifica se a string lida eh "FIM".
     */
    public static boolean isFIM(String str){
        return (str.length() == 3 && str.charAt(0) == 'F' && str.charAt(1) == 'I' && str.charAt(2) == 'M');
    }

   
    public static String recognition(String str){
        String result = null;

        result = (vowel(str) == true ? "SIM " : "NAO ");
        result += (consonant(str) == true ? "SIM " : "NAO ");
        result += (integer(str) == true ? "SIM " : "NAO ");
        result += (real(str) == true ? "SIM" : "NAO");

        return result;
    }

     /*
     * Verifica se todos os caracteres da string sao vogais.
     */
    public static boolean vowel(String str){
        String vowelLower = "aeiou"; 
        String vowelUpper = "AEIOU";
        int tam = str.length();
        boolean bool = false;

        for(int i = 0; i < tam; i++){
            bool = false;
            for(int j = 0; j < 5; j++){
                if(str.charAt(i) == vowelLower.charAt(j) || str.charAt(i) == vowelUpper.charAt(j))
                    bool = true;
            }
            if(!bool)
                return bool;
        }
        return bool;
    }

    /*
     * Verifica se todos os caracteres sao consoantes.
     */
    public static boolean consonant(String str){
        String consonantLower = "cdfghjklmnpqrstvwxyz"; 
        String consonantUpper = "CDFGHJKLMNPQRSTVWXYZ";
        int tam = str.length();
        boolean bool = false;

        for(int i = 0; i < tam; i++){
            bool = false;
            for(int j = 0; j < 20; j++){
                if(str.charAt(i) == consonantLower.charAt(j) || str.charAt(i) == consonantUpper.charAt(j))
                    bool = true;
            }
            if(!bool)
                return bool;
        }
        return bool;
    }

      /*
     * Verifica se a string representa um numero inteiro.
     * Aqui so aceita digitos de '0' a '9'.
     */
    public static boolean integer(String str){
        int tam = str.length();
        boolean bool = false;

        for(int i = 0; i < tam; i++){
            bool = false;
            if(str.charAt(i) >= '0' && str.charAt(i) <= '9')
                bool = true;
            if(!bool)
                return bool;
        }
        return bool;
    }

   /*
     * Verifica se a string representa um numero real.
     * Aceita digitos e no maximo um separador ('.' ou ',').
     */
    public static boolean real(String str){
        int tam = str.length();
        boolean bool = false;
        int cont = 0;

        for(int i = 0; i < tam; i++){
            bool = false;
            if(str.charAt(i) >= '0' && str.charAt(i) <= '9' || (str.charAt(i) == '.' || str.charAt(i) == ',')){
                cont += (str.charAt(i) == '.' || str.charAt(i) == ',') ? 1 : 0;
                if(cont > 1)
                    return bool;
                bool = true;
            }
            if(!bool)
                return bool;
        }
        return bool;
    }

    public static void main(String[] args){
        String str;

 /*
         * Le varias entradas ate encontrar "FIM".
         */
        while(!isFIM(str = MyIO.readLine())){
           MyIO.println(recognition (str));
        }
    }
}