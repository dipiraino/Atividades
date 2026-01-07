/*Fazer um programa para ler o código de uma peça 1, o número de peças 1, o valor unitário de cada peça 1, o 
código de uma peça 2, o número de peças 2 e o valor unitário de cada peça 2. Calcule e mostre o valor a ser pago. */

import java.util.Scanner;
import java.util.Locale;
public class ativ5 {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		int C, N, C2, N2;
		double V, V2, T;
		
		System.out.println("Entre com o código da peça: ");
		C = sc.nextInt();
		System.out.println("Entre com a quantidade de peças: ");
		N = sc.nextInt();
		System.out.println("Entre com o valor da peça: ");
		V = sc.nextDouble();
		V = V * N;
		System.out.println("Entre com o código da pela2: ");
		C2 = sc.nextInt();
		System.out.println("Entre com a quantidade de peças: ");
		N2 = sc.nextInt();
		System.out.println("Entre com o valor da peça: ");
		V2 = sc.nextDouble();
		V2 = V2 * N2;
		T = V + V2;
		
		System.out.printf("VALOR A PAGAR: R$ %.2f%n", T);
		
		sc.close();

	}

}
