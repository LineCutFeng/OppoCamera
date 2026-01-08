package com.baidu.sec.privacy.f;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.fq;
import com.oplus.aiunit.vision.o58;
import com.oplus.tblplayer.misc.IMediaFormat;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import kotlin.io.encoding.Base64;
import okio.Utf8;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CuidV2.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static int f1214a;
    public final Context b;
    public PublicKey c;

    /* compiled from: CuidV2.java */
    /* loaded from: classes.dex */
    public class a implements Comparator<c> {
        public a(d dVar) {
        }

        /* renamed from: a */
        public int compare(c cVar, c cVar2) {
            int i = cVar2.c - cVar.c;
            if (i != 0) {
                return i;
            }
            boolean z = cVar.b;
            if (z && cVar2.b) {
                return 0;
            }
            if (z) {
                return -1;
            }
            if (cVar2.b) {
                return 1;
            }
            return i;
        }
    }

    /* compiled from: CuidV2.java */
    /* loaded from: classes.dex */
    public static class b {
        public static byte[] a(byte[] bArr) {
            return a(bArr, bArr.length);
        }

        public static byte[] a(byte[] bArr, int i) {
            byte b;
            int i2;
            int i3 = (i / 4) * 3;
            if (i3 == 0) {
                return new byte[0];
            }
            byte[] bArr2 = new byte[i3];
            int i4 = i;
            int i5 = 0;
            while (true) {
                byte b2 = bArr[i4 - 1];
                b = 10;
                if (!(b2 == 10 || b2 == 13 || b2 == 32 || b2 == 9)) {
                    if (b2 != 61) {
                        break;
                    }
                    i5++;
                }
                i4--;
            }
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i6 < i4) {
                byte b3 = bArr[i6];
                if (!(b3 == b || b3 == 13 || b3 == 32 || b3 == 9)) {
                    if (b3 >= 65 && b3 <= 90) {
                        i2 = b3 - 65;
                    } else if (b3 >= 97 && b3 <= 122) {
                        i2 = b3 - 71;
                    } else if (b3 >= 48 && b3 <= 57) {
                        i2 = b3 + 4;
                    } else if (b3 == 43) {
                        i2 = 62;
                    } else if (b3 != 47) {
                        return null;
                    } else {
                        i2 = 63;
                    }
                    i8 = ((byte) i2) | (i8 << 6);
                    if (i9 % 4 == 3) {
                        int i10 = i7 + 1;
                        bArr2[i7] = (byte) ((16711680 & i8) >> 16);
                        int i11 = i10 + 1;
                        bArr2[i10] = (byte) ((65280 & i8) >> 8);
                        bArr2[i11] = (byte) (i8 & 255);
                        i7 = i11 + 1;
                    }
                    i9++;
                }
                i6++;
                b = 10;
            }
            if (i5 > 0) {
                int i12 = i8 << (i5 * 6);
                int i13 = i7 + 1;
                bArr2[i7] = (byte) ((i12 & 16711680) >> 16);
                if (i5 == 1) {
                    i7 = i13 + 1;
                    bArr2[i13] = (byte) ((i12 & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8);
                } else {
                    i7 = i13;
                }
            }
            byte[] bArr3 = new byte[i7];
            System.arraycopy(bArr2, 0, bArr3, 0, i7);
            return bArr3;
        }
    }

    /* compiled from: CuidV2.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public ApplicationInfo f1215a;
        public boolean b;
        public int c;
        public boolean d;

        public /* synthetic */ c(a aVar) {
            this();
        }

        public c() {
            this.c = 0;
            this.d = false;
            this.b = false;
        }
    }

    /* compiled from: CuidV2.java */
    /* renamed from: com.baidu.sec.privacy.f.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0055d {

        /* renamed from: a  reason: collision with root package name */
        public String f1216a;
        public String b;
        public int c = 0;

        public static boolean a(int i) {
            return i >= 14;
        }

        public static boolean b(String str) {
            return TextUtils.isEmpty(str);
        }

        public boolean c() {
            return b(this.b);
        }

        public boolean b() {
            return a(this.c);
        }

        public static C0055d a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> keys = jSONObject.keys();
                String str2 = "0";
                String str3 = str2;
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!d.d("ZGV2aWNlaWQ=").equals(next) && !d.d("dmVy").equals(next)) {
                        str3 = jSONObject.optString(next, str2);
                    }
                }
                String string = jSONObject.getString(d.d("ZGV2aWNlaWQ="));
                jSONObject.getInt(d.d("dmVy"));
                int length = TextUtils.isEmpty(str3) ? 0 : str3.length();
                if (!TextUtils.isEmpty(string)) {
                    C0055d dVar = new C0055d();
                    dVar.f1216a = string;
                    dVar.c = length;
                    if (length >= 14) {
                        return dVar;
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        str2 = str3;
                    }
                    dVar.b = str2;
                    return dVar;
                }
            } catch (Exception e) {
                c.a(e);
            }
            return null;
        }

        public static C0055d b(String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            C0055d dVar = new C0055d();
            dVar.f1216a = str;
            int length = TextUtils.isEmpty(str2) ? 0 : str2.length();
            dVar.c = length;
            if (length >= 14) {
                return dVar;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "0";
            }
            dVar.b = str2;
            return dVar;
        }

        public String a() {
            String str = this.b;
            if (TextUtils.isEmpty(str)) {
                str = "0";
            }
            return o58.a(new StringBuilder(), this.f1216a, "|", str);
        }
    }

    /* compiled from: CuidV2.java */
    /* loaded from: classes.dex */
    public static final class e {
        public static byte[] a() {
            return new byte[]{48, -126, 3, 99, 48, -126, 2, 75, -96, 3, 2, 1, 2, 2, 4, 106, -93, 120, 122, 48, Ascii.CR, 6, 9, 42, -122, 72, -122, -9, Ascii.CR, 1, 1, Ascii.VT, 5, 0, 48, 97, 49, Ascii.VT, 48, 9, 6, 3, 85, 4, 6, 19, 2, 99, 110, 49, Ascii.DLE, 48, Ascii.SO, 6, 3, 85, 4, 8, 19, 7, 98, 101, 105, 106, 105, 110, 103, 49, Ascii.DLE, 48, Ascii.SO, 6, 3, 85, 4, 7, 19, 7, 104, 97, 105, 100, 105, 97, 110, 49, Ascii.SO, 48, Ascii.FF, 6, 3, 85, 4, 10, 19, 5, 98, 97, 105, 100, 117, 49, Ascii.SO, 48, Ascii.FF, 6, 3, 85, 4, Ascii.VT, 19, 5, 98, 97, 105, 100, 117, 49, Ascii.SO, 48, Ascii.FF, 6, 3, 85, 4, 3, 19, 5, 98, 97, 105, 100, 117, 48, 32, Ascii.ETB, Ascii.CR, 49, 53, 49, 48, 50, 49, 48, 52, 51, 54, 51, 55, 90, Ascii.CAN, Ascii.SI, 50, 48, 55, 48, 48, 55, 50, 52, 48, 52, 51, 54, 51, 55, 90, 48, 97, 49, Ascii.VT, 48, 9, 6, 3, 85, 4, 6, 19, 2, 99, 110, 49, Ascii.DLE, 48, Ascii.SO, 6, 3, 85, 4, 8, 19, 7, 98, 101, 105, 106, 105, 110, 103, 49, Ascii.DLE, 48, Ascii.SO, 6, 3, 85, 4, 7, 19, 7, 104, 97, 105, 100, 105, 97, 110, 49, Ascii.SO, 48, Ascii.FF, 6, 3, 85, 4, 10, 19, 5, 98, 97, 105, 100, 117, 49, Ascii.SO, 48, Ascii.FF, 6, 3, 85, 4, Ascii.VT, 19, 5, 98, 97, 105, 100, 117, 49, Ascii.SO, 48, Ascii.FF, 6, 3, 85, 4, 3, 19, 5, 98, 97, 105, 100, 117, 48, -126, 1, 34, 48, Ascii.CR, 6, 9, 42, -122, 72, -122, -9, Ascii.CR, 1, 1, 1, 5, 0, 3, -126, 1, Ascii.SI, 0, 48, -126, 1, 10, 2, -126, 1, 1, 0, -86, -91, -2, -41, Byte.MAX_VALUE, 37, -25, -33, 93, 51, -73, 32, -81, Base64.padSymbol, 108, 37, 126, Ascii.SO, -125, 125, -55, -29, 34, -60, 84, -67, -46, 125, -93, -67, -27, 97, 54, 35, 0, -6, 83, 67, -116, 43, -24, Ascii.SUB, 88, -5, 33, Ascii.ESC, -105, 49, 76, -70, -32, 105, -48, 67, 69, 102, -111, -81, 93, -103, -18, 17, 55, 81, -34, -80, -76, -13, -84, 6, 91, 10, 48, -56, -1, 45, 9, Ascii.ETB, 34, 6, 103, 35, -51, Ascii.GS, 70, -19, -51, Ascii.DC4, -39, -43, -97, 75, Ascii.ETB, -124, -101, -71, -75, -107, -88, -13, -71, 80, 90, -76, -119, 51, -80, 118, Byte.MIN_VALUE, -12, -108, 98, -29, -27, 60, -119, -74, 110, Base64.padSymbol, 51, -22, 53, 66, -99, -45, -25, 111, -121, Ascii.EM, -72, Byte.MAX_VALUE, 3, 51, -100, 57, -90, 116, -59, -117, 74, -71, 121, 59, 19, -8, -109, 33, -14, 76, -105, -127, -23, 5, 99, -82, Ascii.SYN, -99, 51, 78, -26, 77, -52, -29, 121, 42, -76, Ascii.DC4, 2, 116, 111, -76, 2, -78, -90, -54, 81, 115, 82, 50, 124, -83, 96, Ascii.DC4, -40, -118, 105, 90, -70, 120, -33, -110, Ascii.FF, -15, 38, 34, -125, -116, 69, -54, -103, -109, -124, Ascii.SUB, 94, -89, -98, -11, -66, 89, 48, -68, -51, 107, -60, Ascii.FF, 114, -71, 119, 49, -31, -65, 113, -99, 3, -90, 79, -88, -38, -87, -25, -38, 41, 110, -25, Ascii.GS, 49, 124, -76, -91, 77, -11, -90, 114, -63, 118, -22, -5, -124, 19, Ascii.SYN, -74, -75, 78, Ascii.FS, 47, -69, 2, 3, 1, 0, 1, -93, 33, 48, Ascii.US, 48, Ascii.GS, 6, 3, 85, Ascii.GS, Ascii.SO, 4, Ascii.SYN, 4, Ascii.DC4, -41, -108, 33, -126, -103, 35, 115, -83, 99, 110, -39, 110, -125, -118, -69, 87, -103, Ascii.RS, Ascii.FF, -53, 48, Ascii.CR, 6, 9, 42, -122, 72, -122, -9, Ascii.CR, 1, 1, Ascii.VT, 5, 0, 3, -126, 1, 1, 0, 0, -117, 0, -28, 51, Ascii.SUB, -4, -15, 86, Byte.MAX_VALUE, Ascii.SO, -101, -48, 121, 115, -53, -72, -22, 4, -83, 49, 106, -15, -44, -116, -105, 19, 65, -32, 65, 92, Ascii.NAK, 51, Base64.padSymbol, -21, -74, 71, 91, SignedBytes.MAX_POWER_OF_TWO, 75, -72, -48, 102, 17, -120, -23, -68, 51, Ascii.ETB, -104, 107, 65, -30, 109, -6, 46, -44, -46, -73, -54, -55, Utf8.REPLACEMENT_BYTE, 77, -54, -11, -51, Ascii.ESC, -1, 114, 86, -80, Ascii.FS, -89, Ascii.GS, -20, 49, -8, 57, -7, -30, Base64.padSymbol, -108, -6, -60, 113, 45, -32, -93, 19, -62, -89, 106, 91, 96, -48, 90, -59, 46, 104, 111, -88, 51, -39, 40, -36, -113, 86, -92, Ascii.EM, Ascii.RS, 94, -13, -15, -57, 59, -21, -111, 104, -50, -3, -121, -90, -43, Base64.padSymbol, 105, -3, 57, 69, 51, -3, -31, 105, -12, 19, 77, -82, -120, 121, 108, -63, -126, 46, -43, Ascii.SO, -56, Ascii.NAK, 47, Utf8.REPLACEMENT_BYTE, -104, -7, 113, 57, 100, -9, -12, -101, 107, -77, -64, 91, -104, -61, 0, -7, -72, -19, 75, Ascii.FF, 111, Byte.MAX_VALUE, -115, -46, -99, -111, -93, -67, -42, -66, 32, 81, 70, 109, -57, 10, 19, -49, -44, 59, Ascii.NAK, Ascii.US, -61, -59, 83, -14, 43, 73, -88, 120, -58, -46, 46, 66, 41, -2, -70, -6, -42, 103, 8, 4, 89, 110, -122, 68, -86, 62, -68, Ascii.CR, -117, 35, -52, -6, 106, -91, 91, -62, -56, -26, -41, -109, 68, -102, -43, -29, 113, 43, -126, -127, 122, -47, -30, -96, -2, 78, 44, -92, -38, -124, -102, 73, -105, -66, 5, -85, -7, 56};
        }
    }

    /* compiled from: CuidV2.java */
    /* loaded from: classes.dex */
    public static final class f {
        public static byte[] a(byte[] bArr) {
            try {
                return MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1).digest(bArr);
            } catch (Exception e) {
                d.b(e);
                return new byte[0];
            }
        }
    }

    static {
        new String(b.a(new byte[]{77, 122, 65, 121, 77, 84, 73, 120, 77, 68, 73, Base64.padSymbol}));
        new String(b.a(new byte[]{90, 71, 108, 106, 100, 87, 82, 112, 89, 87, 73, Base64.padSymbol}));
    }

    public d(Context context) {
        this.b = context.getApplicationContext();
        c();
    }

    public static void b(Throwable th) {
    }

    public static String d(String str) {
        return new String(b.a(str.getBytes()));
    }

    public final void c() {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream;
        Exception e2;
        ByteArrayInputStream byteArrayInputStream2;
        try {
            try {
                byteArrayInputStream = null;
                try {
                    byteArrayInputStream2 = new ByteArrayInputStream(e.a());
                } catch (Exception e3) {
                    e2 = e3;
                }
            } catch (Exception e4) {
                while (true) {
                    b(e4);
                    return;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.c = CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream2).getPublicKey();
            byteArrayInputStream2.close();
        } catch (Exception e5) {
            e2 = e5;
            byteArrayInputStream = byteArrayInputStream2;
            b(e2);
            if (byteArrayInputStream != null) {
                byteArrayInputStream.close();
            }
        } catch (Throwable th3) {
            th = th3;
            if (byteArrayInputStream2 != null) {
                try {
                    byteArrayInputStream2.close();
                } catch (Exception e6) {
                    b(e6);
                }
            }
            throw th;
        }
    }

    public final String e(String str) {
        return "0";
    }

    public final String f(String str) {
        try {
            return Settings.System.getString(this.b.getContentResolver(), str);
        } catch (Exception e2) {
            b(e2);
            return null;
        }
    }

    public static String b(Context context) {
        C0055d a2 = a(context);
        return a2 != null ? a2.a() : "";
    }

    public static String a(byte[] bArr) {
        if (bArr != null) {
            String str = "";
            for (byte b2 : bArr) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() == 1) {
                    str = fq.a(str, "0", hexString);
                } else {
                    str = eq.a(str, hexString);
                }
            }
            return str.toLowerCase();
        }
        throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
    }

    public final boolean b(String str) {
        return this.b.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }

    public final C0055d b() {
        return C0055d.b(f("com.baidu.deviceid"), f("bd_setting_i"));
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return "";
    }

    public final String[] a(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = a(f.a(signatureArr[i].toByteArray()));
        }
        return strArr;
    }

    public static byte[] a(byte[] bArr, PublicKey publicKey) {
        Cipher instance = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        instance.init(2, publicKey);
        return instance.doFinal(bArr);
    }

    public final List<c> a(Intent intent, boolean z) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = this.b.getPackageManager();
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (queryBroadcastReceivers != null) {
            for (ResolveInfo resolveInfo : queryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (!(activityInfo == null || activityInfo.applicationInfo == null)) {
                    try {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        Bundle bundle = packageManager.getReceiverInfo(new ComponentName(activityInfo2.packageName, activityInfo2.name), 128).metaData;
                        if (bundle != null) {
                            String string = bundle.getString("galaxy_data");
                            if (!TextUtils.isEmpty(string)) {
                                byte[] a2 = b.a(string.getBytes(UCHeaderHelperV2.UTF_8));
                                JSONObject jSONObject = new JSONObject(new String(a2));
                                c cVar = new c(null);
                                cVar.c = jSONObject.getInt(IMediaFormat.KEY_PRIORITY);
                                cVar.f1215a = resolveInfo.activityInfo.applicationInfo;
                                if (this.b.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    cVar.b = true;
                                }
                                if (z) {
                                    String string2 = bundle.getString("galaxy_sf");
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, 64);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i = 0; i < length; i++) {
                                            strArr[i] = jSONArray.getString(i);
                                        }
                                        if (a(strArr, a(packageInfo.signatures))) {
                                            byte[] a3 = a(b.a(string2.getBytes()), this.c);
                                            if (a3 != null && Arrays.equals(a3, f.a(a2))) {
                                                cVar.d = true;
                                            }
                                        }
                                    }
                                }
                                arrayList.add(cVar);
                            }
                        }
                    } catch (Exception e2) {
                        b(e2);
                    }
                }
            }
        }
        Collections.sort(arrayList, new a(this));
        return arrayList;
    }

    public final boolean a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(str);
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : strArr2) {
            hashSet2.add(str2);
        }
        return hashSet.equals(hashSet2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(java.io.File r5) {
        /*
            r0 = 0
            java.io.FileReader r1 = new java.io.FileReader     // Catch: Exception -> 0x002b, all -> 0x0029
            r1.<init>(r5)     // Catch: Exception -> 0x002b, all -> 0x0029
            r5 = 8192(0x2000, float:1.148E-41)
            char[] r5 = new char[r5]     // Catch: Exception -> 0x0027, all -> 0x003b
            java.io.CharArrayWriter r2 = new java.io.CharArrayWriter     // Catch: Exception -> 0x0027, all -> 0x003b
            r2.<init>()     // Catch: Exception -> 0x0027, all -> 0x003b
        L_0x000f:
            int r3 = r1.read(r5)     // Catch: Exception -> 0x0027, all -> 0x003b
            if (r3 <= 0) goto L_0x001a
            r4 = 0
            r2.write(r5, r4, r3)     // Catch: Exception -> 0x0027, all -> 0x003b
            goto L_0x000f
        L_0x001a:
            java.lang.String r5 = r2.toString()     // Catch: Exception -> 0x0027, all -> 0x003b
            r1.close()     // Catch: Exception -> 0x0022
            goto L_0x0026
        L_0x0022:
            r0 = move-exception
            b(r0)
        L_0x0026:
            return r5
        L_0x0027:
            r5 = move-exception
            goto L_0x002d
        L_0x0029:
            r5 = move-exception
            goto L_0x003d
        L_0x002b:
            r5 = move-exception
            r1 = r0
        L_0x002d:
            b(r5)     // Catch: all -> 0x003b
            if (r1 == 0) goto L_0x003a
            r1.close()     // Catch: Exception -> 0x0036
            goto L_0x003a
        L_0x0036:
            r5 = move-exception
            b(r5)
        L_0x003a:
            return r0
        L_0x003b:
            r5 = move-exception
            r0 = r1
        L_0x003d:
            if (r0 == 0) goto L_0x0047
            r0.close()     // Catch: Exception -> 0x0043
            goto L_0x0047
        L_0x0043:
            r0 = move-exception
            b(r0)
        L_0x0047:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.sec.privacy.f.d.a(java.io.File):java.lang.String");
    }

    public static C0055d a(Context context) {
        return new d(context).a();
    }

    public final C0055d a() {
        List<c> a2 = a(new Intent("com.baidu.intent.action.GALAXY").setPackage(this.b.getPackageName()), true);
        boolean z = false;
        if (a2 == null || a2.size() == 0) {
            for (int i = 0; i < 3; i++) {
            }
        } else {
            boolean z2 = a2.get(0).d;
            if (!z2) {
                for (int i2 = 0; i2 < 3; i2++) {
                }
            }
            z = z2;
        }
        File file = new File(this.b.getFilesDir(), com.baidu.bbalbscesium.f.g);
        C0055d a3 = file.exists() ? C0055d.a(c(a(file))) : null;
        if (a3 == null) {
            f1214a |= 16;
            List<c> a4 = a(new Intent("com.baidu.intent.action.GALAXY"), z);
            if (a4 != null) {
                File filesDir = this.b.getFilesDir();
                String str = "files";
                if (!str.equals(filesDir.getName())) {
                    str = filesDir.getName();
                }
                for (c cVar : a4) {
                    if (!cVar.b) {
                        File file2 = new File(new File(cVar.f1215a.dataDir, str), com.baidu.bbalbscesium.f.g);
                        if (file2.exists() && (a3 = C0055d.a(c(a(file2)))) != null) {
                            break;
                        }
                    }
                }
            }
        }
        if (a3 == null) {
            a3 = C0055d.a(c(f("com.baidu.deviceid.v2")));
        }
        boolean b2 = b("android.permission.READ_EXTERNAL_STORAGE");
        if (a3 == null && b2) {
            f1214a |= 2;
        }
        if (a3 == null) {
            f1214a |= 8;
            a3 = b();
        }
        if (a3 == null && b2) {
            f1214a |= 1;
            e("");
        }
        a(a3);
        return a3;
    }

    public final boolean a(C0055d dVar) {
        if (dVar == null) {
            return false;
        }
        if (dVar.b()) {
            dVar.b = "O";
            return true;
        } else if (!dVar.c()) {
            return false;
        } else {
            dVar.b = "0";
            return true;
        }
    }
}
