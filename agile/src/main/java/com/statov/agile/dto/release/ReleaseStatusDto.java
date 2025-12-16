package com.statov.agile.dto.release;

import com.statov.agile.constant.ValidationMessage;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
@AllArgsConstructor
public class ReleaseStatusDto {

    private Integer id;

    @NotBlank(message = ValidationMessage.NAME_IS_REQUIRED)
    private String name;

}
