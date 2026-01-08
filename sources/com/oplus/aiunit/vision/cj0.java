package com.oplus.aiunit.vision;

import android.icu.text.DateFormat;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import androidx.annotation.DimenRes;
import androidx.annotation.NonNull;
import com.oplus.ocs.ipu.watermark.beans.WatermarkYuvInfo;
import java.net.UnknownHostException;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.Date;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumSetSceneUtil.kt */
/* loaded from: classes8.dex */
public final class cj0 {

    /* renamed from: a  reason: collision with root package name */
    public static int f2811a = 24;

    public static String a(String str, Throwable th) {
        boolean z;
        String str2;
        if (th == null) {
            return str;
        }
        Throwable th2 = th;
        while (true) {
            if (th2 == null) {
                z = false;
                break;
            } else if (th2 instanceof UnknownHostException) {
                z = true;
                break;
            } else {
                th2 = th2.getCause();
            }
        }
        if (z) {
            str2 = new String("UnknownHostException (no network)");
        } else {
            str2 = th.getMessage();
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        StringBuilder b = zm7.b(str, "\n  ");
        b.append(str2.replace("\n", "\n  "));
        b.append('\n');
        return b.toString();
    }

    @JvmStatic
    public static final Date b(Date date) {
        Intrinsics.checkNotNullParameter(date, "srcDate");
        Date from = Date.from(date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().plus(23L, (TemporalUnit) ChronoUnit.HOURS).plus(59L, (TemporalUnit) ChronoUnit.MINUTES).plus(59L, (TemporalUnit) ChronoUnit.SECONDS).atZone(ZoneId.systemDefault()).toInstant());
        Intrinsics.checkNotNull(from);
        return from;
    }

    public static void c(@NonNull String str, String str2) {
        if (f2811a >= 40) {
            Log.d(lda.b("TBLUniformEditor: ", str), a(str2, null));
        }
    }

    @JvmStatic
    public static final String d(String str) {
        Intrinsics.checkNotNullParameter(str, "dateStr");
        DateFormat d = uam.d("yyyy-MM-dd", null);
        String format = d.format(Date.from(d.parse(str).toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime().plus(1L, (TemporalUnit) ChronoUnit.DAYS).atZone(ZoneId.systemDefault()).toInstant()));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    public static void e() {
        f("BaseNode", "localHdrToUltraHdr failed", null);
    }

    public static void f(@NonNull String str, String str2, Throwable th) {
        Log.e(lda.b("TBLUniformEditor: ", str), a(str2, th));
    }

    @JvmStatic
    public static final int g(int i) {
        if ((i & 3) == 3) {
            if ((i & 2048) == 2048) {
                return 2;
            }
        } else if ((i & 256) == 256) {
            if (ax9.d()) {
                return 6;
            }
            return 5;
        } else if ((i & 1) == 1) {
            if ((i & 2048) == 2048) {
                return 9;
            }
            return 3;
        } else if ((i & 1024) == 1024) {
            return 4;
        } else {
            if ((i & 2) == 2) {
                return 8;
            }
        }
        return 1;
    }

    public static int h(float f, @DimenRes int i) {
        return (int) (eab.a(i) * f);
    }

    public static int i() {
        ci5.a(new StringBuilder("getLogLevel: "), f2811a, "TBLUniformEditor: ");
        return f2811a;
    }

    public static float j(WatermarkYuvInfo watermarkYuvInfo) {
        Size size;
        int i;
        if (watermarkYuvInfo.isHasselbladXpanType()) {
            size = watermarkYuvInfo.mXpanCropSize;
        } else {
            size = watermarkYuvInfo.mPictureSize;
        }
        if (watermarkYuvInfo.mPictureSize.getHeight() > watermarkYuvInfo.mPictureSize.getWidth()) {
            i = size.getWidth();
        } else {
            i = size.getHeight();
        }
        return ((float) i) / 1080.0f;
    }

    public static void k(String str, String str2) {
        if (f2811a >= 32) {
            Log.i(lda.b("TBLUniformEditor: ", str), a(str2, null));
        }
    }

    public static void l(String str) {
        if (f2811a >= 48) {
            Log.v("TBLUniformEditor: ImagePreprocess", str);
        }
    }

    public static void m(String str, String str2, Throwable th) {
        if (f2811a >= 24) {
            Log.w(lda.b("TBLUniformEditor: ", str), a(str2, th));
        }
    }
}
