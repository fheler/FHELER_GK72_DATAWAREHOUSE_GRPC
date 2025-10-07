import fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseServiceGrpc;
import fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord;
import fheler_gk72_datawarehouse_grpc.grpc.AckResponse;
import io.grpc.stub.StreamObserver;

public class DataWarehouseServiceImpl extends DataWarehouseServiceGrpc.DataWarehouseServiceImplBase {

    @Override
    public void sendRecord(DataWarehouseRecord request, StreamObserver<AckResponse> responseObserver) {

        System.out.println("Received DataWarehouse record:");
        System.out.println("ID: " + request.getId());
        System.out.println("Product: " + request.getProduct());
        System.out.println("Amount: " + request.getAmount());
        System.out.println("Timestamp: " + request.getTimestamp());

        AckResponse response = AckResponse.newBuilder()
                .setMessage("Record received successfully")
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
