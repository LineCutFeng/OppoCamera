package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.SystemProperties;
import android.provider.Settings;

/* compiled from: DebugUtils.java */
/* loaded from: classes11.dex */
public final class j85 {
    public static volatile j85 c = null;
    public static boolean d = true;
    public static boolean e = false;

    /* renamed from: a  reason: collision with root package name */
    public boolean f5795a = false;
    public Context b;

    /* compiled from: DebugUtils.java */
    /* loaded from: classes11.dex */
    public class a extends ContentObserver {
        public a() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            boolean z2 = false;
            if (Settings.Secure.getInt(j85.this.b.getContentResolver(), "oplus_appplatform_debug", 0) == 1) {
                z2 = true;
            }
            j85.e = z2;
            soe.b("Change MODE to debug mode : " + j85.e);
        }
    }

    public static j85 a() {
        if (c == null) {
            synchronized (j85.class) {
                if (c == null) {
                    c = new j85();
                }
            }
        }
        return c;
    }

    public final void b(Context context) {
        if (!this.f5795a) {
            boolean z = true;
            this.f5795a = true;
            boolean z2 = SystemProperties.getBoolean("ro.build.release_type", true);
            d = z2;
            if (!z2) {
                this.b = context;
                if (Settings.Secure.getInt(context.getContentResolver(), "oplus_appplatform_debug", 0) != 1) {
                    z = false;
                }
                e = z;
                context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("oplus_appplatform_debug"), false, new a());
                soe.c("Current MODE is debug mode : " + e);
            }
        }
    }
}
