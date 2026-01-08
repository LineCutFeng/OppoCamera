package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.WorkerThread;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: AndesGlobalContext.java */
/* loaded from: classes7.dex */
public final class tt0 {

    /* renamed from: a  reason: collision with root package name */
    public static Context f10498a;

    /* JADX WARNING: Removed duplicated region for block: B:127:0x022c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.h6o a(java.lang.String r13) {
        /*
        // Method dump skipped, instructions count: 572
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tt0.a(java.lang.String):com.oplus.aiunit.vision.h6o");
    }

    public static final mth b(mx0 mx0) {
        Intrinsics.checkNotNullParameter(mx0, "<this>");
        Matrix matrix = mx0.r;
        Matrix matrix2 = mx0.s;
        is4 is4 = mx0.b;
        qt4 qt4 = new qt4(matrix, matrix2, is4.e);
        kt4 kt4 = new kt4(is4.f, is4.g, is4.e);
        RectF rectF = mx0.v;
        RectF rectF2 = mx0.y;
        nc8 nc8 = new nc8(qt4, rectF, rectF2);
        lc8 lc8 = new lc8(nc8, kt4);
        ks4 ks4 = new ks4(rectF2, nc8);
        iy0 iy0 = new iy0(mx0.t);
        oc3 oc3 = mx0.f7361a;
        return new mth(qt4, kt4, nc8, lc8, ks4, iy0, new qc3(oc3.B, oc3.C, oc3.z), rectF2, mx0.u, rectF);
    }

    public static String c(String str) {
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

    public static synchronized Context d() {
        Context context;
        synchronized (tt0.class) {
            context = f10498a;
            if (context == null) {
                throw new IllegalStateException("Context not attached");
            }
        }
        return context;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002e, code lost:
        if (r0.equals("TR") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0038, code lost:
        if (r0.equals("SK") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0042, code lost:
        if (r0.equals("SI") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004c, code lost:
        if (r0.equals("SE") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0056, code lost:
        if (r0.equals("SA") != false) goto L_0x00fa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x006c, code lost:
        if (r0.equals("RS") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0076, code lost:
        if (r0.equals("RO") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0080, code lost:
        if (r0.equals("PT") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008a, code lost:
        if (r0.equals("PL") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0094, code lost:
        if (r0.equals(com.heytap.nearx.cloudconfig.AreaHostServiceKt.OC) != false) goto L_0x0183;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x009e, code lost:
        if (r0.equals("NO") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00a8, code lost:
        if (r0.equals("NL") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00b2, code lost:
        if (r0.equals("MT") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00bc, code lost:
        if (r0.equals("LV") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00c6, code lost:
        if (r0.equals("LU") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00d0, code lost:
        if (r0.equals("LT") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00da, code lost:
        if (r0.equals("LI") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00e4, code lost:
        if (r0.equals("IT") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00ee, code lost:
        if (r0.equals("IS") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00f8, code lost:
        if (r0.equals("IN") != false) goto L_0x00fa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00fa, code lost:
        r0 = com.oplus.nearx.track.internal.utils.TrackAreaCode.SA;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0104, code lost:
        if (r0.equals("IE") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x010e, code lost:
        if (r0.equals("HU") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0118, code lost:
        if (r0.equals("HR") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
        if (r0.equals("EUEX") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0122, code lost:
        if (r0.equals("GR") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x012c, code lost:
        if (r0.equals("GB") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0136, code lost:
        if (r0.equals("FR") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0140, code lost:
        if (r0.equals("FI") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x014a, code lost:
        if (r0.equals("ES") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0154, code lost:
        if (r0.equals("EE") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x015d, code lost:
        if (r0.equals("DK") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0166, code lost:
        if (r0.equals("DE") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x016f, code lost:
        if (r0.equals("CZ") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0178, code lost:
        if (r0.equals("CY") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0181, code lost:
        if (r0.equals("CN") != false) goto L_0x0183;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0183, code lost:
        r0 = com.oplus.nearx.track.internal.utils.TrackAreaCode.CN;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x018c, code lost:
        if (r0.equals("CH") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0195, code lost:
        if (r0.equals("BG") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x019e, code lost:
        if (r0.equals("BE") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x01a7, code lost:
        if (r0.equals("BA") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01b0, code lost:
        if (r0.equals("AT") != false) goto L_0x01b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01b2, code lost:
        r0 = com.oplus.nearx.track.internal.utils.TrackAreaCode.EU;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.nearx.track.internal.utils.TrackAreaCode e() {
        /*
        // Method dump skipped, instructions count: 640
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.tt0.e():com.oplus.nearx.track.internal.utils.TrackAreaCode");
    }

    public static String f(String str) {
        if (str == null) {
            return null;
        }
        try {
            return Base64.encodeToString(g(str.getBytes(StandardCharsets.UTF_8)), 2);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] g(byte[]... bArr) {
        MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        for (byte[] bArr2 : bArr) {
            instance.update(bArr2);
        }
        return instance.digest();
    }

    public static void h(String str, @WorkerThread Function1 function1) {
        ynm.c(kom.b, str, "2006021", null, false, function1, 12);
    }

    public static void i(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        if ((i & 1) != 0) {
            str7 = null;
        } else {
            str7 = str;
        }
        if ((i & 2) != 0) {
            str8 = null;
        } else {
            str8 = str2;
        }
        if ((i & 4) != 0) {
            str9 = null;
        } else {
            str9 = str3;
        }
        if ((i & 8) != 0) {
            str10 = null;
        } else {
            str10 = str4;
        }
        if ((i & 16) != 0) {
            str11 = null;
        } else {
            str11 = str5;
        }
        if ((i & 32) != 0) {
            str12 = null;
        } else {
            str12 = str6;
        }
        h("2006021012", new rhk(str7, str8, str9, str10, str11, str12));
    }
}
