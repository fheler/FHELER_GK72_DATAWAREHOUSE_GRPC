import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;

import fheler_gk72_datawarehouse_grpc.grpc.HelloWorldServiceGrpc;
import fheler_gk72_datawarehouse_grpc.grpc.HelloRequest;
import fheler_gk72_datawarehouse_grpc.grpc.HelloResponse;
import fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseServiceGrpc;
import fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord;
import fheler_gk72_datawarehouse_grpc.grpc.AckResponse;


public class HelloWorldServer {

    private static final int PORT = 50052;
    private Server server;

    public void start() throws IOException {
        server = ServerBuilder.forPort(PORT)
                .addService(new HelloWorldServiceImpl())
                .addService(new DataWarehouseServiceImpl())
                .build()
                .start();
    }


    public void blockUntilShutdown() throws InterruptedException {
        if (server == null) {
            return;
        }
        server.awaitTermination();
    }


    public static void main(String[] args) throws InterruptedException, IOException {
        HelloWorldServer server = new HelloWorldServer();
        System.out.println("\n\n");
        System.out.println("HelloWorld Service is running!");
        System.out.println("DataWarehouse Service is running!");
        System.out.println("\n\n");
        server.start();
        server.blockUntilShutdown();
    }

}