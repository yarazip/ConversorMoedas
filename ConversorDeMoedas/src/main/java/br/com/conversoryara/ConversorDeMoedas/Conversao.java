package br.com.conversoryara.ConversorDeMoedas;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Conversao {
	private String origem;
	private String destino;
	private double valorOriginal;
	private double valorConvertido;
	private LocalDateTime dataHora;

	public Conversao(String origem, String destino, double valorOriginal, double valorConvertido,
			LocalDateTime dataHora) {
		this.origem = origem;
		this.destino = destino;
		this.valorOriginal = valorOriginal;
		this.valorConvertido = valorConvertido;
		this.dataHora = dataHora;
	}

	@Override
	public String toString() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		NumberFormat nf = NumberFormat.getNumberInstance(Locale.forLanguageTag("pt-BR"));
		nf.setMinimumFractionDigits(2);
		nf.setMaximumFractionDigits(2);

		String valorConvertidoFormatado = valorConvertido < 0.01 && valorConvertido > 0 ? "<0,01"
				: nf.format(valorConvertido);

		return String.format("%s - %s %s => %s %s", dataHora.format(formatter), nf.format(valorOriginal), origem,
				valorConvertidoFormatado, destino);
	}

	public String getOrigem() {
		return origem;
	}

	public void setOrigem(String origem) {
		this.origem = origem;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public double getValorOriginal() {
		return valorOriginal;
	}

	public void setValorOriginal(double valorOriginal) {
		this.valorOriginal = valorOriginal;
	}

	public double getValorConvertido() {
		return valorConvertido;
	}

	public void setValorConvertido(double valorConvertido) {
		this.valorConvertido = valorConvertido;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

}
