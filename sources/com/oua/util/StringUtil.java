package com.oua.util;

import android.util.Log;
import com.google.gson.GsonBuilder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes4.dex */
public class StringUtil {
    private static final String TAG = "com.oua.util.StringUtil";

    public static String byteToHex(byte[] bArr) {
        Formatter formatter = new Formatter();
        for (byte b : bArr) {
            formatter.format("%02x", Byte.valueOf(b));
        }
        String formatter2 = formatter.toString();
        formatter.close();
        return formatter2;
    }

    public static String encrypt(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1);
            instance.reset();
            instance.update(str.getBytes());
            return byteToHex(instance.digest());
        } catch (NoSuchAlgorithmException e) {
            Log.e(TAG, "Cannot encrypt, no SHA-1 support");
            e.printStackTrace();
            return "";
        }
    }

    public static <T> String toString(T t) {
        try {
            return new GsonBuilder().serializeSpecialFloatingPointValues().setPrettyPrinting().create().toJson(t);
        } catch (Exception e) {
            Log.w(TAG, "toString failed!", e);
            return "toString failed!";
        }
    }
}
