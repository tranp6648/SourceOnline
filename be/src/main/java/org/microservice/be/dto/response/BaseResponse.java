package org.microservice.be.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.ALWAYS)
public class BaseResponse<T> {

    private boolean success;

    private String message;

    private T data;

    private LocalDateTime timestamp;

    // Response thành công
    public  static <T> BaseResponse<T> success(String message,T data){
        return BaseResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // Response thành công không có data
    public static BaseResponse<Void> success(String message){
        return BaseResponse.<Void>builder()
                .success(true)
                .message(message)
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // Response thất bại
    public static <T> BaseResponse<T> error(String message){
        return BaseResponse.<T>builder()
                .success(false)
                .message(message)
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
    }

}
