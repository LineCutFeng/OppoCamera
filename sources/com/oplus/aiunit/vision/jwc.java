package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;

/* compiled from: MemoryPreference.java */
/* loaded from: classes11.dex */
public final class jwc {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f6075a = new HashMap();

    public final int a(String str, int i) {
        String str2 = (String) this.f6075a.get(str);
        if (TextUtils.isEmpty(str2)) {
            return i;
        }
        try {
            return Integer.parseInt(str2);
        } catch (NumberFormatException e) {
            String concat = "OplusTrack-".concat("MemoryPreference");
            StringBuilder a2 = xdo.a("getInt key=", str, ", value=", str2, ", exception=");
            a2.append(e.toString());
            Log.w(concat, a2.toString());
            return i;
        }
    }

    public final long b(String str, long j) {
        String str2 = (String) this.f6075a.get(str);
        if (TextUtils.isEmpty(str2)) {
            return j;
        }
        try {
            return Long.parseLong(str2);
        } catch (NumberFormatException e) {
            String concat = "OplusTrack-".concat("MemoryPreference");
            StringBuilder a2 = xdo.a("getLong key=", str, ", value=", str2, ", exception=");
            a2.append(e.toString());
            Log.w(concat, a2.toString());
            return j;
        }
    }

    public final String c(String str, String str2) {
        String str3 = (String) this.f6075a.get(str);
        if (TextUtils.isEmpty(str3)) {
            return str2;
        }
        return str3;
    }
}
