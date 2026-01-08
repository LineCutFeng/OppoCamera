package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;

/* compiled from: BlobCacheManager.java */
/* loaded from: classes9.dex */
public final class h62 {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap<String, g62> f4930a = new HashMap<>();

    public static void a(File file, String[] strArr) {
        if (file == null) {
            kg8.l("CacheManager", 3, "deleteCacheFiles cacheFile is null", null);
            return;
        }
        tt7 tt7 = new tt7(file);
        String str = tt7.f() + "/";
        for (String str2 : strArr) {
            String a2 = eq.a(str, str2);
            try {
                new tt7(eq.a(a2, ".idx")).d();
            } catch (Throwable unused) {
            }
            try {
                new tt7(eq.a(a2, ".0")).d();
            } catch (Throwable unused2) {
            }
            try {
                new tt7(eq.a(a2, ".1")).d();
            } catch (Throwable unused3) {
            }
        }
    }

    public static g62 b(Context context, String str, int i, int i2, int i3) {
        g62 g62;
        File file;
        IOException e;
        g62 g622;
        HashMap<String, g62> hashMap = f4930a;
        synchronized (hashMap) {
            g62 = hashMap.get(str);
            if (g62 == null) {
                kg8.b("CacheManager", 3, "getCacheDir, filename:".concat(str));
                long currentTimeMillis = System.currentTimeMillis();
                if (csd.b(37)) {
                    file = context.getExternalFilesDir("blob_cache");
                } else {
                    file = context.getExternalCacheDir();
                }
                if (file != null) {
                    tt7 tt7 = new tt7(file);
                    String str2 = tt7.f() + "/" + str;
                    kg8.b("CacheManager", 3, "getBlobCacheDir:" + (System.currentTimeMillis() - currentTimeMillis) + ",cacheDir:" + str2);
                    try {
                        g622 = new g62(i, str2, i2, i3);
                    } catch (IOException e2) {
                        e = e2;
                    }
                    try {
                        hashMap.put(str, g622);
                        g62 = g622;
                    } catch (IOException e3) {
                        e = e3;
                        g62 = g622;
                        kg8.l("CacheManager", 3, "Cannot instantiate cache!", e);
                        return g62;
                    }
                } else {
                    kg8.l("CacheManager", 3, "getBlobCacheDir() is null", null);
                }
            }
        }
        return g62;
    }
}
