package com.oplus.aiunit.vision;

/* compiled from: SystemConfigs.kt */
/* loaded from: classes8.dex */
public final class tol {
    public static final boolean d;
    public static final boolean f;

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f10448a = bq4.e("is_oppo_brand", false, 6);
    public static final boolean b = bq4.e("is_realme_brand", false, 6);
    public static final boolean c = bq4.e("is_oneplus_brand", false, 6);
    public static final boolean e = bq4.e("is_region_india", false, 6);
    public static final String g = bq4.i("product_brand", null);

    static {
        boolean e2 = bq4.e("is_region_cn", false, 6);
        d = e2;
        f = !e2;
    }

    public static String a() {
        return g;
    }

    public static boolean b() {
        return f;
    }

    public static boolean c() {
        return c;
    }

    public static boolean d() {
        return f10448a;
    }

    public static boolean e() {
        return b;
    }
}
