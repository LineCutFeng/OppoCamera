package com.oplus.aiunit.vision;

import android.view.ViewTreeObserver;
import com.oplus.gallery.foundation.ui.widget.ProgressCapsuleStateView;

/* compiled from: ProgressCapsuleStateView.kt */
/* loaded from: classes9.dex */
public final class f6i implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProgressCapsuleStateView f4011a;
    public final /* synthetic */ int b;

    public f6i(ProgressCapsuleStateView progressCapsuleStateView, int i) {
        this.f4011a = progressCapsuleStateView;
        this.b = i;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ProgressCapsuleStateView progressCapsuleStateView = this.f4011a;
        progressCapsuleStateView.getTvTitle().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ProgressCapsuleStateView.b(progressCapsuleStateView, this.b);
    }
}
