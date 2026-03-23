package trabalhoredes;

import java.io.*;
import java.net.*;
import java.util.*;

public class NetInspector {

    public static void main(String[] args) {

        String dominio;

        if (args.length == 0) {
            try (Scanner scanner = new Scanner(System.in)) {
				System.out.print("Digite o domínio: ");
				dominio = scanner.nextLine();
			}
        } else {
            dominio = args[0];
        }

        System.out.println("\n===== NETINSPECTOR =====");
        System.out.println("Domínio analisado: " + dominio);
        System.out.println();

        try {
            resolverDNS(dominio);
            testarPortas(dominio);
            realizarHTTP(dominio);

        } catch (Exception e) {
            System.out.println("Erro geral: " + e.getMessage());
        }
    }

    public static void resolverDNS(String dominio) {
        try {
            long inicio = System.currentTimeMillis();
            InetAddress endereco = InetAddress.getByName(dominio);
            long fim = System.currentTimeMillis();

            String ip = endereco.getHostAddress();
            String tipo = ip.contains(":") ? "AAAA (IPv6)" : "A (IPv4)";
            long tempo = fim - inicio;

            System.out.println("=== Resolução DNS ===");
            System.out.println("IP: " + ip);
            System.out.println("Tipo: " + tipo);
            System.out.println("Tempo DNS: " + tempo + " ms\n");

        } catch (Exception e) {
            System.out.println("Erro na resolução DNS: " + e.getMessage());
        }
    }

    public static void testarPortas(String dominio) {
        int[] portas = {80, 443, 21};

        System.out.println("=== Teste de Portas TCP ===");

        for (int porta : portas) {
            try (Socket socket = new Socket()) {

                socket.connect(new InetSocketAddress(dominio, porta), 2000);
                System.out.println("Porta " + porta + ": aberta");

            } catch (Exception e) {
                System.out.println("Porta " + porta + ": fechada");
            }
        }

        System.out.println();
    }

    public static void realizarHTTP(String dominio) {
        System.out.println("=== Comunicação HTTP Manual ===");

        try (Socket socket = new Socket(dominio, 80)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream());
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String request =
                    "GET / HTTP/1.1\r\n" +
                    "Host: " + dominio + "\r\n" +
                    "Connection: close\r\n\r\n";

            out.print(request);
            out.flush();

            String linha;
            Map<String, String> headers = new HashMap<>();
            boolean primeiro = true;
            int contentLength = -1;
            int statusCode = -1;

            while ((linha = in.readLine()) != null) {
                if (linha.isEmpty()) break;

                if (primeiro) {
                    String[] partes = linha.split(" ");
                    if (partes.length >= 2) {
                        statusCode = Integer.parseInt(partes[1]);
                    }
                    primeiro = false;
                } else {
                    int sep = linha.indexOf(":");
                    if (sep > 0) {
                        String chave = linha.substring(0, sep).trim();
                        String valor = linha.substring(sep + 1).trim();
                        headers.put(chave, valor);

                        if (chave.equalsIgnoreCase("Content-Length")) {
                            contentLength = Integer.parseInt(valor);
                        }
                    }
                }
            }

            System.out.println("HTTP Status: " + statusCode);
            System.out.println("Servidor: " + headers.getOrDefault("Server", "Não informado"));
            System.out.println("Content-Type: " + headers.getOrDefault("Content-Type", "Não informado"));
            System.out.println("Content-Length: " + contentLength);
            System.out.println("Date: " + headers.getOrDefault("Date", "Não informado"));
            System.out.println();

        } catch (Exception e) {
            System.out.println("Erro HTTP: " + e.getMessage());
        }
    }
}
