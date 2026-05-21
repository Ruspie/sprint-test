package com.example.sprint_test.service;

import com.example.sprint_test.dto.TestDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

@Service
@Validated
public class UserService {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    public String generateTestDto() throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();

        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        TestDto testDto = TestDto.builder()
            .field1(40L)
            .field2(Arrays.asList("1", "2", "3"))
            .field3("1")
            .field4(99)
            .field5(new BigDecimal("5.55"))
            .field6(new BigDecimal("9999.99"))
            .field7(0)
            .field8(7)
            .field9(-7)
            .field10(-7)
            .field11("test")
            .field12("test@test.by")
            .field13("+375291234567")
            .field14(LocalDate.now().minusDays(100))
            .field15(LocalDateTime.now().plusDays(100))
            .field16(true)
            .field17(false)
            .field18("UPPER")
            .field19("lower")
            .build();

        return mapper.writeValueAsString(testDto);
    }

    public void validateTestDto(@Valid TestDto testDto) {
        logger.info("testDto = {}", testDto);
    }

}
