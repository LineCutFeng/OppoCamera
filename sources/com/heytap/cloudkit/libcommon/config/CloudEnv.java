package com.heytap.cloudkit.libcommon.config;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.xf3;

/* JADX WARN: Init of enum TEST1 can be incorrect */
/* JADX WARN: Init of enum TEST3 can be incorrect */
/* JADX WARN: Init of enum DEV can be incorrect */
@Keep
/* loaded from: classes6.dex */
public enum CloudEnv {
    RELEASE(0, xf3.c, xf3.d),
    TEST1(1, r16, r16),
    TEST3(3, r16, r16),
    DEV(4, r22, r22),
    PRE(5, xf3.e, xf3.f);
    
    private final String cnHost;
    private final String overseasHost;
    private final int value;

    static {
        String str = xf3.b;
        String str2 = xf3.f12084a;
    }

    CloudEnv(int i, String str, String str2) {
        this.value = i;
        this.cnHost = str;
        this.overseasHost = str2;
    }

    public String getCnHost() {
        return this.cnHost;
    }

    public String getOverseasHost() {
        return this.overseasHost;
    }

    public int getValue() {
        return this.value;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        StringBuilder sb = new StringBuilder("CloudEnv{value=");
        sb.append(this.value);
        sb.append(", cnHost='");
        sb.append(this.cnHost);
        sb.append("', overseasHost='");
        return vdo.a(sb, this.overseasHost, "'}");
    }
}
