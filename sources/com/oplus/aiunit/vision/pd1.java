package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.LruCache;

/* compiled from: AuthCache.java */
/* loaded from: classes6.dex */
public final class pd1 {

    /* renamed from: a  reason: collision with root package name */
    public final LruCache<String, sd1> f8439a = new LruCache<>(40);
    public final Context b;
    public final String c;

    public pd1(Context context) {
        this.b = context;
        this.c = p93.c(context, "SHA256", "android");
    }

    public final boolean a(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        sd1 sd1 = this.f8439a.get(str);
        if (sd1 == null) {
            return false;
        }
        if (oc7.e(str2, ".").size() > 2) {
            str2 = str2.substring(str2.lastIndexOf(".") + 1);
        }
        if (sd1.a("epona", str2) || sd1.a("epona", str3)) {
            z = true;
        } else {
            z = false;
        }
        if (sd1.a("tingle", str2) || sd1.a("tingle", str3)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && z2) {
            StringBuilder a2 = xdo.a("Action : [", str2, "/", str3, "] is re-wrapped form Tingle, Caller : [");
            a2.append(str);
            a2.append("]");
            qoe.b(a2.toString());
        }
        if (z || z2) {
            return true;
        }
        return false;
    }
}
