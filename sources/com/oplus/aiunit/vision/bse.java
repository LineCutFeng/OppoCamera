package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.adobe.internal.xmp.XMPException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ParameterAsserts.java */
/* loaded from: classes.dex */
public final class bse {
    public static void a(String str) {
        if (str.length() == 0) {
            throw new XMPException("Empty array name", 4);
        }
    }

    public static void b(String str) {
        if (str == null || str.length() == 0) {
            throw new XMPException("Empty property name", 4);
        }
    }

    public static void c(String str) {
        if (str == null || str.length() == 0) {
            throw new XMPException("Empty schema namespace URI", 4);
        }
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            bytes[i] = (byte) (bytes[i] ^ 8);
        }
        return new String(bytes);
    }

    public static String e(int i) {
        switch (i) {
            case -1:
                return "SUCCESS_CACHE";
            case 0:
                return "SUCCESS";
            case 1:
                return "CONNECTED";
            case 2:
                return "CONNECTING";
            case 3:
                return "CONNECT_FAILED";
            case 4:
                return "DISCONNECT";
            case 5:
                return "SUCCESS_UNBIND";
            case 6:
                return "CANCELED";
            case 7:
                return "INTERNAL_ERROR";
            case 8:
                return "TASK_NULL";
            case 9:
                return "INTERRUPTED";
            case 10:
                return "TIMEOUT";
            case 11:
                return "API_NOT_CONNECTED";
            case 12:
                return "CLIENT_UNKNOWN";
            case 13:
                return "SERVICE_ABNORMAL_EXIT";
            case 14:
                return "RECONNECTING";
            default:
                switch (i) {
                    case 1001:
                        return "AUTHENTICATE_SUCCESS";
                    case 1002:
                        return "AUTHENTICATE_FAIL";
                    case 1003:
                        return "TIME_EXPIRED";
                    case 1004:
                        return "AUTHCODE_EXPECTED";
                    case 1005:
                        return "VERSION_INCOMPATIBLE";
                    case 1006:
                        return "AUTHCODE_RECYCLE";
                    case 1007:
                        return "AUTHCODE_INVALID";
                    case 1008:
                        return "CAPABILITY_EXCEPTION";
                    case 1009:
                        return "STATUS_EXCEPTION";
                    case 1010:
                        return "INTERNAL_EXCEPTION";
                    case 1011:
                        return "APP_DISABLE_EXCEPTION";
                    case 1012:
                        return "ON_BIND_EXCEPTION";
                    default:
                        StringBuilder sb = new StringBuilder(32);
                        sb.append("unknown status code: ");
                        sb.append(i);
                        return sb.toString();
                }
        }
    }

    public static final boolean f(sy4 sy4) {
        Intrinsics.checkNotNullParameter(sy4, "<this>");
        if (sy4 == j93.f5809a) {
            return true;
        }
        return false;
    }

    public static final boolean g(sy4 sy4) {
        Intrinsics.checkNotNullParameter(sy4, "<this>");
        if (sy4 == tjd.f10378a) {
            return true;
        }
        return false;
    }
}
