import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseServiceGrpc;
import fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord;
import fheler_gk72_datawarehouse_grpc.grpc.AckResponse;

public class DataWarehouseClient {

    public static void main(String[] args) {

        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 50052)
                .usePlaintext()
                .build();

        DataWarehouseServiceGrpc.DataWarehouseServiceBlockingStub stub =
                DataWarehouseServiceGrpc.newBlockingStub(channel);

        DataWarehouseRecord record = DataWarehouseRecord.newBuilder()
                .setId(1)
                .setProduct("Laptop")
                .setAmount(1200.5)
                .setTimestamp("2025-10-07T14:00:00")
                .build();

        AckResponse ack = stub.sendRecord(record);

        System.out.println(ack.getMessage());
        System.out.println("Sent record: " + record);
        System.out.println("Server ack: " + ack.getMessage());


        channel.shutdown();
    }
}
