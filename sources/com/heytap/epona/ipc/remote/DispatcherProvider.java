package com.heytap.epona.ipc.remote;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.i85;
import com.oplus.aiunit.vision.k0c;
import com.oplus.aiunit.vision.pl5;
import com.oplus.aiunit.vision.t7i;
import com.oplus.aiunit.vision.zxh;
import java.util.List;

/* loaded from: classes6.dex */
public class DispatcherProvider extends ContentProvider {
    private static final String SECURITY_PERMISSION = "com.oppo.permission.safe.SECURITY";
    private static final String TAG = "DispatcherProvider";

    private Bundle findTransfer(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putBinder("com.heytap.epona.Dispatcher.TRANSFER_VALUE", (IBinder) pl5.a().f8550a.get(bundle.getString("com.heytap.epona.Dispatcher.TRANSFER_KEY")));
        }
        return bundle2;
    }

    private boolean hasPermission() {
        boolean z;
        i85.a().getClass();
        if (i85.d || !i85.e) {
            z = false;
        } else {
            z = true;
        }
        if (!z && getContext().checkCallingPermission(SECURITY_PERMISSION) != 0) {
            return false;
        }
        return true;
    }

    private Bundle registerTransfer(Bundle bundle, String str) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putBoolean("REGISTER_TRANSFER_RESULT", pl5.a().b(bundle.getString("com.heytap.epona.Dispatcher.TRANSFER_KEY"), str, bundle.getBinder("com.heytap.epona.Dispatcher.TRANSFER_VALUE")));
        }
        return bundle2;
    }

    private Bundle snapshot() {
        Bundle bundle = new Bundle();
        bundle.putString("REMOTE_SNAPSHOT", pl5.a().b.toString());
        return bundle;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0050, code lost:
        if (r4.equals("com.heytap.epona.Dispatcher.REGISTER_TRANSFER") == false) goto L_0x0032;
     */
    @Override // android.content.ContentProvider
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.os.Bundle call(@androidx.annotation.NonNull java.lang.String r4, @androidx.annotation.Nullable java.lang.String r5, @androidx.annotation.Nullable android.os.Bundle r6) {
        /*
            r3 = this;
            boolean r0 = r3.hasPermission()
            r1 = 0
            if (r0 != 0) goto L_0x0027
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "<CALL> Calling package : ["
            r4.<init>(r5)
            java.lang.String r3 = r3.getCallingPackage()
            r4.append(r3)
            java.lang.String r3 = "] have no permission : com.oppo.permission.safe.SECURITY"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.Object[] r4 = new java.lang.Object[r1]
            java.lang.String r5 = "DispatcherProvider"
            com.oplus.aiunit.vision.k0c.c(r5, r3, r4)
            r3 = 0
            return r3
        L_0x0027:
            r4.getClass()
            int r0 = r4.hashCode()
            r2 = -1
            switch(r0) {
                case -388087951: goto L_0x004a;
                case 272846363: goto L_0x003f;
                case 581077383: goto L_0x0034;
                default: goto L_0x0032;
            }
        L_0x0032:
            r1 = r2
            goto L_0x0053
        L_0x0034:
            java.lang.String r0 = "com.heytap.epona.Dispatcher.REMOTE_SNAPSHOT"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x003d
            goto L_0x0032
        L_0x003d:
            r1 = 2
            goto L_0x0053
        L_0x003f:
            java.lang.String r0 = "com.heytap.epona.Dispatcher.FIND_TRANSFER"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x0048
            goto L_0x0032
        L_0x0048:
            r1 = 1
            goto L_0x0053
        L_0x004a:
            java.lang.String r0 = "com.heytap.epona.Dispatcher.REGISTER_TRANSFER"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L_0x0053
            goto L_0x0032
        L_0x0053:
            switch(r1) {
                case 0: goto L_0x0065;
                case 1: goto L_0x0060;
                case 2: goto L_0x005b;
                default: goto L_0x0056;
            }
        L_0x0056:
            android.os.Bundle r3 = super.call(r4, r5, r6)
            return r3
        L_0x005b:
            android.os.Bundle r3 = r3.snapshot()
            return r3
        L_0x0060:
            android.os.Bundle r3 = r3.findTransfer(r6)
            return r3
        L_0x0065:
            java.lang.String r4 = r3.getCallingPackage()
            android.os.Bundle r3 = r3.registerTransfer(r6, r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.epona.ipc.remote.DispatcherProvider.call(java.lang.String, java.lang.String, android.os.Bundle):android.os.Bundle");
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
        return false;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        if (!hasPermission()) {
            k0c.c(TAG, "<QUERY> Calling package : [" + getCallingPackage() + "] have no permission : com.oppo.permission.safe.SECURITY", new Object[0]);
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments == null || pathSegments.size() <= 0) {
            k0c.c(TAG, zxh.a("Could not find the uri : ", uri), new Object[0]);
        } else if ("find_transfer".equals(pathSegments.get(0))) {
            Bundle bundle = new Bundle();
            if (pathSegments.size() > 1) {
                bundle.putBinder("com.heytap.epona.Dispatcher.TRANSFER_VALUE", (IBinder) pl5.a().f8550a.get(pathSegments.get(1)));
                return new t7i(bundle, t7i.b);
            }
            k0c.c(TAG, zxh.a("Get ComponentName error : ", uri), new Object[0]);
            return null;
        } else {
            k0c.c(TAG, "The path is not /find_transfer : " + pathSegments.get(0), new Object[0]);
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
