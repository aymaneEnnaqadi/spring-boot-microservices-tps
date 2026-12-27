package ma.formations.grpc.service;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import ma.formations.grpc.stubs.Calculator;
import ma.formations.grpc.stubs.CalculatorServiceGrpc;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorServiceTest {
    @Test
    void sumAddsBothNumbers() throws Exception {
        Server server = ServerBuilder.forPort(0).addService(new CalculatorService()).build().start();
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", server.getPort()).usePlaintext().build();
        try {
            Calculator.UnaryResponse response = CalculatorServiceGrpc.newBlockingStub(channel)
                    .sum(Calculator.UnaryRequest.newBuilder().setA(15).setB(35).build());
            assertEquals(50, response.getResult());
        } finally {
            channel.shutdownNow();
            server.shutdownNow();
        }
    }
}
