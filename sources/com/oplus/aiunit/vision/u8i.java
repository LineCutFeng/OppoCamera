package com.oplus.aiunit.vision;

import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.BaseLoadingView;
import com.oplus.gallery.foundation.ui.widget.pullrefresh.PullLayout;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: PullLayout.kt */
/* loaded from: classes9.dex */
public final class u8i extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PullLayout f10697a;
    public final /* synthetic */ BaseLoadingView b;

    public u8i(PullLayout pullLayout, BaseLoadingView baseLoadingView) {
        this.f10697a = pullLayout;
        this.b = baseLoadingView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(outline, "outline");
        float f = this.f10697a.e;
        BaseLoadingView baseLoadingView = this.b;
        outline.setRect(new Rect(0, (int) ((((float) 1) - RangesKt.coerceAtMost(f / ((float) baseLoadingView.getHeight()), 1.0f)) * ((float) baseLoadingView.getHeight())), baseLoadingView.getWidth(), baseLoadingView.getHeight()));
    }
}
