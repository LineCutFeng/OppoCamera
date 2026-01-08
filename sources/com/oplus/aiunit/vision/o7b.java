package com.oplus.aiunit.vision;

import android.content.Intent;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: IntentUtils.java */
/* loaded from: classes11.dex */
public final class o7b {
    public static boolean a(String str, boolean z, Intent intent) {
        try {
            return intent.getBooleanExtra(str, z);
        } catch (Exception e) {
            String concat = "OplusTrack-".concat("IntentUtils");
            Log.e(concat, "intent getBooleanExtra exception:" + e);
            return z;
        }
    }

    public static int b(int i, Intent intent, String str) {
        try {
            return intent.getIntExtra(str, i);
        } catch (Exception e) {
            String concat = "OplusTrack-".concat("IntentUtils");
            Log.e(concat, "intent getIntExtra exception:" + e);
            return i;
        }
    }

    public static ArrayList<String> c(Intent intent, String str) {
        try {
            return intent.getStringArrayListExtra(str);
        } catch (Exception e) {
            zzb.e("IntentUtils", new rnk(e, 2));
            return null;
        }
    }

    public static String d(Intent intent, String str) {
        try {
            return intent.getStringExtra(str);
        } catch (Exception e) {
            String concat = "OplusTrack-".concat("IntentUtils");
            Log.e(concat, "intent getStringExtra exception:" + e);
            return null;
        }
    }
}
