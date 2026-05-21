import java.util.Random;

public class AlteracaoA {

    // verifica se a string é "FIM"
    public static boolean isFim(String s){
        boolean resp = false;

        if(s.length() == 3){
            if(s.charAt(0) == 'F' && s.charAt(1) == 'I' && s.charAt(2) == 'M'){
                resp = true;
            }
        }

        return resp;
    }

    // metodo que substitui as letras
    public static String alterar(String s, char letra1, char letra2){
        String resp = "";
        int tam = s.length();

        // percorre a string inteira
        for(int i = 0; i < tam; i++){
            char c = s.charAt(i);

            // se for igual a letra sorteada, troca
            if(c == letra1){
                resp = resp + letra2;
            }else{
                resp = resp + c; // senao mantém normal
            }
        }

        return resp;
    }

    public static void main(String[] args){
        String entrada = "";
        Random gerador = new Random();

        gerador.setSeed(4);//td vez que roda gera os msm números aleatorios


        // enquanto nao for FIM continua lendo
        while(isFim(entrada) == false){

            // le uma linha
            entrada = MyIO.readLine();

            if(isFim(entrada) == false){

                // gera duas letras minusculas aleatorias (entre 'a' e 'z')
                char letra1 = (char)('a' + (Math.abs(gerador.nextInt()) % 26));
                char letra2 = (char)('a' + (Math.abs(gerador.nextInt()) % 26));

                // chama o metodo que faz a troca
                // precisa guardar pq ele retorna a nova string
                String resp = alterar(entrada, letra1, letra2);

                MyIO.println(resp);
            }
        }
    }
}