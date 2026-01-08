package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.oplus.gallery.foundation.util.ext.DrawType;
import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CborTagType.java */
/* loaded from: classes.dex */
public final class e93 implements s7a {
    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return k73.b("[", str, "_", str2, "]");
    }

    public static String b(String str) {
        return a("foundation:common", str);
    }

    public static String c(String str) {
        return a("foundation:meicam", str);
    }

    public static String d(String str) {
        return a("plugins:impl", str);
    }

    public static h6j e(Drawable drawable, Drawable drawable2, float f, float f2, float f3, int i, DrawType drawType, int i2) {
        Drawable drawable3;
        float f4;
        float f5;
        float f6;
        int i3;
        DrawType drawType2;
        if ((i2 & 1) != 0) {
            drawable3 = null;
        } else {
            drawable3 = drawable2;
        }
        if ((i2 & 2) != 0) {
            f4 = 0.0f;
        } else {
            f4 = f;
        }
        if ((i2 & 4) != 0) {
            f5 = 0.0f;
        } else {
            f5 = f2;
        }
        if ((i2 & 8) != 0) {
            f6 = 0.0f;
        } else {
            f6 = f3;
        }
        if ((i2 & 16) != 0) {
            i3 = 0;
        } else {
            i3 = i;
        }
        if ((i2 & 32) != 0) {
            drawType2 = DrawType.CENTER_CROP;
        } else {
            drawType2 = drawType;
        }
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        Intrinsics.checkNotNullParameter(drawType2, "drawType");
        return new h6j(drawable, drawable3, f4, f5, f6, i3, drawType2, PsExtractor.VIDEO_STREAM_MASK);
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        return (Cursor) obj;
    }
}
