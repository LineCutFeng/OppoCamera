package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import android.text.TextPaint;
import androidx.annotation.IntRange;
import androidx.core.view.ViewCompat;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BitmapDebugExt.kt */
@SourceDebugExtension({"SMAP\nBitmapDebugExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapDebugExt.kt\ncom/oplus/gallery/foundation/util/ext/BitmapDebugExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
/* loaded from: classes9.dex */
public final class i32 {
    public static final void a(Bitmap bitmap, @IntRange(from = 0, to = 9) int i, String str) {
        int i2;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Intrinsics.checkNotNullParameter(str, "text");
        if (!bitmap.isMutable()) {
            kg8.s("BitmapDebugExt", 3, null, new g32(str), 4);
            return;
        }
        if (i > 9) {
            i2 = 9;
        } else {
            if (i < 0) {
                i = 0;
            }
            i2 = i;
        }
        float width = ((float) bitmap.getWidth()) / 25.0f;
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(-1);
        textPaint.setTextSize(width);
        textPaint.setShadowLayer(2.0f, 2.0f, 2.0f, ViewCompat.MEASURED_STATE_MASK);
        d(bitmap, new h32(str, i2, bitmap, width, textPaint));
    }

    public static final void c(Bitmap bitmap, @IntRange(from = 0, to = 9) int i, String str) {
        String str2;
        Bitmap gainmapContents;
        Bitmap gainmapContents2;
        Gainmap gainmap;
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Intrinsics.checkNotNullParameter(str, "text");
        if (h01.c()) {
            if (bitmap.getGainmap() != null) {
                str2 = "#hasGainmap";
            } else {
                str2 = "";
            }
            a(bitmap, i, str + str2 + '#' + bitmap.getWidth() + 'x' + bitmap.getHeight());
            Gainmap gainmap2 = bitmap.getGainmap();
            if (!(gainmap2 == null || (gainmapContents2 = gainmap2.getGainmapContents()) == null)) {
                if (!(!gainmapContents2.isMutable())) {
                    gainmapContents2 = null;
                }
                if (!(gainmapContents2 == null || (gainmap = bitmap.getGainmap()) == null)) {
                    gainmap.setGainmapContents(gainmapContents2.copy(a42.f(gainmapContents2), true));
                }
            }
            Gainmap gainmap3 = bitmap.getGainmap();
            if (gainmap3 != null && (gainmapContents = gainmap3.getGainmapContents()) != null) {
                StringBuilder b = zm7.b(str, "#Gain#");
                b.append(gainmapContents.getWidth());
                b.append('x');
                b.append(gainmapContents.getHeight());
                a(gainmapContents, i + 5, b.toString());
            }
        }
    }

    public static final void d(Bitmap bitmap, Function1 function1) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Intrinsics.checkNotNullParameter(function1, "drawAction");
    }
}
