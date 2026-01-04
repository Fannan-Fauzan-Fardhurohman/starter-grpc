package com.dibimbing.grpc_bootcamp;

import com.dibimbing.grpc.auth.Auth;
import com.dibimbing.grpc.auth.AuthServiceGrpc;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {
        "grpc.server.in-process-name=test",
        "grpc.server.port=-1",
        "grpc.client.in-process.address=in-process:test"
})
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DirtiesContext
class AuthGrpcApplicationTests {

    @GrpcClient("in-process")
    private AuthServiceGrpc.AuthServiceBlockingStub authStub;
    private static String jwtToken;

    @Test
    @Order(1)
    public void testRegisterAndLogin() {
        System.out.println("---- registering user -----");
        authStub.register(Auth.RegisterRequest.newBuilder()
                .setUsername("user3")
                .setPassword("password")
                .setName("User Three")
                .build());

        System.out.println("---- logging in user -----");
        Auth.LoginResponse loginResponse = authStub.login(Auth.LoginRequest.newBuilder()
                .setUsername("user2")
                .setPassword("password")
                .build());

        jwtToken = loginResponse.getToken();
        assertNotNull(jwtToken);
        assertTrue(jwtToken.length() > 0);
        System.out.println("---- received JWT Token: " + jwtToken + " -----");
    }

    @Test
    @Order(2)
    public void testLoginFailure() {
        System.out.println("---- testing login failure -----");
        Exception exception = assertThrows(StatusRuntimeException.class, () -> {
            authStub.login(Auth.LoginRequest.newBuilder()
                    .setUsername("user2")
                    .setPassword("wrongpassword")
                    .build());
        });
        Status status = Status.fromThrowable(exception);
        assertEquals(Status.Code.UNAUTHENTICATED, status.getCode());
        System.out.println("Got expected error: " + status.getDescription());
    }
}
