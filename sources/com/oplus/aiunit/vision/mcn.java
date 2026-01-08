package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.view.Surface;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoDrawable.kt */
/* loaded from: classes10.dex */
public abstract class mcn extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public Function1<? super Integer, Unit> f7124a;

    public abstract int a();

    public abstract int b();

    public abstract int c();

    public abstract void d();

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    public abstract void e(Surface surface);

    public abstract void f(Surface surface);

    public abstract void g(Function1<? super Boolean, Unit> function1);

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        if (b() % 180 == 0) {
            return a();
        }
        return c();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        if (b() % 180 == 0) {
            return c();
        }
        return a();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    public abstract void h(Function1<? super Boolean, Unit> function1);

    public abstract void i(Function1<? super Boolean, Unit> function1);

    public abstract void j(Function1<? super Boolean, Unit> function1);

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
