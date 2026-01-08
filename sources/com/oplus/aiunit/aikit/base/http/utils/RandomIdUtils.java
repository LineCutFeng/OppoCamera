package com.oplus.aiunit.aikit.base.http.utils;

import com.oplus.aiunit.vision.fq;
import com.oplus.tblplayer.monitor.ErrorCode;
import java.security.SecureRandom;
import java.util.Random;
import java.util.UUID;

/* loaded from: classes6.dex */
public class RandomIdUtils {
    private static final int MAX_RANDOM_NUM = 99;
    private static final int MIN_RANDOM_NUM = 1;

    public static String buildRequestId() {
        return uuidCode();
    }

    public static String buildRoomId(String str) {
        return fq.a(str, getTimeStamp(), getRandomNumber());
    }

    public static String getGUID() {
        int i;
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        for (int i2 = 0; i2 < 16; i2++) {
            int nextInt = secureRandom.nextInt(3);
            if (nextInt != 0) {
                if (nextInt == 1) {
                    i = secureRandom.nextInt(25) + 65;
                } else if (nextInt == 2) {
                    i = secureRandom.nextInt(25) + 97;
                }
                sb.append((char) i);
            } else {
                sb.append(secureRandom.nextInt(10));
            }
        }
        return sb.toString();
    }

    public static String getRandomNumber() {
        return String.valueOf((new Random().nextInt(99) % 99) + 1);
    }

    public static String getTimeStamp() {
        return String.valueOf(System.currentTimeMillis());
    }

    public static String random4() {
        return String.valueOf(new Random().nextInt(ErrorCode.REASON_DS_HTTP_READ) + 1000);
    }

    private static String uuidCode() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}
