import java.util.Scanner;

public class ContaTerminal {

	public static void main(String[] args) {
		var scanner = new Scanner(System.in);
		System.out.println("Olá, bem-vindo ao Terminal do Seu Banco!");
		System.out.println("Informe o seu nome: ");
		String name = scanner.next();
		
		System.out.println("Informe a sua Agência: ");
		String agency = scanner.next();
		
		System.out.println("Informe o número da Conta: ");
		int number = scanner.nextInt();
		
		System.out.println("Informe o valor do depósito: ");
		int deposit = scanner.nextInt();
		
		int balance =+ deposit;
		
		String message1= "Olá " + name + " , obrigado por criar uma conta em nosso banco, sua agência é ";
		String message2 = agency + ", conta " + number + " e seu saldo " + balance + " já está disponível para saque";
		
		System.out.println(message1.concat(message2));				

	}

}
