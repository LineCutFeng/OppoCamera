package com.oplus.aiunit.vision;

import android.util.Log;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.util.HashMap;

/* compiled from: StdIDSDK.java */
/* loaded from: classes11.dex */
public final class s8l {
    @Deprecated
    public static boolean a() {
        String str;
        if (!mhc.b) {
            Log.e("IDHelper", "1001");
        } else if (!mhc.d) {
            HashMap e = fq4.e(32);
            if (e.get("OUID_STATUS") == null) {
                str = "FALSE";
            } else {
                str = (String) e.get("OUID_STATUS");
            }
            return "TRUE".equalsIgnoreCase(str);
        }
        return false;
    }

    public static r8l b(int i) {
        HashMap hashMap;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (!mhc.b) {
            Log.e("IDHelper", "1001");
            return new r8l("", "", "", "", "");
        }
        if (!mhc.d) {
            hashMap = fq4.e(i);
        } else if (!mhc.h()) {
            return new r8l("", "", "", "", "");
        } else {
            hashMap = mhc.g(i);
        }
        String str6 = "";
        if (hashMap.get(OpenIDHelper.GUID) == null) {
            str = str6;
        } else {
            str = (String) hashMap.get(OpenIDHelper.GUID);
        }
        if (hashMap.get(OpenIDHelper.OUID) == null) {
            str2 = str6;
        } else {
            str2 = (String) hashMap.get(OpenIDHelper.OUID);
        }
        if (hashMap.get("OUID_STATUS") == null) {
            str3 = "FALSE";
        } else {
            str3 = (String) hashMap.get("OUID_STATUS");
        }
        "TRUE".equalsIgnoreCase(str3);
        if (hashMap.get(OpenIDHelper.AUID) == null) {
            str4 = str6;
        } else {
            str4 = (String) hashMap.get(OpenIDHelper.AUID);
        }
        if (hashMap.get(OpenIDHelper.APID) == null) {
            str5 = str6;
        } else {
            str5 = (String) hashMap.get(OpenIDHelper.APID);
        }
        if (hashMap.get(OpenIDHelper.DUID) != null) {
            str6 = (String) hashMap.get(OpenIDHelper.DUID);
        }
        return new r8l(str, str2, str6, str5, str4);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00ad A[Catch: NameNotFoundException -> 0x00b7, Exception -> 0x00b0, TRY_LEAVE, TryCatch #6 {NameNotFoundException -> 0x00b7, Exception -> 0x00b0, blocks: (B:27:0x0071, B:29:0x007d, B:34:0x0086, B:37:0x008c, B:40:0x0090, B:42:0x0094, B:45:0x00a0, B:46:0x00a3, B:49:0x00ad), top: B:68:0x0071 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00c9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(android.content.Context r8) {
        /*
        // Method dump skipped, instructions count: 247
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s8l.c(android.content.Context):void");
    }

    public static boolean d() {
        if (!mhc.b) {
            Log.e("IDHelper", "1001");
            return false;
        } else if (mhc.d) {
            return mhc.c;
        } else {
            if (!fq4.f4238a) {
                Log.e("IDHelper", "1001");
            }
            return fq4.b;
        }
    }
}
