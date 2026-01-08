package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.aiunit.vision.r65;
import com.oplus.gallery.framework.datatmp.R$array;

/* compiled from: AttachDateTimeJap.java */
/* loaded from: classes9.dex */
public final class ya1 {

    /* renamed from: a  reason: collision with root package name */
    public static r65.a f12463a;
    public static r65.a b;
    public static r65.a c;

    public ya1(Context context) {
        Resources resources = context.getResources();
        if (f12463a == null) {
            f12463a = new r65.a(R$array.model_cn_day, resources);
        }
        if (b == null) {
            b = new r65.a(R$array.model_cn_month, resources);
        }
        if (c == null) {
            c = new r65.a(R$array.model_cn_year, resources);
        }
    }

    public static int a(int i, int i2, int i3) {
        int i4 = -1;
        if (-1 >= i) {
            i4 = i;
        }
        if (i2 >= i || i2 <= i4) {
            i2 = i4;
        }
        if (i3 >= i || i3 <= i2) {
            return i2;
        }
        return i3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0023, code lost:
        if (r6 != -1) goto L_0x00aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003a, code lost:
        if (r7 != -1) goto L_0x00aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0051, code lost:
        if (r8 != -1) goto L_0x00aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0058, code lost:
        if (r5 <= 0) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x005a, code lost:
        r8 = a(r5, r6, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x005e, code lost:
        if (r8 >= r5) goto L_0x0070;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0060, code lost:
        r8 = java.lang.Integer.parseInt(r14.substring(r8 + 1, r5));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x006d, code lost:
        if (com.oplus.aiunit.vision.r65.d(r8) != false) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0070, code lost:
        r8 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0071, code lost:
        if (r6 <= 0) goto L_0x0089;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0073, code lost:
        r9 = a(r6, r5, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0077, code lost:
        if (r9 >= r6) goto L_0x0089;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0079, code lost:
        r9 = java.lang.Integer.parseInt(r14.substring(r9 + 1, r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0086, code lost:
        if (com.oplus.aiunit.vision.r65.c(r9) != false) goto L_0x008a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0089, code lost:
        r9 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x008a, code lost:
        if (r7 <= 0) goto L_0x00a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x008c, code lost:
        r5 = a(r7, r5, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0090, code lost:
        if (r5 >= r7) goto L_0x00a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0092, code lost:
        r5 = java.lang.Integer.parseInt(r14.substring(r5 + 1, r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x009f, code lost:
        if (com.oplus.aiunit.vision.r65.b(r8, r9, r5) != false) goto L_0x00a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00a2, code lost:
        r5 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00a3, code lost:
        if (r8 > 0) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00a5, code lost:
        if (r9 > 0) goto L_0x00ad;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00a7, code lost:
        if (r5 <= 0) goto L_0x00aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00ad, code lost:
        r6 = new com.oplus.aiunit.vision.r65.b();
        r7 = new java.lang.StringBuffer();
        r10 = new java.lang.StringBuffer();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00bc, code lost:
        if (r8 <= -1) goto L_0x00d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00be, code lost:
        r7.append("-%Y");
        r10.append(java.lang.String.format(java.util.Locale.ENGLISH, "-%04d", java.lang.Integer.valueOf(r8)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00d8, code lost:
        if (r9 <= 0) goto L_0x00f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00da, code lost:
        r7.append("-%m");
        r10.append(java.lang.String.format(java.util.Locale.ENGLISH, "-%02d", java.lang.Integer.valueOf(r9)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00f0, code lost:
        if (r5 <= 0) goto L_0x0108;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00f2, code lost:
        r7.append("-%d");
        r10.append(java.lang.String.format(java.util.Locale.ENGLISH, "-%02d", java.lang.Integer.valueOf(r5)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x010c, code lost:
        if (r7.length() <= 1) goto L_0x0111;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x010e, code lost:
        r7.delete(0, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0115, code lost:
        if (r10.length() <= 1) goto L_0x011a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0117, code lost:
        r10.delete(0, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x011a, code lost:
        r6.c = com.oplus.aiunit.vision.v83.a(r7.toString(), ", '", r10.toString(), "'");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.mjk b(java.lang.String r14) {
        /*
        // Method dump skipped, instructions count: 576
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ya1.b(java.lang.String):com.oplus.aiunit.vision.mjk");
    }
}
