# 💱 Conversor de Moedas - Java

Um projeto simples em **Java** para conversão de moedas feito em desenvolvimento com a Alura e Oracle Next Education em tempo real utilizando uma API de taxas de câmbio.  
O programa roda no terminal, permite escolher pares de moedas, exibe o valor convertido e mantém um histórico de conversões.

---

## 🚀 Funcionalidades
- Conversão entre:
  - Dólar ↔ Peso Argentino
  - Dólar ↔ Real Brasileiro
  - Dólar ↔ Peso Colombiano
- Exibição de valores com duas casas decimais, com formatação em `pt-BR`
- Exibe `<0,01` quando o valor convertido for menor que 0,01
- Histórico de conversões disponível no programa
- Registro automático das conversões em arquivo `conversoes.log`
- Integração com [ExchangeRate API](https://www.exchangerate-api.com/) para obter taxas atualizadas

---

## 📦 Pré-requisitos
- **Java 17** ou superior instalado
- Conta e chave de API válida na [ExchangeRate API](https://www.exchangerate-api.com/)
- Conexão com a internet para buscar as taxas de câmbio

---

## ⚙️ Configuração e Execução

### 1. Clonar o repositório
```bash
git clone https://github.com/yarazip/ConversorMoedas.git
cd conversor-moedas-java
```

### 2. Configurar a chave da API como variável de ambiente

No Windows (Prompt de Comando):
```cmd
setx EXCHANGE_RATE_API_KEY "SUA_CHAVE_API"
```

No Linux/macOS (Terminal):
```bash
export EXCHANGE_RATE_API_KEY="SUA_CHAVE_API"
```

---

## 📂 Estrutura do projeto

```
src/
 ├─ br/com/conversoryara/ConversorDeMoedas/
 │   ├─ Main.java          # Classe principal com menu e fluxo do programa
 │   ├─ Conversao.java     # Modelo que representa uma conversão
 │
 ├─ com/conversor/
 │   ├─ CurrencyService.java # Serviço para buscar taxas na API ExchangeRate
 │   ├─ CurrencyResponse.java
```

---

## 📝 Exemplo de uso

```
*****************************************************************
Seja Bem-Vindo/a ao Conversor de Moeda =]

1) Dólar =>> Peso argentino
2) Peso argentino =>> Dólar
3) Dólar =>> Real Brasileiro
4) Real Brasileiro =>> Dólar
5) Dólar =>> Peso colombiano
6) Peso colombiano =>> Dólar
7) Mostrar histórico de conversões
8) Sair
**************************************************************************
Escolha uma opção válida: 6
Digite o valor que queira converter: 1
1,00 Peso colombiano corresponde ao valor final de =>> <0,01 Dólar
***********************************************************
```

---

## 📝 Histórico de conversões

Você pode visualizar as conversões feitas durante a execução selecionando a opção 8 no menu:

```
Histórico das conversões:
10/08/2025 14:32:01 - 1,00 Peso colombiano => <0,01 Dólar
09/08/2025 17:45:12 - 100,00 Dólar => 540,00 Real Brasileiro
...
```

---

## 📜 Licença

Este projeto é gratuito e de uso livre para fins educacionais e pessoais.

---

## 🤝 Contato

Qualquer dúvida ou sugestão, abra uma issue ou entre em contato.

---

**Obrigado por usar o Conversor de Moedas!**
