package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import com.oplus.epona.Call$Callback;
import com.oplus.epona.Response;
import com.oplus.epona.internal.EponaProvider;
import com.videoeditor.requestconverter.utils.UriUtils;

/* compiled from: LaunchComponentInterceptor.java */
/* loaded from: classes5.dex */
public final class lkb implements v7b {
    @Override // com.oplus.aiunit.vision.v7b
    public final void a(yfi yfi) {
        boolean z;
        ApplicationInfo applicationInfo;
        String[] strArr;
        String string;
        String string2;
        String componentName = yfi.c.getComponentName();
        boolean z2 = false;
        if (xb7.b().c.a(componentName) != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            yfi.a();
            return;
        }
        Context a2 = xb7.a();
        if (a2 != null) {
            try {
                strArr = new String[0];
                Bundle bundle = a2.getPackageManager().getApplicationInfo(a2.getPackageName(), 128).metaData;
                if (!(bundle == null || (string2 = bundle.getString("epona_packages")) == null)) {
                    strArr = string2.split("\\|");
                }
            } catch (PackageManager.NameNotFoundException unused) {
                o0c.b("Epona->AppFinder", "not find application info", new Object[0]);
                strArr = new String[0];
            }
            for (String str : strArr) {
                ProviderInfo resolveContentProvider = a2.getPackageManager().resolveContentProvider(eq.a(str, ".oplus.epona"), 128);
                if (resolveContentProvider != null) {
                    applicationInfo = resolveContentProvider.applicationInfo;
                    String[] strArr2 = new String[0];
                    Bundle bundle2 = applicationInfo.metaData;
                    if (!(bundle2 == null || (string = bundle2.getString("epona_components")) == null)) {
                        strArr2 = string.split("\\|");
                    }
                    int length = strArr2.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            applicationInfo = null;
                            break;
                        } else if (strArr2[i].trim().equals(componentName)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (applicationInfo != null) {
                        break;
                    }
                }
            }
        }
        applicationInfo = null;
        Call$Callback call$Callback = yfi.d;
        if (applicationInfo == null) {
            o0c.a("Epona->LaunchComponentInterceptor", "find component:%s failed", componentName);
            call$Callback.onReceive(Response.defaultErrorResponse());
            return;
        }
        Uri parse = Uri.parse(UriUtils.CONTENT_PREFIX + applicationInfo.packageName + ".oplus.epona");
        Context a3 = xb7.a();
        if (a3 != null) {
            try {
                Bundle call = a3.getContentResolver().call(parse, "launchComponent", (String) null, (Bundle) null);
                boolean z3 = call.getBoolean("KEY_LAUNCH_SUCCESS");
                IBinder binder = call.getBinder(EponaProvider.KEY_REMOTE_TRANSFER);
                if (z3 && binder != null) {
                    y22.a().b(componentName, binder);
                }
                z2 = z3;
            } catch (Exception unused2) {
            }
        }
        if (z2) {
            yfi.a();
            return;
        }
        o0c.a("Epona->LaunchComponentInterceptor", "launch component:%s failed", componentName);
        call$Callback.onReceive(Response.defaultErrorResponse());
    }
}
