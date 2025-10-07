import io.grpc.stub.StreamObserver;

import fheler_gk72_datawarehouse_grpc.grpc.HelloWorldServiceGrpc;
import fheler_gk72_datawarehouse_grpc.grpc.HelloRequest;
import fheler_gk72_datawarehouse_grpc.grpc.HelloResponse;

public class HelloWorldServiceImpl extends HelloWorldServiceGrpc.HelloWorldServiceImplBase {

    @Override
    public void hello(HelloRequest request, StreamObserver<HelloResponse> responseObserver) {

        System.out.println("Handling hello endpoint: " + request.toString());

        String text = "Hello World, " + request.getFirstname() + " " + request.getLastname();
        HelloResponse response = HelloResponse.newBuilder().setText(text).build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
