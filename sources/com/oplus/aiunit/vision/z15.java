package com.oplus.aiunit.vision;

import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: CvFaceInfo.kt */
@SourceDebugExtension({"SMAP\nCvFaceInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CvFaceInfo.kt\ncom/oplus/gallery/business_lib/model/data/face/data/CvFaceInfoKt\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n337#2:367\n337#2:369\n257#2,6:370\n337#2:376\n337#2:377\n257#2,6:378\n1#3:368\n*S KotlinDebug\n*F\n+ 1 CvFaceInfo.kt\ncom/oplus/gallery/business_lib/model/data/face/data/CvFaceInfoKt\n*L\n329#1:367\n337#1:369\n337#1:370,6\n357#1:376\n365#1:377\n365#1:378,6\n*E\n"})
/* loaded from: classes8.dex */
public final class z15 {
    public static final Size a(y15 y15) {
        Intrinsics.checkNotNullParameter(y15, "<this>");
        String str = y15.i;
        if (str == null) {
            return new Size(y15.g, y15.h);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        return new Size(options.outWidth, options.outHeight);
    }

    public static final RectF b(y15 y15, Size size) {
        float f;
        Intrinsics.checkNotNullParameter(y15, "<this>");
        Intrinsics.checkNotNullParameter(size, "targetSize");
        String str = y15.i;
        if (str == null) {
            return new RectF(y15.b);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        if (y15.g == 0 || y15.h == 0) {
            f = 1.0f;
        } else {
            f = ((float) RangesKt.coerceAtLeast(size.getWidth(), size.getHeight())) / ((float) RangesKt.coerceAtLeast(y15.g, y15.h));
        }
        RectF rectF = new RectF(new RectF(y15.b));
        rectF.top *= f;
        rectF.left *= f;
        rectF.right *= f;
        rectF.bottom *= f;
        return rectF;
    }
}
