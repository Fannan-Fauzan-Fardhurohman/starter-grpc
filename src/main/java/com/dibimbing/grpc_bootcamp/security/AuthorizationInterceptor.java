package com.dibimbing.grpc_bootcamp.security;

import com.dibimbing.grpc_bootcamp.utils.JWTUtils;
import io.grpc.*;
import net.devh.boot.grpc.server.interceptor.GrpcGlobalServerInterceptor;

@GrpcGlobalServerInterceptor
public class AuthorizationInterceptor implements ServerInterceptor {
    private final JWTUtils jWTUtils;

    public AuthorizationInterceptor(JWTUtils jWTUtils) {
        this.jWTUtils = jWTUtils;
    }

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        String serviceName = call.getMethodDescriptor().getServiceName();

        if (serviceName != null && (serviceName.contains("AuthService") || serviceName.contains("AuthorizationService") || serviceName.contains("ServerReflection"))) {
            return next.startCall(call, headers);
        }

        String authHeader = headers.get(Metadata.Key.of("Authorization", Metadata.ASCII_STRING_MARSHALLER));
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            if(jWTUtils.validateToken(token)) {
                return next.startCall(call, headers);
            }
        }

        call.close(Status.UNAUTHENTICATED.withDescription("Valid token required"),headers);
        return new ServerCall.Listener<>(){};
    }
}
