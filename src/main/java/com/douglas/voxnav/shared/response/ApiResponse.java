package com.douglas.voxnav.shared.response;

import lombok.Builder;

@Builder
public record ApiResponse<T>(
        T data,
        String message
) {

    public static <T> ApiResponse<T> of(T data) {
        return ApiResponse.<T>builder().data(data).build();
    }

    public static <T> ApiResponse<T> of(T data, String message) {
        return ApiResponse.<T>builder().data(data).message(message).build();
    }
}
