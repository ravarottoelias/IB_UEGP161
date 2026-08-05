package uegp161.poo;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {

        public static void main(String[] args) throws IOException {

                HttpServer server = HttpServer.create(
                        new InetSocketAddress(8080), 
                        0
                );  

                server.createContext("/api/cuenta", Main::cuentaHandler);

                server.createContext("/api/cuenta/movimientos", Main::cuentaMovimientosHandler);

                server.createContext("/api/cuenta/titular", Main::cuentaTitularHandler);

                server.createContext("/api/cuenta/ejecutivo", Main::cuentaEjecutivoHandler);

                server.createContext("/api/ping", Main::pingPongHandler);


                server.start();

                System.out.println("================================================================");
                System.out.println("Servidor iniciado en puerto 8080");
                System.out.println("================================================================");

        }

        private static void pingPongHandler(HttpExchange exchange) throws IOException {
                System.out.println("Ejecutando pingPongHandler() ...");

                ApiResponse<String> apiResponse = new ApiResponse<>(
                        200,
                        "Ping exitoso",
                        "pong"
                );

                sendJsonResponse(exchange, 200, apiResponse);
        }


        private static void cuentaHandler(HttpExchange exchange) throws IOException {
                System.out.println("Ejecutando cuentaHandler() ...");

                CuentaBancaria cuenta = new CuentaBancaria();

                ApiResponse<CuentaBancaria> apiResponse = new ApiResponse<>(
                        200,
                        "Detalle de cuenta",
                        cuenta
                );

                sendJsonResponse(exchange, 200, apiResponse);
        }

        public static void cuentaEjecutivoHandler(HttpExchange exchange) throws IOException {
                System.out.println("Ejecutando cuentaEjecutivoHandler() ...");

                Ejecutivo ejecutivo = new Ejecutivo();

                ApiResponse<Ejecutivo> apiResponse = new ApiResponse<>(
                        200,
                        "Detalle de ejecutivo",
                        ejecutivo
                );

                sendJsonResponse(exchange, 200, apiResponse);
        }

        private static void cuentaTitularHandler(HttpExchange exchange) throws IOException {
                System.out.println("Ejecutando cuentaTitularHandler() ...");

                Titular titular = new Titular();

                ApiResponse<Titular> apiResponse = new ApiResponse<>(
                        200,
                        "Detalle de titular",
                        titular
                );

                sendJsonResponse(exchange, 200, apiResponse);
        }

        private static void cuentaMovimientosHandler(HttpExchange exchange) throws IOException {
                System.out.println("Ejecutando cuentaMovimientosHandler() ...");

                Movimiento movimiento = new Movimiento();
                List<Movimiento> movimientos = new ArrayList<>();
                movimientos.add(movimiento);

                ApiResponse<List<Movimiento>> apiResponse = new ApiResponse<>(
                        200,
                        "Lista de movimientos",
                        movimientos
                );

                sendJsonResponse(exchange, 200, apiResponse);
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