package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import java.util.List;

/* compiled from: WallpaperSetUtil.java */
/* loaded from: classes10.dex */
public final class wnn {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f11791a = {"com.nearme.themestore", "com.nearme.themespace", "com.heytap.themestore"};

    /* JADX WARNING: Removed duplicated region for block: B:12:0x001b A[LOOP:0: B:3:0x0004->B:12:0x001b, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x001a A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(android.content.Context r6) {
        /*
            java.lang.String[] r0 = com.oplus.aiunit.vision.wnn.f11791a
            r1 = 0
            r2 = r1
        L_0x0004:
            r3 = 3
            if (r2 >= r3) goto L_0x001e
            r3 = r0[r2]
            android.content.pm.PackageManager r4 = r6.getPackageManager()
            r5 = 256(0x100, float:3.59E-43)
            android.content.pm.PackageInfo r4 = r4.getPackageInfo(r3, r5)     // Catch: NameNotFoundException -> 0x0017
            if (r4 == 0) goto L_0x0017
            r4 = 1
            goto L_0x0018
        L_0x0017:
            r4 = r1
        L_0x0018:
            if (r4 == 0) goto L_0x001b
            return r3
        L_0x001b:
            int r2 = r2 + 1
            goto L_0x0004
        L_0x001e:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.wnn.a(android.content.Context):java.lang.String");
    }

    public static boolean b(Context context) {
        List<ResolveInfo> queryIntentActivities;
        if (!TextUtils.isEmpty(a(context)) && (queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("com.nearme.themespace.SET_WALLPAPER"), 65536)) != null && queryIntentActivities.size() > 0) {
            return true;
        }
        return false;
    }
}
