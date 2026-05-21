public class ls {

    public static boolean isFim(String s){
        return (s.length() == 3 && s.charAt(0)=='F' && s.charAt(1)=='I' && s.charAt(2)=='M');
    }

    // verifica se é vogal
    public static boolean isVogal(String s){
        int tam = s.length();

        for(int i = 0; i < tam; i++){
            char c = s.charAt(i);

            // se nao for letra ja retorna falso
            if(!(c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z'))
                return false;

            // se nao for vogal retorna falso
            if(!(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U'))
                return false;
        }

        return true;
    }

    // verifica se é consoante
    public static boolean isConsoante(String s){
        int tam = s.length();

        for(int i = 0; i < tam; i++){
            char c = s.charAt(i);

            // tem que ser letra
            if(!(c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z'))
                return false;

            // se for vogal, nao é consoante
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U')
                return false;
        }

        return true;
    }

    // verifica se é inteiro
    public static boolean isInteiro(String s){
        int tam = s.length();

        for(int i = 0; i < tam; i++){
            char c = s.charAt(i);

            // se nao for numero retorna falso
            if(!(c >= '0' && c <= '9'))
                return false;
        }

        return true;
    }

    // verifica se é real
    public static boolean isReal(String s){
        int tam = s.length();
        int ponto = 0; // conta . ou ,

        for(int i = 0; i < tam; i++){
            char c = s.charAt(i);

            // se for ponto ou virgula
            if(c == '.' || c == ','){
                ponto++;

                // so pode ter 1
                if(ponto > 1)
                    return false;
            }
            // se nao for numero tb da falso
            else if(!(c >= '0' && c <= '9')){
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args){
        String entrada = "";

        while(isFim(entrada) == false){
            entrada = MyIO.readLine();

            if(isFim(entrada) == false){

                // montei a resposta direto, sem usar um metodo
                String resp = "";

                resp += (isVogal(entrada) ? "SIM " : "NAO ");
                resp += (isConsoante(entrada) ? "SIM " : "NAO ");
                resp += (isInteiro(entrada) ? "SIM " : "NAO ");
                resp += (isReal(entrada) ? "SIM" : "NAO");

                MyIO.println(resp);
            }
        }
    }
}