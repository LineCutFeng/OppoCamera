package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateTextMaskFilter.kt */
/* loaded from: classes10.dex */
public final class x37 {

    /* renamed from: a  reason: collision with root package name */
    public final int f11949a;
    public final int b;

    public x37(sqj sqj, Bitmap bitmap, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(sqj, "segmentResult");
        Intrinsics.checkNotNullParameter(bitmap, "pathMask");
        Bitmap bitmap3 = sqj.f10041a;
        this.f11949a = bitmap3.getWidth();
        this.b = bitmap3.getHeight();
    }

    public final Bitmap a(Bitmap bitmap, Bitmap bitmap2) {
        Intrinsics.checkNotNullParameter(bitmap, "srcMask");
        Intrinsics.checkNotNullParameter(bitmap2, "dstMask");
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        int i = this.f11949a;
        int i2 = this.b;
        Bitmap f = w42.f(i, i2, config);
        if (f == null) {
            f = Bitmap.createBitmap(i, i2, config);
            Intrinsics.checkNotNullExpressionValue(f, "createBitmap(...)");
        }
        Canvas canvas = new Canvas(f);
        Paint paint = new Paint();
        canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OUT));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        paint.setXfermode(null);
        Bitmap copy = f.copy(Bitmap.Config.ARGB_8888, true);
        w42.g(f);
        Intrinsics.checkNotNullExpressionValue(copy, "also(...)");
        return copy;
    }
}
