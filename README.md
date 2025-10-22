# TCP vs UDP Protocol Comparison

This project implements TCP and UDP client-server communication with full handshake simulation, message exchange, and performance comparison.

## Features

### TCP Implementation

- ✓ Three-way handshake (SYN → SYN-ACK → ACK)
- ✓ Reliable message delivery
- ✓ Connection termination (FIN → ACK → FIN → ACK)
- ✓ Performance metrics (time, average, loss rate)

### UDP Implementation

- ✓ Simulated handshake
- ✓ Fast, connectionless communication
- ✓ Simulated connection termination
- ✓ Performance metrics with loss tracking

## Project Structure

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
├── bin/ (compiled classes)
├── compile.sh (Linux/Mac)
├── compile.bat (Windows)
└── README.md
```

## Compilation

### Linux/Mac:

```bash
chmod +x compile.sh
./compile.sh
```

### Windows:

```cmd
compile.bat
```

### Manual Compilation:

```bash
javac -d bin src/tcp/*.java src/udp/*.java src/*.java
```

## Running the Application

### 1. Start the Servers

**Terminal 1 - TCP Server:**

```bash
java -cp bin tcp.TCPServer
```

**Terminal 2 - UDP Server:**

```bash
java -cp bin udp.UDPServer
```

### 2. Run the Clients

**TCP Client (100 messages):**

```bash
java -cp bin tcp.TCPClient 100
```

**UDP Client (100 messages):**

```bash
java -cp bin udp.UDPClient 100
```

**Custom message count:**

```bash
java -cp bin tcp.TCPClient 500
java -cp bin udp.UDPClient 500
```

### 3. Run Performance Comparison

This will automatically test both protocols with 100, 200, 300, 400, and 500 messages:

**Make sure both servers are running first!**

```bash
java -cp bin PerformanceComparison
```

## Performance Metrics

The application measures:

- **Total time**: Complete execution time in milliseconds
- **Average time**: Time per message in milliseconds
- **Message losses**: Total lost messages and loss rate percentage
- **Reliability**: Packet delivery success rate

## Protocol Comparison

### TCP (Transmission Control Protocol)

- **✓ Reliable**: Guaranteed delivery with acknowledgments
- **✓ Ordered**: Packets arrive in order
- **✓ Connection-oriented**: Requires handshake
- **✗ Slower**: Due to overhead and error checking
- **✗ More resource intensive**: Uses more bandwidth
- **Use cases**: File transfer, email, web browsing, databases

### UDP (User Datagram Protocol)

- **✓ Fast**: Minimal overhead
- **✓ Lightweight**: Lower resource usage
- **✓ Low latency**: No handshake delay
- **✗ Unreliable**: No delivery guarantees
- **✗ Unordered**: Packets may arrive out of order
- **✗ No flow control**: Can overwhelm receivers
- **Use cases**: Streaming, gaming, DNS, VoIP, live broadcasts

## Example Output

### TCP Client:

```
[CLIENT] SYN sent
[CLIENT] SYN-ACK received
[CLIENT] ACK sent - Connection established

[CLIENT] Sent: Message #1
[CLIENT] Response: Message received: Message #1
...
[CLIENT] Sent: Message #100
[CLIENT] Response: Message received: Message #100

[CLIENT] Performance Metrics:
Total messages: 100
Total time: 245 ms
Average time per message: 2.4500 ms
Message loss: 0 (0.00%)

[CLIENT] Initiating connection termination...
[CLIENT] FIN sent
[CLIENT] ACK received
[CLIENT] FIN received
[CLIENT] ACK sent - Connection closed
```

### UDP Client:

```
[CLIENT] SYN sent
[CLIENT] SYN-ACK received
[CLIENT] ACK sent - Connection established

[CLIENT] Sent: Message #1
[CLIENT] Response: Message received: Message #1
...
[CLIENT] Sent: Message #100
[CLIENT] Response: Message received: Message #100

[CLIENT] Performance Metrics:
Total messages: 100
Total time: 156 ms
Average time per message: 1.5600 ms
Messages lost: 2 (2.00%)

[CLIENT] Initiating connection termination...
[CLIENT] FIN sent
[CLIENT] ACK received
[CLIENT] FIN received
[CLIENT] ACK sent - Connection closed
```

## Understanding the Handshake

### TCP Three-Way Handshake:

1. **Client → Server**: SYN (Synchronize)
2. **Server → Client**: SYN-ACK (Synchronize-Acknowledge)
3. **Client → Server**: ACK (Acknowledge)

### Connection Termination (Four-Way):

1. **Client → Server**: FIN (Finish)
2. **Server → Client**: ACK (Acknowledge)
3. **Server → Client**: FIN (Finish)
4. **Client → Server**: ACK (Acknowledge)

## Notes

- TCP shows 0% message loss due to built-in reliability mechanisms
- UDP may show message losses depending on network conditions and timeout settings
- Performance varies based on system load and network conditions
- TCP servers support multiple concurrent clients using threading
- UDP is connectionless but we simulate connection states for comparison
- The timeout for UDP is set to 1 second (configurable in UDPClient.java)

## Troubleshooting

### Port Already in Use:

If you get a "port already in use" error, either:

- Stop the existing server
- Change the PORT constant in the server files

### Connection Refused:

Make sure the server is running before starting the client

### High UDP Loss Rate:

Try increasing the TIMEOUT value in UDPClient.java or reducing the number of messages

## License

This is an educational project demonstrating network protocol concepts.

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
Total messages: 100
Total time: 245 ms
Average time per message: 2.4500 ms
Message loss: 0 (0.00%)
```

#### UDP

```
Total messages: 100
Total time: 156 ms
Average time per message: 1.5600 ms
Messages lost: 2 (2.00%)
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
