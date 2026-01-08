package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Size;
import com.adobe.internal.xmp.XMPException;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.qpj;
import com.oplus.gallery.foundation.opengl.transform.AABBBox;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import com.oplus.gallery.photoeditor.editingvvm.repair.ocloud.paramsencrypt.enums.EncryptionAlgorithmEnum;
import com.oplus.gallery.photoeditor.editingvvm.repair.ocloud.paramsencrypt.vo.WrappedParamsRequest;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.CRC32;
import javax.crypto.SecretKey;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: EliminateErrorCodeProcessor.kt */
/* loaded from: classes10.dex */
public final class w07 {
    public static final void a(StringBuilder sb, Function1 function1) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        sb.append("(");
        function1.invoke(sb);
        sb.append(")");
    }

    public static final void b(String str, StringBuilder sb) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(str, "text");
        sb.append(str);
        sb.append(",");
    }

    public static final fin c(h3b h3b) {
        Intrinsics.checkNotNullParameter(h3b, "<this>");
        return new fin(h3b.f4901a, h3b.b, 0.0f, null);
    }

    public static final String d(String str) {
        Intrinsics.checkNotNullParameter(str, "content");
        return "(" + str + ')';
    }

    public static final String e(Function1 function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        function1.invoke(sb);
        sb.append(")");
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    public static final Size f(RectF rectF, Matrix matrix) {
        Intrinsics.checkNotNullParameter(rectF, "clipRect");
        Intrinsics.checkNotNullParameter(matrix, "matrix");
        Matrix matrix2 = new Matrix();
        matrix.invert(matrix2);
        AABBBox aABBBox = new AABBBox(rectF);
        aABBBox.mapByMatrix(matrix2);
        double d = (double) 2.0f;
        float pow = ((float) Math.pow((double) (aABBBox.get(0) - aABBBox.get(6)), d)) + ((float) Math.pow((double) (aABBBox.get(1) - aABBBox.get(7)), d));
        float pow2 = ((float) Math.pow((double) (aABBBox.get(3) - aABBBox.get(9)), d)) + ((float) Math.pow((double) (aABBBox.get(4) - aABBBox.get(10)), d));
        float pow3 = ((float) Math.pow((double) (aABBBox.get(0) - aABBBox.get(3)), d)) + ((float) Math.pow((double) (aABBBox.get(1) - aABBBox.get(4)), d));
        float pow4 = ((float) Math.pow((double) (aABBBox.get(6) - aABBBox.get(9)), d)) + ((float) Math.pow((double) (aABBBox.get(7) - aABBBox.get(10)), d));
        float rint = (float) Math.rint((double) Math.max(1.0f, (float) Math.sqrt((double) Math.max(pow, pow2))));
        float rint2 = (float) Math.rint((double) Math.max(1.0f, (float) Math.sqrt((double) Math.max(pow3, pow4))));
        float width = rectF.width() / rectF.height();
        if (rint / rint2 > width) {
            rint = (float) Math.rint((double) (width * rint2));
        } else {
            rint2 = (float) Math.rint((double) (rint / width));
        }
        return new Size((int) rint, (int) rint2);
    }

    public static String g(String str) {
        if (str.length() != 0) {
            q6o g = s6o.g("http://ns.google.com/photos/1.0/container/item/", str);
            if (g.d() == 2) {
                return "/" + g.b(1).f10233a;
            }
            throw new XMPException("The field name must be simple", 102);
        }
        throw new XMPException("Empty f name", 102);
    }

    public static EliminateState h(Integer num, Integer num2) {
        kg8.e("EliminateErrorCodeProcessor", "errorCodeProcessor code = " + num + " specificCode = " + num2, null);
        int value = ErrorCode.kErrorTimeOut.value();
        if (num == null || num.intValue() != value) {
            int value2 = ErrorCode.KErrorNetworkUnavailable.value();
            if (num == null || num.intValue() != value2) {
                int value3 = ErrorCode.kErrorNoInternet.value();
                if (num == null || num.intValue() != value3) {
                    if (num2 != null && num2.intValue() == 429) {
                        return EliminateState.ERROR_SERVICE_BUSY;
                    }
                    int value4 = ErrorCode.kErrorLowBattery.value();
                    if (num != null && num.intValue() == value4) {
                        return EliminateState.ERROR_LOW_POWER;
                    }
                    int value5 = ErrorCode.kErrorProcessFail.value();
                    if (num != null && num.intValue() == value5) {
                        return EliminateState.ERROR_PROCESS;
                    }
                    int value6 = ErrorCode.kErrorHighTemperature.value();
                    if (num != null && num.intValue() == value6) {
                        return EliminateState.ERROR_HIGH_TEMPERATURE;
                    }
                    int value7 = ErrorCode.kErrorLowMemory.value();
                    if (num != null && num.intValue() == value7) {
                        return EliminateState.ERROR_LOW_MEMORY;
                    }
                    int value8 = ErrorCode.kErrorOverload.value();
                    if (num != null && num.intValue() == value8) {
                        return EliminateState.ERROR_OVERLOAD;
                    }
                    int value9 = ErrorCode.kErrorLowPowerSaveModel.value();
                    if (num != null && num.intValue() == value9) {
                        return EliminateState.ERROR_POWER_SAVE_MODEL;
                    }
                    if (num2 != null && num2.intValue() == 3000429) {
                        return EliminateState.ERROR_REACH_DAY_LIMIT;
                    }
                    return null;
                }
            }
        }
        return EliminateState.ERROR_NETWORK_UNAVAILABLE;
    }

    public static final List i(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return CollectionsKt.toList(StringsKt.G(str, new String[]{","}));
    }

    public static WrappedParamsRequest j(EncryptionAlgorithmEnum encryptionAlgorithmEnum, String str, String str2, String str3, byte[] bArr) {
        int[] iArr;
        if (encryptionAlgorithmEnum == null || str == null || str3 == null || bArr == null) {
            throw new Exception("the params is not completed,please check");
        }
        String value = encryptionAlgorithmEnum.getValue();
        value.getClass();
        char c = 65535;
        switch (value.hashCode()) {
            case 76158:
                if (value.equals(MessageDigestAlgorithms.MD5)) {
                    c = 0;
                    break;
                }
                break;
            case 82044:
                if (value.equals("SH1")) {
                    c = 1;
                    break;
                }
                break;
            case 64384787:
                if (value.equals("CRC32")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                throw new UnsupportedOperationException("MD5 don't support temporarily");
            case 1:
                throw new UnsupportedOperationException("SHA1 don't support temporarily");
            case 2:
                if (bArr.length >= 1) {
                    WrappedParamsRequest wrappedParamsRequest = new WrappedParamsRequest();
                    try {
                        SecretKey d = v51.d(128);
                        byte[] b = v51.b(d, bArr, 16);
                        wrappedParamsRequest.setEncryptedBytes(b);
                        CRC32 crc32 = new CRC32();
                        crc32.update(b);
                        long value2 = crc32.getValue();
                        String encodeToString = Base64.getEncoder().encodeToString(d.getEncoded());
                        String a2 = qpj.a(qpj.a.a(str, "RSA/NONE/OAEPPadding", encodeToString.getBytes(StandardCharsets.UTF_8)));
                        String str4 = str2 + "||" + str3 + "||" + value2;
                        byte[] b2 = v51.b(d, str4.getBytes(StandardCharsets.UTF_8), 16);
                        if (b2 != null) {
                            str4 = qpj.a(b2);
                        }
                        String str5 = null;
                        if (!TextUtils.isEmpty(str4)) {
                            if (TextUtils.isEmpty(encodeToString)) {
                                iArr = null;
                            } else {
                                byte[] bytes = encodeToString.getBytes(StandardCharsets.UTF_8);
                                int length = bytes.length;
                                iArr = new int[length];
                                for (int i = 0; i < length; i++) {
                                    iArr[i] = bytes[i] << qpj.f9103a[i % 8];
                                }
                            }
                            if (iArr != null) {
                                int length2 = iArr.length;
                                byte[] bytes2 = str4.getBytes(StandardCharsets.UTF_8);
                                int length3 = bytes2.length;
                                byte[] bArr2 = new byte[length3];
                                for (int i2 = 0; i2 < length3; i2++) {
                                    bArr2[i2] = (byte) (bytes2[i2] ^ iArr[i2 % length2]);
                                }
                                str5 = qpj.a(bArr2);
                            }
                        }
                        HashMap hashMap = new HashMap();
                        hashMap.put("OCLOUD_SIGNATURE", value2 + "");
                        hashMap.put("OCLOUD_ENCRYPTKEY", a2);
                        hashMap.put("OCLOUD_ACCESSTOKEN", str5);
                        hashMap.put("OCLOUD_OPENID", str2);
                        hashMap.put("OCLOUD_TIMESTAMP", str3);
                        wrappedParamsRequest.setHeaders(hashMap);
                        return wrappedParamsRequest;
                    } catch (NoSuchAlgorithmException unused) {
                        throw new Exception("the AES secret key generate fail");
                    }
                } else {
                    throw new Exception("the params is incompleted");
                }
            default:
                throw new UnsupportedOperationException("the algirithm only support MD5，CRC32,SH1");
        }
    }

    public static String k(String str) {
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            bytes[i] = (byte) (bytes[i] ^ 8);
        }
        return new String(bytes);
    }

    public static ConcurrentHashMap l(q4a q4a) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        if (q4a != null) {
            String guid = q4a.getGuid();
            String str = "";
            if (TextUtils.isEmpty(guid)) {
                guid = str;
            }
            concurrentHashMap.put("X-Client-GUID", guid);
            String ouid = q4a.getOuid();
            if (TextUtils.isEmpty(ouid)) {
                ouid = str;
            }
            concurrentHashMap.put("X-Client-OUID", ouid);
            String duid = q4a.getDuid();
            if (TextUtils.isEmpty(duid)) {
                duid = str;
            }
            concurrentHashMap.put("X-Client-DUID", duid);
            String auid = q4a.getAuid();
            if (TextUtils.isEmpty(auid)) {
                auid = str;
            }
            concurrentHashMap.put("X-Client-AUID", auid);
            String apid = q4a.getApid();
            if (!TextUtils.isEmpty(apid)) {
                str = apid;
            }
            concurrentHashMap.put("X-Client-APID", str);
        }
        return concurrentHashMap;
    }

    public static final String m(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "string");
        StringBuilder sb = new StringBuilder();
        String substring = str.substring(0, i);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        sb.append(substring);
        sb.append(str2);
        String substring2 = str.substring(i, str.length());
        Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
        sb.append(substring2);
        return sb.toString();
    }

    public static final String n(String str) {
        Intrinsics.checkNotNullParameter(str, "content");
        return "'" + str + '\'';
    }

    public static final String o(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i < 0 || i2 < 0 || i >= i2) {
            return "";
        }
        int coerceAtMost = RangesKt.coerceAtMost(i2, str.length());
        String substring = str.substring(RangesKt.coerceAtMost(i, coerceAtMost), coerceAtMost);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    public static final byte[] p(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (bArr.length == 2) {
            return new byte[]{bArr[1], bArr[0]};
        }
        throw new IllegalArgumentException("byteArray must be 2 size");
    }

    public static final byte[] q(String str) {
        Intrinsics.checkParameterIsNotNull(str, MapBundleKey.MapObjKey.OBJ_SRC);
        byte[] bArr = new byte[4];
        int length = str.length();
        if (length != 0 && length <= 15) {
            long j = 0;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = str.charAt(i2);
                if (charAt != '.') {
                    int digit = Character.digit(charAt, 10);
                    if (digit < 0) {
                        return null;
                    }
                    j = (j * ((long) 10)) + ((long) digit);
                } else if (j < 0 || j > ((long) 255) || i == 3) {
                    return null;
                } else {
                    bArr[i] = (byte) ((int) (j & 255));
                    j = 0;
                    i++;
                }
            }
            if (j >= 0 && j < (1 << ((4 - i) * 8))) {
                if (i == 0) {
                    bArr[0] = (byte) ((int) ((j >> 24) & 255));
                    bArr[1] = (byte) ((int) ((j >> 16) & 255));
                    bArr[2] = (byte) ((int) ((j >> 8) & 255));
                    bArr[3] = (byte) ((int) ((j >> 0) & 255));
                } else if (i == 1) {
                    bArr[1] = (byte) ((int) ((j >> 16) & 255));
                    bArr[2] = (byte) ((int) ((j >> 8) & 255));
                    bArr[3] = (byte) ((int) ((j >> 0) & 255));
                } else if (i == 2) {
                    bArr[2] = (byte) ((int) ((j >> 8) & 255));
                    bArr[3] = (byte) ((int) ((j >> 0) & 255));
                } else if (i == 3) {
                    bArr[3] = (byte) ((int) ((j >> 0) & 255));
                }
                return bArr;
            }
        }
        return null;
    }

    public static final int r(byte[] bArr, boolean z) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (bArr.length <= 4) {
            int i = 0;
            if (z) {
                for (int lastIndex = ArraysKt.getLastIndex(bArr); lastIndex >= 0; lastIndex--) {
                    i = (i << 8) | (bArr[lastIndex] & 255);
                }
                return i;
            }
            int length = bArr.length;
            int i2 = 0;
            while (i < length) {
                byte b = bArr[i];
                i++;
                i2 = (i2 << 8) | (b & 255);
            }
            return i2;
        }
        throw new IllegalArgumentException("byteArray must less 4 byte");
    }

    public static final Integer s(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        boolean z2 = true;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        String obj = StringsKt.trim((CharSequence) str).toString();
        if (obj.length() != 0) {
            z2 = false;
        }
        if (z2) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            return Integer.valueOf(Integer.parseInt(obj));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static final LongRange t(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List G = StringsKt.G(str, new String[]{".."});
        if (G.size() == 2) {
            return new LongRange(Long.parseLong((String) G.get(0)), Long.parseLong((String) G.get(1)));
        }
        throw new IllegalArgumentException("Not range!");
    }

    public static final Long u(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        boolean z2 = true;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        String obj = StringsKt.trim((CharSequence) str).toString();
        if (obj.length() != 0) {
            z2 = false;
        }
        if (z2) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            return Long.valueOf(Long.parseLong(obj));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static final short v(byte[] bArr, boolean z) {
        byte b;
        byte b2;
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        if (bArr.length <= 2) {
            if (z) {
                b = bArr[0];
                b2 = bArr[1];
            } else {
                b = bArr[1];
                b2 = bArr[0];
            }
            return (short) (b2 | (b << 8));
        }
        throw new IllegalArgumentException("byteArray must less 2 byte");
    }
}
