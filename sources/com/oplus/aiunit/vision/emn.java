package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeedbackAnimatorHelper.kt */
/* loaded from: classes9.dex */
public final class emn implements psl {

    /* renamed from: a  reason: collision with root package name */
    public final View f3761a;

    public emn(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f3761a = view;
    }

    @Override // com.oplus.aiunit.vision.psl
    public final void b(float f) {
        this.f3761a.setAlpha(f);
    }

    @Override // com.oplus.aiunit.vision.psl
    public final float c() {
        return this.f3761a.getAlpha();
    }

    @Override // com.oplus.aiunit.vision.psl
    public final void d(float f) {
        this.f3761a.setScaleX(f);
    }

    @Override // com.oplus.aiunit.vision.psl
    public final void e(float f) {
        this.f3761a.setScaleY(f);
    }

    @Override // com.oplus.aiunit.vision.psl
    public final Context getContext() {
        Context context = this.f3761a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // com.oplus.aiunit.vision.psl
    public final int getHeight() {
        return this.f3761a.getWidth();
    }

    @Override // com.oplus.aiunit.vision.psl
    public final int getWidth() {
        return this.f3761a.getWidth();
    }

    @Override // com.oplus.aiunit.vision.psl
    public final void invalidate() {
        this.f3761a.invalidate();
    }
}
