import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import fheler_gk72_datawarehouse_grpc.grpc.HelloWorldServiceGrpc;
import fheler_gk72_datawarehouse_grpc.grpc.HelloRequest;
import fheler_gk72_datawarehouse_grpc.grpc.HelloResponse;

public class HelloWorldClient {

    public static void main(String[] args) {

        String firstname = args.length > 0 ? args[0] : "Max";
        String lastname = args.length > 1 ? args[1] : "Mustermann";

        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 50052)
                .usePlaintext()
                .build();

        HelloWorldServiceGrpc.HelloWorldServiceBlockingStub stub = HelloWorldServiceGrpc.newBlockingStub(channel);

        HelloRequest request = HelloRequest.newBuilder()
                .setFirstname(firstname)
                .setLastname(lastname)
                .build();

        HelloResponse response = stub.hello(request);

        System.out.println(response.getText());

        channel.shutdown();
    }
}
