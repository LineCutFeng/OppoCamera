package com.oplus.gallery.foundation.util.storage;

import android.content.Context;
import android.os.StatFs;
import android.os.storage.StorageVolume;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.heytap.addon.os.OplusUsbEnvironment;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.k85;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.n8n;
import com.oplus.aiunit.vision.pcl;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qxi;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.zr2;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.R$string;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class OplusEnvironment {

    /* renamed from: a  reason: collision with root package name */
    public static final String f14065a = n8n.f7492a;
    public static String b = null;
    public static String c = null;
    public static boolean d = true;
    public static String e = "";

    /* loaded from: classes9.dex */
    public enum StorageType {
        PHONE_STORAGE,
        SDCARD_STORAGE
    }

    public static String[] a() {
        String g = g();
        String e2 = e();
        List<String> i = i();
        ArrayList arrayList = new ArrayList();
        if (g != null) {
            arrayList.add(g);
        }
        if (e2 != null) {
            arrayList.add(e2);
        }
        arrayList.add("/storage/emulated/999");
        if (i != null) {
            arrayList.addAll(i);
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String b(String str) {
        List<String> i = i();
        if (!TextUtils.isEmpty(str) && i != null && i.size() > 0) {
            for (String str2 : i) {
                if (str.toLowerCase().startsWith(str2.toLowerCase())) {
                    return str2;
                }
            }
        }
        return null;
    }

    public static String c() {
        if (TextUtils.isEmpty(e)) {
            e = zt4.f13129a.getFilesDir().getAbsolutePath();
        }
        return e;
    }

    public static ArrayList d() {
        ArrayList arrayList = new ArrayList();
        String[] a2 = a();
        for (String str : a2) {
            if (d61.c(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    @Nullable
    public static String e() {
        if (d) {
            Context context = zt4.f13129a;
            Intrinsics.checkNotNullParameter(context, "context");
            String externalPath = OplusUsbEnvironment.getExternalPath(context);
            c = externalPath;
            if (externalPath != null && !externalPath.isEmpty()) {
                zr2.e(new StringBuilder("getExternalPath.firstLoad, sExternalPath = "), c, "OplusEnvironment", null);
                d = false;
            } else if (s()) {
                zr2.e(new StringBuilder("getExternalPath.firstLoad, singleVolume = true, sExternalPath = "), c, "OplusEnvironment", null);
                d = false;
            }
        }
        return c;
    }

    public static String f() {
        String e2 = e();
        if (TextUtils.isEmpty(e2)) {
            return null;
        }
        return e2.substring(e2.lastIndexOf("/") + 1).toLowerCase();
    }

    @Nullable
    public static String g() {
        if (b == null) {
            Context context = zt4.f13129a;
            Intrinsics.checkNotNullParameter(context, "context");
            b = OplusUsbEnvironment.getInternalPath(context);
        }
        return b;
    }

    public static tt7 h() {
        Context context = zt4.f13129a;
        String str = n8n.f7492a;
        Intrinsics.checkNotNullParameter(context, "context");
        return new tt7(OplusUsbEnvironment.getInternalSdDirectory(context));
    }

    public static List<String> i() {
        Context context = zt4.f13129a;
        String str = n8n.f7492a;
        Intrinsics.checkNotNullParameter(context, "context");
        return OplusUsbEnvironment.getOtgPath(context);
    }

    public static String j(String str) {
        if (q(str)) {
            return g();
        }
        boolean z = false;
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = "/storage/emulated/999".toLowerCase();
            String lowerCase2 = (tt7.c + str).toLowerCase();
            if (str.toLowerCase().startsWith(lowerCase) || lowerCase2.startsWith(lowerCase)) {
                z = true;
            }
        }
        if (z) {
            return "/storage/emulated/999";
        }
        if (m(str)) {
            return e();
        }
        if (r(str)) {
            return b(str);
        }
        return g();
    }

    public static boolean k(long j) {
        if (!p()) {
            return false;
        }
        try {
            StatFs statFs = new StatFs(g());
            if (((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize()) > j) {
                return true;
            }
            return false;
        } catch (Exception e2) {
            kg8.K("OplusEnvironment", "hasSpaceForSize : Fail to access external storage", e2);
            return false;
        }
    }

    public static StorageVolume[] l() {
        try {
            return pcl.a(zt4.f13129a);
        } catch (Exception e2) {
            k85.b("innerGetVolumeList exception:", e2, "OplusEnvironment");
            return null;
        }
    }

    public static boolean m(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String g = g();
        if (!TextUtils.isEmpty(g) && str.startsWith(g)) {
            return false;
        }
        if (!ps7.m() || TextUtils.isEmpty("/storage/emulated/999") || !str.startsWith("/storage/emulated/999")) {
            return !r(str);
        }
        return false;
    }

    public static boolean n() {
        String e2 = e();
        if3.b("isExternalMounted, externalPath = ", e2, "OplusEnvironment", null);
        if (e2 == null || e2.isEmpty()) {
            return false;
        }
        Context context = zt4.f13129a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(e2, "externalPath");
        return OplusUsbEnvironment.isVolumeMounted(context, e2);
    }

    public static boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String e2 = e();
        if (TextUtils.isEmpty(e2)) {
            return false;
        }
        String lowerCase = e2.toLowerCase();
        String lowerCase2 = (tt7.c + str).toLowerCase();
        if (str.toLowerCase().startsWith(lowerCase) || lowerCase2.startsWith(lowerCase)) {
            return true;
        }
        return false;
    }

    public static boolean p() {
        String g = g();
        if3.b("isInternalMounted, internalPath = ", g, "OplusEnvironment", null);
        if (g == null || g.isEmpty()) {
            return false;
        }
        Context context = zt4.f13129a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(g, "externalPath");
        return OplusUsbEnvironment.isVolumeMounted(context, g);
    }

    public static boolean q(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String g = g();
        if (TextUtils.isEmpty(g)) {
            return false;
        }
        String lowerCase = g.toLowerCase();
        String lowerCase2 = (tt7.c + str).toLowerCase();
        if (str.toLowerCase().startsWith(lowerCase) || lowerCase2.startsWith(lowerCase)) {
            return true;
        }
        return false;
    }

    public static boolean r(String str) {
        List<String> i = i();
        if (i != null && i.size() > 0 && !TextUtils.isEmpty(str)) {
            for (String str2 : i) {
                if (str.startsWith(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean s() {
        /*
            android.os.storage.StorageVolume[] r0 = l()
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L_0x002e
            int r4 = r0.length
            r5 = r2
        L_0x000b:
            if (r5 >= r4) goto L_0x0026
            r6 = r0[r5]
            boolean r7 = r6.isRemovable()
            if (r7 == 0) goto L_0x0023
            java.lang.String r7 = com.oplus.gallery.foundation.util.storage.OplusEnvironment.f14065a
            java.lang.String r6 = r6.getState()
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L_0x0023
            r4 = r3
            goto L_0x0027
        L_0x0023:
            int r5 = r5 + 1
            goto L_0x000b
        L_0x0026:
            r4 = r2
        L_0x0027:
            if (r4 == 0) goto L_0x002e
            int r0 = r0.length
            if (r0 <= r3) goto L_0x002e
            r0 = r1
            goto L_0x002f
        L_0x002e:
            r0 = r3
        L_0x002f:
            if (r0 >= r1) goto L_0x0032
            r2 = r3
        L_0x0032:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.foundation.util.storage.OplusEnvironment.s():boolean");
    }

    public static String t(String str, boolean z) {
        int i;
        int i2;
        if (str == null) {
            return null;
        }
        String g = g();
        String e2 = e();
        if (g == null || e2 == null || !str.startsWith(g) || !str.startsWith(e2)) {
            if (g != null && str.startsWith(g)) {
                if (z) {
                    i = R$string.common_internal_tablet;
                } else {
                    i = R$string.common_internal;
                }
                return String.format("‎%s%s", qxi.j(i, zt4.f13129a), str.substring(g.length()));
            } else if (e2 == null || !str.startsWith(e2)) {
                return str;
            } else {
                return String.format("‎%s%s", zt4.f13129a.getResources().getString(R$string.common_external), str.substring(e2.length()));
            }
        } else if (g.length() < e2.length()) {
            return String.format("‎%s%s", zt4.f13129a.getResources().getString(R$string.common_external), str.substring(e2.length()));
        } else {
            if (z) {
                i2 = R$string.common_internal_tablet;
            } else {
                i2 = R$string.common_internal;
            }
            return String.format("‎%s%s", qxi.j(i2, zt4.f13129a), str.substring(g.length()));
        }
    }
}
