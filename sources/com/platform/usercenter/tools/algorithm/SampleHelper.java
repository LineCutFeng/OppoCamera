package com.platform.usercenter.tools.algorithm;

import java.util.concurrent.ThreadLocalRandom;

/* loaded from: classes4.dex */
public class SampleHelper {
    public static boolean isSampled(double d) {
        if (d <= 0.0d) {
            return false;
        }
        if (d < 1.0d && ThreadLocalRandom.current().nextDouble(1.0d) >= d) {
            return false;
        }
        return true;
    }
}
