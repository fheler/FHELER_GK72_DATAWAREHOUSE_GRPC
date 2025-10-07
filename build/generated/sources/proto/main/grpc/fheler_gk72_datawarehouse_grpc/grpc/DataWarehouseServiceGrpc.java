package fheler_gk72_datawarehouse_grpc.grpc;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.70.0)",
    comments = "Source: hello.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class DataWarehouseServiceGrpc {

  private DataWarehouseServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "DataWarehouseService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord,
      fheler_gk72_datawarehouse_grpc.grpc.AckResponse> getSendRecordMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "sendRecord",
      requestType = fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord.class,
      responseType = fheler_gk72_datawarehouse_grpc.grpc.AckResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord,
      fheler_gk72_datawarehouse_grpc.grpc.AckResponse> getSendRecordMethod() {
    io.grpc.MethodDescriptor<fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord, fheler_gk72_datawarehouse_grpc.grpc.AckResponse> getSendRecordMethod;
    if ((getSendRecordMethod = DataWarehouseServiceGrpc.getSendRecordMethod) == null) {
      synchronized (DataWarehouseServiceGrpc.class) {
        if ((getSendRecordMethod = DataWarehouseServiceGrpc.getSendRecordMethod) == null) {
          DataWarehouseServiceGrpc.getSendRecordMethod = getSendRecordMethod =
              io.grpc.MethodDescriptor.<fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord, fheler_gk72_datawarehouse_grpc.grpc.AckResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "sendRecord"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  fheler_gk72_datawarehouse_grpc.grpc.AckResponse.getDefaultInstance()))
              .setSchemaDescriptor(new DataWarehouseServiceMethodDescriptorSupplier("sendRecord"))
              .build();
        }
      }
    }
    return getSendRecordMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static DataWarehouseServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DataWarehouseServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DataWarehouseServiceStub>() {
        @java.lang.Override
        public DataWarehouseServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DataWarehouseServiceStub(channel, callOptions);
        }
      };
    return DataWarehouseServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports all types of calls on the service
   */
  public static DataWarehouseServiceBlockingV2Stub newBlockingV2Stub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DataWarehouseServiceBlockingV2Stub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DataWarehouseServiceBlockingV2Stub>() {
        @java.lang.Override
        public DataWarehouseServiceBlockingV2Stub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DataWarehouseServiceBlockingV2Stub(channel, callOptions);
        }
      };
    return DataWarehouseServiceBlockingV2Stub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static DataWarehouseServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DataWarehouseServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DataWarehouseServiceBlockingStub>() {
        @java.lang.Override
        public DataWarehouseServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DataWarehouseServiceBlockingStub(channel, callOptions);
        }
      };
    return DataWarehouseServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static DataWarehouseServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<DataWarehouseServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<DataWarehouseServiceFutureStub>() {
        @java.lang.Override
        public DataWarehouseServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new DataWarehouseServiceFutureStub(channel, callOptions);
        }
      };
    return DataWarehouseServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void sendRecord(fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord request,
        io.grpc.stub.StreamObserver<fheler_gk72_datawarehouse_grpc.grpc.AckResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSendRecordMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service DataWarehouseService.
   */
  public static abstract class DataWarehouseServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return DataWarehouseServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service DataWarehouseService.
   */
  public static final class DataWarehouseServiceStub
      extends io.grpc.stub.AbstractAsyncStub<DataWarehouseServiceStub> {
    private DataWarehouseServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DataWarehouseServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DataWarehouseServiceStub(channel, callOptions);
    }

    /**
     */
    public void sendRecord(fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord request,
        io.grpc.stub.StreamObserver<fheler_gk72_datawarehouse_grpc.grpc.AckResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getSendRecordMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service DataWarehouseService.
   */
  public static final class DataWarehouseServiceBlockingV2Stub
      extends io.grpc.stub.AbstractBlockingStub<DataWarehouseServiceBlockingV2Stub> {
    private DataWarehouseServiceBlockingV2Stub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DataWarehouseServiceBlockingV2Stub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DataWarehouseServiceBlockingV2Stub(channel, callOptions);
    }

    /**
     */
    public fheler_gk72_datawarehouse_grpc.grpc.AckResponse sendRecord(fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendRecordMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do limited synchronous rpc calls to service DataWarehouseService.
   */
  public static final class DataWarehouseServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<DataWarehouseServiceBlockingStub> {
    private DataWarehouseServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DataWarehouseServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DataWarehouseServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public fheler_gk72_datawarehouse_grpc.grpc.AckResponse sendRecord(fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getSendRecordMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service DataWarehouseService.
   */
  public static final class DataWarehouseServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<DataWarehouseServiceFutureStub> {
    private DataWarehouseServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected DataWarehouseServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new DataWarehouseServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<fheler_gk72_datawarehouse_grpc.grpc.AckResponse> sendRecord(
        fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getSendRecordMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_SEND_RECORD = 0;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_SEND_RECORD:
          serviceImpl.sendRecord((fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord) request,
              (io.grpc.stub.StreamObserver<fheler_gk72_datawarehouse_grpc.grpc.AckResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getSendRecordMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              fheler_gk72_datawarehouse_grpc.grpc.DataWarehouseRecord,
              fheler_gk72_datawarehouse_grpc.grpc.AckResponse>(
                service, METHODID_SEND_RECORD)))
        .build();
  }

  private static abstract class DataWarehouseServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    DataWarehouseServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return fheler_gk72_datawarehouse_grpc.grpc.HelloProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("DataWarehouseService");
    }
  }

  private static final class DataWarehouseServiceFileDescriptorSupplier
      extends DataWarehouseServiceBaseDescriptorSupplier {
    DataWarehouseServiceFileDescriptorSupplier() {}
  }

  private static final class DataWarehouseServiceMethodDescriptorSupplier
      extends DataWarehouseServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    DataWarehouseServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (DataWarehouseServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new DataWarehouseServiceFileDescriptorSupplier())
              .addMethod(getSendRecordMethod())
              .build();
        }
      }
    }
    return result;
  }
}
