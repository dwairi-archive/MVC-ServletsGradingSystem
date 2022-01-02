package com.mdwiary.gradingsystem.domain;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Builder
@Data
public class Student implements Serializable {

    private Integer id;
    private String number;
    private String firstname;
    private String lastname;
    private String email;
    private String password;
    private String major;
    private Integer level;
    private String pictureLink;

}
