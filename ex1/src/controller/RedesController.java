package controller;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class RedesController {

	public RedesController() {
		super();
	}

	private String os() {
		return System.getProperty("os.name");
	}

	public void ip() {

		String sistema = os();
		System.out.println("Sistema Operacional: " + sistema);

		String comando = "";

		if (sistema.contains("Windows")) {
			comando = "ipconfig";
		} else {
			comando = "ip addr";
		}

		try {

			Process p = Runtime.getRuntime().exec(comando);

			BufferedReader reader = new BufferedReader(
					new InputStreamReader(p.getInputStream()));

			String linha = reader.readLine();
			String adaptador = "";

			while (linha != null) {

				if (sistema.contains("Windows")) {

					if (linha.contains("Adaptador")) {
						adaptador = linha;
					}

					if (linha.contains("IPv4")) {
						String[] vet = linha.split(":");
						System.out.println(adaptador);
						System.out.println("IPv4: " + vet[1]);
						System.out.println();
					}

				} else {

					if (linha.contains("inet ")) {
						String[] vet = linha.split(" ");
						System.out.println("IPv4: " + vet[5]);
					}
				}

				linha = reader.readLine();
			}

		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}

	public void ping() {

		String sistema = os();
		System.out.println("Sistema Operacional: " + sistema);

		String comando = "";

		if (sistema.contains("Windows")) {
			comando = "ping -4 -n 10 www.google.com.br";
		} else {
			comando = "ping -4 -c 10 www.google.com.br";
		}

		try {

			Process p = Runtime.getRuntime().exec(comando);

			BufferedReader reader = new BufferedReader(
					new InputStreamReader(p.getInputStream()));

			String linha = reader.readLine();

			while (linha != null) {

				if (sistema.contains("Windows")) {

					if (linha.contains("Average")) {
						System.out.println("Tempo médio: " + linha.split("=")[1]);
					}

				} else {

					if (linha.contains("avg")) {
						String[] vet = linha.split("/");
						System.out.println("Tempo médio: " + vet[4] + " ms");
					}
				}

				linha = reader.readLine();
			}

		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
	}
}	