package com.argumentresolver.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class TestControllerTest {

    @Autowired
    private TestController controller;

    @Test
    void ArgumentResolver_동작_확인() {
        String result1 = controller.requestParamDemo("Kim");
        System.out.println("result1: " + result1);
        assertThat(result1).isEqualTo("name=Kim");

        String result2 = controller.pathVariableDemo(123L);
        System.out.println("result2: " + result2);
        assertThat(result2).isEqualTo("id=123");
    }
}
