package com.oplus.aiunit.vision;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class xr4 {
    public static int a(int i, int i2, int i3, int i4) {
        return ((i * i2) + i3) * i4;
    }

    public static StringBuilder b(String str, String str2, String str3, int i, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        sb.append(str4);
        return sb;
    }

    public static void c(que que, String str, StringBuilder sb, String str2) {
        sb.append(que.a(str));
        sb.append(str2);
    }
}
