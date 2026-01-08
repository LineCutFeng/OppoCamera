package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.google.common.base.Ascii;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.oplus.aiunit.vision.rgo;
import com.oplus.gallery.business_lib.viewmodel.base.SectionDiffer;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.concurrent.ThreadPoolExecutor;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: Md5Utils.java */
/* loaded from: classes9.dex */
public final class mhc {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f7186a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static boolean b = false;
    public static boolean c = false;
    public static boolean d = false;
    public static Context e;

    public static String a(tt7 tt7) {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e2;
        FileInputStream fileInputStream2;
        try {
            fileInputStream = null;
            try {
                fileInputStream2 = new FileInputStream(tt7.b);
            } catch (Exception e3) {
                e2 = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            String c2 = c(fileInputStream2);
            yfa.a(fileInputStream2);
            return c2;
        } catch (Exception e4) {
            e2 = e4;
            fileInputStream = fileInputStream2;
            kg8.e("Md5Utils", "getMD5: ", e2);
            yfa.a(fileInputStream);
            return "";
        } catch (Throwable th3) {
            th = th3;
            yfa.a(fileInputStream2);
            throw th;
        }
    }

    public static String b(File file) {
        return a(new tt7(file));
    }

    @SuppressLint({"UnsafeHashAlgorithmDetector"})
    public static String c(InputStream inputStream) {
        MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read <= 0) {
                return i(instance.digest());
            }
            instance.update(bArr, 0, read);
        }
    }

    public static String d(String str) {
        Throwable th;
        Exception e2;
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(str.getBytes(StandardCharsets.UTF_8));
            } catch (Exception e3) {
                e2 = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            String c2 = c(byteArrayInputStream);
            yfa.a(byteArrayInputStream);
            return c2;
        } catch (Exception e4) {
            e2 = e4;
            byteArrayInputStream2 = byteArrayInputStream;
            kg8.e("Md5Utils", "getMD5: ", e2);
            yfa.a(byteArrayInputStream2);
            return "";
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream2 = byteArrayInputStream;
            yfa.a(byteArrayInputStream2);
            throw th;
        }
    }

    public static final boolean e(SectionDiffer sectionDiffer) {
        if (sectionDiffer == null || !sectionDiffer.e()) {
            return true;
        }
        return false;
    }

    public static String f(int i, String str) {
        HashMap hashMap;
        if (!b) {
            Log.e("IDHelper", "1001");
            return "";
        }
        if (!d) {
            hashMap = fq4.e(i);
        } else if (!h()) {
            return "";
        } else {
            hashMap = g(i);
        }
        if (hashMap.get(str) == null) {
            return "";
        }
        return (String) hashMap.get(str);
    }

    public static HashMap g(int i) {
        int i2;
        ThreadPoolExecutor threadPoolExecutor = ugo.f10804a;
        if (i > cho.f2803a || i <= 0) {
            i2 = 10001;
        } else {
            i2 = 10000;
        }
        if (i2 == 10000) {
            return rgo.a.f9478a.e(e, ugo.g(i));
        }
        throw new RuntimeException(xj2.b(i2, ""));
    }

    public static boolean h() {
        if (!c) {
            Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL);
            return false;
        } else if (Looper.myLooper() != Looper.getMainLooper()) {
            return true;
        } else {
            Log.e("IDHelper", StatusCodeUtil.ERROR_CODE_OTHER);
            return false;
        }
    }

    public static String i(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f7186a;
            cArr[i] = cArr2[(b2 >>> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b2 & Ascii.SI];
        }
        return new String(cArr);
    }

    public static boolean j(tt7 tt7, String str) {
        if (!tt7.e()) {
            kg8.o("Md5Utils", "verifyMD5, (file == null) || !file.exists()", null);
            return false;
        } else if (TextUtils.isEmpty(str)) {
            kg8.K("Md5Utils", "verifyMD5, empty value! toBeCheckSum = " + str, null);
            return false;
        } else {
            String a2 = a(tt7);
            if (!TextUtils.isEmpty(a2)) {
                return a2.equalsIgnoreCase(str);
            }
            return false;
        }
    }

    public static boolean k(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return j(new tt7(str), str2);
        }
        kg8.I("Md5Utils", "verifyMD5, empty value! toBeCheckSum = " + str2);
        return false;
    }

    public static boolean l(tt7 tt7, String str) {
        int i = 0;
        while (i < 2) {
            if (j(tt7, str)) {
                return true;
            }
            i++;
            try {
                Thread.sleep(300);
            } catch (InterruptedException e2) {
                kg8.M("Md5Utils", e2);
            }
        }
        return false;
    }
}
