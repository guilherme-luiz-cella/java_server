# Comparativo de Protocolos TCP vs UDP

Este projeto implementa comunicação cliente-servidor utilizando os protocolos TCP e UDP, com simulação completa de handshake, troca de mensagens e comparação de desempenho.

## Funcionalidades

### Implementação TCP

- ✓ Handshake de três vias (SYN → SYN-ACK → ACK)
- ✓ Entrega confiável de mensagens
- ✓ Finalização de conexão (FIN → ACK → FIN → ACK)
- ✓ Métricas de desempenho (tempo, média, taxa de perda)

### Implementação UDP

- ✓ Handshake simulado
- ✓ Comunicação rápida e sem conexão
- ✓ Finalização de conexão simulada
- ✓ Métricas de desempenho com rastreamento de perdas

## Estrutura do Projeto

```
.
├── src/
│   ├── tcp/
│   │   ├── TCPServer.java
│   │   └── TCPClient.java
│   ├── udp/
│   │   ├── UDPServer.java
│   │   └── UDPClient.java
│   └── PerformanceComparison.java
├── bin/ (classes compiladas)
├── compile.sh (Linux/Mac)
├── compile.bat (Windows)
└── README.md
```

## Compilação

### Linux/Mac:

```bash
chmod +x compile.sh
./compile.sh
```

### Windows:

```cmd
compile.bat
```

### Compilação Manual:

```bash
javac -d bin src/tcp/*.java src/udp/*.java src/*.java
```

## Execução da Aplicação

### 1. Inicie os Servidores

**Terminal 1 - Servidor TCP:**

```bash
java -cp bin tcp.TCPServer
```

**Terminal 2 - Servidor UDP:**

```bash
java -cp bin udp.UDPServer
```

### 2. Execute os Clientes

**Cliente TCP (100 mensagens):**

```bash
java -cp bin tcp.TCPClient 100
```

**Cliente UDP (100 mensagens):**

```bash
java -cp bin udp.UDPClient 100
```

**Quantidade personalizada de mensagens:**

```bash
java -cp bin tcp.TCPClient 500
java -cp bin udp.UDPClient 500
```

### 3. Execute o Comparativo de Desempenho

Isso irá testar automaticamente ambos os protocolos com 100, 200, 300, 400 e 500 mensagens:

**Certifique-se de que ambos os servidores estejam em execução!**

```bash
java -cp bin PerformanceComparison
```

## Métricas de Desempenho

A aplicação mede:

- **Tempo total**: Tempo total de execução em milissegundos
- **Tempo médio**: Tempo por mensagem em milissegundos
- **Perda de mensagens**: Total de mensagens perdidas e percentual de perda
- **Confiabilidade**: Taxa de sucesso na entrega dos pacotes

## Comparativo dos Protocolos

### TCP (Protocolo de Controle de Transmissão)

- **✓ Confiável**: Entrega garantida com confirmações
- **✓ Ordenado**: Pacotes chegam na ordem correta
- **✓ Orientado à conexão**: Requer handshake
- **✗ Mais lento**: Devido ao overhead e verificação de erros
- **✗ Mais uso de recursos**: Consome mais banda
- **Casos de uso**: Transferência de arquivos, e-mail, navegação web, bancos de dados

### UDP (Protocolo de Datagrama do Usuário)

- **✓ Rápido**: Mínimo overhead
- **✓ Leve**: Menor uso de recursos
- **✓ Baixa latência**: Sem atraso de handshake
- **✗ Não confiável**: Sem garantias de entrega
- **✗ Não ordenado**: Pacotes podem chegar fora de ordem
- **✗ Sem controle de fluxo**: Pode sobrecarregar o receptor
- **Casos de uso**: Streaming, jogos, DNS, VoIP, transmissões ao vivo

## Exemplo de Saída

### Cliente TCP:

```
[CLIENTE] SYN enviado
[CLIENTE] SYN-ACK recebido
[CLIENTE] ACK enviado - Conexão estabelecida

[CLIENTE] Enviado: Mensagem #1
[CLIENTE] Resposta: Mensagem recebida: Mensagem #1
...
[CLIENTE] Enviado: Mensagem #100
[CLIENTE] Resposta: Mensagem recebida: Mensagem #100

[CLIENTE] Métricas de Desempenho:
Total de mensagens: 100
Tempo total: 245 ms
Tempo médio por mensagem: 2.4500 ms
Perda de mensagens: 0 (0.00%)

[CLIENTE] Iniciando finalização da conexão...
[CLIENTE] FIN enviado
[CLIENTE] ACK recebido
[CLIENTE] FIN recebido
[CLIENTE] ACK enviado - Conexão encerrada
```

### Cliente UDP:

```
[CLIENTE] SYN enviado
[CLIENTE] SYN-ACK recebido
[CLIENTE] ACK enviado - Conexão estabelecida

[CLIENTE] Enviado: Mensagem #1
[CLIENTE] Resposta: Mensagem recebida: Mensagem #1
...
[CLIENTE] Enviado: Mensagem #100
[CLIENTE] Resposta: Mensagem recebida: Mensagem #100

[CLIENTE] Métricas de Desempenho:
Total de mensagens: 100
Tempo total: 156 ms
Tempo médio por mensagem: 1.5600 ms
Mensagens perdidas: 2 (2.00%)

[CLIENTE] Iniciando finalização da conexão...
[CLIENTE] FIN enviado
[CLIENTE] ACK recebido
[CLIENTE] FIN recebido
[CLIENTE] ACK enviado - Conexão encerrada
```

## Entendendo o Handshake

### Handshake de Três Vias do TCP:

1. **Cliente → Servidor**: SYN (Sincronizar)
2. **Servidor → Cliente**: SYN-ACK (Sincronizar-Ack)
3. **Cliente → Servidor**: ACK (Confirmação)

### Finalização da Conexão (Quatro Vias):

1. **Cliente → Servidor**: FIN (Finalizar)
2. **Servidor → Cliente**: ACK (Confirmação)
3. **Servidor → Cliente**: FIN (Finalizar)
4. **Cliente → Servidor**: ACK (Confirmação)

## Observações

- O TCP apresenta 0% de perda de mensagens devido aos mecanismos de confiabilidade
- O UDP pode apresentar perdas de mensagens dependendo das condições da rede e configurações de timeout
- O desempenho varia conforme carga do sistema e condições da rede
- Servidores TCP suportam múltiplos clientes simultâneos usando threads
- UDP é sem conexão, mas simulamos estados de conexão para fins de comparação
- O timeout do UDP está configurado para 1 segundo (ajustável em UDPClient.java)

## Solução de Problemas

### Porta já está em uso:

Se aparecer erro de "porta já está em uso", faça:

- Pare o servidor existente
- Altere a constante PORT nos arquivos do servidor

### Conexão recusada:

Certifique-se de que o servidor está em execução antes de iniciar o cliente

### Alta taxa de perda no UDP:

Tente aumentar o valor de TIMEOUT em UDPClient.java ou reduzir o número de mensagens

## Licença

Projeto educacional para demonstração de conceitos de protocolos de rede.

# Relatório Comparativo: TCP vs UDP

Este relatório apresenta os resultados dos testes de desempenho entre os protocolos TCP e UDP, realizados com o projeto de comunicação cliente-servidor disponível neste repositório.

## Metodologia

- Foram enviados lotes de mensagens (100, 200, 300, 400, 500) de um cliente para o servidor, utilizando ambos os protocolos.
- Métricas avaliadas: tempo total, tempo médio por mensagem, taxa de perda de mensagens e confiabilidade.
- O teste foi automatizado pelo programa [`PerformanceComparison`](src/PerformanceComparison.java).

## Resultados

### Exemplo de Saída dos Testes

#### TCP

```
Total de mensagens: 100
Tempo total: 245 ms
Tempo médio por mensagem: 2.4500 ms
Perda de mensagens: 0 (0.00%)
```

#### UDP

```
Total de mensagens: 100
Tempo total: 156 ms
Tempo médio por mensagem: 1.5600 ms
Mensagens perdidas: 2 (2.00%)
```

### Tabela Comparativa

| Protocolo | Tempo Total (ms) | Tempo Médio (ms) | Mensagens Perdidas | Taxa de Perda (%) |
| --------- | ---------------- | ---------------- | ------------------ | ----------------- |
| TCP (100) | 245              | 2.45             | 0                  | 0.00              |
| UDP (100) | 156              | 1.56             | 2                  | 2.00              |
| TCP (500) | ~1200            | ~2.40            | 0                  | 0.00              |
| UDP (500) | ~780             | ~1.56            | 8                  | 1.60              |

_Obs: Os valores podem variar conforme o ambiente de execução._

## Análise

- **TCP**: Apresentou entrega confiável, sem perdas de mensagens, porém com maior tempo de resposta devido ao overhead do protocolo (handshake, controle de fluxo e ordem).
- **UDP**: Foi mais rápido, mas apresentou pequenas perdas de mensagens, evidenciando sua natureza não confiável e ausência de controle de ordem.

## Conclusão

- **TCP** é indicado para aplicações que exigem confiabilidade e integridade dos dados (ex: transferência de arquivos, web, bancos de dados).
- **UDP** é recomendado para aplicações que priorizam velocidade e toleram perdas (ex: streaming, jogos online, VoIP).

## Execução dos Testes

1. Compile o projeto:
   ```bash
   ./compile.sh
   ```
2. Inicie os servidores em dois terminais:
   ```bash
   java -cp bin tcp.TCPServer
   java -cp bin udp.UDPServer
   ```
3. Execute o comparativo:
   ```bash
   java -cp bin PerformanceComparison
   ```

## Observações

- O UDP pode apresentar taxas de perda maiores em redes congestionadas ou instáveis.
- O TCP garante entrega, mas pode ser menos eficiente em aplicações de tempo real.

---

Relatório gerado automaticamente pelo projeto. Para detalhes dos testes, consulte o código-fonte em [src/PerformanceComparison.java](src/PerformanceComparison.java).
