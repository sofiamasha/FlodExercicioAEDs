public class Ciframento {

    // metodo pra ver se a string digitada é fim
    public static boolean Fim(String s){
        boolean resp = false; // começo assumindo que não é fim

        // so entro aqui se tiver exatamente 3 letras
        if(s.length() == 3){
            if(s.charAt(0) == 'F' && s.charAt(1) == 'I' && s.charAt(2) == 'M'){
                resp = true; 
            }
        }

        return resp;
    }

    // metodo que faz o ciframento de cesar
    public static String cifrar(String s){
        String resp = ""; // string que vai guardar o resultado final
        int tam = s.length(); // pega o tamanho da palavra

        // percorro a string inteira
        for(int i = 0; i < tam; i++){
            char c = s.charAt(i); // pega cada caractere

            // somo 3 no codigo asci pra "andar" no alfabeto
            c = (char)(c + 3);

            // vou juntando os caracteres ja alterados
            resp = resp + c;
        }

        return resp;
    }

    public static void main(String[] args){
        String pa = ""; 
        // começa vazio pq ainda nao li nada

        // uso == false pq o metodo retorna true quando e fim
        while(Fim(pa) == false){

            pa = MyIO.readLine();

            if(Fim(pa) == false){

                // resp recebe o ''retorno'' da func cifrar e devolve a string pronta
                String resp = cifrar(pa);

                MyIO.println(resp);
            }
        }
    }
}