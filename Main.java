import java.util.Scanner;

public class Main{

    public static boolean Fim(String s){
        if(s.length()!=3){ //se nem tem 3 letras ja n tem como ser FIM
            return false;
        }
        if(s.charAt(0)=='F' && s.charAt(1)=='I' && s.charAt(2)=='M'){ //confiro letra por letra msm
            return true;
        }
        return false; //se n for FIM retorna falso
    }
    
    public static boolean validar (String s){
        if(s.length()<8){ //primeiro vejo o tamanho minimo
            return false;
        }

        int maiuscula=0, minuscula=0, carcespecial=0, numero=0; //controle das variav.
        
        for(int i=0; i<s.length(); i++){ //vou andando na string inteira
            char c = s.charAt(i);

            if(c>= 'A' && c<='Z'){ //se achar letra grande ja marco
                maiuscula=1;
            }
            else if(c>='a' && c<='z'){ //letra pequena
                minuscula=1;
            }
            else if(c>='0' && c<='9'){ //numero
                numero=1;
            }
            else{ //qualquer outra coisa entra como especial
                carcespecial=1;
            }
        }

        if(maiuscula==1 && minuscula==1 && numero==1 && carcespecial==1){
            return true; //so retorna true se tiver tudo q pediram
        }

        return false; //se faltar ja da falso
    }
    
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine(); //le a primeira linha

        while(!Fim(s)){ //fica rodando ate digitar FIM

            if(validar(s)){ //verifica se vai passar na validacao
                System.out.println("SIM");
            } else {
                System.out.println("NAO");
            }

            s = sc.nextLine(); //le a proxima linha senao trava tudo/erro...
        }

        sc.close(); 
    }
}

/*import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            if (n == 0 && k == 0) break;

            int[] pilha = new int[k];
            int topo = -1;
            boolean ok = true;

            for (int i = 0; i < n; i++) {
                int chegada = sc.nextInt();
                int saida = sc.nextInt();

                // remove quem já saiu
                while (topo >= 0 && pilha[topo] <= chegada) {
                    topo--;
                }

                // verifica se vai travar
                if (topo >= 0 && pilha[topo] < saida) {
                    ok = false;
                }

                // verifica se cabe
                if (topo + 1 >= k) {
                    ok = false;
                }

                // entra na pilha
                topo++;
                pilha[topo] = saida;
            }

            if (ok) {
                System.out.println("Sim");
            } else {
                System.out.println("Nao");
            }
        }

        sc.close();
    }
}*/