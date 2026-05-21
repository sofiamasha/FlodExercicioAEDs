using System;

class Program
{
    static void Main()
    {
        int N = int.Parse(Console.ReadLine());

        for (int i = 0; i < N; i++)
        {
            string linha = Console.ReadLine();

            char[] pilha = new char[1000];
            int topo = -1;

            int erro = 0;

            for (int j = 0; j < linha.Length; j++)
            {
                char c = linha[j];

                // se for abertura, empilha
                if (c == '(' || c == '[' || c == '{')
                {
                    topo++;
                    pilha[topo] = c;
                }

                // se for fechamento
                if (c == ')' || c == ']' || c == '}')
                {
                    // pilha vazia = erro
                    if (topo == -1)
                    {
                        erro = 1;
                    }
                    else
                    {
                        char ultimo = pilha[topo];
                        topo--;

                        // verifica se combina
                        if (!(
                            (ultimo == '(' && c == ')') ||
                            (ultimo == '[' && c == ']') ||
                            (ultimo == '{' && c == '}')
                        ))
                        {
                            erro = 1;
                        }
                    }
                }
            }

            // se sobrou coisa na pilha ou deu erro
            if (erro == 1 || topo != -1)
            {
                Console.WriteLine("Expressao invalida");
            }
            else
            {
                Console.WriteLine("Expressao valida");
            }
        }
    }
}