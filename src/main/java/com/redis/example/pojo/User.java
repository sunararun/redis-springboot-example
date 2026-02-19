package com.redis.example.pojo;

import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User implements Serializable {
    private static final long serialVersionUID = 7156526077883281623L;
    private Long id;
    private String name;
    private String email;

}