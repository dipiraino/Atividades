/*
Fazer um programa para ler quatro valores inteiros A, B, C e D. A seguir, calcule e mostre a diferença do produto 
de A e B pelo produto de C e D segundo a fórmula: DIFERENCA = (A * B - C * D).  */


import java.util.Scanner;



public class ativ3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int A, B, C, D, DIF;
		
		System.out.println("Entre com o valor A: ");
		A = sc.nextInt();
		System.out.println("Entre com o valor B: ");
		B = sc.nextInt();
		System.out.println("Entre com valor C: ");
		C = sc.nextInt();
		System.out.println("Entre com o valor D: ");
		D = sc.nextInt();
		DIF = (A * B) - (C * D);
		
		System.out.println("O Resultado: " + DIF);
		
		sc.close();

	}

}


// 100% CORRETO