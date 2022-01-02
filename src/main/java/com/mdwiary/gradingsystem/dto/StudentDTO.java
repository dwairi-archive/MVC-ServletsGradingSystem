package com.mdwiary.gradingsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class StudentDTO implements Serializable {

    private String number;
    private String firstname;
    private String lastname;
    private String email;
    private String major;
    private String level;
    private String pictureLink;

}
