package com.oplus.aiunit.vision;

import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.logging.Logger;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: JpegSection.kt */
/* loaded from: classes9.dex */
public final class bdb {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f2320a;

    static {
        Logger logger = Logger.getLogger("OLIVE.OLiveDecodeImpl");
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(OLiveDecodeImpl.TAG)");
        f2320a = logger;
    }

    public static final long a(adb adb, long j, t85 t85, boolean z) {
        long j2;
        boolean z2;
        boolean z3;
        long j3;
        Intrinsics.checkNotNullParameter(adb, "<this>");
        Intrinsics.checkNotNullParameter(t85, "decodeSource");
        int i = adb.b;
        Logger logger = f2320a;
        boolean z4 = false;
        if (i > 0) {
            if (adb.a().length == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 && z) {
                InputStream a2 = t85.a();
                if (a2 == null) {
                    return j;
                }
                try {
                    long j4 = (long) adb.c;
                    while (true) {
                        if (j4 <= 0) {
                            long a3 = e.a(a2);
                            j3 = (a3 - 4) + ((long) adb.c);
                            logger.info("getPrimaryImageSize onlyDecode:true, primaryImageSize=" + j3 + ", headerPosition=" + a3);
                            break;
                        }
                        long skip = a2.skip(j4);
                        if (skip <= 0) {
                            logger.warning("getPrimaryImageSize Failed to skip to offset " + adb.c + ", reached end of file or error occurred");
                            j3 = j;
                            break;
                        }
                        j4 -= skip;
                    }
                    th = null;
                    return j3;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        CloseableKt.closeFinally(a2, th);
                    }
                }
            }
        }
        Charset charset = Charsets.UTF_8;
        byte[] bytes = "ftyp".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bytes2 = "wide".getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "this as java.lang.String).getBytes(charset)");
        byte[][] bArr = {bytes, bytes2};
        int max = Math.max(bytes.length, bytes2.length);
        int i2 = (int) ((j - ((long) adb.c)) - ((long) 200000));
        if (i2 < 0) {
            i2 = 0;
        }
        logger.info("getPrimaryImageSize currentPosition=" + i2 + ", onlyDecode:false");
        loop1: while (true) {
            if (i2 >= adb.a().length - max) {
                i2 = -1;
                break;
            }
            int i3 = 0;
            while (i3 < 2) {
                byte[] bArr2 = bArr[i3];
                i3++;
                if (bArr2[0] == adb.a()[i2]) {
                    int length = bArr2.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            z2 = true;
                            break;
                        }
                        int i5 = i4 + 1;
                        if (adb.a()[i2 + i4] != bArr2[i4]) {
                            z2 = false;
                            break;
                        }
                        i4 = i5;
                    }
                    if (z2) {
                        break loop1;
                    }
                }
            }
            i2++;
        }
        if (i2 >= 0) {
            j2 = ((long) ((adb.c + 2) + i2)) - 4;
        } else {
            j2 = j;
        }
        StringBuilder a4 = gq.a("getPrimaryImageSize primaryImageSize=", j2, ", videoPositionFound=");
        if (i2 >= 0) {
            z4 = true;
        }
        a4.append(z4);
        logger.info(a4.toString());
        return j2;
    }
}
