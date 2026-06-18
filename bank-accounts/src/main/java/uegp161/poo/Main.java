package uegp161.poo;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {

        public static void main(String[] args) throws IOException {

                HttpServer server = HttpServer.create(
                        new InetSocketAddress(8080), 
                        0
                );  

                server.createContext("/api/account-detail", Main::accountDetailHandler);


                server.start();

                System.out.println("Servidor iniciado en puerto 8080");

        }


        private static void accountDetailHandler(HttpExchange exchange) throws IOException {
                System.out.println("accountDetailHandler----");

                CuentaBancaria cuenta = new CuentaBancaria();

                Movimiento movimiento1 = new Transferencia();
                movimiento1.id = 1;

                sendJsonResponse(exchange, 200, cuenta);
        }


        private static void sendJsonResponse(
                HttpExchange exchange,
                int status,
                Object body) throws IOException {

                ObjectMapper mapper = new ObjectMapper();

                String json = mapper.writeValueAsString(body);
                

                exchange.getResponseHeaders().set("Content-Type", "application/json");

                exchange.sendResponseHeaders(status, json.getBytes().length);

                try (OutputStream os = exchange.getResponseBody()) {
                        os.write(json.getBytes());
                }
        }
}