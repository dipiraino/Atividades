
//Faça um programa para ler dois valores inteiros, e depois mostrar na tela a soma desses números com uma 
//mensagem explicativa, conforme exemplos. 

import java.util.Scanner;

public class ativ1 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
	
		int a, b, soma;
		
		
		System.out.println("Entre com o primeiro valor:");
		
		a = sc.nextInt();
		b = sc.nextInt();
		soma = a + b; // resultado soma precisa ser declarado após a entrada de dados
		
		System.out.println("O resultado da soma: " + soma );
		
		
		sc.close();
		

	}
}


