	package atividades;
	import java.util.Scanner;
	public class Atividade6 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double peso;
		char sexo;
		int contadorM=0,contadorF=0;
		for (int i=0 ;i<10;i++) {
			System.out.println("Digite o M para masculino e F para feminino");
		sexo=sc.next().charAt(0);
			System.out.println("Digite seu peso");
			peso=sc.nextDouble();
			if (sexo=='M'&& peso>60&& peso<80) {
			contadorM++;	
			}
			else if(sexo=='F'&& peso>50 && peso<70) {
				contadorF++;
			}
		}
		System.out.println("Existem "+contadorM+" homens entre 60 e 80 quilos");
		System.out.println("Existem "+contadorF+" mulheres entre 50 e 70 quilos");	
		sc.close();}}