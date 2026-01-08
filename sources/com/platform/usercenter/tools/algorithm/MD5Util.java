package com.platform.usercenter.tools.algorithm;

import com.oplus.aiunit.vision.wdo;
import com.platform.usercenter.tools.datastructure.ByteString;
import com.platform.usercenter.tools.log.UCLogUtil;
import java.io.FileInputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes4.dex */
public class MD5Util {
    private static final String TAG = "MD5Util";

    private static String convertHashToString(byte[] bArr) {
        String str = "";
        if (bArr == null) {
            return str;
        }
        for (byte b : bArr) {
            StringBuilder a2 = wdo.a(str);
            a2.append(Integer.toString((b & 255) + 256, 16).substring(1));
            str = a2.toString();
        }
        return str.toLowerCase();
    }

    public static String generateMD5(String str) {
        Throwable th;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[1024];
            MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            int i = 0;
            while (i != -1) {
                i = fileInputStream.read(bArr);
                if (i > 0) {
                    instance.update(bArr, 0, i);
                }
            }
            String convertHashToString = convertHashToString(instance.digest());
            try {
                fileInputStream.close();
            } catch (Exception unused2) {
            }
            return convertHashToString;
        } catch (Exception unused3) {
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Exception unused4) {
                }
            }
            return "";
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Exception unused5) {
                }
            }
            throw th;
        }
    }

    public static String getMD5(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            byte[] digest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(bArr);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : digest) {
                int i = b & 255;
                if (i < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e) {
            UCLogUtil.e(e);
            return "";
        }
    }

    public static String md5Hex(String str) {
        if (str == null) {
            UCLogUtil.e(TAG, "md5Hex s is null");
            return null;
        }
        try {
            byte[] digest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5).digest(str.getBytes("UTF-8"));
            if (digest != null && digest.length > 0) {
                return ByteString.of(digest).hex();
            }
            return null;
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new AssertionError(e2);
        }
    }
}
