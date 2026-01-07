/* 
Fazer um programa que leia o número de um funcionário, seu número de horas trabalhadas, o valor que recebe por 
hora e calcula o salário desse funcionário. A seguir, mostre o número e o salário do funcionário, com duas casas 
decimais. */

import java.util.Scanner;

public class ativ4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int F;
		double H, V, S;
		
		System.out.println("Entre com o numero da matricula: ");
		F = sc.nextInt();
		System.out.println("Entre com a quantidade de horas trabalhada: ");
		H = sc.nextDouble();
		System.out.println("Entre com o valor da hora trabalhada: ");
		V = sc.nextDouble();
		S = H * V;
		
		System.out.println("O numero do funcionário é: " + F);
		System.out.printf("Valor a ser pago= :$ %.2f%n", S);
		
		sc.close();
		
	}

}
