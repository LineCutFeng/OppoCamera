package com.oplus.aiunit.vision;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplus.gallery.sharepage.widget.RoundLinearLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RoundLinearLayout.kt */
/* loaded from: classes10.dex */
public final class i6j extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RoundLinearLayout f5372a;

    public i6j(RoundLinearLayout roundLinearLayout) {
        this.f5372a = roundLinearLayout;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        Path path = new Path();
        path.addRoundRect(new RectF(0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight()), this.f5372a.b, Path.Direction.CW);
        outline.setPath(path);
    }
}
