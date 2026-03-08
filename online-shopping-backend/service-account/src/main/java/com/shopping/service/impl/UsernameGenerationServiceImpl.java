package com.shopping.service.impl;

import com.shopping.service.UsernameGenerationService;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class UsernameGenerationServiceImpl implements UsernameGenerationService {

    public String generateUsername() {
        Random random = new Random();

        char[] chars = new char[16];
        for (int i = 0; i < 16; i++) {
            int r = random.nextInt(10);
            if (r > 3) {
                chars[i] = (char) random.nextInt(97, 123);  // a-z
            } else {
                chars[i] = (char) random.nextInt(48, 58);  // 0-9
            }
        }
        int r = new Random().nextInt(3,8);
        chars[r] = '_';
        return "用户"+String.valueOf(chars);
    }
}
