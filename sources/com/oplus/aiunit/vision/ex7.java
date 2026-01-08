package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: FilesCacheManager.java */
/* loaded from: classes10.dex */
public final class ex7 {
    public static final Object d = new Object();
    public static final ArrayList e = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public final String f3881a;
    public final String b;
    public int c = 0;

    public ex7(Context context, String str, String str2) {
        str = TextUtils.isEmpty(str) ? "cache" : str;
        str2 = TextUtils.isEmpty(str2) ? "default_" : str2;
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        sb.append("/editor_cache");
        String a2 = vdo.a(sb, tt7.c, str);
        this.f3881a = a2;
        if3.b(" mParent = ", a2, "FilesCacheManager", null);
        this.b = str2;
        synchronized (d) {
            e.add(a2.toLowerCase());
        }
    }

    public static void b(Context context, ArrayList arrayList) {
        tt7[] u;
        if (i5i.c()) {
            kg8.e("FilesCacheManager", "clearCache. ignoreList: " + arrayList, null);
            tt7 tt7 = new tt7(context.getFilesDir().getAbsolutePath() + "/editor_cache");
            if (tt7.e() && tt7.p() && (u = tt7.u()) != null && u.length > 0) {
                for (tt7 tt72 : u) {
                    if (tt72.e() && tt72.p() && (arrayList == null || !arrayList.contains(tt72.f().toLowerCase()))) {
                        pv7.q(tt72);
                    }
                }
            }
        }
    }

    public final synchronized void a() {
        kg8.e("FilesCacheManager", "clear  mParent = " + this.f3881a, null);
        pv7.q(new tt7(this.f3881a));
        this.c = 0;
    }

    public final synchronized String c() {
        int i = this.c - 1;
        if (i < 0) {
            return null;
        }
        String str = this.f3881a + tt7.c + this.b + i + ".bin";
        int i2 = this.c - 1;
        this.c = i2;
        this.c = Math.max(i2, 0);
        pv7.q(new tt7(str));
        return str;
    }

    public final synchronized String d() {
        String str;
        str = this.f3881a + tt7.c + this.b + this.c + ".bin";
        this.c++;
        return str;
    }

    public final String e() {
        String str = this.f3881a;
        tt7 tt7 = new tt7(str);
        if (tt7.e()) {
            if (tt7.q()) {
                return null;
            }
        } else if (!pv7.r(tt7)) {
            return null;
        }
        return vdo.a(wdo.a(str), tt7.c, "texture_tmp.bin");
    }
}
