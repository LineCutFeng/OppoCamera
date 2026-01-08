package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CarouselViewHolder.kt */
/* loaded from: classes10.dex */
public final class h73 implements psl {

    /* renamed from: a  reason: collision with root package name */
    public final View f4941a;
    public boolean b = true;
    public float c;
    public float d;
    public float e;

    public h73(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f4941a = view;
        this.c = view.getAlpha();
        this.d = view.getScaleX();
        this.e = view.getScaleY();
    }

    public final void a(boolean z) {
        this.b = z;
        View view = this.f4941a;
        if (z) {
            view.setScaleX(this.d);
            view.setScaleY(this.e);
            view.setAlpha(this.c);
            return;
        }
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setAlpha(1.0f);
    }

    @Override // com.oplus.aiunit.vision.psl
    public final void b(float f) {
        this.c = f;
        if (this.b) {
            this.f4941a.setAlpha(f);
        }
    }

    @Override // com.oplus.aiunit.vision.psl
    public final float c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.psl
    public final void d(float f) {
        this.d = f;
        if (this.b) {
            this.f4941a.setScaleX(f);
        }
    }

    @Override // com.oplus.aiunit.vision.psl
    public final void e(float f) {
        this.e = f;
        if (this.b) {
            this.f4941a.setScaleY(f);
        }
    }

    @Override // com.oplus.aiunit.vision.psl
    public final Context getContext() {
        Context context = this.f4941a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.oplus.aiunit.vision.psl
    public final int getHeight() {
        return this.f4941a.getWidth();
    }

    @Override // com.oplus.aiunit.vision.psl
    public final int getWidth() {
        return this.f4941a.getWidth();
    }

    @Override // com.oplus.aiunit.vision.psl
    public final void invalidate() {
        this.f4941a.invalidate();
    }
}
