package com.oplus.synergy.sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.oplus.aiunit.vision.ynb;
import com.oplus.os.OplusBuild;

/* loaded from: classes9.dex */
public class SynergyClientBuilder {
    public static final String OPSYNERGY_PACKAGE_NAME_NEW = "com.oplus.linker";
    public static final String SYNERGY_PACKAGE_NAME = "com.heytap.synergy";
    public static final String SYNERGY_PACKAGE_NAME_NEW = "com.oplus.synergy";
    private static final String TAG = "SynergyClientBuilder";
    private static volatile SynergyClientBuilder sInstance;

    private SynergyClientBuilder() {
    }

    public static boolean check(Context context, String str) {
        int i;
        try {
            i = context.getPackageManager().getApplicationInfo(str, 128).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e(TAG, String.format("%s not found", str));
            i = 0;
        }
        if (i != 0) {
            return true;
        }
        return false;
    }

    private boolean checkMergeFlag(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            boolean z = packageManager.getApplicationInfo(OPSYNERGY_PACKAGE_NAME_NEW, 128).metaData.getBoolean("heysynergy_op_merge");
            Log.d(TAG, "merge flag result -> " + z);
            return z;
        } catch (Exception e) {
            Log.e(TAG, "get package error" + e);
            return false;
        }
    }

    public static SynergyClientBuilder getInstance() {
        if (sInstance == null) {
            synchronized (SynergyClientBuilder.class) {
                if (sInstance == null) {
                    sInstance = new SynergyClientBuilder();
                }
            }
        }
        return sInstance;
    }

    public ISynergyClient build(Context context) {
        if (context == null) {
            Log.e(TAG, "build: context is null");
            return null;
        }
        ynb.a(new StringBuilder("build: version "), OplusBuild.getOplusOSVERSION(), TAG);
        if (!checkMergeFlag(context)) {
            if (check(context, SYNERGY_PACKAGE_NAME_NEW)) {
                return new SynergyClientNew(context);
            }
            if (check(context, SYNERGY_PACKAGE_NAME)) {
                return new SynergyClient(context);
            }
            Log.e(TAG, "build: not found HeySynergy");
        } else if (check(context, OPSYNERGY_PACKAGE_NAME_NEW)) {
            return new SynergyClientNew(context);
        }
        return null;
    }
}
