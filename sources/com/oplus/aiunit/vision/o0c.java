package com.oplus.aiunit.vision;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.SystemProperties;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Logger.java */
/* loaded from: classes4.dex */
public final class o0c {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f7858a = c();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static volatile o0c c;

    /* compiled from: Logger.java */
    /* loaded from: classes4.dex */
    public static class a extends ContentObserver {
        public a() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            o0c.f7858a = o0c.c();
        }
    }

    public static void a(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (f7858a) {
            if (str2 == null) {
                str2 = "";
            } else if (objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            Log.d(str, str2);
        }
    }

    public static void b(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (f7858a) {
            if (str2 == null) {
                str2 = "";
            } else if (objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            Log.e(str, str2);
        }
    }

    public static boolean c() {
        return SystemProperties.getBoolean("persist.sys.assert.panic", false);
    }
}
