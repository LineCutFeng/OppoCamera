package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.core.view.InputDeviceCompat;
import com.oplus.gallery.foundation.util.ext.DrawType;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RoundDrawable.kt */
@SourceDebugExtension({"SMAP\nRoundDrawable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundDrawable.kt\ncom/oplus/gallery/standard_lib/graphics/drawable/RoundDrawable\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n337#2:215\n337#2:216\n337#2:218\n1#3:217\n*S KotlinDebug\n*F\n+ 1 RoundDrawable.kt\ncom/oplus/gallery/standard_lib/graphics/drawable/RoundDrawable\n*L\n108#1:215\n145#1:216\n165#1:218\n*E\n"})
/* loaded from: classes10.dex */
public class h6j extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final Drawable f4937a;
    public final float b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public DrawType g;
    public final Drawable h;
    public float i;
    public final Paint j;
    public final Paint k;
    public Path l;
    public Path m;
    public final Paint n;

    public h6j() {
        this(null, null, 0.0f, 0.0f, 0.0f, 0, null, 2047);
    }

    public float a() {
        return this.i;
    }

    public Path b() {
        if (a() > 0.0f) {
            Rect bounds = getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            float a2 = a();
            boolean z = this.c;
            boolean z2 = this.d;
            boolean z3 = this.e;
            boolean z4 = this.f;
            nve[] nveArr = j6j.f5780a;
            Intrinsics.checkNotNullParameter(bounds, "rect");
            return j6j.a(new RectF(bounds), a2, z, z2, z3, z4);
        }
        Path path = new Path();
        Rect bounds2 = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds2, "getBounds(...)");
        path.addRect(new RectF(bounds2), Path.Direction.CW);
        return path;
    }

    public void c(float f) {
        this.i = f;
        d();
        invalidateSelf();
    }

    public final void d() {
        Path path;
        this.l = b();
        if (a() > 0.0f) {
            path = new Path();
            path.addPath(this.l);
            Rect bounds = getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            RectF rectF = new RectF(bounds);
            rectF.inset(-1.0f, -1.0f);
            path.addRect(rectF, Path.Direction.CCW);
        } else {
            path = null;
        }
        this.m = path;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        Object obj;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Path path = this.m;
        if (path == null) {
            i = canvas.save();
        } else {
            Rect bounds = getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            i = canvas.saveLayer(new RectF(bounds), this.k);
        }
        try {
            Result.Companion companion = Result.Companion;
            wv5.b(canvas, this.f4937a, (float) getBounds().width(), (float) getBounds().height());
            wv5.a(canvas, this.h, (float) getBounds().width(), (float) getBounds().height(), this.b, this.g);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.l("RoundDrawable", 3, "Failed to draw drawable , error:", r2);
        }
        if (path != null) {
            canvas.drawPath(path, this.n);
        }
        Paint paint = this.j;
        if (paint.getStrokeWidth() > 0.0f) {
            canvas.drawPath(this.l, paint);
        }
        canvas.restoreToCount(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return 255;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable.getColorFilter();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.h;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "bounds");
        super.onBoundsChange(rect);
        d();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    public /* synthetic */ h6j(Drawable drawable, Drawable drawable2, float f, float f2, float f3, int i, DrawType drawType, int i2) {
        this((i2 & 1) != 0 ? null : drawable, (i2 & 2) != 0 ? null : drawable2, (i2 & 4) != 0 ? 0.0f : f, (i2 & 8) != 0 ? 0.0f : f2, (i2 & 16) != 0, (i2 & 32) != 0, (i2 & 64) != 0, (i2 & 128) != 0, (i2 & 256) != 0 ? 0.0f : f3, (i2 & 512) != 0 ? 0 : i, (i2 & 1024) != 0 ? DrawType.CENTER_CROP : drawType);
    }

    public h6j(Drawable drawable, Drawable drawable2, float f, float f2, boolean z, boolean z2, boolean z3, boolean z4, float f3, int i, DrawType drawType) {
        Intrinsics.checkNotNullParameter(drawType, "drawType");
        this.f4937a = drawable2;
        this.b = f;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = drawType;
        this.h = drawable instanceof h6j ? ((h6j) drawable).h : drawable;
        this.i = f2;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f3);
        paint.setColor(i);
        this.j = paint;
        this.k = new Paint();
        this.l = new Path();
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(InputDeviceCompat.SOURCE_ANY);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.n = paint2;
    }
}
