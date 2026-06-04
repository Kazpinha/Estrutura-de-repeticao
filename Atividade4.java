package atividades;
import java.util.Scanner;
public class Atividade4 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
		int num;
		System.out.println("informe um numero");
		num= sc.nextInt();
		System.out.println("os numeros impares ate "+num+"são: ");
		for(int i=0 ;i<=num;i++) {
			if(i%2!=0) {
			System.out.print(i+" ");
			}
		}
	
	
	sc.close();}}