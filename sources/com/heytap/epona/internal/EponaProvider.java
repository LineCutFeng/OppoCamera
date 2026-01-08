package com.heytap.epona.internal;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.heytap.epona.ipc.local.RemoteTransfer;
import com.oplus.aiunit.vision.hzj;
import com.oplus.aiunit.vision.i85;
import com.oplus.aiunit.vision.k0c;
import com.oplus.aiunit.vision.pd1;
import com.oplus.aiunit.vision.qoe;
import com.oplus.aiunit.vision.rve;
import com.oplus.aiunit.vision.yb7;
import com.oplus.aiunit.vision.yt;

/* loaded from: classes6.dex */
public class EponaProvider extends ContentProvider {
    public static final String KEY_LAUNCH_SUCCESS = "KEY_LAUNCH_SUCCESS";
    public static final String LAUNCH_METHOD = "launchComponent";

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if ("launchComponent".equals(str)) {
            bundle2.putBoolean("KEY_LAUNCH_SUCCESS", true);
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context;
        Context context2 = getContext();
        if (!yb7.i.getAndSet(true)) {
            yb7 b = yb7.b();
            b.f = context2;
            if (context2 instanceof Application) {
                b.d = (Application) context2;
            } else {
                b.d = (Application) context2.getApplicationContext();
            }
            Application application = b.d;
            yt ytVar = b.e;
            if (application != null) {
                application.registerActivityLifecycleCallbacks(ytVar.b);
            } else {
                ytVar.getClass();
            }
            boolean z = k0c.f6112a;
            if (!(context2 == null || context2.getContentResolver() == null || !RemoteTransfer.APP_PLATFORM_PACKAGE_NAME.equals(context2.getPackageName()))) {
                context2.getContentResolver().registerContentObserver(Settings.System.getUriFor("log_switch_type"), false, new k0c.a());
            }
            rve a2 = rve.a();
            synchronized (a2) {
                if (!a2.f9651a) {
                    a2.f9651a = true;
                    if (context2 instanceof Application) {
                        context = context2;
                    } else {
                        context = context2.getApplicationContext();
                    }
                    a2.b = context;
                    a2.c = new pd1(context2);
                    hzj.a();
                    Context context3 = a2.b;
                    if (context3 != null && TextUtils.equals(context3.getPackageName(), RemoteTransfer.APP_PLATFORM_PACKAGE_NAME)) {
                        qoe.d(a2.b);
                        i85.a().b(a2.b);
                    }
                }
            }
        }
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
