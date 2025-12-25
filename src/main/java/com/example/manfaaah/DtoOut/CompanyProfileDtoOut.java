package com.example.manfaaah.DtoOut;

import com.example.manfaaah.Model.User;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class CompanyProfileDtoOut {

    private String name;

    private String industry;

    private Integer team_size;

    private String description;

    private LocalDate created_at;

    private boolean is_subscriber;

    private User user;

    //category_id

    //skills_id
}
