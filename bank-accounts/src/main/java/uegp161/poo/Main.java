package uegp161.poo;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Type;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.reflect.TypeToken;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

public class Main {

        public static void main(String[] args) throws IOException {

                HttpServer server = HttpServer.create(
                                new InetSocketAddress(8080),
                                0);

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

                String response = "pong";

                exchange.sendResponseHeaders(200, response.getBytes().length);

                try (OutputStream os = exchange.getResponseBody()) {
                        os.write(response.getBytes());
                }
        }

        private static void cuentaHandler(HttpExchange exchange) throws IOException {
                System.out.println("Ejecutando cuentaHandler() ...");

                CuentaBancaria cuenta = new CuentaBancaria();

                sendJsonResponse(exchange, 200, cuenta);
        }

        public static void cuentaEjecutivoHandler(HttpExchange exchange) throws IOException {
                System.out.println("Ejecutando cuentaEjecutivoHandler() ...");

                Ejecutivo ejecutivo = new Ejecutivo();

                sendJsonResponse(exchange, 200, ejecutivo);
        }

        private static void cuentaTitularHandler(HttpExchange exchange) throws IOException {
                System.out.println("Ejecutando cuentaTitularHandler() ...");

                Titular titular = new Titular();

                sendJsonResponse(exchange, 200, titular);
        }

        private static void cuentaMovimientosHandler(HttpExchange exchange) throws IOException {
                System.out.println("Ejecutando cuentaMovimientosHandler() ...");

                Movimiento movimiento = new Movimiento();
                List<Movimiento> movimientos = new ArrayList<>();
                movimientos.add(movimiento);

                sendJsonResponse(exchange, 200, movimientos);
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

        private static List<CuentaBancaria> getCuentasBancarias() {
                Type tipoListaCuentas = new TypeToken<List<CuentaBancaria>>() {
                }.getType();

                List<CuentaBancaria> cuentas = JsonUtil.leerLista("cuentasBancarias.json", tipoListaCuentas);

                return cuentas;
        }

        private static List<Titular> getTitulares() {
                Type tipoListaTitular = new TypeToken<List<Titular>>() {
                }.getType();

                List<Titular> titulares = JsonUtil.leerLista("titulares.json", tipoListaTitular);

                for (Titular titular : titulares) {
                        System.out.println(titular.getNombre());
                }

                return titulares;
        }

        private static List<Movimiento> getMovimientos() {
                Type tipoListaMovimientos = new TypeToken<List<Movimiento>>() {
                }.getType();

                List<Movimiento> movimientos = JsonUtil.leerLista("movimientos.json", tipoListaMovimientos);

                for (Movimiento movimiento : movimientos) {
                        System.out.println(movimiento.getId());
                }
                return movimientos;
        }
}