package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.customer.feedback.sdk.util.LogUtil;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import javax.crypto.Cipher;

/* compiled from: FaceItemPathConvert.kt */
/* loaded from: classes8.dex */
public final class fo7 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f4222a = {"_id", "media_type", "local_id"};
    public static final String[] b = {"pet_view._id", "pet_view.media_type", "pet_view.local_id"};
    public static final String[] c = {"person_pet_group_detail_view._id", "person_pet_group_detail_view.media_type", "person_pet_group_detail_view.local_id"};
    public static String d;
    public static RSAPublicKey e;

    public static String a(Context context, String str) {
        try {
            if (e == null) {
                InputStream open = context.getApplicationContext().getResources().getAssets().open("feedback_public_key.pem");
                try {
                    try {
                        e = d(b(open));
                        open.close();
                    } catch (NullPointerException unused) {
                        throw new IOException("公钥输入流为空");
                    }
                } catch (IOException unused2) {
                    throw new IOException("公钥数据流读取错误");
                }
            }
            return c(str, e);
        } catch (Exception e2) {
            LogUtil.e("RsaUtil", "exceptionInfo：" + e2);
            return "";
        }
    }

    public static String b(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return sb.toString();
            }
            if (readLine.charAt(0) != '-') {
                sb.append(readLine);
                sb.append('\r');
            }
        }
    }

    public static String c(String str, RSAPublicKey rSAPublicKey) {
        byte[] bArr;
        Cipher instance = Cipher.getInstance("RSA/None/PKCS1Padding");
        instance.init(1, rSAPublicKey);
        int length = str.getBytes().length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = length - i;
            if (i3 > 0) {
                if (i3 > 117) {
                    bArr = instance.doFinal(str.getBytes(), i, 117);
                } else {
                    bArr = instance.doFinal(str.getBytes(), i, i3);
                }
                byteArrayOutputStream.write(bArr, 0, bArr.length);
                i2++;
                i = i2 * 117;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return Base64.encodeToString(byteArray, 2);
            }
        }
    }

    public static RSAPublicKey d(String str) {
        try {
            return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        } catch (NullPointerException unused) {
            throw new IOException("公钥数据为空");
        } catch (NoSuchAlgorithmException unused2) {
            throw new IOException("无此算法");
        } catch (InvalidKeySpecException unused3) {
            throw new IOException("公钥非法");
        }
    }

    public static String e(String str) {
        try {
            return cpl.a(str);
        } catch (Exception e2) {
            kg8.o("GallerySystemProperties", "get, e:", e2);
            return null;
        }
    }

    public static String f(String str, String str2) {
        try {
            return cpl.b(str, str2);
        } catch (Exception e2) {
            kg8.o("GallerySystemProperties", "get, e:", e2);
            return str2;
        }
    }

    public static String g(String[] strArr, String str) {
        if (strArr == null) {
            return str;
        }
        for (String str2 : strArr) {
            String e2 = e(str2);
            if (!TextUtils.isEmpty(e2)) {
                return e2;
            }
        }
        return str;
    }

    public static boolean h(String str, boolean z) {
        try {
            return cpl.c(str, z);
        } catch (Exception e2) {
            kg8.o("GallerySystemProperties", "getBoolean, e:", e2);
            return z;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0047  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String i(android.content.Context r7) {
        /*
            java.lang.String r0 = "UCDeviceTypeFactory"
            java.lang.String r1 = com.oplus.aiunit.vision.fo7.d
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x000d
            java.lang.String r7 = com.oplus.aiunit.vision.fo7.d
            return r7
        L_0x000d:
            android.content.pm.PackageManager r1 = r7.getPackageManager()
            java.lang.String r2 = "android.hardware.type.watch"
            boolean r1 = r1.hasSystemFeature(r2)
            if (r1 == 0) goto L_0x001f
            java.lang.String r7 = "Watch"
            com.oplus.aiunit.vision.fo7.d = r7
            goto L_0x00cc
        L_0x001f:
            java.lang.String r1 = "uimode"
            java.lang.Object r1 = r7.getSystemService(r1)
            android.app.UiModeManager r1 = (android.app.UiModeManager) r1
            r2 = 1
            r3 = 0
            int r1 = r1.getCurrentModeType()     // Catch: Exception -> 0x0035
            r4 = 4
            if (r1 != r4) goto L_0x0033
            r1 = r2
            goto L_0x003e
        L_0x0033:
            r1 = r3
            goto L_0x003e
        L_0x0035:
            r1 = move-exception
            java.lang.String r1 = r1.toString()
            com.oplus.aiunit.vision.jn3.a(r0, r1)
            goto L_0x0033
        L_0x003e:
            if (r1 == 0) goto L_0x0047
            java.lang.String r7 = "tv"
            com.oplus.aiunit.vision.fo7.d = r7
            goto L_0x00cc
        L_0x0047:
            android.content.pm.PackageManager r7 = r7.getPackageManager()
            java.lang.String r1 = "android.hardware.type.pc"
            boolean r7 = r7.hasSystemFeature(r1)
            if (r7 == 0) goto L_0x005a
            java.lang.String r7 = "pc"
            com.oplus.aiunit.vision.fo7.d = r7
            goto L_0x00cc
        L_0x005a:
            java.lang.String r7 = "ro.build.characteristics"
            java.lang.String r1 = ""
            java.lang.String r7 = com.oplus.aiunit.vision.epl.a(r7, r1)
            if (r7 == 0) goto L_0x0074
            boolean r1 = r7.isEmpty()
            if (r1 == 0) goto L_0x006c
            goto L_0x0074
        L_0x006c:
            java.lang.String r1 = "tablet"
            boolean r7 = r7.contains(r1)
            goto L_0x0075
        L_0x0074:
            r7 = r3
        L_0x0075:
            if (r7 == 0) goto L_0x007d
            java.lang.String r7 = "pad"
            com.oplus.aiunit.vision.fo7.d = r7
            goto L_0x00cc
        L_0x007d:
            java.lang.String r7 = "com.oplus.content.OplusFeatureConfigManager"
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch: Exception -> 0x00b9
            java.lang.String r1 = "getInstance"
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch: Exception -> 0x00b9
            java.lang.reflect.Method r1 = r7.getMethod(r1, r4)     // Catch: Exception -> 0x00b9
            r1.setAccessible(r2)     // Catch: Exception -> 0x00b9
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: Exception -> 0x00b9
            java.lang.Object r1 = r1.invoke(r7, r4)     // Catch: Exception -> 0x00b9
            java.lang.String r4 = "hasFeature"
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch: Exception -> 0x00b9
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r5[r3] = r6     // Catch: Exception -> 0x00b9
            java.lang.reflect.Method r4 = r7.getMethod(r4, r5)     // Catch: Exception -> 0x00b9
            r4.setAccessible(r2)     // Catch: Exception -> 0x00b9
            java.lang.Object r7 = r7.cast(r1)     // Catch: Exception -> 0x00b9
            java.lang.Object[] r1 = new java.lang.Object[r2]     // Catch: Exception -> 0x00b9
            java.lang.String r2 = "oplus.hardware.type.fold"
            r1[r3] = r2     // Catch: Exception -> 0x00b9
            java.lang.Object r7 = r4.invoke(r7, r1)     // Catch: Exception -> 0x00b9
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: Exception -> 0x00b9
            boolean r3 = r7.booleanValue()     // Catch: Exception -> 0x00b9
            goto L_0x00c1
        L_0x00b9:
            r7 = move-exception
            java.lang.String r7 = r7.toString()
            com.oplus.aiunit.vision.jn3.a(r0, r7)
        L_0x00c1:
            if (r3 == 0) goto L_0x00c8
            java.lang.String r7 = "foldPhone"
            com.oplus.aiunit.vision.fo7.d = r7
            goto L_0x00cc
        L_0x00c8:
            java.lang.String r7 = "Mobile"
            com.oplus.aiunit.vision.fo7.d = r7
        L_0x00cc:
            java.lang.String r7 = com.oplus.aiunit.vision.fo7.d
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fo7.i(android.content.Context):java.lang.String");
    }

    public static int j(String str, int i) {
        try {
            return cpl.d(str, i);
        } catch (Exception e2) {
            kg8.o("GallerySystemProperties", "getInt, e:", e2);
            return i;
        }
    }

    public static long k(String str, long j) {
        try {
            return cpl.e(str, j);
        } catch (Exception e2) {
            kg8.o("GallerySystemProperties", "getLong, e:", e2);
            return j;
        }
    }

    public static String l(f6o f6o) {
        StringBuffer stringBuffer = new StringBuffer();
        if (f6o.s()) {
            DecimalFormat decimalFormat = new DecimalFormat("0000", new DecimalFormatSymbols(Locale.ENGLISH));
            stringBuffer.append(decimalFormat.format((long) f6o.t0()));
            if (f6o.M3() == 0) {
                return stringBuffer.toString();
            }
            decimalFormat.applyPattern("'-'00");
            stringBuffer.append(decimalFormat.format((long) f6o.M3()));
            if (f6o.G0() == 0) {
                return stringBuffer.toString();
            }
            stringBuffer.append(decimalFormat.format((long) f6o.G0()));
            if (f6o.k()) {
                stringBuffer.append('T');
                decimalFormat.applyPattern("00");
                stringBuffer.append(decimalFormat.format((long) f6o.Y0()));
                stringBuffer.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
                stringBuffer.append(decimalFormat.format((long) f6o.q3()));
                if (!(f6o.e3() == 0 && f6o.X() == 0)) {
                    double X = ((double) f6o.X()) / 1.0E9d;
                    decimalFormat.applyPattern(":00.#########");
                    stringBuffer.append(decimalFormat.format(X + ((double) f6o.e3())));
                }
                if (f6o.n0()) {
                    int offset = f6o.U0().getOffset(f6o.L1().getTimeInMillis());
                    if (offset == 0) {
                        stringBuffer.append('Z');
                    } else {
                        int i = offset / 3600000;
                        int abs = Math.abs((offset % 3600000) / 60000);
                        decimalFormat.applyPattern("+00;-00");
                        stringBuffer.append(decimalFormat.format((long) i));
                        decimalFormat.applyPattern(":00");
                        stringBuffer.append(decimalFormat.format((long) abs));
                    }
                }
            }
        }
        return stringBuffer.toString();
    }
}
