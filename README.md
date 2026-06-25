# Integração API OpenRouter com Java

Este projeto é um modelo simples de API que visa exemplificar como realizar a integração e o uso do **OpenRouter** utilizando a linguagem **Java**.

## 🚀 Tecnologias e Bibliotecas

O projeto foi desenvolvido utilizando tecnologias padrão do Java SE, sem a necessidade de frameworks complexos, para manter o exemplo didático e leve:

- **Java 11+**: Utiliza a biblioteca nativa `java.net.http.HttpClient` para realizar as requisições HTTP.
- **Java Properties**: Para gerenciamento de configurações externas através do arquivo `config.properties`.
- **JSON**: Manipulação manual de strings JSON para o payload de envio e exibição da resposta.

## 📋 Pré-requisitos

Antes de rodar o projeto, você precisará:

1.  **Conta no OpenRouter**: Crie uma conta em [openrouter.ai](https://openrouter.ai/).
2.  **Chave de API (API Key)**: Após criar a conta, gere uma chave de API no painel do OpenRouter.
3.  **Java JDK**: Certifique-se de ter o JDK 11 ou superior instalado em sua máquina.

## 🔧 Configuração e Uso

1.  **Baixar o projeto**: Clone ou baixe os arquivos deste repositório.
2.  **Configurar sua API Key**:
    - Localize o arquivo `config.properties` na raiz do projeto.
    - Substitua o valor `sua-api-key-aqui` pela sua chave real gerada no OpenRouter:
      ```properties
      api.key=sk-or-v1-seu-codigo-aqui
      ```
3.  **Executar**: Compile e execute a classe `Main.java`. Se estiver usando uma IDE (como IntelliJ ou VS Code), basta rodar o método `main`.

## 🧪 Onde alterar os textos para testes

Você pode personalizar o comportamento da IA e os testes nos seguintes locais:

1.  **Prompts de Sistema e Parâmetros (`config.properties`)**:
    - `system.prompt`: Define como a IA deve se comportar (ex: "Você é um assistente útil").
    - `models`: Lista de modelos de IA separados por vírgula (ex: `arcee-ai/trinity-large-preview:free,nvidia/nemotron-3-nano-30b-a3b:free`).
    - `sort.by`: Critério de escolha entre os modelos (ex: `price`, `throughput`, `latency`).
    - `temperature` e `max.tokens`: Ajustam a criatividade e o tamanho da resposta.

2.  **Prompt de Consulta (`src/Main.java`)**:
    - No arquivo `Main.java`, dentro do método `main`, você encontrará a variável `prompt`:
      ```java
      String prompt = "Explique brevemente o que é Inteligência Artificial.";
      ```
    - Altere este texto para testar diferentes perguntas e comandos.

---
Este projeto serve como base para estudos de integração de APIs de Inteligência Artificial em aplicações Java.
