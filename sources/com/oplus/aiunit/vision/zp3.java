package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;

/* compiled from: CloudProcessUtil.java */
/* loaded from: classes6.dex */
public final class zp3 {

    /* renamed from: a  reason: collision with root package name */
    public static String f13088a = "";

    public static String a() {
        if (TextUtils.isEmpty(f13088a)) {
            f13088a = (String) tr4.g("android.app.ActivityThread", "currentProcessName", new Class[0], null);
        }
        return f13088a;
    }

    public static boolean b(String str) {
        String a2 = a();
        Log.i("zp3", "isServiceProcess:" + a2);
        if (!TextUtils.isEmpty(a2) && !TextUtils.isEmpty(str) && str.equals(a2)) {
            return true;
        }
        return false;
    }
}
