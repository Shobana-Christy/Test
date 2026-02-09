package com.example.myproject.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class TransferDetails {
    private Long from;
    private Long to;
    private Long amount;
}
