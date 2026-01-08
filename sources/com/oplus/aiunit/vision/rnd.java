package com.oplus.aiunit.vision;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import kotlin.jvm.JvmStatic;

/* compiled from: OCarState.kt */
/* loaded from: classes4.dex */
public final class rnd {

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f9549a = Uri.parse("content://com.oplus.ocar.OCarEntryProvider");

    @JvmStatic
    public static final Integer a(Context context) {
        Throwable th;
        ContentProviderClient contentProviderClient = null;
        int i = null;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = f9549a;
            ContentProviderClient acquireContentProviderClient = contentResolver.acquireContentProviderClient(uri);
            try {
                if (acquireContentProviderClient != null) {
                    Bundle call = context.getContentResolver().call(uri, "getRunningMode", (String) null, (Bundle) null);
                    if (call != null) {
                        i = Integer.valueOf(call.getInt(RequestParamConstant.RSP_KEY_MODE));
                    }
                } else {
                    d0c.g("OCarState", "acquireContentProviderClient is null.");
                    i = -1;
                }
                if (acquireContentProviderClient == null) {
                    return i;
                }
                acquireContentProviderClient.close();
                return i;
            } catch (Throwable th2) {
                th = th2;
                contentProviderClient = acquireContentProviderClient;
                try {
                    d0c.b("OCarState", "getRunningMode error : " + th.getMessage());
                    return -1;
                } finally {
                    if (contentProviderClient != null) {
                        contentProviderClient.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
