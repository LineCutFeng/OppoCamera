package com.accountservice;

import com.oplus.aiunit.vision.eq;

/* compiled from: AcFreqControlUtils.java */
/* loaded from: classes.dex */
public class v {
    public static String a(String str) {
        return eq.a(str, "_fail_count");
    }

    public static String b(String str) {
        return eq.a(str, "_first_fail_time");
    }

    public static String c(String str) {
        return eq.a(str, "_success_count");
    }

    public static String d(String str) {
        return eq.a(str, "_first_success_time");
    }
}
