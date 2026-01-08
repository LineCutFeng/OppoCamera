package com.oplus.aiunit.vision;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class d61 {
    public static StringBuilder a(String str, char c) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(c);
        return sb;
    }

    public static void b(long j, StringBuilder sb, String str, int i) {
        sb.append(System.currentTimeMillis() - j);
        kg8.b(str, i, sb.toString());
    }

    public static boolean c(String str) {
        return new tt7(str).e();
    }
}
