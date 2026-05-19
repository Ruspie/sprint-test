package com.example.sprint_test.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@ToString
public class User {

    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @JsonIgnore
    private Long id;
    private String name;

}
