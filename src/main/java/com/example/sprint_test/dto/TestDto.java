package com.example.sprint_test.dto;

import com.example.sprint_test.validation.LowerCase;
import com.example.sprint_test.validation.UpperCase;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestDto {

    @NotNull(message = "ID cannot be null")
    private Long field1;

    @NotEmpty(message = "Список ролей не должен быть пустым")
    private List<String> field2;

    @NotBlank(message = "Имя не должно быть пустым или состоять из пробелов")
    private String field3;

    @Min(value = 1, message = "Количество должно быть от 1")
    @Max(value = 100, message = "Нельзя заказать больше 100")
    private int field4;

    @DecimalMin(value = "0.01", message = "Цена должна быть выше нуля")
    @DecimalMax(value = "99.99", message = "Цена должна быть выше до 100")
    private BigDecimal field5;

    @Digits(integer = 5, fraction = 2, message = "Формат цены: максимум 5 знаков до запятой и 2 после")
    private BigDecimal field6;

    @PositiveOrZero(message = "Формат позитивное или 0")
    private int field7;

    @Positive(message = "Формат позитивное")
    private int field8;

    @NegativeOrZero(message = "Формат негативное или 0")
    private int field9;

    @Negative(message = "Формат негативное")
    private int field10;

    /// Строки

    @Size(min = 3, max = 15, message = "Никнейм должен быть от 3 до 15 символов")
    private String field11;

    @Email(message = "Неверный формат email")
    private String field12;

    @Pattern(regexp = "^\\+375(29|44)\\d{7}$", message = "Телефон должен быть в формате +375(29|44)XXXXXXX")
    private String field13;

    // Даты

    @Past(message = "Дата рождения должна быть в прошлом")
    private LocalDate field14;

    @Future(message = "Дата старта мероприятия должна быть в будущем")
    private LocalDateTime field15;

    // Boolean

    @AssertTrue(message = "Должно быть true")
    private boolean field16;

    @AssertFalse(message = "Должно быть false")
    private boolean field17;

    // Custom

    @UpperCase
    private String field18;

    @LowerCase
    private String field19;

}
