package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Logger.java */
/* loaded from: classes4.dex */
public final class n0c {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f7401a;
    public static final AtomicBoolean b = new AtomicBoolean(false);

    /* compiled from: Logger.java */
    /* loaded from: classes4.dex */
    public static class a extends ContentObserver {
        public a() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            n0c.f7401a = SystemProperties.getBoolean("persist.sys.assert.panic", false);
        }
    }

    public static void b(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (f7401a) {
            String concat = "Tingle->".concat(str);
            if (str2 != null && objArr.length > 0) {
                str2 = String.format(str2, objArr);
            }
            Log.d(concat, str2);
        }
    }

    public static void c(String str, @NonNull String str2, @NonNull Object... objArr) {
        String concat = "Tingle->".concat(str);
        if (str2 != null && objArr.length > 0) {
            str2 = String.format(str2, objArr);
        }
        Log.e(concat, str2);
    }

    public static void d(Context context) {
        if (!b.getAndSet(true)) {
            if (context == null || context.getContentResolver() == null) {
                f7401a = false;
                return;
            }
            if (oa5.c().equals(context.getPackageName())) {
                context.getContentResolver().registerContentObserver(Settings.System.getUriFor("log_switch_type"), false, new a());
            }
            f7401a = SystemProperties.getBoolean("persist.sys.assert.panic", false);
        }
    }
}
