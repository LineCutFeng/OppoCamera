package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import com.oplus.gallery.foundation.util.multiprocess.TransBitmapBinder;

/* compiled from: IntentUtils.java */
/* loaded from: classes9.dex */
public final class p7b {

    /* renamed from: a  reason: collision with root package name */
    public static final Intent f8370a = new Intent();

    public static IBinder a(Intent intent, String str) {
        if (intent != null) {
            try {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    return null;
                }
                return extras.getBinder(str);
            } catch (Exception e) {
                kg8.o("IntentUtils", "getBinderExtra, catch error. key = " + str + ", e=", e);
            }
        }
        return null;
    }

    public static boolean b(String str, boolean z, Intent intent) {
        if (intent == null) {
            return z;
        }
        try {
            return intent.getBooleanExtra(str, z);
        } catch (Exception e) {
            kg8.o("IntentUtils", "getBooleanExtra, catch error. key = " + str + ", defaultValue=" + z + ", e=", e);
            return z;
        }
    }

    public static Uri c(Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            return intent.getData();
        } catch (Exception e) {
            kg8.o("IntentUtils", "getData, catch error, e=", e);
            return null;
        }
    }

    public static int d(int i, Intent intent, String str) {
        if (intent == null) {
            return i;
        }
        try {
            return intent.getIntExtra(str, i);
        } catch (Exception e) {
            kg8.o("IntentUtils", "getIntExtra, catch error. key = " + str + ", defaultValue=" + i + ", e=", e);
            return i;
        }
    }

    public static long e(Intent intent, String str, long j) {
        if (intent == null) {
            return j;
        }
        try {
            return intent.getLongExtra(str, j);
        } catch (Exception e) {
            kg8.o("IntentUtils", "getLongExtra, catch error. key = " + str + ", defaultValue=" + j + ", e=", e);
            return j;
        }
    }

    public static <T extends Parcelable> T f(Intent intent, String str) {
        if (intent != null) {
            try {
                return (T) intent.getParcelableExtra(str);
            } catch (Exception e) {
                kg8.o("IntentUtils", "getParcelableExtra, catch error. key = " + str + ", e=", e);
            }
        }
        return null;
    }

    public static String g(Intent intent, String str) {
        if (intent != null) {
            try {
                return intent.getStringExtra(str);
            } catch (Exception e) {
                kg8.o("IntentUtils", "getStringExtra, catch error. key = " + str + ", e=", e);
            }
        }
        return null;
    }

    public static void h(Intent intent, TransBitmapBinder transBitmapBinder) {
        Bundle bundle = new Bundle();
        bundle.putBinder("transition_thumbnail", transBitmapBinder);
        intent.putExtras(bundle);
    }
}
