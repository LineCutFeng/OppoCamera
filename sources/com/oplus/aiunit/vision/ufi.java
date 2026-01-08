package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.Locale;

/* compiled from: RealDataAccess.java */
/* loaded from: classes9.dex */
public class ufi {

    /* renamed from: a  reason: collision with root package name */
    public final Object f10793a;

    public ufi(rtl rtl) {
        this.f10793a = rtl;
    }

    public final z7a a(int i) {
        Object obj = this.f10793a;
        int length = ((z7a[]) obj).length - 1;
        if (i < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", "mDbType", 0, Integer.valueOf(length)));
        } else if (i <= length) {
            return ((z7a[]) obj)[i];
        } else {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", "mDbType", 0, Integer.valueOf(length)));
        }
    }

    public ufi(Context context) {
        this.f10793a = new z7a[]{new fj8(context), new df3(context), new gq4(context), new mnc(context), new fu2(context), new zsn(context)};
    }
}
