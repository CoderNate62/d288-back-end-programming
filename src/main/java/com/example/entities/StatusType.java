package com.example.entities;
import com.fasterxml.jackson.annotation.JsonFormat;

@JsonFormat(shape = JsonFormat.Shape.STRING)
public enum StatusType {
    pending,
    ordered,
    cancelled
}