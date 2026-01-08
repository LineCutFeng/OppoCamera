package com.oplus.aiunit.vision;

/* compiled from: ConstantUtils.java */
@Deprecated
/* loaded from: classes9.dex */
public final class nr4 {
    public static String a(String str, String str2) {
        return fu.a(xdo.a("CREATE INDEX IF NOT EXISTS ", str, "_", str2, "_idx on "), str, "(", str2, ")");
    }
}
