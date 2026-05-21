package com.example.sprint_test.dto;

import com.example.sprint_test.validation.LowerCase;
import com.example.sprint_test.validation.UpperCase;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
public class UserDto {

    @NotBlank(message = "Имя не должно быть пустым asdasdasdas")
    @Size(min = 2, max = 30, message = "Имя должно быть от 2 до 30 символов")
    private String name;

    @Min(value = 18, message = "Возраст должен быть не меньше 18 лет")
    private int age;

    @NotNull(message = "Промокод должен быть заполнен")
    @UpperCase(message = "Код должен состоять только из ЗАГЛАВНЫХ букв")
    private String promoCode;

    @NotBlank(message = "Login не должен быть пустым")
    @LowerCase(message = "Login должен состоять только из ПРОПИСНЫХ букв")
    private String login;

}
