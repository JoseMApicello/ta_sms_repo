package com.jose.evaluation.api.DTO;

import jakarta.annotation.Nullable;
import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Responses {

    private String success;
    private String msg;
    @Nullable
    private Object data;
}
