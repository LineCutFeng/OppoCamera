package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LnSBitmapDrawable.kt */
/* loaded from: classes8.dex */
public final class zob extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f13077a;
    public final Rect b;
    public final int c;
    public final List<Point> d;
    public final Paint e = new Paint(1);

    /* compiled from: LnSBitmapDrawable.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[draw] draw fail, cause bitmap is isRecycled";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: java.util.List<? extends android.graphics.Point> */
    /* JADX WARN: Multi-variable type inference failed */
    public zob(Bitmap bitmap, Rect rect, int i, List<? extends Point> list) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(rect, "constraint");
        Intrinsics.checkNotNullParameter(list, "contourPointList");
        this.f13077a = bitmap;
        this.b = rect;
        this.c = i;
        this.d = list;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.f13077a;
        if (bitmap.isRecycled()) {
            kg8.u("LnSBitmapDrawable", null, a.INSTANCE, 2);
            return;
        }
        setBounds(this.b);
        canvas.drawBitmap(bitmap, (Rect) null, getBounds(), this.e);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        boolean z;
        if ((this.c + 90) % 180 == 0) {
            z = true;
        } else {
            z = false;
        }
        Bitmap bitmap = this.f13077a;
        if (z) {
            return bitmap.getWidth();
        }
        return bitmap.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        boolean z;
        if ((this.c + 90) % 180 == 0) {
            z = true;
        } else {
            z = false;
        }
        Bitmap bitmap = this.f13077a;
        if (z) {
            return bitmap.getHeight();
        }
        return bitmap.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "PixelFormat.TRANSLUCENT", imports = {"android.graphics.PixelFormat"}))
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Paint paint = this.e;
        if (i != paint.getAlpha()) {
            paint.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Paint paint = this.e;
        if (!Intrinsics.areEqual(paint.getColorFilter(), colorFilter)) {
            paint.setColorFilter(colorFilter);
        }
    }
}
