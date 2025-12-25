package com.example.manfaaah.DtoIn;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CompanyProfileDtoIn {

    @NotEmpty(message = "name cannot be empty")
    private String name;

    @NotEmpty(message = "industry cannot be empty")
    private String industry;

    @NotNull(message = "team size cannot be null")
    @Positive(message = "team size must be a positive number")
    private Integer team_size;

    @NotEmpty(message = "description cannot be empty")
    private String description;

    //entered by user as string and search in the category's repository
    @NotEmpty(message = "category cannot be empty")
    private String category;

}
