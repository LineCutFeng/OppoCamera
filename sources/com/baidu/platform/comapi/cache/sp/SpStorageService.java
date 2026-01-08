package com.baidu.platform.comapi.cache.sp;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.baidu.mapapi.JNIInitializer;
import java.util.HashMap;
import java.util.Map;

/* access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class SpStorageService {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, a> f1066a = new HashMap();
    private SpStorageConfig b;
    private a c;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final SharedPreferences f1067a;
        private SharedPreferences.Editor b;

        public a(SharedPreferences sharedPreferences) {
            this.f1067a = sharedPreferences;
        }
    }

    private SpStorageService(SpStorageConfig spStorageConfig) {
        if (JNIInitializer.getCachedContext() != null) {
            this.b = spStorageConfig;
            String storageName = spStorageConfig.getStorageName();
            if (!spStorageConfig.isCacheModel()) {
                this.c = new a(JNIInitializer.getCachedContext().getSharedPreferences(storageName, 0));
                return;
            }
            Map<String, a> map = f1066a;
            a aVar = map.get(storageName);
            if (aVar != null) {
                this.c = aVar;
                return;
            }
            a aVar2 = new a(JNIInitializer.getCachedContext().getSharedPreferences(storageName, 0));
            this.c = aVar2;
            map.put(storageName, aVar2);
        }
    }

    public static SpStorageService a(SpStorageConfig spStorageConfig) {
        if (!TextUtils.isEmpty(spStorageConfig.getStorageName())) {
            return new SpStorageService(spStorageConfig);
        }
        throw new IllegalArgumentException();
    }

    public void b(String str, int i) {
        synchronized (this.b) {
            a();
            this.c.b.putInt(str, i).apply();
        }
    }

    public int a(String str, int i) {
        int i2;
        synchronized (this.b) {
            i2 = this.c.f1067a.getInt(str, i);
        }
        return i2;
    }

    public void b(String str, float f) {
        synchronized (this.b) {
            a();
            this.c.b.putFloat(str, f).apply();
        }
    }

    public float a(String str, float f) {
        float f2;
        synchronized (this.b) {
            f2 = this.c.f1067a.getFloat(str, f);
        }
        return f2;
    }

    public void b(String str, long j) {
        synchronized (this.b) {
            a();
            this.c.b.putLong(str, j).apply();
        }
    }

    public long a(String str, long j) {
        long j2;
        synchronized (this.b) {
            j2 = this.c.f1067a.getLong(str, j);
        }
        return j2;
    }

    public void b(String str, boolean z) {
        synchronized (this.b) {
            a();
            this.c.b.putBoolean(str, z).apply();
        }
    }

    public boolean a(String str, boolean z) {
        boolean z2;
        synchronized (this.b) {
            z2 = this.c.f1067a.getBoolean(str, z);
        }
        return z2;
    }

    public String a(String str, String str2) {
        String string;
        synchronized (this.b) {
            string = this.c.f1067a.getString(str, str2);
        }
        return string;
    }

    public void b(String str, String str2) {
        synchronized (this.b) {
            a();
            this.c.b.putString(str, str2).apply();
        }
    }

    public void a(String str) {
        synchronized (this.b) {
            a();
            this.c.b.remove(str).apply();
        }
    }

    private void a() {
        synchronized (this.b) {
            a aVar = this.c;
            if (aVar.b == null) {
                aVar.b = aVar.f1067a.edit();
            }
        }
    }
}
