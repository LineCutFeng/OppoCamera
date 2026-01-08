package com.oplus.aiunit.vision;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BlurViewHelper.kt */
/* loaded from: classes8.dex */
public final class u82 extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ float[] f10693a;

    public u82(float[] fArr) {
        this.f10693a = fArr;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(outline, "outline");
        Path path = new Path();
        path.addRoundRect(new RectF(0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight()), this.f10693a, Path.Direction.CW);
        outline.setPath(path);
    }
}
