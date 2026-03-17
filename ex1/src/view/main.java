package view;
import java.util.Scanner;
import controller.RedesController;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		RedesController r = new RedesController();

		// MOSTRA O SISTEMA OPERACIONAL
		String sistema = System.getProperty("os.name");
		System.out.println("Sistema Operacional: " + sistema);

		int opc = 0;

		while (opc != 9) {

			System.out.println("\n1 - Mostrar IP");
			System.out.println("2 - Testar Ping");
			System.out.println("9 - Sair");
			System.out.print("Escolha: ");

			opc = sc.nextInt();

			switch (opc) {

			case 1:
				r.ip();
				break;

			case 2:
				r.ping();
				break;

			case 9:
				System.out.println("Encerrando aplicação...");
				break;

			default:
				System.out.println("Opção inválida");
			}
		}

		sc.close();
	}

	}

