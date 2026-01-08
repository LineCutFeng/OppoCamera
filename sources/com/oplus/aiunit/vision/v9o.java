package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: YuvDrawable.kt */
/* loaded from: classes10.dex */
public class v9o extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public final t9o f11160a;
    public Function1<? super Float, Unit> b;
    public float c;

    public v9o(t9o t9o) {
        this.f11160a = t9o;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        boolean z = false;
        t9o t9o = this.f11160a;
        if (t9o == null) {
            return 0;
        }
        if (((int) this.c) % 180 == 0) {
            z = true;
        }
        if (z) {
            return t9o.e();
        }
        return t9o.f();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        boolean z = false;
        t9o t9o = this.f11160a;
        if (t9o == null) {
            return 0;
        }
        if (((int) this.c) % 180 == 0) {
            z = true;
        }
        if (z) {
            return t9o.f();
        }
        return t9o.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
