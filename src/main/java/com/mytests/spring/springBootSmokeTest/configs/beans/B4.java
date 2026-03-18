package com.mytests.spring.springBootSmokeTest.configs.beans;


public class B4 {
    public B4(B3 b3) {
        this.b3 = b3;
    }

    private final B3 b3;

    public String getB3() {
        return b3.id();
    }
}
