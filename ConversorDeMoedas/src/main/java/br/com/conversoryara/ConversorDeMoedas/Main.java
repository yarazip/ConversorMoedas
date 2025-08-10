package br.com.conversoryara.ConversorDeMoedas;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

import com.conversor.CurrencyService;

public class Main {
	private static final String LOG_FILE = "conversoes.log";

	public static void main(String[] args) throws IOException, InterruptedException {
		Scanner scanner = new Scanner(System.in);
		CurrencyService service = new CurrencyService();
		boolean rodando = true;

		NumberFormat nf = NumberFormat.getNumberInstance(Locale.forLanguageTag("pt-BR"));
		nf.setMinimumFractionDigits(2);
		nf.setMaximumFractionDigits(2);

		Map<Integer, String[]> opcoes = new HashMap<>();
		opcoes.put(1, new String[] { "Dólar", "Peso argentino" });
		opcoes.put(2, new String[] { "Peso argentino", "Dólar" });
		opcoes.put(3, new String[] { "Dólar", "Real Brasileiro" });
		opcoes.put(4, new String[] { "Real Brasileiro", "Dólar" });
		opcoes.put(5, new String[] { "Dólar", "Peso colombiano" });
		opcoes.put(6, new String[] { "Peso colombiano", "Dólar" });

		Map<String, String> codigoMoeda = new HashMap<>();
		codigoMoeda.put("Dólar", "USD");
		codigoMoeda.put("Peso argentino", "ARS");
		codigoMoeda.put("Real Brasileiro", "BRL");
		codigoMoeda.put("Peso colombiano", "COP");

		List<Conversao> historico = new ArrayList<>();

		while (rodando) {
			System.out.println("*****************************************************************");
			System.out.println("Seja Bem-Vindo/a ao Conversor de Moeda =]");
			System.out.println();

			for (int i = 1; i <= opcoes.size(); i++) {
				String[] moedas = opcoes.get(i);
				System.out.println(i + ") " + moedas[0] + " =>> " + moedas[1]);
			}
			System.out.println((opcoes.size() + 1) + ") Mostrar histórico de conversões");
			System.out.println((opcoes.size() + 2) + ") Sair");
			System.out.println("**************************************************************************");
			System.out.print("Escolha uma opção válida: ");

			int opcao = 0;
			if (scanner.hasNextInt()) {
				opcao = scanner.nextInt();
				scanner.nextLine();
			} else {
				System.out.println("Entrada inválida. Tente novamente.");
				scanner.nextLine();
				continue;
			}

			if (opcao == opcoes.size() + 2) {
				rodando = false;
				System.out.println("Programa encerrado. Obrigado por usar o Conversor de Moedas!");
				break;
			}

			if (opcao == opcoes.size() + 1) {
				System.out.println("\nHistórico das conversões:");
				if (historico.isEmpty()) {
					System.out.println("Nenhuma conversão realizada ainda.");
				} else {
					for (Conversao c : historico) {
						System.out.println(c);
					}
				}
				System.out.println("***********************************************************");
				continue;
			}

			if (!opcoes.containsKey(opcao)) {
				System.out.println("Opção inválida!");
				continue;
			}

			System.out.print("Digite o valor que queira converter: ");
			double valor = 0;
			if (scanner.hasNextDouble()) {
				valor = scanner.nextDouble();
				scanner.nextLine();
			} else {
				System.out.println("Valor inválido. Tente novamente.");
				scanner.nextLine();
				continue;
			}

			String[] moedas = opcoes.get(opcao);
			String moedaOrigem = moedas[0];
			String moedaDestino = moedas[1];

			String moedaOrigemCodigo = codigoMoeda.get(moedaOrigem);
			String moedaDestinoCodigo = codigoMoeda.get(moedaDestino);

			try {
				double convertido = valor * service.getRate(moedaOrigemCodigo, moedaDestinoCodigo);

				String valorConvertidoFormatado = convertido < 0.01 && convertido > 0 ? "<0,01" : nf.format(convertido);

				System.out.println(nf.format(valor) + " " + moedaOrigem + " corresponde ao valor final de =>> "
						+ valorConvertidoFormatado + " " + moedaDestino);

				System.out.println("***********************************************************");

				LocalDateTime agora = LocalDateTime.now();
				Conversao conversao = new Conversao(moedaOrigem, moedaDestino, valor, convertido, agora);
				historico.add(conversao);

				String log = conversao.toString() + System.lineSeparator();
				try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
					writer.write(log);
				} catch (IOException e) {
					System.out.println("Erro ao gravar log: " + e.getMessage());
				}

			} catch (RuntimeException e) {
				System.out.println("Erro ao obter taxa de conversão: " + e.getMessage());
			}
		}

		scanner.close();
	}
}
