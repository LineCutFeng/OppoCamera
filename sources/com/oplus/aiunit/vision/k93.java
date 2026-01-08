package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewTreeObserver;
import com.oplus.gallery.videoeditorpage.widget.CenteredHorizontalScrollView;

/* compiled from: CenteredHorizontalScrollView.kt */
/* loaded from: classes11.dex */
public final class k93 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CenteredHorizontalScrollView f6228a;

    public k93(CenteredHorizontalScrollView centeredHorizontalScrollView) {
        this.f6228a = centeredHorizontalScrollView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        CenteredHorizontalScrollView centeredHorizontalScrollView = this.f6228a;
        centeredHorizontalScrollView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        View childAt = centeredHorizontalScrollView.getChildAt(0);
        if (childAt != null) {
            int width = childAt.getWidth();
            int width2 = centeredHorizontalScrollView.getWidth();
            if (width < width2) {
                centeredHorizontalScrollView.smoothScrollTo(-((width - width2) / 2), 0);
            } else {
                centeredHorizontalScrollView.smoothScrollTo(0, 0);
            }
        }
    }
}
