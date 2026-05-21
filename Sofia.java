import java.util.Scanner;

public class Sofia {

static char[] p; //array pra pilha onde vou guardar os elementos
static int t;//topo, comeca do 0 e vai aumentando a medida que insiro elemntos
 public static void emp(char c){
        p[t++] = c; //vou subindo o topo da pilha mediante os elemntos
    }

  public static char des(){ //para desempilhar diminuo o topo
        return p[--t];
    }

   public static void main(String [] args){
 Scanner sc = new Scanner(System.in);
 while(sc.hasNextLine()){
   String l = sc.nextLine();
    p = new char[l.length() + 1]; //faço o tamanho + 1, pq ele precisa estar uma posicao a mais 
    t = 0; //ou como -1 mas ai eu deveria aumentae rum depois

    boolean correto = true;
    int i = 0;
 while(i < l.length() && correto){ // se o i que e 0 for menor que o tamanho eu consigo empilhar
     if(l.charAt(i) == '('){
       emp('(');
  } else if(l.charAt(i) == ')'){
      if(t == 0){ //se for igual a zero correto vira falso
       correto = false;
      } else{  des();
                    }
        }
      i++;}
     if(t != 0){
      correto = false;
     }
      if(correto){
	      //se for verdade eu imprimo, pra isso serve o boolean pra manipular o certo e errado
  System.out.println("correct");
      } else {
  System.out.println("incorrect");
   }
 }
sc.close();
}
}
