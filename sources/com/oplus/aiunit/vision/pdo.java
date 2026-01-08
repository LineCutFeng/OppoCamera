package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.vision.j9i;
import com.oplus.dmp.sdk.BusinessConstants;

/* loaded from: classes6.dex */
public final class pdo {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8457a;
    public SharedPreferences b;
    public final Object c = new Object();

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final pdo f8458a = new pdo();
    }

    public pdo() {
        Context context;
        Context context2 = j9i.a.f5815a.f5814a;
        if (context2 != null) {
            String str = null;
            try {
                str = (String) Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getMethod("get", String.class).invoke(null, "ro.crypto.type");
            } catch (Exception unused) {
            }
            boolean equals = BusinessConstants.AI_RECALL_RESOURCE_FILE.equals(str);
            x7i.a("fbeVersion is " + equals);
            if (equals) {
                context = context2.createDeviceProtectedStorageContext();
            } else {
                context = context2.getApplicationContext();
            }
            this.f8457a = context;
        }
        Context context3 = this.f8457a;
        if (context3 != null) {
            this.b = context3.getSharedPreferences("shared_msg_sdk", 0);
        }
    }

    public final SharedPreferences a() {
        Context context;
        SharedPreferences sharedPreferences = this.b;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        synchronized (this.c) {
            SharedPreferences sharedPreferences2 = this.b;
            if (sharedPreferences2 != null || (context = this.f8457a) == null) {
                return sharedPreferences2;
            }
            SharedPreferences sharedPreferences3 = context.getSharedPreferences("shared_msg_sdk", 0);
            this.b = sharedPreferences3;
            return sharedPreferences3;
        }
    }
}
