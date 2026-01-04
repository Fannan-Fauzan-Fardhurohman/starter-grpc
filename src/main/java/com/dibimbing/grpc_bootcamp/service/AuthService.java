package com.dibimbing.grpc_bootcamp.service;


import com.dibimbing.grpc.auth.Auth;
import com.dibimbing.grpc.auth.AuthServiceGrpc;
import com.dibimbing.grpc_bootcamp.entity.User;
import com.dibimbing.grpc_bootcamp.repository.UserRepository;
import com.dibimbing.grpc_bootcamp.utils.JWTUtils;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;

@GrpcService
public class AuthService extends AuthServiceGrpc.AuthServiceImplBase {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JWTUtils jwtUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void login(Auth.LoginRequest request, StreamObserver<Auth.LoginResponse> responseObserver) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            responseObserver.onError(Status.UNAUTHENTICATED
                    .withDescription("Invalid username or password").asRuntimeException());
        }

        String token = jwtUtils.generateToken(user);
        Auth.LoginResponse response = Auth.LoginResponse.newBuilder()
                .setToken(token)
                .setType("Bearer")
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void register(Auth.RegisterRequest request, StreamObserver<Auth.RegisterResponse> responseObserver) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            responseObserver.onError(Status.ALREADY_EXISTS.withDescription("Username is already in use").asRuntimeException());
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getName());
        userRepository.save(user);

        String token = jwtUtils.generateToken(user);
        Auth.RegisterResponse response = Auth.RegisterResponse.newBuilder()
                .setUsername(request.getUsername())
                .setToken(token)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
