package com.oplus.aiunit.vision;

/* compiled from: PropertyCompatR.kt */
/* loaded from: classes10.dex */
public final class l7i {

    /* renamed from: a  reason: collision with root package name */
    public static final l7i f6652a = new l7i();

    public static String a(l7i l7i, String str) {
        String str2;
        try {
            str2 = k7i.INSTANCE.invoke((k7i) str, "");
        } catch (Exception e) {
            int i = lzb.f6985a;
            StringBuilder a2 = yxh.a("getProperty failed: ", str, ", ");
            a2.append(e.getMessage());
            lzb.e("PropertyCompatR", a2.toString());
            str2 = "";
        }
        int i2 = lzb.f6985a;
        lzb.a("PropertyCompatR", "getProperty done: n=" + str + ", v=" + ((Object) str2) + ", default=" + ((Object) ""));
        return str2;
    }
}
