package com.example.dto;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.Value;

//@Getter
//@Setter(AccessLevel.PRIVATE)
//@AllArgsConstructor
//@Data
//@ToString
//@EqualsAndHashCode(of= {"name"})
@Value
public class User {
	private int age;
	private String name = "Shivam";

}
