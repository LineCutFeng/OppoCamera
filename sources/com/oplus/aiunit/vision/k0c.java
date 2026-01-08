package com.oplus.aiunit.vision;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.SystemProperties;
import android.util.Log;
import androidx.annotation.NonNull;

/* compiled from: Logger.java */
/* loaded from: classes6.dex */
public final class k0c {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f6112a = SystemProperties.getBoolean("persist.sys.assert.panic", false);

    /* compiled from: Logger.java */
    /* loaded from: classes6.dex */
    public static class a extends ContentObserver {
        public a() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            k0c.f6112a = SystemProperties.getBoolean("persist.sys.assert.panic", false);
        }
    }

    public static void b(String str, @NonNull String str2, @NonNull Object... objArr) {
        String str3;
        if (f6112a) {
            String concat = "Epona->".concat(str);
            if (str2 == null || objArr.length <= 0) {
                str3 = "";
            } else {
                str3 = String.format(str2, objArr);
            }
            Log.d(concat, str3);
        }
    }

    public static void c(String str, @NonNull String str2, @NonNull Object... objArr) {
        String str3;
        if (f6112a) {
            String concat = "Epona->".concat(str);
            if (str2 == null || objArr.length <= 0) {
                str3 = "";
            } else {
                str3 = String.format(str2, objArr);
            }
            Log.e(concat, str3);
        }
    }

    public static void d(String str, @NonNull String str2, @NonNull Object... objArr) {
        String str3;
        if (f6112a) {
            String concat = "Epona->".concat(str);
            if (str2 == null || objArr.length <= 0) {
                str3 = "";
            } else {
                str3 = String.format(str2, objArr);
            }
            Log.w(concat, str3);
        }
    }
}
