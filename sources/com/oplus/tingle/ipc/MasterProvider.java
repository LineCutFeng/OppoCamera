package com.oplus.tingle.ipc;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.gzj;
import com.oplus.aiunit.vision.j85;
import com.oplus.aiunit.vision.jbn;
import com.oplus.aiunit.vision.khm;
import com.oplus.aiunit.vision.n0c;
import com.oplus.aiunit.vision.qve;
import com.oplus.aiunit.vision.s7i;
import com.oplus.aiunit.vision.soe;

/* loaded from: classes4.dex */
public class MasterProvider extends ContentProvider {
    private static final String SECURITY_PERMISSION = "com.oplus.permission.safe.SECURITY";
    private static final String TAG = "MasterProvider";

    private IBinder getMasterBinder() {
        if (jbn.a()) {
            return Master.getInstance();
        }
        return (IBinder) getMasterBinderCompat();
    }

    private static Object getMasterBinderCompat() {
        return MasterCompat.getInstance();
    }

    private String getSecurityPermission() {
        if (jbn.a()) {
            return SECURITY_PERMISSION;
        }
        return (String) getSecurityPermissionCompat();
    }

    private static Object getSecurityPermissionCompat() {
        return "com.oppo.permission.safe.SECURITY";
    }

    private boolean hasPermission() {
        boolean z;
        j85.a().getClass();
        if (j85.d || !j85.e) {
            z = false;
        } else {
            z = true;
        }
        if (!z && getContext().checkCallingPermission(getSecurityPermission()) != 0) {
            return false;
        }
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Bundle call(@NonNull String str, @Nullable String str2, @Nullable Bundle bundle) {
        Bundle bundle2 = new Bundle();
        String str3 = "com.oplus.epona.ext_binder";
        if (!hasPermission()) {
            n0c.c(TAG, "<CALL> Calling package : [" + getCallingPackage() + "] have no permission : " + getSecurityPermission(), new Object[0]);
            if (!jbn.a()) {
                str3 = "com.heytap.epona.ext_binder";
            }
            bundle2.putBinder(str3, null);
            return bundle2;
        }
        if ("sendBinder".equals(str)) {
            if (!jbn.a()) {
                str3 = "com.heytap.epona.ext_binder";
            }
            bundle2.putBinder(str3, getMasterBinder());
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        n0c.b(TAG, "Provider onCreate", new Object[0]);
        qve a2 = qve.a();
        Context context = getContext();
        synchronized (a2) {
            if (!a2.f9185a) {
                a2.f9185a = true;
                if (!(context instanceof Application)) {
                    context = context.getApplicationContext();
                }
                a2.b = context;
                if (context != null && TextUtils.equals(context.getPackageName(), "com.oplus.systemcore")) {
                    gzj.b();
                    soe.d(a2.b);
                    j85.a().b(a2.b);
                }
                new LruCache(40);
                a2.c = new khm(a2.b);
            }
        }
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        if (!hasPermission()) {
            n0c.c(TAG, "<QUERY> Calling package : [" + getCallingPackage() + "] have no permission : " + getSecurityPermission(), new Object[0]);
            return null;
        }
        IBinder masterBinder = getMasterBinder();
        if (s7i.c == null) {
            synchronized (s7i.class) {
                if (s7i.c == null) {
                    s7i.c = new s7i(s7i.b, masterBinder);
                }
            }
        }
        return s7i.c;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
