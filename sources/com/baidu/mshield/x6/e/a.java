package com.baidu.mshield.x6.e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.x6.b.b;
import com.baidu.mshield.x6.f.f;
import org.json.JSONObject;

/* compiled from: DataReportCtrl.java */
/* loaded from: classes.dex */
public class a {
    public static boolean a(Context context, String str) {
        return b(context, str, true);
    }

    public static boolean b(Context context, String str, boolean z) {
        try {
            return a(context, str, z);
        } catch (Throwable th) {
            f.b(th);
            return z;
        }
    }

    public static boolean a(Context context, String str, boolean z) {
        try {
            String a2 = new b(context).a(str);
            if (TextUtils.isEmpty(a2)) {
                return z;
            }
            return new JSONObject(a2).getInt("1") != 0;
        } catch (Throwable th) {
            f.b(th);
            return z;
        }
    }

    public static JSONObject b(Context context, String str) {
        try {
            return new JSONObject(new b(context).a(str)).optJSONObject("2");
        } catch (Throwable th) {
            f.b(th);
            return new JSONObject();
        }
    }

    public static int a(Context context) {
        try {
            int o = new b(context).o();
            if (o <= 0) {
                o = 60;
            }
            return o / 60;
        } catch (Throwable th) {
            f.b(th);
            return 1;
        }
    }

    public static boolean a(Context context, String str, String str2, boolean z) {
        try {
            JSONObject b = b(context, str);
            if (b.has(str2)) {
                return b.optInt(str2, z ? 1 : 0) == 1;
            }
        } catch (Throwable th) {
            f.b(th);
        }
        return z;
    }
}
