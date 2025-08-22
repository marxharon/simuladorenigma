# Enigma Spring WAR (sem JavaScript)

Aplicação Spring Boot empacotada como **WAR**, com renderização **Thymeleaf** (todo o processamento no servidor) para simular a máquina **Enigma**.

## Como funciona (algoritmo)

1. **Normalização**: Converter a entrada para maiúsculas. Caracteres fora de `A–Z` são preservados sem cifragem.
2. **Stepping**: A cada letra processada, o rotor direito avança uma posição (`+1 mod 26`). Quando dá a volta (volta ao `0`), o rotor do meio avança; e, quando o do meio dá a volta, o da esquerda avança (odômetro simples).
3. **Passagem direta (R→L)**: A letra (0..25) atravessa o **Rotor 1 (direito)**, depois **Rotor 2**, e por fim **Rotor 3 (esquerdo)**. Cada rotor aplica sua fiação com o **offset** da posição atual.
4. **Reflexão**: A letra é refletida por um refletor fixo (B ou C), retornando outro valor 0..25.
5. **Passagem inversa (L→R)**: A letra volta pelos rotores **na ordem inversa** usando o **mapeamento inverso** de cada rotor, novamente considerando o offset atual.
6. **Saída**: Transformar 0..25 de volta em `A..Z` e concatenar ao resultado.

> Observação: Esta implementação usa **stepping simplificado (odômetro)** para permitir fiações customizadas. Se quiser simular a **dupla batida** e **notches** históricos, adicione modelos de rotores com fendas (ex.: I=Q, II=E, III=V, etc.) e altere a lógica de avanço.

## Executar localmente

Requisitos: **JDK 21** e **Maven 3.9+**.

```bash
mvn clean package
```

Gerará `target/enigma-spring-war-1.0.0.war`.

### Executar com Docker (recomendado p/ Railway)

```bash
docker build -t enigma-war .
docker run -p 8080:8080 enigma-war
```

Acesse: http://localhost:8080

## Deploy no Railway

### Opção 1 — Repositório + Dockerfile
1. Suba estes arquivos para um repositório Git (GitHub).
2. No Railway, crie um **New Project → Deploy from GitHub Repo**.
3. Railway detectará o `Dockerfile`. Aceite as configurações padrão.
4. Após o deploy, acesse a URL pública do serviço.

### Opção 2 — CLI (avançado)
- `railway up` a partir deste diretório com o `Dockerfile` presente.

> Dica: o app respeita `PORT` via `server.port=${PORT:8080}` ao rodar com Spring; no contêiner Tomcat, a aplicação WAR é publicada como **ROOT.war**.

## Estrutura

```
src/
  main/
    java/com/example/enigma/
      EnigmaApplication.java
      EnigmaController.java
      EnigmaMachine.java
      Rotor.java
      Reflector.java
    resources/
      templates/index.html
      application.properties
Dockerfile
pom.xml
```

## Teste rápido
- Deixe as fiações padrão dos rotores (I, II, III) e o refletor **B**.
- Posições iniciais: `A-A-A`.
- Texto: `HELLO WORLD` → o resultado deve ser determinístico (note que, sem plugboard e com stepping simplificado, difere de uma Enigma histórica).

## Sem JavaScript
Toda a interação é via **formulário HTML** que envia `POST` para `/simulate`. O servidor processa e retorna o HTML com o resultado — nenhum JS é usado.


## Novidades: Plugboard e Notches (dupla batida)
- **Plugboard (Steckerbrett)**: informe pares como `AB CD EF` (máx. 13 pares). Letras fora de A–Z são ignoradas; pares repetidos são descartados.
- **Notches + Double-stepping**: cada rotor possui uma letra de turnover (p.ex., I=Q, II=E, III=V). A lógica histórica de **dupla batida** foi implementada:
  - Se o **rotor do meio** está no notch, **ele e o rotor da esquerda** avançam.
  - Se o **rotor da direita** está no notch, o **rotor do meio** também avança.
  - O **rotor direito** avança a cada tecla.
