package com.example.myproject.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Account {

    @JsonIgnore
    private Long id;
    private String holderName;
    private Long amount;
    private String comments;
}
