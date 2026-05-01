package com.blt.tactical.firebase;

import java.util.Random;

public class CodeGenerator {

    private static final String PREFIX = "BLT-";
    private static final int CODE_LENGTH = 4;

    public String generateCode() {
        Random random = new Random();
        StringBuilder code = new StringBuilder(PREFIX);
        for (int i = 0; i < CODE_LENGTH; i++) {
            code.append(random.nextInt(10));
        }
        return code.toString();
    }
}
