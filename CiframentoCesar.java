/**
 * Ciframento de César
 * @author Lanna Santos da Silva
 */

public class CiframentoCesar{

   /*
    * Metodo para verificar se a string lida eh "FIM".
    */
   public static boolean isFIM(String str){
      return (str.length() == 3 && str.charAt(0) == 'F' && str.charAt(1) == 'I' && str.charAt(2) == 'M');
   }
   

   /*
    * Aplica o ciframento de Cesar com chave 3.
    */
   public static String ciframento(String str){
      int tam = str.length();
      String strCifrada = "";
/*
       * Percorro a string original caractere por caractere e vou montando uma nova string com os caracteres deslocados.
       */
      for(int i = 0; i < tam; i++)
         strCifrada += (char) (str.charAt(i) + 3);
      
      return strCifrada;
   }



   public static void main(String[] args){
      String string = "";
      String stringCifrada = "";

      /*
       * A leitura ja eh feita dentro do while.
       * Se nao for "FIM", a string eh cifrada e impressa.
       */
      while(!isFIM(string = MyIO.readLine())){ // Atribui o valor recebido à variável string e chama o método isFIM
         stringCifrada = ciframento(string);

         MyIO.println(stringCifrada);
      }
   }
}