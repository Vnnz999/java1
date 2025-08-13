//comentario//
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
	    
		System.out.print("Digite seu nome: ");
		String numero1 = scanner.nextLine();
		System.out.print("Digite seu cpf: ");
		int numero2 = scanner.nextInt();
		    System.out.print("Digite M para masculino \nF para feminino ");
		    char mouf = scanner.next().charAt(0);
		    
		    System.out.print("Digite sua idade: ");
		    int idade = scanner.nextInt();
		
		System.out.print("Escolha uma opção\n(a)exercito\n(b)marinha");
		char operacao = scanner.next().charAt(0);
		
		double resultado;
		
		switch(operacao){
		    case 'a':
		        if (mouf =='m' && idade >= 18) {
		            System.out.println("\nCANDIDATO\n"+ numero1 + "\nCPF:"+ numero2 + "\nidade:"+ idade + "\nFoi aprovado pro exercito");
		        }else {
		            System.out.print("Reprovado");
		            }
		    break;
		    
		    case 'b':
		        if (mouf =='m' && idade >= 18) {
		            System.out.println("\nCANDIDATO\n"+ numero1 + "\nCPF:"+ numero2 + "\nidade:"+ idade + "\nFoi aprovado pra marinha");
		        }else {
		            System.out.print("Reprovado");
		            }
		    break;


		    default:
		    System.out.print("Algo deu errado!");
		  return;
		        
		}
		
	}
	
}
